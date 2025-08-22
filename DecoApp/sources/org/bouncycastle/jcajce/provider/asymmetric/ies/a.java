package org.bouncycastle.jcajce.provider.asymmetric.ies;

import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jce.spec.r;

public class a extends AlgorithmParametersSpi {

    /* renamed from: a  reason: collision with root package name */
    r f99013a;

    /* access modifiers changed from: protected */
    public boolean a(String str) {
        return str == null || str.equals("ASN.1");
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
        if (cls == r.class || cls == AlgorithmParameterSpec.class) {
            return this.f99013a;
        }
        throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetEncoded() {
        try {
            i iVar = new i();
            if (this.f99013a.b() != null) {
                iVar.a(new n2(false, 0, (h) new f2(this.f99013a.b())));
            }
            if (this.f99013a.c() != null) {
                iVar.a(new n2(false, 1, (h) new f2(this.f99013a.c())));
            }
            iVar.a(new t((long) this.f99013a.d()));
            if (this.f99013a.e() != null) {
                i iVar2 = new i();
                iVar2.a(new t((long) this.f99013a.a()));
                iVar2.a(new f2(this.f99013a.e()));
                iVar.a(new j2(iVar2));
            }
            iVar.a(this.f99013a.f() ? f.f96348f : f.f96347e);
            return new j2(iVar).G(j.f96487a);
        } catch (IOException unused) {
            throw new RuntimeException("Error encoding IESParameters");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetEncoded(String str) {
        if (a(str) || str.equalsIgnoreCase("X.509")) {
            return engineGetEncoded();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return b(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof r) {
            this.f99013a = (r) algorithmParameterSpec;
            return;
        }
        throw new InvalidParameterSpecException("IESParameterSpec required to initialise a IES algorithm parameters object");
    }

    /* access modifiers changed from: protected */
    public void engineInit(byte[] bArr) throws IOException {
        try {
            f0 f0Var = (f0) c0.V(bArr);
            if (f0Var.size() <= 5) {
                Enumeration d02 = f0Var.d0();
                BigInteger bigInteger = null;
                boolean z10 = false;
                BigInteger bigInteger2 = null;
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (d02.hasMoreElements()) {
                    Object nextElement = d02.nextElement();
                    if (nextElement instanceof n0) {
                        n0 k02 = n0.k0(nextElement);
                        if (k02.n() == 0) {
                            bArr2 = z.a0(k02, false).b0();
                        } else if (k02.n() == 1) {
                            bArr3 = z.a0(k02, false).b0();
                        }
                    } else if (nextElement instanceof t) {
                        bigInteger2 = t.Z(nextElement).c0();
                    } else if (nextElement instanceof f0) {
                        f0 a02 = f0.a0(nextElement);
                        BigInteger c02 = t.Z(a02.c0(0)).c0();
                        bArr4 = z.Z(a02.c0(1)).b0();
                        bigInteger = c02;
                    } else if (nextElement instanceof f) {
                        z10 = f.a0(nextElement).d0();
                    }
                }
                this.f99013a = bigInteger != null ? new r(bArr2, bArr3, bigInteger2.intValue(), bigInteger.intValue(), bArr4, z10) : new r(bArr2, bArr3, bigInteger2.intValue(), -1, (byte[]) null, z10);
                return;
            }
            throw new IOException("sequence too big");
        } catch (ClassCastException unused) {
            throw new IOException("Not a valid IES Parameter encoding.");
        } catch (ArrayIndexOutOfBoundsException unused2) {
            throw new IOException("Not a valid IES Parameter encoding.");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(byte[] bArr, String str) throws IOException {
        if (a(str) || str.equalsIgnoreCase("X.509")) {
            engineInit(bArr);
            return;
        }
        throw new IOException("Unknown parameter format " + str);
    }

    /* access modifiers changed from: protected */
    public String engineToString() {
        return "IES Parameters";
    }
}
