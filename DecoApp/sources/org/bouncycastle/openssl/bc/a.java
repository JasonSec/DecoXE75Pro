package org.bouncycastle.openssl.bc;

import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.openssl.PasswordException;
import org.bouncycastle.openssl.c;
import org.bouncycastle.openssl.d;

public class a implements d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final char[] f100886a;

    /* renamed from: org.bouncycastle.openssl.bc.a$a  reason: collision with other inner class name */
    class C0675a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f100887a;

        C0675a(String str) {
            this.f100887a = str;
        }

        public byte[] a(byte[] bArr, byte[] bArr2) throws PEMException {
            if (a.this.f100886a != null) {
                return b.a(false, bArr, a.this.f100886a, this.f100887a, bArr2);
            }
            throw new PasswordException("Password is null, but a password is required");
        }
    }

    public a(char[] cArr) {
        this.f100886a = cArr;
    }

    public c get(String str) {
        return new C0675a(str);
    }
}
