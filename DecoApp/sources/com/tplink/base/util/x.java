package com.tplink.base.util;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private static final String f45905a = "HmacSHA1";

    /* renamed from: b  reason: collision with root package name */
    private static final String f45906b = "MD5";

    public static String a(String str, String str2, long j10, String str3, String str4) throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append(str2);
            sb2.append("\n");
        }
        sb2.append(j10);
        sb2.append("\n");
        if (str3 != null) {
            sb2.append(str3);
            sb2.append("\n");
        }
        sb2.append(str4);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), f45905a);
        Mac instance = Mac.getInstance(f45905a);
        instance.init(secretKeySpec);
        return o.c(instance.doFinal(sb2.toString().getBytes()), false).toLowerCase();
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        return Base64.encodeToString(MessageDigest.getInstance("MD5").digest(str.getBytes()), 2);
    }
}
