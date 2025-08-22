package org.bouncycastle.jce.provider;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.generators.h0;
import org.bouncycastle.crypto.generators.i0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;

public interface d {

    /* renamed from: a  reason: collision with root package name */
    public static final int f99664a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f99665b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f99666c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f99667d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f99668e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f99669f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f99670g = 3;

    public static class a {
        private static c0 a(int i10, int i11) {
            if (i10 == 0) {
                if (i11 == 0) {
                    return new i0(new u());
                }
                if (i11 == 1) {
                    return new i0(new org.bouncycastle.crypto.digests.c0());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports only MD5 and SHA1.");
            } else if (i10 == 1) {
                return new j0();
            } else {
                if (i10 == 3) {
                    if (i11 == 0) {
                        return new m(new u());
                    }
                    if (i11 == 1) {
                        return new m(new org.bouncycastle.crypto.digests.c0());
                    }
                    if (i11 == 2) {
                        return new m(new z());
                    }
                    throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                } else if (i11 == 0) {
                    return new h0(new u());
                } else {
                    if (i11 == 1) {
                        return new h0(new org.bouncycastle.crypto.digests.c0());
                    }
                    if (i11 == 2) {
                        return new h0(new z());
                    }
                    throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            }
        }

        static k b(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, int i10, int i11, int i12) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            c0 a10 = a(i10, i11);
            byte[] encoded = bCPBEKey.getEncoded();
            a10.j(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            k d10 = a10.d(i12);
            for (int i13 = 0; i13 != encoded.length; i13++) {
                encoded[i13] = 0;
            }
            return d10;
        }

        static k c(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, int i10, int i11, String str, int i12, int i13) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            c0 a10 = a(i10, i11);
            byte[] encoded = bCPBEKey.getEncoded();
            a10.j(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            k f10 = i13 != 0 ? a10.f(i12, i13) : a10.e(i12);
            if (str.startsWith("DES")) {
                if (f10 instanceof v1) {
                    d(((n1) ((v1) f10).b()).a());
                } else {
                    d(((n1) f10).a());
                }
            }
            for (int i14 = 0; i14 != encoded.length; i14++) {
                encoded[i14] = 0;
            }
            return f10;
        }

        private static void d(byte[] bArr) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b10 = bArr[i10];
                bArr[i10] = (byte) ((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) | (b10 & 254));
            }
        }
    }
}
