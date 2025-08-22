package com.tplink.libtpanalytics.utils.encrypt;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class b {
    public static String a(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), "HmacSHA1");
        Mac instance = Mac.getInstance("HmacSHA1");
        instance.init(secretKeySpec);
        return b(instance.doFinal(str.getBytes("UTF-8"))).toString().toLowerCase();
    }

    public static StringBuilder b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(String.format("%02x", new Object[]{Byte.valueOf(bArr[i10])}));
        }
        return sb2;
    }

    public static StringBuilder c(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (bArr != null && i10 < bArr.length) {
            String hexString = Integer.toHexString(bArr[i10] & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
            i10++;
        }
        return sb2;
    }
}
