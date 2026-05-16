package com.dires.emptycarbon;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Random;

/**
 * DESL
 * @author icloudsheep
 * @version 22.04.02.01
 *
 * 更新日志
 * 22.04.02.01
 * 新增注释
 * 进一步规范异常控制
 */

public class DiresEmptySecretLock {

    private final int randomMaxBound = 999999999;
    private final int unicodeMaxBound = 65535;
    private final String originInput;
    private final long randomSeed;
    private LinkedHashSet<Integer> randomReplaceHashSet;
    private HashMap<Character,Integer> basicReplaceDictionary;
    private HashMap<Character,Integer> randomReplaceDictionary;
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
     * @param originInput 输入的待加密原文
     * @param randomSeed 随机数种子(密钥)
     * @return 返回DESL的一个实例
     */
    public static DiresEmptySecretLock DiresEmptySecretLockInit(String originInput, long randomSeed) {
        return new DiresEmptySecretLock(originInput, randomSeed);
    }

    /**
     * 不推荐的构造方法
     */
    public DiresEmptySecretLock() {
        this.originInput = "";
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }

    /**
     * 不推荐的构造方法
     * @param originInput 输入的待加密原文
     */
    public DiresEmptySecretLock(String originInput) {
        this.originInput = originInput;
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }

    /**
     * 默认且本应如此的构造方法
     * @param originInput 输入的待加密原文
     * @param randomSeed 随机数种子(密钥)
     */
    public DiresEmptySecretLock(String originInput, long randomSeed) {
        this.originInput = originInput;
        this.randomSeed = randomSeed;
        resourcesInit();
    }

    /**
     * 普通加密(固定字典方式加密)
     * @return 返回加密后的密文
     * @throws DiresEmptySecretException DESE异常类
     */
    public String basicReplaceMethod() throws DiresEmptySecretException {
        try {
            char[] originInputChar = originInput.toCharArray();
            StringBuilder finalStringBuilder = new StringBuilder();
            for (char originCharTemp : originInputChar) {
                finalStringBuilder.append(basicReplaceDictionary.get(originCharTemp)).append("//");
            }
            return finalStringBuilder.toString();
        }
        catch (Exception e) {
            throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.BASIC_REPLACE_ERROR);
        }
    }

    /**
     * 随机加密(自由字典方式加密)
     * @return 返回加密后的密文
     * @throws DiresEmptySecretException DESE异常类
     */
    public String randomReplaceMethod() throws DiresEmptySecretException {
        try {
            char[] originInputChar = originInput.toCharArray();
            StringBuilder finalStringBuilder = new StringBuilder();
            for (char originCharTemp : originInputChar) {
                finalStringBuilder.append(randomReplaceDictionary.get(originCharTemp)).append("//");
            }
            return finalStringBuilder.toString();
        }
        catch (Exception e) {
            throw new DiresEmptySecretException(DiresEmptySecretException.Exceptions.RANDOM_REPLACE_ERROR);
        }
    }

    /**
     * 资源初始化
     */
    private void resourcesInit() {
        basicReplaceDictionary = new HashMap<>();
        randomReplaceDictionary = new HashMap<>();
        randomReplaceHashSet = new LinkedHashSet<>();
        hashSetInit();
        dictionaryInit();
    }

    /**
     * 匹配字典初始化
     */
    private void dictionaryInit() {
        for (int i = 0; i < unicodeMaxBound; i++) {
            basicReplaceDictionary.put((char)i, unicodeMaxBound - i);
        }
        Object[] hashTemp = randomReplaceHashSet.toArray();
        for (int i = 0; i < unicodeMaxBound; i++) {
            randomReplaceDictionary.put((char)i,(int)hashTemp[i]);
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
