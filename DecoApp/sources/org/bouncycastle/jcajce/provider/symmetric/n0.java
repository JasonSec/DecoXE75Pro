package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.jcajce.spec.v;
import org.bouncycastle.util.Strings;

public class n0 {

    public static class a extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99304a = n0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99304a;
            sb2.append(str);
            sb2.append("$TLS10");
            aVar.addAlgorithm("SecretKeyFactory.TLS10KDF", sb2.toString());
            aVar.addAlgorithm("SecretKeyFactory.TLS11KDF", str + "$TLS11");
            aVar.addAlgorithm("SecretKeyFactory.TLS12WITHSHA256KDF", str + "$TLS12withSHA256");
            aVar.addAlgorithm("SecretKeyFactory.TLS12WITHSHA384KDF", str + "$TLS12withSHA384");
            aVar.addAlgorithm("SecretKeyFactory.TLS12WITHSHA512KDF", str + "$TLS12withSHA512");
        }
    }

    public static final class b extends h {
        public b() {
            super("TLS10KDF");
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof v) {
                return new SecretKeySpec(n0.a((v) keySpec), this.f99366a);
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static final class c extends h {
        public c() {
            super("TLS11KDF");
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof v) {
                return new SecretKeySpec(n0.a((v) keySpec), this.f99366a);
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static class d extends h {

        /* renamed from: c  reason: collision with root package name */
        private final a0 f99305c;

        protected d(String str, a0 a0Var) {
            super(str);
            this.f99305c = a0Var;
        }

        private byte[] a(v vVar, a0 a0Var) {
            byte[] B = org.bouncycastle.util.a.B(Strings.i(vVar.a()), vVar.d());
            byte[] c10 = vVar.c();
            byte[] bArr = new byte[vVar.b()];
            n0.d(a0Var, c10, B, bArr);
            return bArr;
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof v) {
                return new SecretKeySpec(a((v) keySpec, this.f99305c), this.f99366a);
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static final class e extends d {
        public e() {
            super("TLS12withSHA256KDF", new k(new e0()));
        }
    }

    public static final class f extends d {
        public f() {
            super("TLS12withSHA384KDF", new k(new f0()));
        }
    }

    public static final class g extends d {
        public g() {
            super("TLS12withSHA512KDF", new k(new h0()));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        protected h(String str) {
            super(str, (y) null);
        }
    }

    /* access modifiers changed from: private */
    public static byte[] a(v vVar) {
        k kVar = new k(org.bouncycastle.crypto.util.f.b());
        k kVar2 = new k(org.bouncycastle.crypto.util.f.c());
        byte[] B = org.bouncycastle.util.a.B(Strings.i(vVar.a()), vVar.d());
        byte[] c10 = vVar.c();
        int length = (c10.length + 1) / 2;
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        System.arraycopy(c10, 0, bArr, 0, length);
        System.arraycopy(c10, c10.length - length, bArr2, 0, length);
        int b10 = vVar.b();
        byte[] bArr3 = new byte[b10];
        byte[] bArr4 = new byte[b10];
        d(kVar, bArr, B, bArr3);
        d(kVar2, bArr2, B, bArr4);
        for (int i10 = 0; i10 < b10; i10++) {
            bArr3[i10] = (byte) (bArr3[i10] ^ bArr4[i10]);
        }
        return bArr3;
    }

    /* access modifiers changed from: private */
    public static void d(a0 a0Var, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        a0Var.a(new n1(bArr));
        int c10 = a0Var.c();
        int length = ((bArr3.length + c10) - 1) / c10;
        int c11 = a0Var.c();
        byte[] bArr4 = new byte[c11];
        byte[] bArr5 = new byte[a0Var.c()];
        byte[] bArr6 = bArr2;
        int i10 = 0;
        while (i10 < length) {
            a0Var.update(bArr6, 0, bArr6.length);
            a0Var.doFinal(bArr4, 0);
            a0Var.update(bArr4, 0, c11);
            a0Var.update(bArr2, 0, bArr2.length);
            a0Var.doFinal(bArr5, 0);
            int i11 = c10 * i10;
            System.arraycopy(bArr5, 0, bArr3, i11, Math.min(c10, bArr3.length - i11));
            i10++;
            bArr6 = bArr4;
        }
    }
}
