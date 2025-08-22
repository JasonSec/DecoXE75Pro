package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.z;

public class j implements AlgorithmParameterSpec {

    /* renamed from: c  reason: collision with root package name */
    private static Map f99466c;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f99467a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f99468b;

    static {
        HashMap hashMap = new HashMap();
        f99466c = hashMap;
        hashMap.put(a.f96030h, "E-A");
        f99466c.put(a.f96031i, "E-B");
        f99466c.put(a.f96032j, "E-C");
        f99466c.put(a.f96033k, "E-D");
        f99466c.put(vn.a.f98451t, "Param-Z");
    }

    public j(String str) {
        this.f99467a = null;
        this.f99468b = null;
        this.f99468b = z.i(str);
    }

    public j(String str, byte[] bArr) {
        this(str);
        byte[] bArr2 = new byte[bArr.length];
        this.f99467a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public j(y yVar, byte[] bArr) {
        this(b(yVar));
        this.f99467a = org.bouncycastle.util.a.p(bArr);
    }

    public j(byte[] bArr) {
        this.f99467a = null;
        this.f99468b = null;
        byte[] bArr2 = new byte[bArr.length];
        this.f99468b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public j(byte[] bArr, byte[] bArr2) {
        this(bArr);
        byte[] bArr3 = new byte[bArr2.length];
        this.f99467a = bArr3;
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
    }

    private static String b(y yVar) {
        String str = (String) f99466c.get(yVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unknown OID: " + yVar);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f99467a);
    }

    public byte[] c() {
        return org.bouncycastle.util.a.p(this.f99468b);
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f99468b);
    }
}
