package com.dires.emptysecret;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Random;
import java.util.jar.JarEntry;

/**
 * DESUL
 * @author icloudsheep
 * @version 22.04.02.01
 *
 * 更新日志
 * 22.04.02.01
 * 新增注释
 * 进一步规范异常控制
 */

public class DiresEmptySecretUnLock {

    private final int randomMaxBound = 999999999;
    private final int unicodeMaxBound = 65535;
    private final String originInput;
    private ArrayList<String> originInputDevide;
    private final long randomSeed;
    private LinkedHashSet<Integer> randomReplaceHashSet;
    private HashMap<Integer,Character> basicReplaceDictionary;
    private HashMap<Integer,Character> randomReplaceDictionary;
    private enum LockMethod {
        basicReplace,
        randomReplace
    }

    public String getOriginInput() {
        return originInput;
    }

    public long getRandomSeed() {
        return randomSeed;
    }

    public int getRandomMaxBound() {
        return randomMaxBound;
    }

    public int getUnicodeMaxBound() {
        return unicodeMaxBound;
    }

    /**
     * 建议的调用方式
     * @param originInput 输入的待解密密文
     * @param randomSeed 随机数种子(密钥)
     * @return 返回DESUL的一个实例
     */
    public static DiresEmptySecretUnLock DiresEmptySecretUnLockInit(String originInput, long randomSeed) {
        return new DiresEmptySecretUnLock(originInput, randomSeed);
    }

    /**
     * 不推荐的构造方法
     */
    public DiresEmptySecretUnLock() {
        this.originInput = "";
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }

    /**
     * 不推荐的构造方法
     * @param originInput 输入的待解密密文
     */
    public DiresEmptySecretUnLock(String originInput) {
        this.originInput = originInput;
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }

    /**
     * 默认且本应如此的构造方法
     * @param originInput 输入的待解密密文
     * @param randomSeed 随机数种子(密钥)
     */
    public DiresEmptySecretUnLock(String originInput, long randomSeed) {
        this.originInput = originInput;
        this.randomSeed = randomSeed;
        resourcesInit();
    }

    /**
     * 普通解密(固定字典方式解密)
     * @return 返回解密后的原文
     * @throws DiresEmptySecretException DESE异常类
     */
    public String basicUnReplaceMethod() throws DiresEmptySecretException{
        try {
            StringBuilder finalStringBuilder = new StringBuilder();
            for (String originDevideCharTemp : originInputDevide) {
                finalStringBuilder.append(basicReplaceDictionary.get(Integer.parseInt(originDevideCharTemp)));
                if (Objects.equals(basicReplaceDictionary.get(Integer.parseInt(originDevideCharTemp)), null)) {
                    throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.NOT_BASIC_UN_REPLACE);
                }
            }
            return finalStringBuilder.toString();
        }
        catch (NumberFormatException e) {
            throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.BASIC_UN_REPLACE_ERROR);
        }
    }

    /**
     * 随机解密(自由字典方式解密)
     * @return 返回解密后的原文
     * @throws DiresEmptySecretException DESE异常类
     */
    public String randomUnReplaceMethod() throws DiresEmptySecretException{
        try {
            StringBuilder finalStringBuilder = new StringBuilder();
            for (String originDevideCharTemp : originInputDevide) {
                finalStringBuilder.append(randomReplaceDictionary.get(Integer.parseInt(originDevideCharTemp)));
                if (Objects.equals(randomReplaceDictionary.get(Integer.parseInt(originDevideCharTemp)), null)) {
                    throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.NOT_THIS_RANDOM_SEED);
                }
            }
            return finalStringBuilder.toString();
        }
        catch (NumberFormatException e) {
            throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.RANDOM_UN_REPLACE_ERROR);
        }
    }

    /**
     * 资源初始化
     */
    private void resourcesInit() {
        basicReplaceDictionary = new HashMap<>();
        randomReplaceDictionary = new HashMap<>();
        randomReplaceHashSet = new LinkedHashSet<>();
        originInputDevide = new ArrayList<>();
        originInputInit();
        hashSetInit();
        dictionaryInit();
    }

    /**
     * 输入密文进行分割处理
     */
    private void originInputInit() {
        originInputDevide.addAll(Arrays.asList(originInput.split("//")));
    }

    /**
     * 匹配字典初始化
     */
    private void dictionaryInit() {
        for (int i = 0; i < unicodeMaxBound; i++) {
            basicReplaceDictionary.put(unicodeMaxBound - i, (char)i);
        }
        Object[] hashTemp = randomReplaceHashSet.toArray();
        for (int i = 0; i < unicodeMaxBound; i++) {
            randomReplaceDictionary.put((int)hashTemp[i], (char)i);
        }
    }

    /**
     * 哈希链表初始化
     * 用于存放65535个不相同的随机数
     */
    private void hashSetInit() {
        Random randomReplaceDictionaryRandom = new Random();
        randomReplaceDictionaryRandom.setSeed(randomSeed);
        while (randomReplaceHashSet.size() != unicodeMaxBound) {
            randomReplaceHashSet.add(randomReplaceDictionaryRandom.nextInt(randomMaxBound));
        }
    }
}
