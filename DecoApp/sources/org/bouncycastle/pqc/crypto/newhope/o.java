package org.bouncycastle.pqc.crypto.newhope;

import kotlin.z0;

class o {

    /* renamed from: a  reason: collision with root package name */
    static final int f101652a = 12287;

    /* renamed from: b  reason: collision with root package name */
    static final int f101653b = 18;

    /* renamed from: c  reason: collision with root package name */
    static final int f101654c = 262143;

    o() {
    }

    static short a(short s10) {
        short s11 = s10 & z0.f92958d;
        return (short) (s11 - (((s11 * 5) >>> 16) * 12289));
    }

    static short b(int i10) {
        return (short) (((((i10 * f101652a) & f101654c) * 12289) + i10) >>> 18);
    }
}
