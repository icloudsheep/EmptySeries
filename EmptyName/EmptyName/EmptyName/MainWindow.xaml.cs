using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Animation;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using System.Windows.Threading;

namespace EmptyName
{
    /// <summary>
    /// MainWindow.xaml 的交互逻辑
    /// </summary>
    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
        }

        DispatcherTimer waitForCloseTimer = new DispatcherTimer();
        DispatcherTimer waitForMinTimer = new DispatcherTimer();
        DispatcherTimer updateLogTimer = new DispatcherTimer();

        bool isAllowClose = false; //窗体关闭控制变量
        bool isAllowStateReset = false; //最小化动画控制变量
        bool isAllowDrag = false; //是否允许拖动
        double screenHeight = SystemParameters.PrimaryScreenHeight;
        double screenWidth = SystemParameters.PrimaryScreenWidth;
        double topNum = 0; //存储窗体位置
        double leftNum = 0; //存储窗体位置
        double ratioNum = 0; //缩放比例
        Point mousePosition; //鼠标位置

        int indexNum = 0; //索引数字
        string[] pyConfig;
        string[] nameResult;
        string[] nameLast;

        #region 获取屏幕缩放

        //判断Windows缩放比例
        public void GetRatio()
        {
            Point ptLeftUp = new Point(0, 0);
            Point ptRightDown = new Point(ActualWidth, ActualHeight);

            //转换获取到这个窗口相对于屏幕两个坐标

            ptLeftUp = PointToScreen(ptLeftUp);
            ptRightDown = PointToScreen(ptRightDown);

            //获取窗体在屏幕的实际宽高

            ratioNum = (ptRightDown.X - ptLeftUp.X) / Width;

            topicLabel.Content += " with ScrrenRatio (" + ratioNum.ToString() + ")";
        }

        #endregion

        #region 简易动画

        /// <summary>
        /// 透明度动画
        /// </summary>
        /// <param name="obj">透明度参数传入</param>
        /// <param name="from">从</param>
        /// <param name="to">到</param>
        /// <param name="timeSpan">间隔时间</param>
        public void opacityAnimationSet(DependencyProperty obj, double from, double to, TimeSpan timeSpan)
        {
            DoubleAnimation doubleAnimation = new DoubleAnimation();
            doubleAnimation.Duration = timeSpan;
            doubleAnimation.To = to;
            doubleAnimation.From = from;
            mainWindowWindow.BeginAnimation(obj, doubleAnimation);
        }

        public void translateAnimationSet(DependencyProperty obj, double from, double to, TimeSpan timeSpan)
        {
            DoubleAnimation doubleAnimation = new DoubleAnimation();
            doubleAnimation.Duration = timeSpan;
            doubleAnimation.To = to;
            doubleAnimation.From = from;
            mainWindowWindow.BeginAnimation(obj, doubleAnimation);
        }

        #endregion

        #region 窗体框架代码

        private void closeButtonBorder_MouseUp(object sender, MouseButtonEventArgs e) //关闭按钮
        {
            Close();
        }

        private void minButtonBorder_MouseUp(object sender, MouseButtonEventArgs e) //最小化按钮
        {
            opacityAnimationSet(OpacityProperty, 1, 0, TimeSpan.FromSeconds(0.2));
            translateAnimationSet(TopProperty, Top, screenHeight, TimeSpan.FromSeconds(0.3));

            waitForMinTimer.Tick += new EventHandler(waitForMinTimer_Tick);
            waitForMinTimer.Interval = TimeSpan.FromMilliseconds(20);
            waitForMinTimer.Start();
        }

        private void waitForMinTimer_Tick(object sender, EventArgs e)
        {
            if (Top >= screenHeight)
            {
                WindowState = WindowState.Minimized;
                isAllowStateReset = true;
                waitForMinTimer.Stop();
            }
        }

        private void settingButtonBorder_MouseUp(object sender, MouseButtonEventArgs e)
        {
            Setting setting = new Setting();
            setting.Owner = this;
            setting.ShowDialog();
        }

        #endregion

        #region 最小化

        private void mainWindowWindow_StateChanged(object sender, EventArgs e)
        {
            if (isAllowStateReset)
            {
                opacityAnimationSet(OpacityProperty, 0, 1, TimeSpan.FromSeconds(0.2));
                translateAnimationSet(TopProperty, Top, topNum, TimeSpan.FromSeconds(0.3));
                isAllowStateReset = false;
                addLog("StateChanged 任务完成");
            }
        }

        #endregion

        #region 窗体关闭

        private void mainWindowWindow_Closing(object sender, System.ComponentModel.CancelEventArgs e)
        {
            if (!isAllowClose)
            {
                e.Cancel = true;
                opacityAnimationSet(OpacityProperty, 1, 0, TimeSpan.FromSeconds(0.3));
                isAllowClose = true;

                waitForCloseTimer.Tick += new EventHandler(waitForCloseTimer_Tick);
                waitForCloseTimer.Interval = TimeSpan.FromMilliseconds(20);
                waitForCloseTimer.Start();
            }
        }

        private void waitForCloseTimer_Tick(object sender, EventArgs e) //计时器等待窗体透明度归 0
        {
            if (Opacity == 0)
            {
                Close();
            }
        }

        private void mainWindowWindow_Closed(object sender, EventArgs e)
        {
            //null
        }

        #endregion

        #region 窗体拖曳

        private void topicLabelBorder_MouseUp(object sender, MouseButtonEventArgs e)
        {
            isAllowDrag = false;
            saveWindowPosition();
        }

        private void topicLabelBorder_MouseDown(object sender, MouseButtonEventArgs e)
        {
            mousePosition = Mouse.GetPosition(this);
            isAllowDrag = true;
        }

        private void topicLabelBorder_MouseMove(object sender, MouseEventArgs e)
        {
            Point mousePositionAfter = Mouse.GetPosition(this);
            if (isAllowDrag)
            {
                Top += (mousePositionAfter.Y - mousePosition.Y) * ratioNum;
                Left += (mousePositionAfter.X - mousePosition.X) * ratioNum;
            }
        }

        private void topicLabelBorder_MouseLeave(object sender, MouseEventArgs e)
        {
            isAllowDrag = false;
            saveWindowPosition();
        }

        #endregion

        #region 索引数字获取

        public int sortString(string input)
        {
            try
            {
                string[] output = input.Split(new string[] { "reason_stage", "&level1=" }, StringSplitOptions.RemoveEmptyEntries);
                return Convert.ToInt32(output[1]);
            }
            catch
            {
                return -1;
            }
        }

        private void mainInputTextBox_TextChanged(object sender, TextChangedEventArgs e)
        {
            indexNum = sortString(mainInputTextBox.Text);
            if (indexNum == -1)
            {
                inputResultLabel.Content = "" + "无";
            }
            else
            {
                inputResultLabel.Content = "" + indexNum;

                string[] temp = File.ReadAllLines("EmptyNameConfig.txt", Encoding.Default);
                temp[1] = mainInputTextBox.Text;
                temp[3] = inputResultLabel.Content.ToString();
                
                File.WriteAllLines("EmptyNameConfig.txt", temp);
            }
        }

        #endregion

        #region 程序日志

        public void addLog(string log)
        { 
            mainOutputLogLastTextBox.AppendText(log + "\n");
        }

        #endregion

        public void Window_Initialized(object sender, EventArgs e) //窗体刚创建时
        {
            opacityAnimationSet(OpacityProperty, 0, 1, TimeSpan.FromSeconds(1)); //窗体渐入动画

            saveWindowPosition(); //保存窗体位置

            mainInputTextBox.Text = File.ReadAllLines("EmptyNameConfig.txt", Encoding.Default)[1]; //获取程序配置
            addLog("EmptyNameConfig 载入完成");
        }

        private void mainWindowWindow_Loaded(object sender, RoutedEventArgs e)
        {
            GetRatio(); //缩放
            addLog("Ratio 获取完成");
        }

        public void saveWindowPosition()
        {
            topNum = Top;
            leftNum = Left;
        }

        private void startWorkButton_Click(object sender, RoutedEventArgs e)
        {

            if (indexNum != -1)
            {
                if (!File.Exists("name.txt"))
                {
                    Process.Start("NaConductor.exe");
                    Thread.Sleep(2000);
                    addLog("Python程序文件库 补全完成");
                }
                pyConfig = File.ReadAllLines("pyConfig.txt", Encoding.UTF8);
                pyConfig[11] = indexNum.ToString();
                File.WriteAllLines("pyConfig.txt", pyConfig);
                Process.Start("NaConductor.exe");
                Thread.Sleep(2000);
                addLog("Python主程序 运行完成");

                nameResult = File.ReadAllLines("name.txt", Encoding.Default);
                nameLast = File.ReadAllLines("lastname.txt", Encoding.Default);

                mainOutputNameTextBox.Text = "";
                mainOutputNameLastTextBox.Text = "";
                foreach (var name in nameResult)
                {
                    mainOutputNameTextBox.AppendText(name + "\n");
                }
                foreach (var nameLa in nameLast)
                {
                    mainOutputNameLastTextBox.AppendText(nameLa + "\n");
                }
                addLog("Names 匹配完成");
            }
        }

        
    }
}
