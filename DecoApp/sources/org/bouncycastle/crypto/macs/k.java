package org.bouncycastle.crypto.macs;

import java.util.Hashtable;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.j;
import org.bouncycastle.util.m;

public class k implements a0 {

    /* renamed from: h  reason: collision with root package name */
    private static final byte f50555h = 54;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f50556i = 92;

    /* renamed from: j  reason: collision with root package name */
    private static Hashtable f50557j;

    /* renamed from: a  reason: collision with root package name */
    private s f50558a;

    /* renamed from: b  reason: collision with root package name */
    private int f50559b;

    /* renamed from: c  reason: collision with root package name */
    private int f50560c;

    /* renamed from: d  reason: collision with root package name */
    private m f50561d;

    /* renamed from: e  reason: collision with root package name */
    private m f50562e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50563f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50564g;

    static {
        Hashtable hashtable = new Hashtable();
        f50557j = hashtable;
        hashtable.put("GOST3411", j.g(32));
        f50557j.put(f.f94466a, j.g(16));
        f50557j.put("MD4", j.g(64));
        f50557j.put("MD5", j.g(64));
        f50557j.put("RIPEMD128", j.g(64));
        f50557j.put("RIPEMD160", j.g(64));
        f50557j.put("SHA-1", j.g(64));
        f50557j.put("SHA-224", j.g(64));
        f50557j.put("SHA-256", j.g(64));
        f50557j.put("SHA-384", j.g(128));
        f50557j.put("SHA-512", j.g(128));
        f50557j.put("Tiger", j.g(64));
        f50557j.put("Whirlpool", j.g(64));
    }

    public k(s sVar) {
        this(sVar, d(sVar));
    }

    private k(s sVar, int i10) {
        this.f50558a = sVar;
        int e10 = sVar.e();
        this.f50559b = e10;
        this.f50560c = i10;
        this.f50563f = new byte[i10];
        this.f50564g = new byte[(i10 + e10)];
    }

    private static int d(s sVar) {
        if (sVar instanceof v) {
            return ((v) sVar).h();
        }
        Integer num = (Integer) f50557j.get(sVar.b());
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("unknown digest passed: " + sVar.b());
    }

    private static void f(byte[] bArr, int i10, byte b10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) (bArr[i11] ^ b10);
        }
    }

    public void a(org.bouncycastle.crypto.k kVar) {
        byte[] bArr;
        this.f50558a.reset();
        byte[] a10 = ((n1) kVar).a();
        int length = a10.length;
        if (length > this.f50560c) {
            this.f50558a.update(a10, 0, length);
            this.f50558a.doFinal(this.f50563f, 0);
            length = this.f50559b;
        } else {
            System.arraycopy(a10, 0, this.f50563f, 0, length);
        }
        while (true) {
            bArr = this.f50563f;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.f50564g, 0, this.f50560c);
        f(this.f50563f, this.f50560c, f50555h);
        f(this.f50564g, this.f50560c, f50556i);
        s sVar = this.f50558a;
        if (sVar instanceof m) {
            m copy = ((m) sVar).copy();
            this.f50562e = copy;
            ((s) copy).update(this.f50564g, 0, this.f50560c);
        }
        s sVar2 = this.f50558a;
        byte[] bArr2 = this.f50563f;
        sVar2.update(bArr2, 0, bArr2.length);
        s sVar3 = this.f50558a;
        if (sVar3 instanceof m) {
            this.f50561d = ((m) sVar3).copy();
        }
    }

    public String b() {
        return this.f50558a.b() + "/HMAC";
    }

    public int c() {
        return this.f50559b;
    }

    public int doFinal(byte[] bArr, int i10) {
        this.f50558a.doFinal(this.f50564g, this.f50560c);
        m mVar = this.f50562e;
        if (mVar != null) {
            ((m) this.f50558a).i(mVar);
            s sVar = this.f50558a;
            sVar.update(this.f50564g, this.f50560c, sVar.e());
        } else {
            s sVar2 = this.f50558a;
            byte[] bArr2 = this.f50564g;
            sVar2.update(bArr2, 0, bArr2.length);
        }
        int doFinal = this.f50558a.doFinal(bArr, i10);
        int i11 = this.f50560c;
        while (true) {
            byte[] bArr3 = this.f50564g;
            if (i11 >= bArr3.length) {
                break;
            }
            bArr3[i11] = 0;
            i11++;
        }
        m mVar2 = this.f50561d;
        if (mVar2 != null) {
            ((m) this.f50558a).i(mVar2);
        } else {
            s sVar3 = this.f50558a;
            byte[] bArr4 = this.f50563f;
            sVar3.update(bArr4, 0, bArr4.length);
        }
        return doFinal;
    }

    public s e() {
        return this.f50558a;
    }

    public void reset() {
        this.f50558a.reset();
        s sVar = this.f50558a;
        byte[] bArr = this.f50563f;
        sVar.update(bArr, 0, bArr.length);
    }

    public void update(byte b10) {
        this.f50558a.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f50558a.update(bArr, i10, i11);
    }
}
