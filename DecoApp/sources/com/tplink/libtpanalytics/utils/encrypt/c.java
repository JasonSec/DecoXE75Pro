package com.tplink.libtpanalytics.utils.encrypt;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class c {
    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static String c(byte[] bArr, int i10) {
        return new BigInteger(1, bArr).toString(i10);
    }

    public static byte[] d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return e(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static byte[] e(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(bArr);
            return instance.digest();
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("报错内容", e10);
        }
    }

    public static String f(String str) {
        return g(str).substring(8, 24);
    }

    public static String g(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : digest) {
                byte b11 = b10 & 255;
                if (b11 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(b11));
            }
            return stringBuffer.toString().toLowerCase();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String h(String str) throws Exception {
        if (str == null) {
            return null;
        }
        return b(d(str));
    }
}
