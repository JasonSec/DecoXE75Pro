package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;

public class n implements s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f101483a;

    /* renamed from: b  reason: collision with root package name */
    private final j f101484b;

    /* renamed from: c  reason: collision with root package name */
    private final LMSigParameters f101485c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[][] f101486d;

    /* renamed from: e  reason: collision with root package name */
    private final k f101487e;

    /* renamed from: f  reason: collision with root package name */
    private final Object f101488f;

    /* renamed from: g  reason: collision with root package name */
    private x[] f101489g;

    /* renamed from: h  reason: collision with root package name */
    private volatile s f101490h;

    public n(j jVar, LMSigParameters lMSigParameters, s sVar, byte[] bArr, byte[][] bArr2) {
        this.f101484b = jVar;
        this.f101485c = lMSigParameters;
        this.f101490h = sVar;
        this.f101483a = bArr;
        this.f101486d = bArr2;
        this.f101487e = null;
        this.f101488f = null;
    }

    public n(k kVar, Object obj, s sVar) {
        this.f101487e = kVar;
        this.f101488f = obj;
        this.f101490h = sVar;
        this.f101483a = null;
        this.f101484b = null;
        this.f101485c = null;
        this.f101486d = null;
    }

    /* access modifiers changed from: package-private */
    public byte[] a() {
        return this.f101483a;
    }

    public String b() {
        return this.f101490h.b();
    }

    /* access modifiers changed from: package-private */
    public byte[][] c() {
        return this.f101486d;
    }

    /* access modifiers changed from: package-private */
    public j d() {
        return this.f101484b;
    }

    public int doFinal(byte[] bArr, int i10) {
        return this.f101490h.doFinal(bArr, i10);
    }

    public int e() {
        return this.f101490h.e();
    }

    public k i() {
        return this.f101487e;
    }

    /* access modifiers changed from: package-private */
    public byte[] j() {
        byte[] bArr = new byte[34];
        this.f101490h.doFinal(bArr, 0);
        this.f101490h = null;
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public LMSigParameters k() {
        return this.f101485c;
    }

    public Object l() {
        return this.f101488f;
    }

    /* access modifiers changed from: package-private */
    public x[] m() {
        return this.f101489g;
    }

    /* access modifiers changed from: package-private */
    public n n(x[] xVarArr) {
        this.f101489g = xVarArr;
        return this;
    }

    public void reset() {
        this.f101490h.reset();
    }

    public void update(byte b10) {
        this.f101490h.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f101490h.update(bArr, i10, i11);
    }
}
