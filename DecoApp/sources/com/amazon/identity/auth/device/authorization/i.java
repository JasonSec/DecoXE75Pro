package com.amazon.identity.auth.device.authorization;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Base64;
import com.amazon.identity.auth.map.device.utils.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

class i {

    /* renamed from: d  reason: collision with root package name */
    private static final String f17523d = "com.amazon.identity.auth.device.authorization.i";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17524e = "S256";

    /* renamed from: f  reason: collision with root package name */
    private static final String f17525f = "SHA-256";

    /* renamed from: g  reason: collision with root package name */
    private static final String f17526g = "plain";

    /* renamed from: h  reason: collision with root package name */
    private static i f17527h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final String f17528i = "code_challenge";

    /* renamed from: j  reason: collision with root package name */
    public static final String f17529j = "code_challenge_method";

    /* renamed from: a  reason: collision with root package name */
    private String f17530a;

    /* renamed from: b  reason: collision with root package name */
    private String f17531b;

    /* renamed from: c  reason: collision with root package name */
    private String f17532c;

    private i() {
    }

    private String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private String b(String str, String str2) throws NoSuchAlgorithmException {
        if (f17524e.equalsIgnoreCase(str2)) {
            return a(MessageDigest.getInstance("SHA-256").digest(str.getBytes()));
        }
        throw new NoSuchAlgorithmException("Challenge method is not supported.");
    }

    private String c() {
        return a(d());
    }

    @SuppressLint({"TrulyRandom"})
    private byte[] d() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static i f() {
        if (f17527h == null) {
            f17527h = new i();
        }
        return f17527h;
    }

    public String e() {
        return this.f17530a;
    }

    public Bundle g() {
        String c10 = c();
        this.f17530a = c10;
        try {
            this.f17531b = f17524e;
            this.f17532c = b(c10, f17524e);
        } catch (NoSuchAlgorithmException e10) {
            a.d(f17523d, "Error generating Proof Key parameter", e10);
            this.f17531b = f17526g;
            this.f17532c = this.f17530a;
        }
        Bundle bundle = new Bundle();
        bundle.putString(f17529j, this.f17531b);
        bundle.putString(f17528i, this.f17532c);
        return bundle;
    }
}
