package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.z;

public class k implements AlgorithmParameterSpec {

    /* renamed from: c  reason: collision with root package name */
    private static Map f99469c;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f99470a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f99471b;

    static {
        HashMap hashMap = new HashMap();
        f99469c = hashMap;
        hashMap.put(a.f96030h, "E-A");
        f99469c.put(a.f96031i, "E-B");
        f99469c.put(a.f96032j, "E-C");
        f99469c.put(a.f96033k, "E-D");
        f99469c.put(vn.a.f98451t, "Param-Z");
    }

    public k(String str) {
        this.f99470a = null;
        this.f99471b = null;
        this.f99471b = z.i(str);
    }

    public k(String str, byte[] bArr) {
        this(str);
        byte[] bArr2 = new byte[bArr.length];
        this.f99470a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public k(y yVar, byte[] bArr) {
        this(a(yVar));
        this.f99470a = org.bouncycastle.util.a.p(bArr);
    }

    public k(byte[] bArr) {
        this.f99470a = null;
        this.f99471b = null;
        byte[] bArr2 = new byte[bArr.length];
        this.f99471b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public k(byte[] bArr, byte[] bArr2) {
        this(bArr);
        byte[] bArr3 = new byte[bArr2.length];
        this.f99470a = bArr3;
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
    }

    private static String a(y yVar) {
        String str = (String) f99469c.get(yVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unknown OID: " + yVar);
    }

    public byte[] b() {
        return org.bouncycastle.util.a.p(this.f99471b);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.p(this.f99470a);
    }
}
