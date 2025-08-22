package org.bouncycastle.pqc.jcajce.provider.lms;

import cp.a;
import cp.b;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.lms.LMOtsParameters;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters;
import org.bouncycastle.pqc.crypto.lms.e;
import org.bouncycastle.pqc.crypto.lms.f;
import org.bouncycastle.pqc.crypto.lms.g;
import org.bouncycastle.pqc.crypto.lms.q;
import org.bouncycastle.pqc.crypto.lms.r;
import org.bouncycastle.pqc.crypto.lms.s;
import org.bouncycastle.pqc.crypto.lms.t;
import org.bouncycastle.pqc.crypto.lms.u;
import org.bouncycastle.pqc.crypto.lms.v;

public class c extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    private y f102117a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.y f102118b;

    /* renamed from: c  reason: collision with root package name */
    private d f102119c = new r();

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f102120d = n.f();

    /* renamed from: e  reason: collision with root package name */
    private boolean f102121e = false;

    public c() {
        super("LMS");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102121e) {
            q qVar = new q(new t(LMSigParameters.f101437f, LMOtsParameters.f101425j), this.f102120d);
            this.f102117a = qVar;
            this.f102119c.a(qVar);
            this.f102121e = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102119c.b();
        return this.f102119c instanceof r ? new KeyPair(new BCLMSPublicKey((s) (v) b10.b()), new BCLMSPrivateKey((s) (u) b10.a())) : new KeyPair(new BCLMSPublicKey((s) (g) b10.b()), new BCLMSPrivateKey((s) (f) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        d eVar;
        if (algorithmParameterSpec instanceof cp.c) {
            cp.c cVar = (cp.c) algorithmParameterSpec;
            this.f102117a = new q(new t(cVar.b(), cVar.a()), secureRandom);
            eVar = new r();
        } else {
            int i10 = 0;
            if (algorithmParameterSpec instanceof a) {
                cp.c[] a10 = ((a) algorithmParameterSpec).a();
                t[] tVarArr = new t[a10.length];
                while (i10 != a10.length) {
                    tVarArr[i10] = new t(a10[i10].b(), a10[i10].a());
                    i10++;
                }
                this.f102117a = new org.bouncycastle.pqc.crypto.lms.d(tVarArr, secureRandom);
                eVar = new e();
            } else if (algorithmParameterSpec instanceof cp.d) {
                cp.d dVar = (cp.d) algorithmParameterSpec;
                this.f102117a = new q(new t(dVar.b(), dVar.a()), secureRandom);
                eVar = new r();
            } else if (algorithmParameterSpec instanceof b) {
                cp.d[] a11 = ((b) algorithmParameterSpec).a();
                t[] tVarArr2 = new t[a11.length];
                while (i10 != a11.length) {
                    tVarArr2[i10] = new t(a11[i10].b(), a11[i10].a());
                    i10++;
                }
                this.f102117a = new org.bouncycastle.pqc.crypto.lms.d(tVarArr2, secureRandom);
                eVar = new e();
            } else {
                throw new InvalidAlgorithmParameterException("parameter object not a LMSParameterSpec/LMSHSSParameterSpec");
            }
        }
        this.f102119c = eVar;
        eVar.a(this.f102117a);
        this.f102121e = true;
    }
}
