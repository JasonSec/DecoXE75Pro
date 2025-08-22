package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.e;
import androidx.constraintlayout.core.motion.utils.i;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

public abstract class t {

    /* renamed from: k  reason: collision with root package name */
    private static final String f6075k = "SplineSet";

    /* renamed from: l  reason: collision with root package name */
    protected static final int f6076l = 0;

    /* renamed from: m  reason: collision with root package name */
    protected static final int f6077m = 1;

    /* renamed from: n  reason: collision with root package name */
    protected static final int f6078n = 2;

    /* renamed from: o  reason: collision with root package name */
    protected static float f6079o = 6.2831855f;

    /* renamed from: a  reason: collision with root package name */
    protected b f6080a;

    /* renamed from: b  reason: collision with root package name */
    protected int f6081b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f6082c = new int[10];

    /* renamed from: d  reason: collision with root package name */
    protected float[][] f6083d = ((float[][]) Array.newInstance(Float.TYPE, new int[]{10, 3}));

    /* renamed from: e  reason: collision with root package name */
    protected int f6084e;

    /* renamed from: f  reason: collision with root package name */
    protected String f6085f;

    /* renamed from: g  reason: collision with root package name */
    protected float[] f6086g = new float[3];

    /* renamed from: h  reason: collision with root package name */
    protected boolean f6087h = false;

    /* renamed from: i  reason: collision with root package name */
    protected long f6088i;

    /* renamed from: j  reason: collision with root package name */
    protected float f6089j = Float.NaN;

    public static class a extends t {

        /* renamed from: p  reason: collision with root package name */
        String f6090p;

        /* renamed from: q  reason: collision with root package name */
        i.a f6091q;

        /* renamed from: r  reason: collision with root package name */
        i.c f6092r = new i.c();

        /* renamed from: s  reason: collision with root package name */
        float[] f6093s;

        /* renamed from: t  reason: collision with root package name */
        float[] f6094t;

