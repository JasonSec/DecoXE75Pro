package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.util.Hashtable;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.generators.m;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.a0;
import org.bouncycastle.crypto.params.b0;
import org.bouncycastle.crypto.params.w;
import org.bouncycastle.crypto.params.y;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.j;
import org.bouncycastle.util.p;

public class e extends KeyPairGenerator {

    /* renamed from: f  reason: collision with root package name */
    private static Hashtable f98850f = new Hashtable();

    /* renamed from: g  reason: collision with root package name */
    private static Object f98851g = new Object();

    /* renamed from: a  reason: collision with root package name */
    w f98852a;

    /* renamed from: b  reason: collision with root package name */
    m f98853b = new m();

    /* renamed from: c  reason: collision with root package name */
    int f98854c = 2048;

    /* renamed from: d  reason: collision with root package name */
    SecureRandom f98855d = n.f();

    /* renamed from: e  reason: collision with root package name */
    boolean f98856e = false;

    public e() {
        super("DSA");
    }

    public KeyPair generateKeyPair() {
        org.bouncycastle.crypto.generators.n nVar;
        int i10;
        SecureRandom secureRandom;
        if (!this.f98856e) {
            Integer g10 = j.g(this.f98854c);
            if (f98850f.containsKey(g10)) {
                this.f98852a = (w) f98850f.get(g10);
            } else {
                synchronized (f98851g) {
                    if (f98850f.containsKey(g10)) {
                        this.f98852a = (w) f98850f.get(g10);
                    } else {
                        int a10 = org.bouncycastle.jcajce.provider.asymmetric.util.n.a(this.f98854c);
                        int i11 = this.f98854c;
                        if (i11 == 1024) {
                            nVar = new org.bouncycastle.crypto.generators.n();
                            if (p.d("org.bouncycastle.dsa.FIPS186-2for1024bits")) {
                                i10 = this.f98854c;
                                secureRandom = this.f98855d;
                            } else {
                                nVar.l(new y(1024, 160, a10, this.f98855d));
                                w wVar = new w(this.f98855d, nVar.d());
                                this.f98852a = wVar;
                                f98850f.put(g10, wVar);
                            }
                        } else if (i11 > 1024) {
                            y yVar = new y(i11, 256, a10, this.f98855d);
                            nVar = new org.bouncycastle.crypto.generators.n(new e0());
                            nVar.l(yVar);
                            w wVar2 = new w(this.f98855d, nVar.d());
                            this.f98852a = wVar2;
                            f98850f.put(g10, wVar2);
                        } else {
                            nVar = new org.bouncycastle.crypto.generators.n();
                            i10 = this.f98854c;
                            secureRandom = this.f98855d;
                        }
                        nVar.k(i10, a10, secureRandom);
                        w wVar22 = new w(this.f98855d, nVar.d());
                        this.f98852a = wVar22;
                        f98850f.put(g10, wVar22);
                    }
                }
            }
            this.f98853b.a(this.f98852a);
            this.f98856e = true;
        }
        c b10 = this.f98853b.b();
        return new KeyPair(new BCDSAPublicKey((b0) b10.b()), new BCDSAPrivateKey((a0) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        boolean z10;
        if (i10 < 512 || i10 > 4096 || ((i10 < 1024 && i10 % 64 != 0) || (i10 >= 1024 && i10 % 1024 != 0))) {
            throw new InvalidParameterException("strength must be from 512 - 4096 and a multiple of 1024 above 1024");
        }
        DSAParameterSpec b10 = BouncyCastleProvider.CONFIGURATION.b(i10);
        if (b10 != null) {
            w wVar = new w(secureRandom, new z(b10.getP(), b10.getQ(), b10.getG()));
            this.f98852a = wVar;
            this.f98853b.a(wVar);
            z10 = true;
        } else {
            this.f98854c = i10;
            this.f98855d = secureRandom;
            z10 = false;
        }
        this.f98856e = z10;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof DSAParameterSpec) {
            DSAParameterSpec dSAParameterSpec = (DSAParameterSpec) algorithmParameterSpec;
            w wVar = new w(secureRandom, new z(dSAParameterSpec.getP(), dSAParameterSpec.getQ(), dSAParameterSpec.getG()));
            this.f98852a = wVar;
            this.f98853b.a(wVar);
            this.f98856e = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a DSAParameterSpec");
    }
}
