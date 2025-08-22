package org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.n;
import org.bouncycastle.pqc.crypto.qtesla.c;
import org.bouncycastle.pqc.crypto.qtesla.d;
import org.bouncycastle.pqc.crypto.qtesla.e;
import org.bouncycastle.pqc.crypto.qtesla.f;
import org.bouncycastle.pqc.crypto.qtesla.g;
import org.bouncycastle.util.j;

public class b extends KeyPairGenerator {

    /* renamed from: e  reason: collision with root package name */
    private static final Map f102148e;

    /* renamed from: a  reason: collision with root package name */
    private c f102149a;

    /* renamed from: b  reason: collision with root package name */
    private d f102150b = new d();

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102151c = n.f();

    /* renamed from: d  reason: collision with root package name */
    private boolean f102152d = false;

    static {
        HashMap hashMap = new HashMap();
        f102148e = hashMap;
        hashMap.put(g.a(5), j.g(5));
        hashMap.put(g.a(6), j.g(6));
    }

    public b() {
        super("qTESLA");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102152d) {
            c cVar = new c(6, this.f102151c);
            this.f102149a = cVar;
            this.f102150b.a(cVar);
            this.f102152d = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102150b.b();
        return new KeyPair(new BCqTESLAPublicKey((f) b10.b()), new BCqTESLAPrivateKey((e) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof cp.g) {
            c cVar = new c(((Integer) f102148e.get(((cp.g) algorithmParameterSpec).a())).intValue(), secureRandom);
            this.f102149a = cVar;
            this.f102150b.a(cVar);
            this.f102152d = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a QTESLAParameterSpec");
    }
}
