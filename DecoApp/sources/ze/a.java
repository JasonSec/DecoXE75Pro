package ze;

public class a {

    /* renamed from: c  reason: collision with root package name */
    public static final short f68442c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final byte f68443d = 1;

    /* renamed from: a  reason: collision with root package name */
    private byte f68444a;

    /* renamed from: b  reason: collision with root package name */
    private byte f68445b;

    public a(byte b10, byte b11) {
        this.f68444a = b10;
        this.f68445b = b11;
    }

    public a(byte[] bArr) {
        this.f68444a = bArr[0];
        this.f68445b = bArr[1];
    }

    public byte a() {
        return this.f68444a;
    }

    public byte b() {
        return this.f68445b;
    }

    public byte[] c() {
        return new byte[]{this.f68444a, this.f68445b};
    }

    public void d(byte b10) {
        this.f68444a = b10;
    }

    public void e(byte b10) {
        this.f68445b = b10;
    }
}
