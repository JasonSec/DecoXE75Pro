package org.bouncycastle.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.util.a;

public class t implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private final char[] f99495a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f99496b;

    /* renamed from: c  reason: collision with root package name */
    private final int f99497c;

    /* renamed from: d  reason: collision with root package name */
    private final int f99498d;

    /* renamed from: e  reason: collision with root package name */
    private final int f99499e;

    /* renamed from: f  reason: collision with root package name */
    private final int f99500f;

    public t(char[] cArr, byte[] bArr, int i10, int i11, int i12, int i13) {
        this.f99495a = cArr;
        this.f99496b = a.p(bArr);
        this.f99497c = i10;
        this.f99498d = i11;
        this.f99499e = i12;
        this.f99500f = i13;
    }

    public int a() {
        return this.f99498d;
    }

    public int b() {
        return this.f99497c;
    }

    public int c() {
        return this.f99500f;
    }

    public int d() {
        return this.f99499e;
    }

    public char[] e() {
        return this.f99495a;
    }

    public byte[] f() {
        return a.p(this.f99496b);
    }
}
