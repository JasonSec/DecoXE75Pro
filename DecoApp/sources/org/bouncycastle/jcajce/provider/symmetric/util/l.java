package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.h;
import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.digests.o0;
import org.bouncycastle.crypto.digests.s;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.generators.g0;
import org.bouncycastle.crypto.generators.h0;
import org.bouncycastle.crypto.generators.i0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.util.f;

public interface l {

    /* renamed from: aa  reason: collision with root package name */
    public static final int f99385aa = 0;

    /* renamed from: ba  reason: collision with root package name */
    public static final int f99386ba = 1;

    /* renamed from: ca  reason: collision with root package name */
    public static final int f99387ca = 2;

    /* renamed from: da  reason: collision with root package name */
    public static final int f99388da = 3;

    /* renamed from: ea  reason: collision with root package name */
    public static final int f99389ea = 4;

    /* renamed from: fa  reason: collision with root package name */
    public static final int f99390fa = 5;

    /* renamed from: ga  reason: collision with root package name */
    public static final int f99391ga = 6;

    /* renamed from: ha  reason: collision with root package name */
    public static final int f99392ha = 7;

    /* renamed from: ia  reason: collision with root package name */
    public static final int f99393ia = 8;

    /* renamed from: ja  reason: collision with root package name */
    public static final int f99394ja = 9;

    /* renamed from: ka  reason: collision with root package name */
    public static final int f99395ka = 10;

    /* renamed from: la  reason: collision with root package name */
    public static final int f99396la = 11;

    /* renamed from: ma  reason: collision with root package name */
    public static final int f99397ma = 12;

    /* renamed from: na  reason: collision with root package name */
    public static final int f99398na = 13;

    /* renamed from: oa  reason: collision with root package name */
    public static final int f99399oa = 14;

    /* renamed from: pa  reason: collision with root package name */
    public static final int f99400pa = 0;

    /* renamed from: qa  reason: collision with root package name */
    public static final int f99401qa = 1;

    /* renamed from: ra  reason: collision with root package name */
    public static final int f99402ra = 2;

    /* renamed from: ta  reason: collision with root package name */
    public static final int f99403ta = 3;

    /* renamed from: ua  reason: collision with root package name */
    public static final int f99404ua = 4;

    /* renamed from: va  reason: collision with root package name */
    public static final int f99405va = 5;

    public static class a {
        private static byte[] a(int i10, PBEKeySpec pBEKeySpec) {
            return i10 == 2 ? c0.a(pBEKeySpec.getPassword()) : (i10 == 5 || i10 == 4) ? c0.c(pBEKeySpec.getPassword()) : c0.b(pBEKeySpec.getPassword());
        }

