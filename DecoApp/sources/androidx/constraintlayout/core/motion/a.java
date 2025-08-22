package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.v;

public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f5673g = "TransitionLayout";

    /* renamed from: a  reason: collision with root package name */
    String f5674a;

    /* renamed from: b  reason: collision with root package name */
    private int f5675b;

    /* renamed from: c  reason: collision with root package name */
    private int f5676c;

    /* renamed from: d  reason: collision with root package name */
    private float f5677d;

    /* renamed from: e  reason: collision with root package name */
    private String f5678e;

    /* renamed from: f  reason: collision with root package name */
    boolean f5679f;

    public a(a aVar) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = aVar.f5674a;
        this.f5675b = aVar.f5675b;
        this.f5676c = aVar.f5676c;
        this.f5677d = aVar.f5677d;
        this.f5678e = aVar.f5678e;
        this.f5679f = aVar.f5679f;
    }

    public a(a aVar, Object obj) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = aVar.f5674a;
        this.f5675b = aVar.f5675b;
        y(obj);
    }

    public a(String str, int i10) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = str;
        this.f5675b = i10;
    }

    public a(String str, int i10, float f10) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5678e = null;
        this.f5674a = str;
        this.f5675b = i10;
        this.f5677d = f10;
    }

    public a(String str, int i10, int i11) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = str;
        this.f5675b = i10;
        if (i10 == 901) {
            this.f5677d = (float) i11;
        } else {
            this.f5676c = i11;
        }
    }

    public a(String str, int i10, Object obj) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = str;
        this.f5675b = i10;
        y(obj);
    }

    public a(String str, int i10, String str2) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5674a = str;
        this.f5675b = i10;
        this.f5678e = str2;
    }

    public a(String str, int i10, boolean z10) {
        this.f5676c = Integer.MIN_VALUE;
        this.f5677d = Float.NaN;
        this.f5678e = null;
        this.f5674a = str;
        this.f5675b = i10;
        this.f5679f = z10;
    }

    private static int b(int i10) {
        int i11 = (i10 & (~(i10 >> 31))) - 255;
        return (i11 & (i11 >> 31)) + 255;
    }

    public static String c(int i10) {
        String str = "00000000" + Integer.toHexString(i10);
        return "#" + str.substring(str.length() - 8);
    }

    public static int p(float f10, float f11, float f12) {
        float f13 = f10 * 6.0f;
        int i10 = (int) f13;
        float f14 = f13 - ((float) i10);
        float f15 = f12 * 255.0f;
        int i11 = (int) (((1.0f - f11) * f15) + 0.5f);
        int i12 = (int) (((1.0f - (f14 * f11)) * f15) + 0.5f);
        int i13 = (int) (((1.0f - ((1.0f - f14) * f11)) * f15) + 0.5f);
        int i14 = (int) (f15 + 0.5f);
        if (i10 == 0) {
            return ((i14 << 16) + (i13 << 8) + i11) | -16777216;
        }
        if (i10 == 1) {
            return ((i12 << 16) + (i14 << 8) + i11) | -16777216;
        }
        if (i10 == 2) {
            return ((i11 << 16) + (i14 << 8) + i13) | -16777216;
        }
        if (i10 == 3) {
            return ((i11 << 16) + (i12 << 8) + i14) | -16777216;
        }
        if (i10 == 4) {
            return ((i13 << 16) + (i11 << 8) + i14) | -16777216;
        }
        if (i10 != 5) {
            return 0;
        }
        return ((i14 << 16) + (i11 << 8) + i12) | -16777216;
    }

    public static int s(float f10, float f11, float f12, float f13) {
        int b10 = b((int) (f10 * 255.0f));
        int b11 = b((int) (f11 * 255.0f));
        return (b10 << 16) | (b((int) (f13 * 255.0f)) << 24) | (b11 << 8) | b((int) (f12 * 255.0f));
    }

    public void a(e eVar) {
        int i10 = this.f5675b;
        switch (i10) {
            case 900:
            case v.b.f6160l /*902*/:
            case v.b.f6164p /*906*/:
                eVar.I(this.f5674a, i10, this.f5676c);
                return;
            case v.b.f6159k /*901*/:
            case v.b.f6163o /*905*/:
                eVar.H(this.f5674a, i10, this.f5677d);
                return;
            case v.b.f6161m /*903*/:
                eVar.J(this.f5674a, i10, this.f5678e);
                return;
            case v.b.f6162n /*904*/:
                eVar.K(this.f5674a, i10, this.f5679f);
                return;
            default:
                return;
        }
    }

    public a d() {
        return new a(this);
    }

    public boolean e(a aVar) {
        int i10;
        if (aVar == null || (i10 = this.f5675b) != aVar.f5675b) {
            return false;
        }
        switch (i10) {
            case 900:
            case v.b.f6164p /*906*/:
                return this.f5676c == aVar.f5676c;
            case v.b.f6159k /*901*/:
                return this.f5677d == aVar.f5677d;
            case v.b.f6160l /*902*/:
                return this.f5676c == aVar.f5676c;
            case v.b.f6161m /*903*/:
                return this.f5676c == aVar.f5676c;
            case v.b.f6162n /*904*/:
                return this.f5679f == aVar.f5679f;
            case v.b.f6163o /*905*/:
                return this.f5677d == aVar.f5677d;
            default:
                return false;
        }
    }

    public boolean f() {
        return this.f5679f;
    }

    public int g() {
        return this.f5676c;
    }

    public float h() {
        return this.f5677d;
    }

    public int i() {
        return this.f5676c;
    }

    public int j(float[] fArr) {
        int b10 = b((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
        int b11 = b((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
        return (b((int) (fArr[3] * 255.0f)) << 24) | (b10 << 16) | (b11 << 8) | b((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String k() {
        return this.f5674a;
    }

    public String l() {
        return this.f5678e;
    }

    public int m() {
        return this.f5675b;
    }

    public float n() {
        switch (this.f5675b) {
            case 900:
                return (float) this.f5676c;
            case v.b.f6159k /*901*/:
                return this.f5677d;
            case v.b.f6160l /*902*/:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case v.b.f6161m /*903*/:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f6162n /*904*/:
                return this.f5679f ? 1.0f : 0.0f;
            case v.b.f6163o /*905*/:
                return this.f5677d;
            default:
                return Float.NaN;
        }
    }

    public void o(float[] fArr) {
        switch (this.f5675b) {
            case 900:
                fArr[0] = (float) this.f5676c;
                return;
            case v.b.f6159k /*901*/:
                fArr[0] = this.f5677d;
                return;
            case v.b.f6160l /*902*/:
                int i10 = this.f5676c;
                float pow = (float) Math.pow((double) (((float) ((i10 >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i10 >> 8) & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((double) (((float) (i10 & 255)) / 255.0f), 2.2d);
                fArr[3] = ((float) ((i10 >> 24) & 255)) / 255.0f;
                return;
            case v.b.f6161m /*903*/:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f6162n /*904*/:
                fArr[0] = this.f5679f ? 1.0f : 0.0f;
                return;
            case v.b.f6163o /*905*/:
                fArr[0] = this.f5677d;
                return;
            default:
                return;
        }
    }

    public boolean q() {
        int i10 = this.f5675b;
        return (i10 == 903 || i10 == 904 || i10 == 906) ? false : true;
    }

    public int r() {
        return this.f5675b != 902 ? 1 : 4;
    }

    public void t(boolean z10) {
        this.f5679f = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0022, code lost:
        r1.append(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0029, code lost:
        return r1.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002f, code lost:
        r1.append(r0);
        r1.append(r2.f5677d);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f5674a
            r0.append(r1)
            r1 = 58
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r2.f5675b
            switch(r1) {
                case 900: goto L_0x006a;
                case 901: goto L_0x0064;
                case 902: goto L_0x0055;
                case 903: goto L_0x004a;
                case 904: goto L_0x0038;
                case 905: goto L_0x002a;
                default: goto L_0x0018;
            }
        L_0x0018:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "????"
        L_0x0022:
            r1.append(r0)
        L_0x0025:
            java.lang.String r0 = r1.toString()
            return r0
        L_0x002a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L_0x002f:
            r1.append(r0)
            float r0 = r2.f5677d
            r1.append(r0)
            goto L_0x0025
        L_0x0038:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            boolean r0 = r2.f5679f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.append(r0)
            goto L_0x0025
        L_0x004a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = r2.f5678e
            goto L_0x0022
        L_0x0055:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            int r0 = r2.f5676c
            java.lang.String r0 = c(r0)
            goto L_0x0022
        L_0x0064:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            goto L_0x002f
        L_0x006a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            int r0 = r2.f5676c
            r1.append(r0)
            goto L_0x0025
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.a.toString():java.lang.String");
    }

    public void u(float f10) {
        this.f5677d = f10;
    }

    public void v(int i10) {
        this.f5676c = i10;
    }

    public void w(e eVar, float[] fArr) {
        int i10 = this.f5675b;
        boolean z10 = true;
        switch (i10) {
            case 900:
                eVar.I(this.f5674a, i10, (int) fArr[0]);
                return;
            case v.b.f6159k /*901*/:
            case v.b.f6163o /*905*/:
                eVar.H(this.f5674a, i10, fArr[0]);
                return;
            case v.b.f6160l /*902*/:
                int b10 = b((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
                int b11 = b((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
                eVar.I(this.f5674a, this.f5675b, (b((int) (fArr[3] * 255.0f)) << 24) | (b10 << 16) | (b11 << 8) | b((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case v.b.f6161m /*903*/:
            case v.b.f6164p /*906*/:
                throw new RuntimeException("unable to interpolate " + this.f5674a);
            case v.b.f6162n /*904*/:
                String str = this.f5674a;
                if (fArr[0] <= 0.5f) {
                    z10 = false;
                }
                eVar.K(str, i10, z10);
                return;
            default:
                return;
        }
    }

    public void x(String str) {
        this.f5678e = str;
    }

    public void y(Object obj) {
        switch (this.f5675b) {
            case 900:
            case v.b.f6160l /*902*/:
            case v.b.f6164p /*906*/:
                this.f5676c = ((Integer) obj).intValue();
                return;
            case v.b.f6159k /*901*/:
            case v.b.f6163o /*905*/:
                this.f5677d = ((Float) obj).floatValue();
                return;
            case v.b.f6161m /*903*/:
                this.f5678e = (String) obj;
                return;
            case v.b.f6162n /*904*/:
                this.f5679f = ((Boolean) obj).booleanValue();
                return;
            default:
                return;
        }
    }

    public void z(float[] fArr) {
        int i10;
        boolean z10 = true;
        switch (this.f5675b) {
            case 900:
            case v.b.f6164p /*906*/:
                i10 = (int) fArr[0];
                break;
            case v.b.f6159k /*901*/:
            case v.b.f6163o /*905*/:
                this.f5677d = fArr[0];
                return;
            case v.b.f6160l /*902*/:
                i10 = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow((double) fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow((double) fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow((double) fArr[2], 0.5d)) * 255.0f) & 255);
                break;
            case v.b.f6161m /*903*/:
                throw new RuntimeException("Cannot interpolate String");
            case v.b.f6162n /*904*/:
                if (((double) fArr[0]) <= 0.5d) {
                    z10 = false;
                }
                this.f5679f = z10;
                return;
            default:
                return;
        }
        this.f5676c = i10;
    }
}
