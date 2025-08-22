package af;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private a f53560a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f53561b;

    public c() {
    }

    public c(a aVar) {
        this.f53560a = aVar;
    }

    public c(a aVar, byte[] bArr) {
        this.f53560a = aVar;
        this.f53561b = bArr;
    }

    public byte[] a() {
        return this.f53561b;
    }

    public a b() {
        return this.f53560a;
    }

    public short c() {
        byte[] bArr = this.f53561b;
        return (short) (bArr == null ? 0 : bArr.length);
    }

    public boolean d() {
        a aVar = this.f53560a;
        return !(aVar instanceof b) && this.f53561b == null && aVar != null && aVar.a() == 5;
    }

    public byte[] e() {
        a aVar = this.f53560a;
        byte[] e10 = aVar == null ? new byte[4] : aVar.e();
        byte[] bArr = this.f53561b;
        if (bArr == null || bArr.length <= 0) {
            return e10;
        }
        byte[] bArr2 = new byte[(e10.length + bArr.length)];
        System.arraycopy(e10, 0, bArr2, 0, e10.length);
        byte[] bArr3 = this.f53561b;
        System.arraycopy(bArr3, 0, bArr2, e10.length, bArr3.length);
        return bArr2;
    }

    public void f(byte[] bArr) {
        this.f53561b = bArr;
    }

    public void g(a aVar) {
        this.f53560a = aVar;
    }
}