        private static c0 b(int i10, int i11) {
            if (i10 == 0 || i10 == 4) {
                if (i11 == 0) {
                    return new i0(f.b());
                }
                if (i11 == 1) {
                    return new i0(f.c());
                }
                if (i11 == 5) {
                    return new i0(new s());
                }
                throw new IllegalStateException("PKCS5 scheme 1 only supports MD2, MD5 and SHA1.");
            } else if (i10 == 1 || i10 == 5) {
                switch (i11) {
                    case 0:
                        return new j0(f.b());
                    case 1:
                        return new j0(f.c());
                    case 2:
                        return new j0(new z());
                    case 3:
                        return new j0(new o0());
                    case 4:
                        return new j0(f.e());
                    case 5:
                        return new j0(new s());
                    case 6:
                        return new j0(new h());
                    case 7:
                        return new j0(f.d());
                    case 8:
                        return new j0(f.f());
                    case 9:
                        return new j0(f.k());
                    case 10:
                        return new j0(f.g());
                    case 11:
                        return new j0(f.h());
                    case 12:
                        return new j0(f.i());
                    case 13:
                        return new j0(f.j());
                    case 14:
                        return new j0(new k0());
                    default:
                        throw new IllegalStateException("unknown digest scheme for PBE PKCS5S2 encryption.");
                }
            } else if (i10 != 2) {
                return new g0();
            } else {
                switch (i11) {
                    case 0:
                        return new h0(f.b());
                    case 1:
                        return new h0(f.c());
                    case 2:
                        return new h0(new z());
                    case 3:
                        return new h0(new o0());
                    case 4:
                        return new h0(f.e());
                    case 5:
                        return new h0(new s());
                    case 6:
                        return new h0(new h());
                    case 7:
                        return new h0(f.d());
                    case 8:
                        return new h0(f.f());
                    case 9:
                        return new h0(f.k());
                    default:
                        throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            }
        }

        public static k c(SecretKey secretKey, int i10, int i11, int i12, PBEParameterSpec pBEParameterSpec) {
            c0 b10 = b(i10, i11);
            byte[] encoded = secretKey.getEncoded();
            b10.j(secretKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            k d10 = b10.d(i12);
            for (int i13 = 0; i13 != encoded.length; i13++) {
                encoded[i13] = 0;
            }
            return d10;
        }

        public static k d(PBEKeySpec pBEKeySpec, int i10, int i11, int i12) {
            c0 b10 = b(i10, i11);
            byte[] a10 = a(i10, pBEKeySpec);
            b10.j(a10, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            k d10 = b10.d(i12);
            for (int i13 = 0; i13 != a10.length; i13++) {
                a10[i13] = 0;
            }
            return d10;
        }

        public static k e(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            c0 b10 = b(bCPBEKey.getType(), bCPBEKey.getDigest());
            b10.j(bCPBEKey.getEncoded(), pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            return b10.d(bCPBEKey.getKeySize());
        }

        public static k f(PBEKeySpec pBEKeySpec, int i10, int i11, int i12, int i13) {
            c0 b10 = b(i10, i11);
            byte[] a10 = a(i10, pBEKeySpec);
            b10.j(a10, pBEKeySpec.getSalt(), pBEKeySpec.getIterationCount());
            k f10 = i13 != 0 ? b10.f(i12, i13) : b10.e(i12);
            for (int i14 = 0; i14 != a10.length; i14++) {
                a10[i14] = 0;
            }
            return f10;
        }

        public static k g(BCPBEKey bCPBEKey, AlgorithmParameterSpec algorithmParameterSpec, String str) {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            c0 b10 = b(bCPBEKey.getType(), bCPBEKey.getDigest());
            byte[] encoded = bCPBEKey.getEncoded();
            if (bCPBEKey.shouldTryWrongPKCS12()) {
                encoded = new byte[2];
            }
            b10.j(encoded, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            k f10 = bCPBEKey.getIvSize() != 0 ? b10.f(bCPBEKey.getKeySize(), bCPBEKey.getIvSize()) : b10.e(bCPBEKey.getKeySize());
            if (str.startsWith("DES")) {
                if (f10 instanceof v1) {
                    org.bouncycastle.crypto.params.k.c(((n1) ((v1) f10).b()).a());
                } else {
                    org.bouncycastle.crypto.params.k.c(((n1) f10).a());
                }
            }
            return f10;
        }

        public static k h(byte[] bArr, int i10, int i11, int i12, int i13, AlgorithmParameterSpec algorithmParameterSpec, String str) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Need a PBEParameter spec with a PBE key.");
            }
            PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
            c0 b10 = b(i10, i11);
            b10.j(bArr, pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
            k f10 = i13 != 0 ? b10.f(i12, i13) : b10.e(i12);
            if (str.startsWith("DES")) {
                if (f10 instanceof v1) {
                    org.bouncycastle.crypto.params.k.c(((n1) ((v1) f10).b()).a());
                } else {
                    org.bouncycastle.crypto.params.k.c(((n1) f10).a());
                }
            }
            return f10;
        }
    }
}
