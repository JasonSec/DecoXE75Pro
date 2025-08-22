package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;

public abstract class Spake2pBean {
    public static final String METHOD_TLA_SPAKE2P_DISCOVER = "discover";
    public static final String METHOD_TLA_SPAKE2P_REGISTER = "pake_register";
    public static final String METHOD_TLA_SPAKE2P_SHARE = "pake_share";
    public static final String SPAKE2P_CIPHER_SUITE_AES_128 = "AES-128";
    public static final String SPAKE2P_CIPHER_SUITE_HASH_SHA256 = "SHA256";
    public static final String SPAKE2P_CIPHER_SUITE_HASH_SHA512 = "SHA512";
    public static final String SPAKE2P_CIPHER_SUITE_KDF_HKDF = "HKDF";
    public static final String SPAKE2P_CIPHER_SUITE_MAC_CMAC = "CMAC";
    public static final String SPAKE2P_CIPHER_SUITE_MAC_HMAC = "HMAC";
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_1 = 1;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_2 = 2;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_3 = 3;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_4 = 4;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_5 = 5;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_6 = 6;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_7 = 7;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_8 = 8;
    public static final int SPAKE2P_CIPHER_SUITE_TYPE_9 = 9;
    public static final String SPAKE2P_CONTEXT_TAG = "PAKE V1";
    @SerializedName("sub_method")
    private String subMethod;

    protected Spake2pBean(String str) {
        this.subMethod = str;
    }

    public String getSubMethod() {
        return this.subMethod;
    }

    public void setSubMethod(String str) {
        this.subMethod = str;
    }
}
