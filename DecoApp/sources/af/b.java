package af;

public class b extends a {
    public static final byte A = 4;
    public static final byte B = 5;

    /* renamed from: r  reason: collision with root package name */
    public static final short f53546r = 12;

    /* renamed from: s  reason: collision with root package name */
    public static final int f53547s = 1516993677;

    /* renamed from: t  reason: collision with root package name */
    public static final byte f53548t = 0;

    /* renamed from: u  reason: collision with root package name */
    public static final byte f53549u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final byte f53550v = 2;

    /* renamed from: w  reason: collision with root package name */
    public static final byte f53551w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final byte f53552x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final byte f53553y = 2;

    /* renamed from: z  reason: collision with root package name */
    public static final byte f53554z = 3;

    /* renamed from: m  reason: collision with root package name */
    private short f53555m;

    /* renamed from: n  reason: collision with root package name */
    private byte f53556n;

    /* renamed from: o  reason: collision with root package name */
    private byte f53557o;

    /* renamed from: p  reason: collision with root package name */
    private int f53558p;

    /* renamed from: q  reason: collision with root package name */
    private int f53559q;

    public b(byte b10, byte b11, byte b12, byte b13, short s10, byte b14, byte b15, int i10, int i11) {
        super(b10, b11, b12, b13);
        this.f53555m = s10;
        this.f53556n = b14;
        this.f53557o = b15;
        this.f53558p = i10;
        this.f53559q = i11;
    }

    public b(byte b10, byte b11, byte b12, byte b13, byte[] bArr) {
        super(b10, b11, b12, b13);
        this.f53555m = com.tplink.tmp.util.b.d(bArr, 0);
        this.f53556n = bArr[2];
        this.f53557o = bArr[3];
        this.f53558p = com.tplink.tmp.util.b.c(bArr, 4);
        this.f53559q = com.tplink.tmp.util.b.c(bArr, 8);
    }

    public byte[] e() {
        byte[] bArr = new byte[16];
        System.arraycopy(super.e(), 0, bArr, 0, 4);
        System.arraycopy(com.tplink.tmp.util.b.b(this.f53555m), 0, bArr, 4, 2);
        bArr[6] = this.f53556n;
        bArr[7] = this.f53557o;
        System.arraycopy(com.tplink.tmp.util.b.a(this.f53558p), 0, bArr, 8, 4);
        System.arraycopy(com.tplink.tmp.util.b.a(this.f53559q), 0, bArr, 12, 4);
        return bArr;
    }

    public int j() {
        return this.f53559q;
    }

    public byte k() {
        return this.f53557o;
    }

    public byte l() {
        return this.f53556n;
    }

    public short m() {
        return this.f53555m;
    }

    public int n() {
        return this.f53558p;
    }

    public void o(int i10) {
        this.f53559q = i10;
    }

    public void p(byte b10) {
        this.f53557o = b10;
    }

    public void q(byte b10) {
        this.f53556n = b10;
    }

    public void r(short s10) {
        this.f53555m = s10;
    }

    public void s(int i10) {
        this.f53558p = i10;
    }
}
