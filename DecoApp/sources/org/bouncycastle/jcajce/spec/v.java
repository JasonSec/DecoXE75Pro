package org.bouncycastle.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.util.a;

public class v implements KeySpec {

    /* renamed from: e  reason: collision with root package name */
    public static final String f99511e = "master secret";

    /* renamed from: f  reason: collision with root package name */
    public static final String f99512f = "key expansion";

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f99513a;

    /* renamed from: b  reason: collision with root package name */
    private final String f99514b;

    /* renamed from: c  reason: collision with root package name */
    private final int f99515c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f99516d;

    public v(byte[] bArr, String str, int i10, byte[]... bArr2) {
        this.f99513a = a.p(bArr);
        this.f99514b = str;
        this.f99515c = i10;
        this.f99516d = a.E(bArr2);
    }

    public String a() {
        return this.f99514b;
    }

    public int b() {
        return this.f99515c;
    }

    public byte[] c() {
        return a.p(this.f99513a);
    }

    public byte[] d() {
        return a.p(this.f99516d);
    }
}
