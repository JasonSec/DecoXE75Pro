package ze;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private a f68446a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f68447b;

    public b(a aVar, byte[] bArr) {
        this.f68446a = aVar;
        this.f68447b = bArr;
    }

    public b(byte[] bArr) {
        this.f68446a = new a(bArr[0], bArr[1]);
        byte[] bArr2 = new byte[(bArr.length - 2)];
        this.f68447b = bArr2;
        System.arraycopy(bArr, 2, bArr2, 0, bArr.length - 2);
    }

    public a a() {
        return this.f68446a;
    }

    public byte[] b() {
        return this.f68447b;
    }

    public byte[] c() {
        byte[] c10 = this.f68446a.c();
        byte[] bArr = this.f68447b;
        if (bArr == null || bArr.length <= 0) {
            return c10;
        }
        byte[] bArr2 = new byte[(c10.length + bArr.length)];
        System.arraycopy(c10, 0, bArr2, 0, c10.length);
        byte[] bArr3 = this.f68447b;
        System.arraycopy(bArr3, 0, bArr2, c10.length, bArr3.length);
        return bArr2;
    }

    public void d(a aVar) {
        this.f68446a = aVar;
    }

    public void e(byte[] bArr) {
        this.f68447b = bArr;
    }
}
