package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.a2;
import org.bouncycastle.crypto.params.j2;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.provider.symmetric.util.l;
import org.bouncycastle.jcajce.spec.a;
import org.bouncycastle.jcajce.spec.u;

public class e extends MacSpi implements l {

    /* renamed from: e  reason: collision with root package name */
    private static final Class f99361e = i.a(e.class, "javax.crypto.spec.GCMParameterSpec");

    /* renamed from: a  reason: collision with root package name */
    private a0 f99362a;

    /* renamed from: b  reason: collision with root package name */
    private int f99363b;

    /* renamed from: c  reason: collision with root package name */
    private int f99364c;

    /* renamed from: d  reason: collision with root package name */
    private int f99365d;

    protected e(a0 a0Var) {
        this.f99363b = 2;
        this.f99364c = 1;
        this.f99365d = 160;
        this.f99362a = a0Var;
    }

    protected e(a0 a0Var, int i10, int i11, int i12) {
        this.f99362a = a0Var;
        this.f99363b = i10;
        this.f99364c = i11;
        this.f99365d = i12;
    }

    private static Hashtable a(Map map) {
        Hashtable hashtable = new Hashtable();
        for (Object next : map.keySet()) {
            hashtable.put(next, map.get(next));
        }
        return hashtable;
    }

    /* access modifiers changed from: protected */
    public byte[] engineDoFinal() {
        byte[] bArr = new byte[engineGetMacLength()];
        this.f99362a.doFinal(bArr, 0);
        return bArr;
    }

    /* access modifiers changed from: protected */
    public int engineGetMacLength() {
        return this.f99362a.c();
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        k kVar;
        k kVar2;
        int i10;
        if (key != null) {
            if (key instanceof PKCS12Key) {
                try {
                    SecretKey secretKey = (SecretKey) key;
                    try {
                        PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                        if ((secretKey instanceof PBEKey) && pBEParameterSpec == null) {
                            PBEKey pBEKey = (PBEKey) secretKey;
                            pBEParameterSpec = new PBEParameterSpec(pBEKey.getSalt(), pBEKey.getIterationCount());
                        }
                        int i11 = 256;
                        if (this.f99362a.b().startsWith("GOST")) {
                            i10 = 6;
                        } else {
                            a0 a0Var = this.f99362a;
                            if (!(a0Var instanceof org.bouncycastle.crypto.macs.k) || a0Var.b().startsWith("SHA-1")) {
                                i10 = 1;
                            } else if (this.f99362a.b().startsWith("SHA-224")) {
                                i10 = 7;
                                i11 = p1.f96724s4;
                            } else if (this.f99362a.b().startsWith("SHA-256")) {
                                i10 = 4;
                            } else if (this.f99362a.b().startsWith("SHA-384")) {
                                i10 = 8;
                                i11 = 384;
                            } else if (this.f99362a.b().startsWith("SHA-512")) {
                                i10 = 9;
                                i11 = 512;
                            } else if (this.f99362a.b().startsWith("RIPEMD160")) {
                                i10 = 2;
                            } else {
                                throw new InvalidAlgorithmParameterException("no PKCS12 mapping for HMAC: " + this.f99362a.b());
                            }
                            i11 = 160;
                        }
                        kVar = l.a.c(secretKey, 2, i10, i11, pBEParameterSpec);
                    } catch (Exception unused) {
                        throw new InvalidAlgorithmParameterException("PKCS12 requires a PBEParameterSpec");
                    }
                } catch (Exception unused2) {
                    throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
                }
            } else if (key instanceof BCPBEKey) {
                BCPBEKey bCPBEKey = (BCPBEKey) key;
                if (bCPBEKey.getParam() != null) {
                    kVar = bCPBEKey.getParam();
                } else if (algorithmParameterSpec instanceof PBEParameterSpec) {
                    kVar = l.a.e(bCPBEKey, algorithmParameterSpec);
                } else {
                    throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
                }
            } else if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                kVar = new n1(key.getEncoded());
            } else {
                throw new InvalidAlgorithmParameterException("inappropriate parameter type: " + algorithmParameterSpec.getClass().getName());
            }
            n1 n1Var = kVar instanceof v1 ? (n1) ((v1) kVar).b() : (n1) kVar;
            if (algorithmParameterSpec instanceof a) {
                a aVar = (a) algorithmParameterSpec;
                kVar2 = new org.bouncycastle.crypto.params.a(n1Var, aVar.b(), aVar.c(), aVar.a());
            } else if (algorithmParameterSpec instanceof IvParameterSpec) {
                kVar2 = new v1(n1Var, ((IvParameterSpec) algorithmParameterSpec).getIV());
            } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
                RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
                kVar2 = new v1(new a2(n1Var.a(), rC2ParameterSpec.getEffectiveKeyBits()), rC2ParameterSpec.getIV());
            } else if (algorithmParameterSpec instanceof u) {
                kVar2 = new j2.b(a(((u) algorithmParameterSpec).e())).c(n1Var.a()).a();
            } else if (algorithmParameterSpec == null) {
                kVar2 = new n1(key.getEncoded());
            } else {
                Class cls = f99361e;
                if (cls == null || !cls.isAssignableFrom(algorithmParameterSpec.getClass())) {
                    kVar2 = kVar;
                    if (!(algorithmParameterSpec instanceof PBEParameterSpec)) {
                        throw new InvalidAlgorithmParameterException("unknown parameter type: " + algorithmParameterSpec.getClass().getName());
                    }
                } else {
                    kVar2 = j.a(n1Var, algorithmParameterSpec);
                }
            }
            try {
                this.f99362a.a(kVar2);
            } catch (Exception e10) {
                throw new InvalidAlgorithmParameterException("cannot initialize MAC: " + e10.getMessage());
            }
        } else {
            throw new InvalidKeyException("key is null");
        }
    }

    /* access modifiers changed from: protected */
    public void engineReset() {
        this.f99362a.reset();
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) {
        this.f99362a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) {
        this.f99362a.update(bArr, i10, i11);
    }
}
