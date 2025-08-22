package com.tplink.tls.codec.spake2p;

import com.tplink.tls.codec.spake2p.bo.Spake2pBean;

public enum Spake2pCipherSuiteType {
    SPAKE2P_CIPHER_SUITE_TYPE_1(1, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA256"),
    SPAKE2P_CIPHER_SUITE_TYPE_2(2, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA512"),
    SPAKE2P_CIPHER_SUITE_TYPE_3(3, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA256"),
    SPAKE2P_CIPHER_SUITE_TYPE_4(4, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA512"),
    SPAKE2P_CIPHER_SUITE_TYPE_5(5, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA512"),
    SPAKE2P_CIPHER_SUITE_TYPE_6(6, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA256"),
    SPAKE2P_CIPHER_SUITE_TYPE_7(7, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC, "SHA512"),
    SPAKE2P_CIPHER_SUITE_TYPE_8(8, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA256", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_CMAC, Spake2pBean.SPAKE2P_CIPHER_SUITE_AES_128),
    SPAKE2P_CIPHER_SUITE_TYPE_9(9, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_KDF_HKDF, "SHA512", Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_CMAC, Spake2pBean.SPAKE2P_CIPHER_SUITE_AES_128);
    
    private final String hashName;
    private final String kdfHashName;
    private final String kdfName;
    private final String macCipherName;
    private final String macName;
    private final int type;

    private Spake2pCipherSuiteType(int i10, String str, String str2, String str3, String str4, String str5) {
        this.type = i10;
        this.hashName = str;
        this.kdfName = str2;
        this.kdfHashName = str3;
        this.macName = str4;
        this.macCipherName = str5;
    }

    public static Spake2pCipherSuiteType typeOf(int i10) {
        switch (i10) {
            case 1:
                return SPAKE2P_CIPHER_SUITE_TYPE_1;
            case 2:
                return SPAKE2P_CIPHER_SUITE_TYPE_2;
            case 3:
                return SPAKE2P_CIPHER_SUITE_TYPE_3;
            case 4:
                return SPAKE2P_CIPHER_SUITE_TYPE_4;
            case 5:
                return SPAKE2P_CIPHER_SUITE_TYPE_5;
            case 6:
                return SPAKE2P_CIPHER_SUITE_TYPE_6;
            case 7:
                return SPAKE2P_CIPHER_SUITE_TYPE_7;
            case 8:
                return SPAKE2P_CIPHER_SUITE_TYPE_8;
            case 9:
                return SPAKE2P_CIPHER_SUITE_TYPE_9;
            default:
                return null;
        }
    }

    public String getHashName() {
        return this.hashName;
    }

    public String getKdfHashName() {
        return this.kdfHashName;
    }

    public String getKdfName() {
        return this.kdfName;
    }

    public String getMacCipherName() {
        return this.macCipherName;
    }

    public String getMacName() {
        return this.macName;
    }

    public int getType() {
        return this.type;
    }
}
