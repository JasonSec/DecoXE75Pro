package org.bouncycastle.openssl.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.openssl.f;

public class i {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f100976a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public d f100977b = new c();

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f100978c;

    class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f100979a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ char[] f100980b;

        a(byte[] bArr, char[] cArr) {
            this.f100979a = bArr;
            this.f100980b = cArr;
        }

        public byte[] a(byte[] bArr) throws PEMException {
            return j.a(true, i.this.f100977b, bArr, this.f100980b, i.this.f100976a, this.f100979a);
        }

        public byte[] b() {
            return this.f100979a;
        }

        public String getAlgorithm() {
            return i.this.f100976a;
        }
    }

    public i(String str) {
        this.f100976a = str;
    }

    public f c(char[] cArr) {
        if (this.f100978c == null) {
            this.f100978c = new SecureRandom();
        }
        byte[] bArr = new byte[(this.f100976a.startsWith("AES-") ? 16 : 8)];
        this.f100978c.nextBytes(bArr);
        return new a(bArr, cArr);
    }

    public i d(String str) {
        this.f100977b = new g(str);
        return this;
    }

    public i e(Provider provider) {
        this.f100977b = new org.bouncycastle.jcajce.util.i(provider);
        return this;
    }

    public i f(SecureRandom secureRandom) {
        this.f100978c = secureRandom;
        return this;
    }
}
