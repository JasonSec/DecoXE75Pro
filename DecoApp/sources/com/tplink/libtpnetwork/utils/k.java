package com.tplink.libtpnetwork.utils;

import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.libtputility.security.c;

@Deprecated
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f56999a = "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwl9IoJBfkDjORrwnFkE8\n+gykYmjyOU9XjLaglwX0kDvSsGWkR0Fa2uJJ25Kw0efPf5OjsiY2B6U79mcYjsye\n0sS+DjVGcCBGLqp/WL6aQ1Dy2MBRbrGBJ/TkjVqsQWGlvMYkOu9gUsvJ/+ii6pxe\nX7jUHAj4wGeJOAvYGyNXQN1AHkNDFTtdTfzP73vli/wGOQvtfMMFR2dIofBDopQk\nv2lO+I6/lLKC9drzCjG52fedNvcA5OU2HpnLZcnfopSWzGOQq20J0Lu9BBUzyK6Q\ne/v9+f/F1AWVcvDHM/txyf7Qmsf+eibV77Tro5CG2jMe/kTgX16nSKb5Snisgtuc\nqwIDAQAB\n-----END PUBLIC KEY-----\n";

    /* renamed from: b  reason: collision with root package name */
    private static final c f57000b = new c.b().d(PlainEncryptKeyDelegate.g(f56999a)).a();

    private k() {
    }

    public static byte[] a(String str) {
        try {
            return f57000b.i(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String b(String str) {
        try {
            return f57000b.k(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
