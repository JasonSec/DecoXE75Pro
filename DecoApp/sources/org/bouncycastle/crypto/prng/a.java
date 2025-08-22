package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

public class a implements e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final SecureRandom f51196a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f51197b;

    /* renamed from: org.bouncycastle.crypto.prng.a$a  reason: collision with other inner class name */
    class C0420a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f51198a;

        C0420a(int i10) {
            this.f51198a = i10;
        }

        public byte[] a() {
            if (!(a.this.f51196a instanceof SP800SecureRandom) && !(a.this.f51196a instanceof X931SecureRandom)) {
                return a.this.f51196a.generateSeed((this.f51198a + 7) / 8);
            }
            byte[] bArr = new byte[((this.f51198a + 7) / 8)];
            a.this.f51196a.nextBytes(bArr);
            return bArr;
        }

        public boolean b() {
            return a.this.f51197b;
        }

        public int c() {
            return this.f51198a;
        }
    }

    public a(SecureRandom secureRandom, boolean z10) {
        this.f51196a = secureRandom;
        this.f51197b = z10;
    }

    public d get(int i10) {
        return new C0420a(i10);
    }
}
