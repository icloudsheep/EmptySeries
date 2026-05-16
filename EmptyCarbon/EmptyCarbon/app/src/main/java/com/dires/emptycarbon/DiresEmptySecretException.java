package com.dires.emptycarbon;

public class DiresEmptySecretException extends Exception{

    public static enum Exceptions {
        NOT_BASIC_UN_REPLACE, //[不是固定字典解密]解出来存在null值
        BASIC_UN_REPLACE_ERROR, //[固定字典解密错误]输入密文存在非法字符
        NOT_THIS_RANDOM_SEED, //[不是这个随机种子(密钥)]该密钥下解出来存在null值
        RANDOM_UN_REPLACE_ERROR, //[随机字典解密错误]输入密文存在非法字符
        BASIC_REPLACE_ERROR, //[固定字典加密错误]输入原文存在非Unicode字符
        RANDOM_REPLACE_ERROR, //[随机字典加密错误]输入原文存在非Unicode字符
    }

    public DiresEmptySecretException() {
        super();
    }

    public DiresEmptySecretException(Exceptions exception) {
        super(exception.toString());
    }
}
