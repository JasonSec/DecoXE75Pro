package org.bouncycastle.jcajce.provider.symmetric.util;

import com.google.android.gms.stats.CodePackage;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.engines.v;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.a0;
import org.bouncycastle.crypto.modes.c0;
import org.bouncycastle.crypto.modes.m;
import org.bouncycastle.crypto.modes.n;
import org.bouncycastle.crypto.modes.o;
import org.bouncycastle.crypto.modes.p;
import org.bouncycastle.crypto.modes.r;
import org.bouncycastle.crypto.modes.t;
import org.bouncycastle.crypto.modes.w;
import org.bouncycastle.crypto.modes.x;
import org.bouncycastle.crypto.modes.z;
import org.bouncycastle.crypto.paddings.e;
import org.bouncycastle.crypto.paddings.g;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.spec.j;
import org.bouncycastle.util.Strings;

public class c extends BaseWrapCipher implements l {
    private static final int B = 512;
    private static final Class C = i.a(c.class, "javax.crypto.spec.GCMParameterSpec");
    private String A;

    /* renamed from: m  reason: collision with root package name */
    private Class[] f99337m;

    /* renamed from: n  reason: collision with root package name */
    private f f99338n;

    /* renamed from: o  reason: collision with root package name */
    private h f99339o;

    /* renamed from: p  reason: collision with root package name */
    private d f99340p;

    /* renamed from: q  reason: collision with root package name */
    private v1 f99341q;

    /* renamed from: r  reason: collision with root package name */
    private org.bouncycastle.crypto.params.a f99342r;

    /* renamed from: s  reason: collision with root package name */
    private int f99343s;

    /* renamed from: t  reason: collision with root package name */
    private int f99344t;

    /* renamed from: u  reason: collision with root package name */
    private int f99345u;

    /* renamed from: v  reason: collision with root package name */
    private int f99346v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f99347w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f99348x;

    /* renamed from: y  reason: collision with root package name */
    private PBEParameterSpec f99349y;

    /* renamed from: z  reason: collision with root package name */
    private String f99350z;

    private static class a implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final Constructor f99351b;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public org.bouncycastle.crypto.modes.b f99352a;

        static {
            Class a10 = i.a(c.class, "javax.crypto.AEADBadTagException");
            f99351b = a10 != null ? k(a10) : null;
        }

        a(org.bouncycastle.crypto.modes.b bVar) {
            this.f99352a = bVar;
        }

        private static Constructor k(Class cls) {
            try {
                return cls.getConstructor(new Class[]{String.class});
            } catch (Exception unused) {
                return null;
            }
        }

        public void a(boolean z10, k kVar) throws IllegalArgumentException {
            this.f99352a.a(z10, kVar);
        }

        public String b() {
            org.bouncycastle.crypto.modes.b bVar = this.f99352a;
            return bVar instanceof org.bouncycastle.crypto.modes.a ? ((org.bouncycastle.crypto.modes.a) bVar).f().b() : bVar.b();
        }

