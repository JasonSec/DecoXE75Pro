package com.amazon.identity.auth.device.datastore;

import android.content.Context;
import android.util.Base64;
import com.amazon.identity.auth.device.h;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class g {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17729c = h.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    public static final String f17730d = "encryptVersion";

    /* renamed from: e  reason: collision with root package name */
    protected static final Set<String> f17731e = new HashSet(Arrays.asList(new String[]{a.f17690h}));

    /* renamed from: a  reason: collision with root package name */
    protected String f17732a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f17733b;

    public g(Context context, String str) {
        this.f17733b = context;
        this.f17732a = str;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 2);
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "utf-8");
        } catch (UnsupportedEncodingException e10) {
            a.d(f17729c, "UTF-8 unsupported from byte to String! Just return null", e10);
            return null;
        }
    }

    public static byte[] c(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 2);
    }

    public static byte[] h(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes("utf-8");
        } catch (UnsupportedEncodingException e10) {
            a.h(f17729c, "UTF-8 unsupported from string to byte! Just return null", e10);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public String d(String str) {
        return h.d(this.f17733b, str + f17730d);
    }

    public String e() {
        return this.f17732a;
    }

    public abstract void f(String str, c cVar);

    public abstract void g(c cVar);

    /* access modifiers changed from: protected */
    public void i(String str) {
        h.h(this.f17733b, str + f17730d, this.f17732a);
    }
}
