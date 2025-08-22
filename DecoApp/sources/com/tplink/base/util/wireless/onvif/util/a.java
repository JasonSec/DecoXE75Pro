package com.tplink.base.util.wireless.onvif.util;

import android.util.Base64;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import jb.b;

public class a {
    public static byte[] a(byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return b(bArr2);
        }
        if (bArr2 == null) {
            return b(bArr);
        }
        byte[] bArr3 = new byte[(bArr.length + bArr2.length)];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static b c(String str, String str2) {
        b bVar = new b();
        String d10 = d();
        String format = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss'Z'", Locale.getDefault()).format(new Date());
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            byte[] decode = Base64.decode(d10.getBytes(), 0);
            byte[] bytes = format.getBytes();
            byte[] bytes2 = str2.getBytes();
            instance.update(decode, 0, decode.length);
            instance.update(bytes, 0, bytes.length);
            instance.update(bytes2, 0, bytes2.length);
            String trim = new String(Base64.encode(instance.digest(), 0)).trim();
            bVar.g(d10);
            bVar.e(format);
            bVar.h(str);
            bVar.f(trim);
            return bVar;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static String d() {
        Random random = new Random();
        String str = "";
        for (int i10 = 0; i10 < 32; i10++) {
            int nextInt = random.nextInt(62);
            str = str + "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(nextInt);
        }
        return str;
    }
}
