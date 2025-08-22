package af;

public class a {

    /* renamed from: e  reason: collision with root package name */
    public static final short f53534e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final byte f53535f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final byte f53536g = 2;

    /* renamed from: h  reason: collision with root package name */
    public static final byte f53537h = 3;

    /* renamed from: i  reason: collision with root package name */
    public static final byte f53538i = 4;

    /* renamed from: j  reason: collision with root package name */
    public static final byte f53539j = 5;

    /* renamed from: k  reason: collision with root package name */
    public static final byte f53540k = 6;

    /* renamed from: l  reason: collision with root package name */
    public static final byte f53541l = 0;

    /* renamed from: a  reason: collision with root package name */
    private byte f53542a;

    /* renamed from: b  reason: collision with root package name */
    private byte f53543b;

    /* renamed from: c  reason: collision with root package name */
    private byte f53544c;

    /* renamed from: d  reason: collision with root package name */
    private byte f53545d;

    public a(byte b10, byte b11, byte b12, byte b13) {
        this.f53542a = b10;
        this.f53543b = b11;
        this.f53544c = b12;
        this.f53545d = b13;
    }

    public a(byte[] bArr) {
        this.f53542a = bArr[0];
        this.f53543b = bArr[1];
        this.f53544c = bArr[2];
        this.f53545d = bArr[3];
    }

    public byte a() {
        return this.f53544c;
    }

    public byte b() {
        return this.f53542a;
    }

    public byte c() {
        return this.f53545d;
    }

    public byte d() {
        return this.f53543b;
    }

    public byte[] e() {
        return new byte[]{this.f53542a, this.f53543b, this.f53544c, this.f53545d};
    }

    public void f(byte b10) {
        this.f53544c = b10;
    }

    public void g(byte b10) {
        this.f53542a = b10;
    }

    public void h(byte b10) {
        this.f53545d = b10;
    }

    public void i(byte b10) {
        this.f53543b = b10;
    }
}
