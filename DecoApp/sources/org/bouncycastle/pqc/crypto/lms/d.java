package org.bouncycastle.pqc.crypto.lms;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class d extends y {

    /* renamed from: c  reason: collision with root package name */
    private final t[] f101454c;

    public d(t[] tVarArr, SecureRandom secureRandom) {
        super(secureRandom, a0.c(tVarArr[0]));
        if (tVarArr.length == 0 || tVarArr.length > 8) {
            throw new IllegalArgumentException("lmsParameters length should be between 1 and 8 inclusive");
        }
        this.f101454c = tVarArr;
    }

    public int c() {
        return this.f101454c.length;
    }

    public t[] d() {
        return this.f101454c;
    }
}
