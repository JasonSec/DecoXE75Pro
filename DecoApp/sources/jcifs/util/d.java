package jcifs.util;

import java.security.MessageDigest;

class d extends MessageDigest implements Cloneable {

    /* renamed from: d  reason: collision with root package name */
    private static final int f92139d = 64;

    /* renamed from: e  reason: collision with root package name */
    private static final byte f92140e = 54;

    /* renamed from: f  reason: collision with root package name */
    private static final byte f92141f = 92;

    /* renamed from: a  reason: collision with root package name */
    private MessageDigest f92142a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f92143b = new byte[64];

    /* renamed from: c  reason: collision with root package name */
    private byte[] f92144c = new byte[64];

    private d(d dVar) throws CloneNotSupportedException {
        super("HMACT64");
        this.f92143b = dVar.f92143b;
        this.f92144c = dVar.f92144c;
        this.f92142a = (MessageDigest) dVar.f92142a.clone();
    }

    public d(byte[] bArr) {
        super("HMACT64");
        int min = Math.min(bArr.length, 64);
        for (int i10 = 0; i10 < min; i10++) {
            this.f92143b[i10] = (byte) (54 ^ bArr[i10]);
            this.f92144c[i10] = (byte) (92 ^ bArr[i10]);
        }
        while (min < 64) {
            this.f92143b[min] = f92140e;
            this.f92144c[min] = f92141f;
            min++;
        }
        this.f92142a = b.f();
        engineReset();
    }

    public Object clone() {
        try {
            return new d(this);
        } catch (CloneNotSupportedException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public int engineDigest(byte[] bArr, int i10, int i11) {
        byte[] digest = this.f92142a.digest();
        this.f92142a.update(this.f92144c);
        this.f92142a.update(digest);
        try {
            return this.f92142a.digest(bArr, i10, i11);
        } catch (Exception unused) {
            throw new IllegalStateException();
        }
    }

    /* access modifiers changed from: protected */
    public byte[] engineDigest() {
        byte[] digest = this.f92142a.digest();
        this.f92142a.update(this.f92144c);
        return this.f92142a.digest(digest);
    }

    /* access modifiers changed from: protected */
    public int engineGetDigestLength() {
        return this.f92142a.getDigestLength();
    }

    /* access modifiers changed from: protected */
    public void engineReset() {
        this.f92142a.reset();
        this.f92142a.update(this.f92143b);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) {
        this.f92142a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) {
        this.f92142a.update(bArr, i10, i11);
    }
}
