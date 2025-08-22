package org.bouncycastle.pqc.jcajce.provider.xmss;

import cp.l;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.xmss.t;
import org.bouncycastle.pqc.crypto.xmss.u;
import org.bouncycastle.pqc.crypto.xmss.w;
import org.bouncycastle.pqc.crypto.xmss.x;

public class e extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    private t f102189a;

    /* renamed from: b  reason: collision with root package name */
    private u f102190b = new u();

    /* renamed from: c  reason: collision with root package name */
    private y f102191c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f102192d = n.f();

    /* renamed from: e  reason: collision with root package name */
    private boolean f102193e = false;

    public e() {
        super("XMSSMT");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102193e) {
            t tVar = new t(new w(10, 20, (s) new h0()), this.f102192d);
            this.f102189a = tVar;
            this.f102190b.a(tVar);
            this.f102193e = true;
        }
        c b10 = this.f102190b.b();
        return new KeyPair(new BCXMSSMTPublicKey(this.f102191c, (org.bouncycastle.pqc.crypto.xmss.y) b10.b()), new BCXMSSMTPrivateKey(this.f102191c, (x) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        t tVar;
        if (algorithmParameterSpec instanceof l) {
            l lVar = (l) algorithmParameterSpec;
            if (lVar.c().equals("SHA256")) {
                this.f102191c = d.f96586c;
                tVar = new t(new w(lVar.a(), lVar.b(), (s) new e0()), secureRandom);
            } else if (lVar.c().equals("SHA512")) {
                this.f102191c = d.f96590e;
                tVar = new t(new w(lVar.a(), lVar.b(), (s) new h0()), secureRandom);
            } else if (lVar.c().equals("SHAKE128")) {
                this.f102191c = d.f96606m;
                tVar = new t(new w(lVar.a(), lVar.b(), (s) new j0(128)), secureRandom);
            } else {
                if (lVar.c().equals("SHAKE256")) {
                    this.f102191c = d.f96608n;
                    tVar = new t(new w(lVar.a(), lVar.b(), (s) new j0(256)), secureRandom);
                }
                this.f102190b.a(this.f102189a);
                this.f102193e = true;
                return;
            }
            this.f102189a = tVar;
            this.f102190b.a(this.f102189a);
            this.f102193e = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a XMSSMTParameterSpec");
    }
}