        public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
            return this.f99352a.c(bArr, i10, i11, bArr2, i12);
        }

        public int d(int i10) {
            return this.f99352a.d(i10);
        }

        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            BadPaddingException badPaddingException;
            try {
                return this.f99352a.doFinal(bArr, i10);
            } catch (InvalidCipherTextException e10) {
                Constructor constructor = f99351b;
                if (constructor != null) {
                    try {
                        badPaddingException = (BadPaddingException) constructor.newInstance(new Object[]{e10.getMessage()});
                    } catch (Exception unused) {
                        badPaddingException = null;
                    }
                    if (badPaddingException != null) {
                        throw badPaddingException;
                    }
                }
                throw new BadPaddingException(e10.getMessage());
            }
        }

        public int e(int i10) {
            return this.f99352a.e(i10);
        }

        public f f() {
            org.bouncycastle.crypto.modes.b bVar = this.f99352a;
            if (bVar instanceof org.bouncycastle.crypto.modes.a) {
                return ((org.bouncycastle.crypto.modes.a) bVar).f();
            }
            return null;
        }

        public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
            return this.f99352a.g(b10, bArr, i10);
        }

        public boolean h() {
            return false;
        }

        public void i(byte[] bArr, int i10, int i11) {
            this.f99352a.i(bArr, i10, i11);
        }
    }

    private static class b implements d {

        /* renamed from: a  reason: collision with root package name */
        private org.bouncycastle.crypto.fpe.a f99353a;

        /* renamed from: b  reason: collision with root package name */
        private BaseWrapCipher.a f99354b = new BaseWrapCipher.a();

        b(org.bouncycastle.crypto.fpe.a aVar) {
            this.f99353a = aVar;
        }

        public void a(boolean z10, k kVar) throws IllegalArgumentException {
            this.f99353a.d(z10, kVar);
        }

        public String b() {
            return this.f99353a.c();
        }

        public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
            this.f99354b.write(bArr, i10, i11);
            return 0;
        }

        public int d(int i10) {
            return 0;
        }

        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            try {
                return this.f99353a.e(this.f99354b.c(), 0, this.f99354b.size(), bArr, i10);
            } finally {
                this.f99354b.a();
            }
        }

        public int e(int i10) {
            return this.f99354b.size() + i10;
        }

        public f f() {
            throw new IllegalStateException("not applicable for FPE");
        }

        public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
            this.f99354b.write(b10);
            return 0;
        }

        public boolean h() {
            return false;
        }

        public void i(byte[] bArr, int i10, int i11) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.util.c$c  reason: collision with other inner class name */
    private static class C0661c implements d {

        /* renamed from: a  reason: collision with root package name */
        private h f99355a;

        C0661c(f fVar) {
            this.f99355a = new e(fVar);
        }

        C0661c(f fVar, org.bouncycastle.crypto.paddings.a aVar) {
            this.f99355a = new e(fVar, aVar);
        }

        C0661c(h hVar) {
            this.f99355a = hVar;
        }

        public void a(boolean z10, k kVar) throws IllegalArgumentException {
            this.f99355a.f(z10, kVar);
        }

        public String b() {
            return this.f99355a.d().b();
        }

        public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
            return this.f99355a.h(bArr, i10, i11, bArr2, i12);
        }

        public int d(int i10) {
            return this.f99355a.e(i10);
        }

        public int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException {
            try {
                return this.f99355a.a(bArr, i10);
            } catch (InvalidCipherTextException e10) {
                throw new BadPaddingException(e10.getMessage());
            }
        }

        public int e(int i10) {
            return this.f99355a.c(i10);
        }

        public f f() {
            return this.f99355a.d();
        }

        public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
            return this.f99355a.g(b10, bArr, i10);
        }

        public boolean h() {
            return !(this.f99355a instanceof org.bouncycastle.crypto.modes.f);
        }

        public void i(byte[] bArr, int i10, int i11) {
            throw new UnsupportedOperationException("AAD is not supported in the current mode.");
        }
    }

    private interface d {
        void a(boolean z10, k kVar) throws IllegalArgumentException;

        String b();

        int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

        int d(int i10);

        int doFinal(byte[] bArr, int i10) throws IllegalStateException, BadPaddingException;

        int e(int i10);

        f f();

        int g(byte b10, byte[] bArr, int i10) throws DataLengthException;

        boolean h();

        void i(byte[] bArr, int i10, int i11);
    }

    protected c(f fVar) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = fVar;
        this.f99340p = new C0661c(fVar);
    }

    protected c(f fVar, int i10) {
        this(fVar, true, i10);
    }

    protected c(f fVar, int i10, int i11, int i12, int i13) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = fVar;
        this.f99344t = i10;
        this.f99345u = i11;
        this.f99343s = i12;
        this.f99346v = i13;
        this.f99340p = new C0661c(fVar);
    }

    protected c(f fVar, boolean z10, int i10) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = fVar;
        this.f99348x = z10;
        this.f99340p = new C0661c(fVar);
        this.f99346v = i10 / 8;
    }

    protected c(h hVar, int i10) {
        this(hVar, true, i10);
    }

    protected c(h hVar, boolean z10, int i10) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = hVar.d();
        this.f99340p = new C0661c(hVar);
        this.f99348x = z10;
        this.f99346v = i10 / 8;
    }

    protected c(org.bouncycastle.crypto.modes.a aVar) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = aVar.f();
        this.f99346v = aVar.b().indexOf(CodePackage.GCM) >= 0 ? 12 : this.f99338n.getBlockSize();
        this.f99340p = new a(aVar);
    }

    protected c(org.bouncycastle.crypto.modes.a aVar, boolean z10, int i10) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = aVar.f();
        this.f99348x = z10;
        this.f99346v = i10;
        this.f99340p = new a(aVar);
    }

    protected c(org.bouncycastle.crypto.modes.b bVar, boolean z10, int i10) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = null;
        this.f99348x = z10;
        this.f99346v = i10;
        this.f99340p = new a(bVar);
    }

    protected c(h hVar) {
        this.f99337m = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, C, j.class, IvParameterSpec.class, PBEParameterSpec.class};
        this.f99344t = -1;
        this.f99346v = 0;
        this.f99348x = true;
        this.f99349y = null;
        this.f99350z = null;
        this.A = null;
        this.f99338n = hVar.get();
        this.f99339o = hVar;
        this.f99340p = new C0661c(hVar.get());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: org.bouncycastle.crypto.params.v1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.crypto.k b(java.security.spec.AlgorithmParameterSpec r4, org.bouncycastle.crypto.k r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r0 == 0) goto L_0x0042
            r0 = r5
            org.bouncycastle.crypto.params.v1 r0 = (org.bouncycastle.crypto.params.v1) r0
            org.bouncycastle.crypto.k r0 = r0.b()
            boolean r1 = r4 instanceof javax.crypto.spec.IvParameterSpec
            if (r1 == 0) goto L_0x001d
            javax.crypto.spec.IvParameterSpec r4 = (javax.crypto.spec.IvParameterSpec) r4
            org.bouncycastle.crypto.params.v1 r5 = new org.bouncycastle.crypto.params.v1
            byte[] r4 = r4.getIV()
            r5.<init>(r0, r4)
        L_0x001a:
            r3.f99341q = r5
            goto L_0x0077
        L_0x001d:
            boolean r1 = r4 instanceof org.bouncycastle.jcajce.spec.j
            if (r1 == 0) goto L_0x0077
            org.bouncycastle.jcajce.spec.j r4 = (org.bouncycastle.jcajce.spec.j) r4
            org.bouncycastle.crypto.params.x1 r1 = new org.bouncycastle.crypto.params.x1
            byte[] r2 = r4.d()
            r1.<init>(r5, r2)
            byte[] r5 = r4.a()
            if (r5 == 0) goto L_0x0040
            int r5 = r3.f99346v
            if (r5 == 0) goto L_0x0040
            org.bouncycastle.crypto.params.v1 r5 = new org.bouncycastle.crypto.params.v1
            byte[] r4 = r4.a()
            r5.<init>(r0, r4)
            goto L_0x001a
        L_0x0040:
            r5 = r1
            goto L_0x0077
        L_0x0042:
            boolean r0 = r4 instanceof javax.crypto.spec.IvParameterSpec
            if (r0 == 0) goto L_0x0055
            javax.crypto.spec.IvParameterSpec r4 = (javax.crypto.spec.IvParameterSpec) r4
            org.bouncycastle.crypto.params.v1 r0 = new org.bouncycastle.crypto.params.v1
            byte[] r4 = r4.getIV()
            r0.<init>(r5, r4)
            r3.f99341q = r0
        L_0x0053:
            r5 = r0
            goto L_0x0077
        L_0x0055:
            boolean r0 = r4 instanceof org.bouncycastle.jcajce.spec.j
            if (r0 == 0) goto L_0x0077
            org.bouncycastle.jcajce.spec.j r4 = (org.bouncycastle.jcajce.spec.j) r4
            org.bouncycastle.crypto.params.x1 r0 = new org.bouncycastle.crypto.params.x1
            byte[] r1 = r4.d()
            r0.<init>(r5, r1)
            byte[] r5 = r4.a()
            if (r5 == 0) goto L_0x0053
            int r5 = r3.f99346v
            if (r5 == 0) goto L_0x0053
            org.bouncycastle.crypto.params.v1 r5 = new org.bouncycastle.crypto.params.v1
            byte[] r4 = r4.a()
            r5.<init>(r0, r4)
        L_0x0077:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.c.b(java.security.spec.AlgorithmParameterSpec, org.bouncycastle.crypto.k):org.bouncycastle.crypto.k");
    }

    private boolean c(String str) {
        return "CCM".equals(str) || "EAX".equals(str) || CodePackage.GCM.equals(str) || "GCM-SIV".equals(str) || "OCB".equals(str);
    }

    /* access modifiers changed from: protected */
    public int engineDoFinal(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        int i13;
        if (engineGetOutputSize(i11) + i12 <= bArr2.length) {
            if (i11 != 0) {
                try {
                    i13 = this.f99340p.c(bArr, i10, i11, bArr2, i12);
                } catch (OutputLengthException e10) {
                    throw new IllegalBlockSizeException(e10.getMessage());
                } catch (DataLengthException e11) {
                    throw new IllegalBlockSizeException(e11.getMessage());
                }
            } else {
                i13 = 0;
            }
            return i13 + this.f99340p.doFinal(bArr2, i12 + i13);
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    /* access modifiers changed from: protected */
    public byte[] engineDoFinal(byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        int engineGetOutputSize = engineGetOutputSize(i11);
        byte[] bArr2 = new byte[engineGetOutputSize];
        int c10 = i11 != 0 ? this.f99340p.c(bArr, i10, i11, bArr2, 0) : 0;
        try {
            int doFinal = c10 + this.f99340p.doFinal(bArr2, c10);
            if (doFinal == engineGetOutputSize) {
                return bArr2;
            }
            if (doFinal <= engineGetOutputSize) {
                byte[] bArr3 = new byte[doFinal];
                System.arraycopy(bArr2, 0, bArr3, 0, doFinal);
                return bArr3;
            }
            throw new IllegalBlockSizeException("internal buffer overflow");
        } catch (DataLengthException e10) {
            throw new IllegalBlockSizeException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int engineGetBlockSize() {
        f fVar = this.f99338n;
        if (fVar == null) {
            return -1;
        }
        return fVar.getBlockSize();
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetIV() {
        org.bouncycastle.crypto.params.a aVar = this.f99342r;
        if (aVar != null) {
            return aVar.d();
        }
        v1 v1Var = this.f99341q;
        if (v1Var != null) {
            return v1Var.a();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int engineGetKeySize(Key key) {
        return key.getEncoded().length * 8;
    }

    /* access modifiers changed from: protected */
    public int engineGetOutputSize(int i10) {
        return this.f99340p.e(i10);
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        if (this.f99327f == null) {
            if (this.f99349y != null) {
                try {
                    AlgorithmParameters a10 = a(this.f99350z);
                    this.f99327f = a10;
                    a10.init(this.f99349y);
                } catch (Exception unused) {
                    return null;
                }
            } else if (this.f99342r != null) {
                if (this.f99338n == null) {
                    try {
                        AlgorithmParameters a11 = a(s.K6.d0());
                        this.f99327f = a11;
                        a11.init(new f2(this.f99342r.d()).getEncoded());
                    } catch (Exception e10) {
                        throw new RuntimeException(e10.toString());
                    }
                } else {
                    try {
                        AlgorithmParameters a12 = a(CodePackage.GCM);
                        this.f99327f = a12;
                        a12.init(new lo.c(this.f99342r.d(), this.f99342r.c() / 8).getEncoded());
                    } catch (Exception e11) {
                        throw new RuntimeException(e11.toString());
                    }
                }
            } else if (this.f99341q != null) {
                String b10 = this.f99340p.f().b();
                if (b10.indexOf(47) >= 0) {
                    b10 = b10.substring(0, b10.indexOf(47));
                }
                try {
                    AlgorithmParameters a13 = a(b10);
                    this.f99327f = a13;
                    a13.init(new IvParameterSpec(this.f99341q.a()));
                } catch (Exception e12) {
                    throw new RuntimeException(e12.toString());
                }
            }
        }
        return this.f99327f;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec algorithmParameterSpec;
        if (algorithmParameters != null) {
            algorithmParameterSpec = n.a(algorithmParameters, this.f99337m);
            if (algorithmParameterSpec == null) {
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmParameters.toString());
            }
        } else {
            algorithmParameterSpec = null;
        }
        engineInit(i10, key, algorithmParameterSpec, secureRandom);
        this.f99327f = algorithmParameters;
    }

    /* access modifiers changed from: protected */
    public void engineInit(int i10, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i10, key, (AlgorithmParameterSpec) null, secureRandom);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: org.bouncycastle.crypto.params.v1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: org.bouncycastle.crypto.params.y0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: org.bouncycastle.crypto.params.v1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v55, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v56, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v57, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v58, resolved type: org.bouncycastle.crypto.params.w1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v60, resolved type: org.bouncycastle.crypto.params.b2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v61, resolved type: org.bouncycastle.crypto.params.b2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v62, resolved type: org.bouncycastle.crypto.params.a2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v63, resolved type: org.bouncycastle.crypto.params.a2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v64, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v65, resolved type: org.bouncycastle.crypto.params.x1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v66, resolved type: org.bouncycastle.crypto.params.v1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v67, resolved type: org.bouncycastle.crypto.params.a} */
    /* JADX WARNING: type inference failed for: r5v0 */
    /* JADX WARNING: type inference failed for: r5v1, types: [org.bouncycastle.crypto.k] */
    /* JADX WARNING: type inference failed for: r5v2, types: [org.bouncycastle.crypto.k] */
    /* JADX WARNING: type inference failed for: r5v69 */
    /* JADX WARNING: type inference failed for: r5v72 */
    /* JADX WARNING: type inference failed for: r5v73 */
    /* JADX WARNING: type inference failed for: r5v74 */
    /* JADX WARNING: type inference failed for: r5v76 */
    /* JADX WARNING: type inference failed for: r5v81 */
    /* JADX WARNING: type inference failed for: r5v82 */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ac, code lost:
        if (r7 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f9, code lost:
        if (r7 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0145, code lost:
        if (r7 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01fd, code lost:
        if (r7 != false) goto L_0x00ae;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0205  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0244  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x045c  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x04e2 A[Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }] */
    /* JADX WARNING: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineInit(int r21, java.security.Key r22, java.security.spec.AlgorithmParameterSpec r23, java.security.SecureRandom r24) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = 0
            r1.f99349y = r5
            r1.f99350z = r5
            r1.f99327f = r5
            r1.f99342r = r5
            boolean r6 = r2 instanceof javax.crypto.SecretKey
            if (r6 != 0) goto L_0x0039
            java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Key for algorithm "
            r3.append(r4)
            if (r2 == 0) goto L_0x0029
            java.lang.String r5 = r22.getAlgorithm()
        L_0x0029:
            r3.append(r5)
            java.lang.String r2 = " not suitable for symmetric enryption."
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        L_0x0039:
            java.lang.String r6 = "RC5-64"
            if (r3 != 0) goto L_0x0054
            org.bouncycastle.crypto.f r7 = r1.f99338n
            if (r7 == 0) goto L_0x0054
            java.lang.String r7 = r7.b()
            boolean r7 = r7.startsWith(r6)
            if (r7 != 0) goto L_0x004c
            goto L_0x0054
        L_0x004c:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "RC5 requires an RC5ParametersSpec to be passed in."
            r0.<init>(r2)
            throw r0
        L_0x0054:
            int r7 = r1.f99344t
            r8 = 4
            java.lang.String r9 = "Algorithm requires a PBE key"
            r10 = 2
            r11 = 1
            if (r7 == r10) goto L_0x0167
            boolean r12 = r2 instanceof org.bouncycastle.jcajce.PKCS12Key
            if (r12 == 0) goto L_0x0063
            goto L_0x0167
        L_0x0063:
            boolean r12 = r2 instanceof org.bouncycastle.jcajce.PBKDF1Key
            if (r12 == 0) goto L_0x00b5
            r5 = r2
            org.bouncycastle.jcajce.PBKDF1Key r5 = (org.bouncycastle.jcajce.PBKDF1Key) r5
            boolean r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec
            if (r7 == 0) goto L_0x0073
            r7 = r3
            javax.crypto.spec.PBEParameterSpec r7 = (javax.crypto.spec.PBEParameterSpec) r7
            r1.f99349y = r7
        L_0x0073:
            boolean r7 = r5 instanceof org.bouncycastle.jcajce.PBKDF1KeyWithParameters
            if (r7 == 0) goto L_0x008d
            javax.crypto.spec.PBEParameterSpec r7 = r1.f99349y
            if (r7 != 0) goto L_0x008d
            javax.crypto.spec.PBEParameterSpec r7 = new javax.crypto.spec.PBEParameterSpec
            r9 = r5
            org.bouncycastle.jcajce.PBKDF1KeyWithParameters r9 = (org.bouncycastle.jcajce.PBKDF1KeyWithParameters) r9
            byte[] r12 = r9.getSalt()
            int r9 = r9.getIterationCount()
            r7.<init>(r12, r9)
            r1.f99349y = r7
        L_0x008d:
            byte[] r13 = r5.getEncoded()
            r14 = 0
            int r15 = r1.f99345u
            int r5 = r1.f99343s
            int r7 = r1.f99346v
            int r17 = r7 * 8
            javax.crypto.spec.PBEParameterSpec r7 = r1.f99349y
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r9 = r1.f99340p
            java.lang.String r19 = r9.b()
            r16 = r5
            r18 = r7
            org.bouncycastle.crypto.k r5 = org.bouncycastle.jcajce.provider.symmetric.util.l.a.h(r13, r14, r15, r16, r17, r18, r19)
            boolean r7 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r7 == 0) goto L_0x0201
        L_0x00ae:
            r7 = r5
            org.bouncycastle.crypto.params.v1 r7 = (org.bouncycastle.crypto.params.v1) r7
            r1.f99341q = r7
            goto L_0x0201
        L_0x00b5:
            boolean r12 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey
            if (r12 == 0) goto L_0x0104
            r5 = r2
            org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey r5 = (org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey) r5
            org.bouncycastle.asn1.y r7 = r5.getOID()
            if (r7 == 0) goto L_0x00cb
            org.bouncycastle.asn1.y r7 = r5.getOID()
            java.lang.String r7 = r7.d0()
            goto L_0x00cf
        L_0x00cb:
            java.lang.String r7 = r5.getAlgorithm()
        L_0x00cf:
            r1.f99350z = r7
            org.bouncycastle.crypto.k r7 = r5.getParam()
            if (r7 == 0) goto L_0x00e0
            org.bouncycastle.crypto.k r5 = r5.getParam()
            org.bouncycastle.crypto.k r5 = r1.b(r3, r5)
            goto L_0x00f7
        L_0x00e0:
            boolean r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec
            if (r7 == 0) goto L_0x00fc
            r7 = r3
            javax.crypto.spec.PBEParameterSpec r7 = (javax.crypto.spec.PBEParameterSpec) r7
            r1.f99349y = r7
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r7 = r1.f99340p
            org.bouncycastle.crypto.f r7 = r7.f()
            java.lang.String r7 = r7.b()
            org.bouncycastle.crypto.k r5 = org.bouncycastle.jcajce.provider.symmetric.util.l.a.g(r5, r3, r7)
        L_0x00f7:
            boolean r7 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r7 == 0) goto L_0x0201
            goto L_0x00ae
        L_0x00fc:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "PBE requires PBE parameters to be set."
            r0.<init>(r2)
            throw r0
        L_0x0104:
            boolean r12 = r2 instanceof javax.crypto.interfaces.PBEKey
            if (r12 == 0) goto L_0x0149
            r5 = r2
            javax.crypto.interfaces.PBEKey r5 = (javax.crypto.interfaces.PBEKey) r5
            r7 = r3
            javax.crypto.spec.PBEParameterSpec r7 = (javax.crypto.spec.PBEParameterSpec) r7
            r1.f99349y = r7
            boolean r9 = r5 instanceof org.bouncycastle.jcajce.PKCS12KeyWithParameters
            if (r9 == 0) goto L_0x0125
            if (r7 != 0) goto L_0x0125
            javax.crypto.spec.PBEParameterSpec r7 = new javax.crypto.spec.PBEParameterSpec
            byte[] r9 = r5.getSalt()
            int r12 = r5.getIterationCount()
            r7.<init>(r9, r12)
            r1.f99349y = r7
        L_0x0125:
            byte[] r13 = r5.getEncoded()
            int r14 = r1.f99344t
            int r15 = r1.f99345u
            int r5 = r1.f99343s
            int r7 = r1.f99346v
            int r17 = r7 * 8
            javax.crypto.spec.PBEParameterSpec r7 = r1.f99349y
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r9 = r1.f99340p
            java.lang.String r19 = r9.b()
            r16 = r5
            r18 = r7
            org.bouncycastle.crypto.k r5 = org.bouncycastle.jcajce.provider.symmetric.util.l.a.h(r13, r14, r15, r16, r17, r18, r19)
            boolean r7 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r7 == 0) goto L_0x0201
            goto L_0x00ae
        L_0x0149:
            boolean r12 = r2 instanceof org.bouncycastle.jcajce.spec.RepeatedSecretKeySpec
            if (r12 != 0) goto L_0x0201
            if (r7 == 0) goto L_0x0161
            if (r7 == r8) goto L_0x0161
            if (r7 == r11) goto L_0x0161
            r5 = 5
            if (r7 == r5) goto L_0x0161
            org.bouncycastle.crypto.params.n1 r5 = new org.bouncycastle.crypto.params.n1
            byte[] r7 = r22.getEncoded()
            r5.<init>(r7)
            goto L_0x0201
        L_0x0161:
            java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
            r0.<init>(r9)
            throw r0
        L_0x0167:
            r5 = r2
            javax.crypto.SecretKey r5 = (javax.crypto.SecretKey) r5     // Catch:{ Exception -> 0x051b }
            boolean r7 = r3 instanceof javax.crypto.spec.PBEParameterSpec
            if (r7 == 0) goto L_0x0173
            r7 = r3
            javax.crypto.spec.PBEParameterSpec r7 = (javax.crypto.spec.PBEParameterSpec) r7
            r1.f99349y = r7
        L_0x0173:
            boolean r7 = r5 instanceof javax.crypto.interfaces.PBEKey
            if (r7 == 0) goto L_0x019c
            javax.crypto.spec.PBEParameterSpec r12 = r1.f99349y
            if (r12 != 0) goto L_0x019c
            r12 = r5
            javax.crypto.interfaces.PBEKey r12 = (javax.crypto.interfaces.PBEKey) r12
            byte[] r13 = r12.getSalt()
            if (r13 == 0) goto L_0x0194
            javax.crypto.spec.PBEParameterSpec r13 = new javax.crypto.spec.PBEParameterSpec
            byte[] r14 = r12.getSalt()
            int r12 = r12.getIterationCount()
            r13.<init>(r14, r12)
            r1.f99349y = r13
            goto L_0x019c
        L_0x0194:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "PBEKey requires parameters to specify salt"
            r0.<init>(r2)
            throw r0
        L_0x019c:
            javax.crypto.spec.PBEParameterSpec r12 = r1.f99349y
            if (r12 != 0) goto L_0x01a9
            if (r7 == 0) goto L_0x01a3
            goto L_0x01a9
        L_0x01a3:
            java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
            r0.<init>(r9)
            throw r0
        L_0x01a9:
            boolean r7 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey
            if (r7 == 0) goto L_0x01e0
            r7 = r2
            org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey r7 = (org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey) r7
            org.bouncycastle.crypto.k r7 = r7.getParam()
            boolean r9 = r7 instanceof org.bouncycastle.crypto.params.v1
            if (r9 == 0) goto L_0x01b9
            goto L_0x01d6
        L_0x01b9:
            if (r7 != 0) goto L_0x01d8
            byte[] r12 = r5.getEncoded()
            r13 = 2
            int r14 = r1.f99345u
            int r15 = r1.f99343s
            int r5 = r1.f99346v
            int r16 = r5 * 8
            javax.crypto.spec.PBEParameterSpec r5 = r1.f99349y
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r7 = r1.f99340p
            java.lang.String r18 = r7.b()
            r17 = r5
            org.bouncycastle.crypto.k r7 = org.bouncycastle.jcajce.provider.symmetric.util.l.a.h(r12, r13, r14, r15, r16, r17, r18)
        L_0x01d6:
            r5 = r7
            goto L_0x01fb
        L_0x01d8:
            java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
            java.lang.String r2 = "Algorithm requires a PBE key suitable for PKCS12"
            r0.<init>(r2)
            throw r0
        L_0x01e0:
            byte[] r12 = r5.getEncoded()
            r13 = 2
            int r14 = r1.f99345u
            int r15 = r1.f99343s
            int r5 = r1.f99346v
            int r16 = r5 * 8
            javax.crypto.spec.PBEParameterSpec r5 = r1.f99349y
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r7 = r1.f99340p
            java.lang.String r18 = r7.b()
            r17 = r5
            org.bouncycastle.crypto.k r5 = org.bouncycastle.jcajce.provider.symmetric.util.l.a.h(r12, r13, r14, r15, r16, r17, r18)
        L_0x01fb:
            boolean r7 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r7 == 0) goto L_0x0201
            goto L_0x00ae
        L_0x0201:
            boolean r7 = r3 instanceof org.bouncycastle.jcajce.spec.a
            if (r7 == 0) goto L_0x0244
            java.lang.String r2 = r1.A
            boolean r2 = r1.c(r2)
            if (r2 != 0) goto L_0x021c
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r2 = r1.f99340p
            boolean r2 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.c.a
            if (r2 == 0) goto L_0x0214
            goto L_0x021c
        L_0x0214:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "AEADParameterSpec can only be used with AEAD modes."
            r0.<init>(r2)
            throw r0
        L_0x021c:
            r2 = r3
            org.bouncycastle.jcajce.spec.a r2 = (org.bouncycastle.jcajce.spec.a) r2
            boolean r3 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r3 == 0) goto L_0x022c
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r3 = r5.b()
            org.bouncycastle.crypto.params.n1 r3 = (org.bouncycastle.crypto.params.n1) r3
            goto L_0x022f
        L_0x022c:
            r3 = r5
            org.bouncycastle.crypto.params.n1 r3 = (org.bouncycastle.crypto.params.n1) r3
        L_0x022f:
            org.bouncycastle.crypto.params.a r5 = new org.bouncycastle.crypto.params.a
            int r6 = r2.b()
            byte[] r7 = r2.c()
            byte[] r2 = r2.a()
            r5.<init>(r3, r6, r7, r2)
        L_0x0240:
            r1.f99342r = r5
            goto L_0x0457
        L_0x0244:
            boolean r7 = r3 instanceof javax.crypto.spec.IvParameterSpec
            if (r7 == 0) goto L_0x02b9
            int r2 = r1.f99346v
            if (r2 == 0) goto L_0x02a3
            r2 = r3
            javax.crypto.spec.IvParameterSpec r2 = (javax.crypto.spec.IvParameterSpec) r2
            byte[] r3 = r2.getIV()
            int r3 = r3.length
            int r6 = r1.f99346v
            if (r3 == r6) goto L_0x0281
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r3 = r1.f99340p
            boolean r3 = r3 instanceof org.bouncycastle.jcajce.provider.symmetric.util.c.a
            if (r3 != 0) goto L_0x0281
            boolean r3 = r1.f99348x
            if (r3 != 0) goto L_0x0263
            goto L_0x0281
        L_0x0263:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "IV must be "
            r2.append(r3)
            int r3 = r1.f99346v
            r2.append(r3)
            java.lang.String r3 = " bytes long."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0281:
            boolean r3 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r3 == 0) goto L_0x0295
            org.bouncycastle.crypto.params.v1 r3 = new org.bouncycastle.crypto.params.v1
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r5 = r5.b()
            byte[] r2 = r2.getIV()
            r3.<init>(r5, r2)
            goto L_0x029e
        L_0x0295:
            org.bouncycastle.crypto.params.v1 r3 = new org.bouncycastle.crypto.params.v1
            byte[] r2 = r2.getIV()
            r3.<init>(r5, r2)
        L_0x029e:
            r5 = r3
            r1.f99341q = r5
            goto L_0x0457
        L_0x02a3:
            java.lang.String r2 = r1.A
            if (r2 == 0) goto L_0x0457
            java.lang.String r3 = "ECB"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x02b1
            goto L_0x0457
        L_0x02b1:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "ECB mode does not use an IV"
            r0.<init>(r2)
            throw r0
        L_0x02b9:
            boolean r7 = r3 instanceof org.bouncycastle.jcajce.spec.j
            if (r7 == 0) goto L_0x02fd
            org.bouncycastle.jcajce.spec.j r3 = (org.bouncycastle.jcajce.spec.j) r3
            org.bouncycastle.crypto.params.x1 r5 = new org.bouncycastle.crypto.params.x1
            org.bouncycastle.crypto.params.n1 r6 = new org.bouncycastle.crypto.params.n1
            byte[] r2 = r22.getEncoded()
            r6.<init>(r2)
            byte[] r2 = r3.d()
            r5.<init>(r6, r2)
            byte[] r2 = r3.a()
            if (r2 == 0) goto L_0x0457
            int r2 = r1.f99346v
            if (r2 == 0) goto L_0x0457
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r2 == 0) goto L_0x02ef
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r5 = r5.b()
            byte[] r3 = r3.a()
            r2.<init>(r5, r3)
            goto L_0x02f8
        L_0x02ef:
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            byte[] r3 = r3.a()
            r2.<init>(r5, r3)
        L_0x02f8:
            r1.f99341q = r2
            r5 = r2
            goto L_0x0457
        L_0x02fd:
            boolean r7 = r3 instanceof javax.crypto.spec.RC2ParameterSpec
            if (r7 == 0) goto L_0x0338
            javax.crypto.spec.RC2ParameterSpec r3 = (javax.crypto.spec.RC2ParameterSpec) r3
            org.bouncycastle.crypto.params.a2 r5 = new org.bouncycastle.crypto.params.a2
            byte[] r2 = r22.getEncoded()
            int r6 = r3.getEffectiveKeyBits()
            r5.<init>(r2, r6)
            byte[] r2 = r3.getIV()
            if (r2 == 0) goto L_0x0457
            int r2 = r1.f99346v
            if (r2 == 0) goto L_0x0457
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r2 == 0) goto L_0x032e
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r5 = r5.b()
            byte[] r3 = r3.getIV()
            r2.<init>(r5, r3)
            goto L_0x02f8
        L_0x032e:
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            byte[] r3 = r3.getIV()
            r2.<init>(r5, r3)
            goto L_0x02f8
        L_0x0338:
            boolean r7 = r3 instanceof javax.crypto.spec.RC5ParameterSpec
            if (r7 == 0) goto L_0x03f5
            javax.crypto.spec.RC5ParameterSpec r3 = (javax.crypto.spec.RC5ParameterSpec) r3
            org.bouncycastle.crypto.params.b2 r5 = new org.bouncycastle.crypto.params.b2
            byte[] r2 = r22.getEncoded()
            int r7 = r3.getRounds()
            r5.<init>(r2, r7)
            org.bouncycastle.crypto.f r2 = r1.f99338n
            java.lang.String r2 = r2.b()
            java.lang.String r7 = "RC5"
            boolean r2 = r2.startsWith(r7)
            if (r2 == 0) goto L_0x03ed
            org.bouncycastle.crypto.f r2 = r1.f99338n
            java.lang.String r2 = r2.b()
            java.lang.String r7 = "RC5-32"
            boolean r2 = r2.equals(r7)
            java.lang.String r7 = "."
            if (r2 == 0) goto L_0x0390
            int r2 = r3.getWordSize()
            r6 = 32
            if (r2 != r6) goto L_0x0372
            goto L_0x03c3
        L_0x0372:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "RC5 already set up for a word size of 32 not "
            r2.append(r4)
            int r3 = r3.getWordSize()
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0390:
            org.bouncycastle.crypto.f r2 = r1.f99338n
            java.lang.String r2 = r2.b()
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L_0x03c3
            int r2 = r3.getWordSize()
            r6 = 64
            if (r2 != r6) goto L_0x03a5
            goto L_0x03c3
        L_0x03a5:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "RC5 already set up for a word size of 64 not "
            r2.append(r4)
            int r3 = r3.getWordSize()
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x03c3:
            byte[] r2 = r3.getIV()
            if (r2 == 0) goto L_0x0457
            int r2 = r1.f99346v
            if (r2 == 0) goto L_0x0457
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r2 == 0) goto L_0x03e2
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r5 = r5.b()
            byte[] r3 = r3.getIV()
            r2.<init>(r5, r3)
            goto L_0x02f8
        L_0x03e2:
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            byte[] r3 = r3.getIV()
            r2.<init>(r5, r3)
            goto L_0x02f8
        L_0x03ed:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "RC5 parameters passed to a cipher that is not RC5."
            r0.<init>(r2)
            throw r0
        L_0x03f5:
            boolean r2 = r3 instanceof org.bouncycastle.jcajce.spec.i
            if (r2 == 0) goto L_0x0411
            r2 = r3
            org.bouncycastle.jcajce.spec.i r2 = (org.bouncycastle.jcajce.spec.i) r2
            org.bouncycastle.crypto.params.y0 r3 = new org.bouncycastle.crypto.params.y0
            org.bouncycastle.crypto.params.n1 r5 = (org.bouncycastle.crypto.params.n1) r5
            int r6 = r2.a()
            byte[] r7 = r2.b()
            boolean r2 = r2.c()
            r3.<init>(r5, r6, r7, r2)
            r5 = r3
            goto L_0x0457
        L_0x0411:
            java.lang.Class r2 = C
            if (r2 == 0) goto L_0x0448
            boolean r2 = r2.isInstance(r3)
            if (r2 == 0) goto L_0x0448
            java.lang.String r2 = r1.A
            boolean r2 = r1.c(r2)
            if (r2 != 0) goto L_0x0432
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r2 = r1.f99340p
            boolean r2 = r2 instanceof org.bouncycastle.jcajce.provider.symmetric.util.c.a
            if (r2 == 0) goto L_0x042a
            goto L_0x0432
        L_0x042a:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "GCMParameterSpec can only be used with AEAD modes."
            r0.<init>(r2)
            throw r0
        L_0x0432:
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r2 == 0) goto L_0x043f
            org.bouncycastle.crypto.params.v1 r5 = (org.bouncycastle.crypto.params.v1) r5
            org.bouncycastle.crypto.k r2 = r5.b()
            org.bouncycastle.crypto.params.n1 r2 = (org.bouncycastle.crypto.params.n1) r2
            goto L_0x0442
        L_0x043f:
            r2 = r5
            org.bouncycastle.crypto.params.n1 r2 = (org.bouncycastle.crypto.params.n1) r2
        L_0x0442:
            org.bouncycastle.crypto.params.a r5 = org.bouncycastle.jcajce.provider.symmetric.util.j.a(r2, r3)
            goto L_0x0240
        L_0x0448:
            if (r3 == 0) goto L_0x0457
            boolean r2 = r3 instanceof javax.crypto.spec.PBEParameterSpec
            if (r2 == 0) goto L_0x044f
            goto L_0x0457
        L_0x044f:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "unknown parameter type."
            r0.<init>(r2)
            throw r0
        L_0x0457:
            int r2 = r1.f99346v
            r3 = 3
            if (r2 == 0) goto L_0x049b
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.v1
            if (r2 != 0) goto L_0x049b
            boolean r2 = r5 instanceof org.bouncycastle.crypto.params.a
            if (r2 != 0) goto L_0x049b
            if (r4 != 0) goto L_0x046b
            java.security.SecureRandom r2 = org.bouncycastle.crypto.n.f()
            goto L_0x046c
        L_0x046b:
            r2 = r4
        L_0x046c:
            if (r0 == r11) goto L_0x048c
            if (r0 != r3) goto L_0x0471
            goto L_0x048c
        L_0x0471:
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r2 = r1.f99340p
            org.bouncycastle.crypto.f r2 = r2.f()
            java.lang.String r2 = r2.b()
            java.lang.String r6 = "PGPCFB"
            int r2 = r2.indexOf(r6)
            if (r2 < 0) goto L_0x0484
            goto L_0x049b
        L_0x0484:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r2 = "no IV set when one expected"
            r0.<init>(r2)
            throw r0
        L_0x048c:
            int r6 = r1.f99346v
            byte[] r6 = new byte[r6]
            r2.nextBytes(r6)
            org.bouncycastle.crypto.params.v1 r2 = new org.bouncycastle.crypto.params.v1
            r2.<init>(r5, r6)
            r1.f99341q = r2
            r5 = r2
        L_0x049b:
            if (r4 == 0) goto L_0x04a7
            boolean r2 = r1.f99347w
            if (r2 == 0) goto L_0x04a7
            org.bouncycastle.crypto.params.w1 r2 = new org.bouncycastle.crypto.params.w1
            r2.<init>(r5, r4)
            r5 = r2
        L_0x04a7:
            if (r0 == r11) goto L_0x04d3
            if (r0 == r10) goto L_0x04cc
            if (r0 == r3) goto L_0x04d3
            if (r0 != r8) goto L_0x04b0
            goto L_0x04cc
        L_0x04b0:
            java.security.InvalidParameterException r2 = new java.security.InvalidParameterException     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r3.<init>()     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            java.lang.String r4 = "unknown opmode "
            r3.append(r4)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r3.append(r0)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            java.lang.String r0 = " passed"
            r3.append(r0)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            java.lang.String r0 = r3.toString()     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r2.<init>(r0)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
        L_0x04cc:
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r0 = r1.f99340p     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r2 = 0
            r0.a(r2, r5)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            goto L_0x04d8
        L_0x04d3:
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r0 = r1.f99340p     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r0.a(r11, r5)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
        L_0x04d8:
            org.bouncycastle.jcajce.provider.symmetric.util.c$d r0 = r1.f99340p     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            boolean r2 = r0 instanceof org.bouncycastle.jcajce.provider.symmetric.util.c.a     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            if (r2 == 0) goto L_0x0504
            org.bouncycastle.crypto.params.a r2 = r1.f99342r     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            if (r2 != 0) goto L_0x0504
            org.bouncycastle.jcajce.provider.symmetric.util.c$a r0 = (org.bouncycastle.jcajce.provider.symmetric.util.c.a) r0     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            org.bouncycastle.crypto.modes.b r0 = r0.f99352a     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            org.bouncycastle.crypto.params.a r2 = new org.bouncycastle.crypto.params.a     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            org.bouncycastle.crypto.params.v1 r3 = r1.f99341q     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            org.bouncycastle.crypto.k r3 = r3.b()     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            org.bouncycastle.crypto.params.n1 r3 = (org.bouncycastle.crypto.params.n1) r3     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            byte[] r0 = r0.getMac()     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            int r0 = r0.length     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            int r0 = r0 * 8
            org.bouncycastle.crypto.params.v1 r4 = r1.f99341q     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            byte[] r4 = r4.a()     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r2.<init>(r3, r0, r4)     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
            r1.f99342r = r2     // Catch:{ IllegalArgumentException -> 0x0510, Exception -> 0x0505 }
        L_0x0504:
            return
        L_0x0505:
            r0 = move-exception
            org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher$InvalidKeyOrParametersException r2 = new org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher$InvalidKeyOrParametersException
            java.lang.String r3 = r0.getMessage()
            r2.<init>(r3, r0)
            throw r2
        L_0x0510:
            r0 = move-exception
            java.security.InvalidAlgorithmParameterException r2 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r3 = r0.getMessage()
            r2.<init>(r3, r0)
            throw r2
        L_0x051b:
            java.security.InvalidKeyException r0 = new java.security.InvalidKeyException
            java.lang.String r2 = "PKCS12 requires a SecretKey/PBEKey"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.c.engineInit(int, java.security.Key, java.security.spec.AlgorithmParameterSpec, java.security.SecureRandom):void");
    }

    /* access modifiers changed from: protected */
    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        d aVar;
        C0661c cVar;
        if (this.f99338n != null) {
            String o10 = Strings.o(str);
            this.A = o10;
            if (o10.equals("ECB")) {
                this.f99346v = 0;
                aVar = new C0661c(this.f99338n);
            } else if (this.A.equals("CBC")) {
                this.f99346v = this.f99338n.getBlockSize();
                aVar = new C0661c((f) new org.bouncycastle.crypto.modes.c(this.f99338n));
            } else {
                if (this.A.startsWith("OFB")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    if (this.A.length() != 3) {
                        cVar = new C0661c((f) new x(this.f99338n, Integer.parseInt(this.A.substring(3))));
                    } else {
                        f fVar = this.f99338n;
                        aVar = new C0661c((f) new x(fVar, fVar.getBlockSize() * 8));
                    }
                } else if (this.A.startsWith("CFB")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    if (this.A.length() != 3) {
                        cVar = new C0661c((f) new org.bouncycastle.crypto.modes.e(this.f99338n, Integer.parseInt(this.A.substring(3))));
                    } else {
                        f fVar2 = this.f99338n;
                        aVar = new C0661c((f) new org.bouncycastle.crypto.modes.e(fVar2, fVar2.getBlockSize() * 8));
                    }
                } else if (this.A.startsWith("PGPCFB")) {
                    boolean equals = this.A.equals("PGPCFBWITHIV");
                    if (equals || this.A.length() == 6) {
                        this.f99346v = this.f99338n.getBlockSize();
                        cVar = new C0661c((f) new a0(this.f99338n, equals));
                    } else {
                        throw new NoSuchAlgorithmException("no mode support for " + this.A);
                    }
                } else if (this.A.equals("OPENPGPCFB")) {
                    this.f99346v = 0;
                    aVar = new C0661c((f) new z(this.f99338n));
                } else if (this.A.equals("FF1")) {
                    this.f99346v = 0;
                    aVar = new b(new org.bouncycastle.crypto.fpe.b(this.f99338n));
                } else if (this.A.equals("FF3-1")) {
                    this.f99346v = 0;
                    aVar = new b(new org.bouncycastle.crypto.fpe.c(this.f99338n));
                } else if (this.A.equals("SIC")) {
                    int blockSize = this.f99338n.getBlockSize();
                    this.f99346v = blockSize;
                    if (blockSize >= 16) {
                        this.f99348x = false;
                        aVar = new C0661c(new h(new c0(this.f99338n)));
                    } else {
                        throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
                    }
                } else if (this.A.equals("CTR")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    this.f99348x = false;
                    f fVar3 = this.f99338n;
                    cVar = fVar3 instanceof v ? new C0661c(new h(new org.bouncycastle.crypto.modes.s(fVar3))) : new C0661c(new h(new c0(fVar3)));
                } else if (this.A.equals("GOFB")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    aVar = new C0661c(new h(new p(this.f99338n)));
                } else if (this.A.equals("GCFB")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    aVar = new C0661c(new h(new m(this.f99338n)));
                } else if (this.A.equals("CTS")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    aVar = new C0661c((h) new org.bouncycastle.crypto.modes.f(new org.bouncycastle.crypto.modes.c(this.f99338n)));
                } else if (this.A.equals("CCM")) {
                    this.f99346v = 12;
                    aVar = this.f99338n instanceof v ? new a(new r(this.f99338n)) : new a(new org.bouncycastle.crypto.modes.d(this.f99338n));
                } else if (this.A.equals("OCB")) {
                    if (this.f99339o != null) {
                        this.f99346v = 15;
                        aVar = new a(new w(this.f99338n, this.f99339o.get()));
                    } else {
                        throw new NoSuchAlgorithmException("can't support mode " + str);
                    }
                } else if (this.A.equals("EAX")) {
                    this.f99346v = this.f99338n.getBlockSize();
                    aVar = new a(new org.bouncycastle.crypto.modes.h(this.f99338n));
                } else if (this.A.equals("GCM-SIV")) {
                    this.f99346v = 12;
                    aVar = new a(new o(this.f99338n));
                } else if (this.A.equals(CodePackage.GCM)) {
                    f fVar4 = this.f99338n;
                    if (fVar4 instanceof v) {
                        this.f99346v = fVar4.getBlockSize();
                        aVar = new a(new t(this.f99338n));
                    } else {
                        this.f99346v = 12;
                        aVar = new a(new n(this.f99338n));
                    }
                } else {
                    throw new NoSuchAlgorithmException("can't support mode " + str);
                }
                this.f99340p = cVar;
                return;
            }
            this.f99340p = aVar;
            return;
        }
        throw new NoSuchAlgorithmException("no mode supported for this algorithm");
    }

    /* access modifiers changed from: protected */
    public void engineSetPadding(String str) throws NoSuchPaddingException {
        C0661c cVar;
        if (this.f99338n != null) {
            String o10 = Strings.o(str);
            if (o10.equals("NOPADDING")) {
                if (this.f99340p.h()) {
                    cVar = new C0661c(new h(this.f99340p.f()));
                } else {
                    return;
                }
            } else if (o10.equals("WITHCTS") || o10.equals("CTSPADDING") || o10.equals("CS3PADDING")) {
                cVar = new C0661c((h) new org.bouncycastle.crypto.modes.f(this.f99340p.f()));
            } else {
                this.f99347w = true;
                if (c(this.A)) {
                    throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
                } else if (o10.equals("PKCS5PADDING") || o10.equals("PKCS7PADDING")) {
                    cVar = new C0661c(this.f99340p.f());
                } else if (o10.equals("ZEROBYTEPADDING")) {
                    cVar = new C0661c(this.f99340p.f(), new org.bouncycastle.crypto.paddings.h());
                } else if (o10.equals("ISO10126PADDING") || o10.equals("ISO10126-2PADDING")) {
                    cVar = new C0661c(this.f99340p.f(), new org.bouncycastle.crypto.paddings.b());
                } else if (o10.equals("X9.23PADDING") || o10.equals("X923PADDING")) {
                    cVar = new C0661c(this.f99340p.f(), new g());
                } else if (o10.equals("ISO7816-4PADDING") || o10.equals("ISO9797-1PADDING")) {
                    cVar = new C0661c(this.f99340p.f(), new org.bouncycastle.crypto.paddings.c());
                } else if (o10.equals("TBCPADDING")) {
                    cVar = new C0661c(this.f99340p.f(), new org.bouncycastle.crypto.paddings.f());
                } else {
                    throw new NoSuchPaddingException("Padding " + str + " unknown.");
                }
            }
            this.f99340p = cVar;
            return;
        }
        throw new NoSuchPaddingException("no padding supported for this algorithm");
    }

    /* access modifiers changed from: protected */
    public int engineUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws ShortBufferException {
        if (this.f99340p.d(i11) + i12 <= bArr2.length) {
            try {
                return this.f99340p.c(bArr, i10, i11, bArr2, i12);
            } catch (DataLengthException e10) {
                throw new IllegalStateException(e10.toString());
            }
        } else {
            throw new ShortBufferException("output buffer too short for input.");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineUpdate(byte[] bArr, int i10, int i11) {
        int d10 = this.f99340p.d(i11);
        if (d10 > 0) {
            byte[] bArr2 = new byte[d10];
            int c10 = this.f99340p.c(bArr, i10, i11, bArr2, 0);
            if (c10 == 0) {
                return null;
            }
            if (c10 == d10) {
                return bArr2;
            }
            byte[] bArr3 = new byte[c10];
            System.arraycopy(bArr2, 0, bArr3, 0, c10);
            return bArr3;
        }
        this.f99340p.c(bArr, i10, i11, (byte[]) null, 0);
        return null;
    }

    /* access modifiers changed from: protected */
    public void engineUpdateAAD(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        if (remaining >= 1) {
            if (byteBuffer.hasArray()) {
                engineUpdateAAD(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), remaining);
                byteBuffer.position(byteBuffer.limit());
            } else if (remaining <= 512) {
                byte[] bArr = new byte[remaining];
                byteBuffer.get(bArr);
                engineUpdateAAD(bArr, 0, remaining);
                org.bouncycastle.util.a.d0(bArr, (byte) 0);
            } else {
                byte[] bArr2 = new byte[512];
                do {
                    int min = Math.min(512, remaining);
                    byteBuffer.get(bArr2, 0, min);
                    engineUpdateAAD(bArr2, 0, min);
                    remaining -= min;
                } while (remaining > 0);
                org.bouncycastle.util.a.d0(bArr2, (byte) 0);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdateAAD(byte[] bArr, int i10, int i11) {
        this.f99340p.i(bArr, i10, i11);
    }
}
