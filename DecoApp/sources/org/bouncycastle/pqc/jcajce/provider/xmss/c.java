package org.bouncycastle.pqc.jcajce.provider.xmss;

import cp.m;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.xmss.d0;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.pqc.crypto.xmss.p;
import org.bouncycastle.pqc.crypto.xmss.q;

public class c extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    private p f102184a;

    /* renamed from: b  reason: collision with root package name */
    private y f102185b;

    /* renamed from: c  reason: collision with root package name */
    private q f102186c = new q();

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f102187d = n.f();

    /* renamed from: e  reason: collision with root package name */
    private boolean f102188e = false;

    public c() {
        super("XMSS");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102188e) {
            p pVar = new p(new d0(10, (s) new h0()), this.f102187d);
            this.f102184a = pVar;
            this.f102186c.a(pVar);
            this.f102188e = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102186c.b();
        return new KeyPair(new BCXMSSPublicKey(this.f102185b, (f0) b10.b()), new BCXMSSPrivateKey(this.f102185b, (e0) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        p pVar;
        if (algorithmParameterSpec instanceof m) {
            m mVar = (m) algorithmParameterSpec;
            if (mVar.b().equals("SHA256")) {
                this.f102185b = d.f96586c;
                pVar = new p(new d0(mVar.a(), (s) new org.bouncycastle.crypto.digests.e0()), secureRandom);
            } else if (mVar.b().equals("SHA512")) {
                this.f102185b = d.f96590e;
                pVar = new p(new d0(mVar.a(), (s) new h0()), secureRandom);
            } else if (mVar.b().equals("SHAKE128")) {
                this.f102185b = d.f96606m;
                pVar = new p(new d0(mVar.a(), (s) new j0(128)), secureRandom);
            } else {
                if (mVar.b().equals("SHAKE256")) {
                    this.f102185b = d.f96608n;
                    pVar = new p(new d0(mVar.a(), (s) new j0(256)), secureRandom);
                }
                this.f102186c.a(this.f102184a);
                this.f102188e = true;
                return;
            }
            this.f102184a = pVar;
            this.f102186c.a(this.f102184a);
            this.f102188e = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a XMSSParameterSpec");
    }
}
