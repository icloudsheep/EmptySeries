package com.dires.emptycarbon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Random;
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
    public static DiresEmptySecretUnLock DiresEmptySecretUnLockInit(String originInput, long randomSeed) {
        return new DiresEmptySecretUnLock(originInput, randomSeed);
    }
    public DiresEmptySecretUnLock() {
        this.originInput = "";
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }
    public DiresEmptySecretUnLock(String originInput) {
        this.originInput = originInput;
        this.randomSeed = System.currentTimeMillis();
        resourcesInit();
    }
    public DiresEmptySecretUnLock(String originInput, long randomSeed) {
        this.originInput = originInput;
        this.randomSeed = randomSeed;
        resourcesInit();
    }
    public String basicUnReplaceMethod() throws DiresEmptySecretException {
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
    public String randomUnReplaceMethod() throws DiresEmptySecretException {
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
    private void resourcesInit() {
        basicReplaceDictionary = new HashMap<>();
        randomReplaceDictionary = new HashMap<>();
        randomReplaceHashSet = new LinkedHashSet<>();
        originInputDevide = new ArrayList<>();
        originInputInit();
        hashSetInit();
        dictionaryInit();
    }
    private void originInputInit() {
        originInputDevide.addAll(Arrays.asList(originInput.split("//")));
    }
    private void dictionaryInit() {
        for (int i = 0; i < unicodeMaxBound; i++) {
            basicReplaceDictionary.put(unicodeMaxBound - i, (char)i);
        }
        Object[] hashTemp = randomReplaceHashSet.toArray();
        for (int i = 0; i < unicodeMaxBound; i++) {
            randomReplaceDictionary.put((int)hashTemp[i], (char)i);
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
