package org.bouncycastle.util.test;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.d;

public class e implements org.bouncycastle.crypto.prng.e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final SecureRandom f102447a = new SecureRandom();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f102448b;

    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f102449a;

        a(int i10) {
            this.f102449a = i10;
        }

        public byte[] a() {
            byte[] bArr = new byte[((this.f102449a + 7) / 8)];
            e.this.f102447a.nextBytes(bArr);
            return bArr;
        }

        public boolean b() {
            return e.this.f102448b;
        }

        public int c() {
            return this.f102449a;
        }
    }

    public e(boolean z10) {
        this.f102448b = z10;
    }

    public d get(int i10) {
        return new a(i10);
    }
}
