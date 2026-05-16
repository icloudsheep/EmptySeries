package com.dires.emptycarbon;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Random;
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
    public static DiresEmptySecretLock DiresEmptySecretLockInit(String originInput, long randomSeed) {
        return new DiresEmptySecretLock(originInput, randomSeed);
    }
    public DiresEmptySecretLock() {
        this.originInput = "";
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }
    public DiresEmptySecretLock(String originInput) {
        this.originInput = originInput;
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }
    public DiresEmptySecretLock(String originInput, long randomSeed) {
        this.originInput = originInput;
        this.randomSeed = randomSeed;
        resourcesInit();
    }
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
    private void resourcesInit() {
        basicReplaceDictionary = new HashMap<>();
        randomReplaceDictionary = new HashMap<>();
        randomReplaceHashSet = new LinkedHashSet<>();
        hashSetInit();
        dictionaryInit();
    }
    private void dictionaryInit() {
        for (int i = 0; i < unicodeMaxBound; i++) {
            basicReplaceDictionary.put((char)i, unicodeMaxBound - i);
        }
        Object[] hashTemp = randomReplaceHashSet.toArray();
        for (int i = 0; i < unicodeMaxBound; i++) {
            randomReplaceDictionary.put((char)i,(int)hashTemp[i]);
        }
    }
    private void hashSetInit() {
        Random randomReplaceDictionaryRandom = new Random();
        randomReplaceDictionaryRandom.setSeed(randomSeed);
        while (randomReplaceHashSet.size() != unicodeMaxBound) {
            randomReplaceHashSet.add(randomReplaceDictionaryRandom.nextInt(randomMaxBound));
        }
    }
}
