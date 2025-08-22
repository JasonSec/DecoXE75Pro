package org.bouncycastle.openssl.jcajce;

import java.security.Provider;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.openssl.PasswordException;

public class h {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d f100971a = new c();

    class a implements org.bouncycastle.openssl.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ char[] f100972a;

        /* renamed from: org.bouncycastle.openssl.jcajce.h$a$a  reason: collision with other inner class name */
        class C0678a implements org.bouncycastle.openssl.c {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f100974a;

            C0678a(String str) {
                this.f100974a = str;
            }

            public byte[] a(byte[] bArr, byte[] bArr2) throws PEMException {
                a aVar = a.this;
                if (aVar.f100972a != null) {
                    return j.a(false, h.this.f100971a, bArr, a.this.f100972a, this.f100974a, bArr2);
                }
                throw new PasswordException("Password is null, but a password is required");
            }
        }

        a(char[] cArr) {
            this.f100972a = cArr;
        }

        public org.bouncycastle.openssl.c get(String str) {
            return new C0678a(str);
        }
    }

    public org.bouncycastle.openssl.d b(char[] cArr) {
        return new a(cArr);
    }

    public h c(String str) {
        this.f100971a = new g(str);
        return this;
    }

    public h d(Provider provider) {
        this.f100971a = new i(provider);
        return this;
    }
}
