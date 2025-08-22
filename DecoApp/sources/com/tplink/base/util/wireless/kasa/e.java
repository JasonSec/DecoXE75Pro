package com.tplink.base.util.wireless.kasa;

import com.google.gson.k;
import com.google.gson.l;
import ob.a;

public class e {
    public static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            byte b10 = -85;
            int i10 = 0;
            while (i10 < bArr.length) {
                byte b11 = bArr[i10];
                bArr[i10] = (byte) (b10 ^ b11);
                i10++;
                b10 = b11;
            }
        }
        return bArr;
    }

    public static byte[] b(byte[] bArr) {
        byte b10 = -85;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 ^ bArr[i10]);
            bArr[i10] = b10;
        }
        return bArr;
    }

    public static byte[] c() {
        k kVar = new k();
        k kVar2 = new k();
        kVar.Q("system", kVar2);
        kVar2.Q("get_sysinfo", new k());
        return b(kVar.toString().getBytes());
    }

    public static k d(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return f(new String(a(bArr)));
    }

    public static a e(byte[] bArr) {
        k b02 = d(bArr).b0("system").b0("get_sysinfo");
        k b03 = b02.b0("system");
        if (b03 != null) {
            b02 = b03;
        }
        a aVar = new a();
        if (b02.d0("alias")) {
            aVar.e(b02.Z("alias").G());
        }
        if (b02.d0(a.e.f49635i)) {
            aVar.h(b02.Z(a.e.f49635i).G());
        }
        if (b02.d0("mac")) {
            aVar.g(b02.Z("mac").G());
        }
        return aVar;
    }

    public static k f(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return l.f(str).t();
    }
}
