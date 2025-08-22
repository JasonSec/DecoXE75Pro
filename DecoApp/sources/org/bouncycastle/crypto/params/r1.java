package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class r1 extends y {

    /* renamed from: c  reason: collision with root package name */
    private int f51134c;

    /* renamed from: d  reason: collision with root package name */
    private int f51135d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f51136e;

    public r1(SecureRandom secureRandom, int i10, int i11, int i12) {
        this(secureRandom, i10, i11, i12, false);
    }

    public r1(SecureRandom secureRandom, int i10, int i11, int i12, boolean z10) {
        super(secureRandom, i10);
        this.f51136e = false;
        this.f51134c = i11;
        if (i12 % 2 == 1) {
            throw new IllegalArgumentException("cntSmallPrimes must be a multiple of 2");
        } else if (i12 >= 30) {
            this.f51135d = i12;
            this.f51136e = z10;
        } else {
            throw new IllegalArgumentException("cntSmallPrimes must be >= 30 for security reasons");
        }
    }

    public int c() {
        return this.f51134c;
    }

    public int d() {
        return this.f51135d;
    }

    public boolean e() {
        return this.f51136e;
    }
}
