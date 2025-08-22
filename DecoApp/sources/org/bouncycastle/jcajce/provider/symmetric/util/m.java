package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.k;
import org.bouncycastle.jcajce.provider.symmetric.util.l;

public class m extends f implements l {

    /* renamed from: c  reason: collision with root package name */
    private boolean f99406c;

    /* renamed from: d  reason: collision with root package name */
    private int f99407d;

    /* renamed from: e  reason: collision with root package name */
    private int f99408e;

    /* renamed from: f  reason: collision with root package name */
    private int f99409f;

    /* renamed from: g  reason: collision with root package name */
    private int f99410g;

    public m(String str, y yVar, boolean z10, int i10, int i11, int i12, int i13) {
        super(str, yVar);
        this.f99406c = z10;
        this.f99407d = i10;
        this.f99408e = i11;
        this.f99409f = i12;
        this.f99410g = i13;
    }

    /* access modifiers changed from: protected */
    public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PBEKeySpec) {
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            if (pBEKeySpec.getSalt() == null) {
                return new BCPBEKey(this.f99366a, this.f99367b, this.f99407d, this.f99408e, this.f99409f, this.f99410g, pBEKeySpec, (k) null);
            }
            return new BCPBEKey(this.f99366a, this.f99367b, this.f99407d, this.f99408e, this.f99409f, this.f99410g, pBEKeySpec, this.f99406c ? l.a.f(pBEKeySpec, this.f99407d, this.f99408e, this.f99409f, this.f99410g) : l.a.d(pBEKeySpec, this.f99407d, this.f99408e, this.f99409f));
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
