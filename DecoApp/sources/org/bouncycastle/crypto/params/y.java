package org.bouncycastle.crypto.params;

import java.security.SecureRandom;

public class y {

    /* renamed from: f  reason: collision with root package name */
    public static final int f51176f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final int f51177g = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f51178a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51179b;

    /* renamed from: c  reason: collision with root package name */
    private final int f51180c;

    /* renamed from: d  reason: collision with root package name */
    private final int f51181d;

    /* renamed from: e  reason: collision with root package name */
    private final SecureRandom f51182e;

    public y(int i10, int i11, int i12, SecureRandom secureRandom) {
        this(i10, i11, i12, secureRandom, -1);
    }

    public y(int i10, int i11, int i12, SecureRandom secureRandom, int i13) {
        this.f51178a = i10;
        this.f51179b = i11;
        this.f51181d = i12;
        this.f51180c = i13;
        this.f51182e = secureRandom;
    }

    public int a() {
        return this.f51181d;
    }

    public int b() {
        return this.f51178a;
    }

    public int c() {
        return this.f51179b;
    }

    public SecureRandom d() {
        return this.f51182e;
    }

    public int e() {
        return this.f51180c;
    }
}
