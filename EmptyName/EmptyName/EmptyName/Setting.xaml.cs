using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Animation;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;

namespace EmptyName
{
    /// <summary>
    /// Setting.xaml 的交互逻辑
    /// </summary>
    public partial class Setting : Window
    {
        public Setting()
        {
            InitializeComponent();
        }

        private void closeButtonBorder_MouseUp(object sender, MouseButtonEventArgs e)
        {
            Close();
        }

        private void nameAllChangeTextBox_TextChanged(object sender, TextChangedEventArgs e)
        {
            File.WriteAllText("nameAll.txt", nameAllChangeTextBox.Text);
        }

        private void pyConfigChangeTextBox_TextChanged(object sender, TextChangedEventArgs e)
        {
            File.WriteAllText("pyConfig.txt", pyConfigChangeTextBox.Text);
        }

        private void settingWindowWindow_Loaded(object sender, RoutedEventArgs e)
        {
            nameAllChangeTextBox.Text = File.ReadAllText("nameAll.txt");
            pyConfigChangeTextBox.Text = File.ReadAllText("pyConfig.txt");

            ABOUT.Content = "Dires EmptyName \nBased on Dires NaConductor\n\nblog.icloudsheep.top\n\nVersion 0.1.0.0 Alpha";
        }
    }
}