        public a(String str, i.a aVar) {
            this.f6090p = str.split(AppInfo.f17638o)[1];
            this.f6091q = aVar;
        }

        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void f(int i10) {
            int f10 = this.f6091q.f();
            int h10 = this.f6091q.g(0).h();
            double[] dArr = new double[f10];
            int i11 = h10 + 2;
            this.f6093s = new float[i11];
            this.f6094t = new float[h10];
            int[] iArr = new int[2];
            iArr[1] = i11;
            iArr[0] = f10;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i12 = 0; i12 < f10; i12++) {
                int d10 = this.f6091q.d(i12);
                CustomAttribute g10 = this.f6091q.g(i12);
                float[] g11 = this.f6092r.g(i12);
                dArr[i12] = ((double) d10) * 0.01d;
                g10.e(this.f6093s);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f6093s;
                    if (i13 >= fArr.length) {
                        break;
                    }
                    dArr2[i12][i13] = (double) fArr[i13];
                    i13++;
                }
                double[] dArr3 = dArr2[i12];
                dArr3[h10] = (double) g11[0];
                dArr3[h10 + 1] = (double) g11[1];
            }
            this.f6080a = b.a(i10, dArr, dArr2);
        }

        public void g(int i10, CustomAttribute customAttribute, float f10, int i11, float f11) {
            this.f6091q.a(i10, customAttribute);
            this.f6092r.a(i10, new float[]{f10, f11});
            this.f6081b = Math.max(this.f6081b, i11);
        }

        public boolean h(e eVar, float f10, long j10, g gVar) {
            e eVar2 = eVar;
            long j11 = j10;
            this.f6080a.e((double) f10, this.f6093s);
            float[] fArr = this.f6093s;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j12 = j11 - this.f6088i;
            if (Float.isNaN(this.f6089j)) {
                float a10 = gVar.a(eVar2, this.f6090p, 0);
                this.f6089j = a10;
                if (Float.isNaN(a10)) {
                    this.f6089j = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.f6089j) + ((((double) j12) * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.f6089j = f13;
            this.f6088i = j11;
            float a11 = a(f13);
            this.f6087h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f6094t;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f6087h;
                float f14 = this.f6093s[i10];
                this.f6087h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * a11) + f12;
                i10++;
            }
            eVar2.L(this.f6091q.g(0), this.f6094t);
            if (f11 != 0.0f) {
                this.f6087h = true;
            }
            return this.f6087h;
        }
    }

    public static class b extends t {

        /* renamed from: p  reason: collision with root package name */
        String f6095p;

        /* renamed from: q  reason: collision with root package name */
        i.b f6096q;

        /* renamed from: r  reason: collision with root package name */
        i.c f6097r = new i.c();

        /* renamed from: s  reason: collision with root package name */
        float[] f6098s;

        /* renamed from: t  reason: collision with root package name */
        float[] f6099t;

        public b(String str, i.b bVar) {
            this.f6095p = str.split(AppInfo.f17638o)[1];
            this.f6096q = bVar;
        }

        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void f(int i10) {
            int f10 = this.f6096q.f();
            int r10 = this.f6096q.g(0).r();
            double[] dArr = new double[f10];
            int i11 = r10 + 2;
            this.f6098s = new float[i11];
            this.f6099t = new float[r10];
            int[] iArr = new int[2];
            iArr[1] = i11;
            iArr[0] = f10;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i12 = 0; i12 < f10; i12++) {
                int d10 = this.f6096q.d(i12);
                androidx.constraintlayout.core.motion.a g10 = this.f6096q.g(i12);
                float[] g11 = this.f6097r.g(i12);
                dArr[i12] = ((double) d10) * 0.01d;
                g10.o(this.f6098s);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f6098s;
                    if (i13 >= fArr.length) {
                        break;
                    }
                    dArr2[i12][i13] = (double) fArr[i13];
                    i13++;
                }
                double[] dArr3 = dArr2[i12];
                dArr3[r10] = (double) g11[0];
                dArr3[r10 + 1] = (double) g11[1];
            }
            this.f6080a = b.a(i10, dArr, dArr2);
        }

        public void g(int i10, androidx.constraintlayout.core.motion.a aVar, float f10, int i11, float f11) {
            this.f6096q.a(i10, aVar);
            this.f6097r.a(i10, new float[]{f10, f11});
            this.f6081b = Math.max(this.f6081b, i11);
        }

        public boolean h(e eVar, float f10, long j10, g gVar) {
            e eVar2 = eVar;
            long j11 = j10;
            this.f6080a.e((double) f10, this.f6098s);
            float[] fArr = this.f6098s;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j12 = j11 - this.f6088i;
            if (Float.isNaN(this.f6089j)) {
                float a10 = gVar.a(eVar2, this.f6095p, 0);
                this.f6089j = a10;
                if (Float.isNaN(a10)) {
                    this.f6089j = 0.0f;
                }
            }
            float f13 = (float) ((((double) this.f6089j) + ((((double) j12) * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.f6089j = f13;
            this.f6088i = j11;
            float a11 = a(f13);
            this.f6087h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f6099t;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f6087h;
                float f14 = this.f6098s[i10];
                this.f6087h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * a11) + f12;
                i10++;
            }
            this.f6096q.g(0).w(eVar2, this.f6099t);
            if (f11 != 0.0f) {
                this.f6087h = true;
            }
            return this.f6087h;
        }
    }

    protected static class c {
        protected c() {
        }

        static void a(int[] iArr, float[][] fArr, int i10, int i11) {
            int[] iArr2 = new int[(iArr.length + 10)];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = i12 - 1;
                int i14 = iArr2[i13];
                i12 = i13 - 1;
                int i15 = iArr2[i12];
                if (i14 < i15) {
                    int b10 = b(iArr, fArr, i14, i15);
                    int i16 = i12 + 1;
                    iArr2[i12] = b10 - 1;
                    int i17 = i16 + 1;
                    iArr2[i16] = i14;
                    int i18 = i17 + 1;
                    iArr2[i17] = i15;
                    i12 = i18 + 1;
                    iArr2[i18] = b10 + 1;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, i13, i11);
            return i13;
        }

        private static void c(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float[] fArr2 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = fArr2;
        }
    }

    /* access modifiers changed from: protected */
    public float a(float f10) {
        float abs;
        switch (this.f6081b) {
            case 1:
                return Math.signum(f10 * f6079o);
            case 2:
                abs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos((double) (f10 * f6079o));
            case 6:
                float abs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin((double) (f10 * f6079o));
        }
        return 1.0f - abs;
    }

    public b b() {
        return this.f6080a;
    }

    public void c(int i10, float f10, float f11, int i11, float f12) {
        int[] iArr = this.f6082c;
        int i12 = this.f6084e;
        iArr[i12] = i10;
        float[] fArr = this.f6083d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f6081b = Math.max(this.f6081b, i11);
        this.f6084e++;
    }

    /* access modifiers changed from: protected */
    public void d(long j10) {
        this.f6088i = j10;
    }

    public void e(String str) {
        this.f6085f = str;
    }

    public void f(int i10) {
        int i11 = this.f6084e;
        if (i11 == 0) {
            System.err.println("Error no points added to " + this.f6085f);
            return;
        }
        c.a(this.f6082c, this.f6083d, 0, i11 - 1);
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f6082c;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] != iArr[i12 - 1]) {
                i13++;
            }
            i12++;
        }
        if (i13 == 0) {
            i13 = 1;
        }
        double[] dArr = new double[i13];
        int[] iArr2 = new int[2];
        iArr2[1] = 3;
        iArr2[0] = i13;
        double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr2);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f6084e; i15++) {
            if (i15 > 0) {
                int[] iArr3 = this.f6082c;
                if (iArr3[i15] == iArr3[i15 - 1]) {
                }
            }
            dArr[i14] = ((double) this.f6082c[i15]) * 0.01d;
            double[] dArr3 = dArr2[i14];
            float[] fArr = this.f6083d[i15];
            dArr3[0] = (double) fArr[0];
            dArr3[1] = (double) fArr[1];
            dArr3[2] = (double) fArr[2];
            i14++;
        }
        this.f6080a = b.a(i10, dArr, dArr2);
    }

    public String toString() {
        String str = this.f6085f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f6084e; i10++) {
            str = str + "[" + this.f6082c[i10] + " , " + decimalFormat.format(this.f6083d[i10]) + "] ";
        }
        return str;
    }
}
