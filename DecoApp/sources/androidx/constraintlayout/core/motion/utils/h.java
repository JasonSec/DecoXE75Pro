package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.v;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public abstract class h {

    /* renamed from: h  reason: collision with root package name */
    private static final String f5946h = "KeyCycleOscillator";

    /* renamed from: a  reason: collision with root package name */
    private b f5947a;

    /* renamed from: b  reason: collision with root package name */
    private c f5948b;

    /* renamed from: c  reason: collision with root package name */
    private String f5949c;

    /* renamed from: d  reason: collision with root package name */
    private int f5950d = 0;

    /* renamed from: e  reason: collision with root package name */
    private String f5951e = null;

    /* renamed from: f  reason: collision with root package name */
    public int f5952f = 0;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<g> f5953g = new ArrayList<>();

    class a implements Comparator<g> {
        a() {
        }

        /* renamed from: a */
        public int compare(g gVar, g gVar2) {
            return Integer.compare(gVar.f5977a, gVar2.f5977a);
        }
    }

    private static class b extends h {

        /* renamed from: i  reason: collision with root package name */
        String f5955i;

        /* renamed from: j  reason: collision with root package name */
        int f5956j;

        public b(String str) {
            this.f5955i = str;
            this.f5956j = v.c.a(str);
        }

        public void h(androidx.constraintlayout.core.motion.e eVar, float f10) {
            eVar.b(this.f5956j, a(f10));
        }
    }

    static class c {

        /* renamed from: q  reason: collision with root package name */
        static final int f5957q = -1;

        /* renamed from: r  reason: collision with root package name */
        private static final String f5958r = "CycleOscillator";

        /* renamed from: a  reason: collision with root package name */
        private final int f5959a;

        /* renamed from: b  reason: collision with root package name */
        l f5960b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5961c = 0;

        /* renamed from: d  reason: collision with root package name */
        private final int f5962d = 1;

        /* renamed from: e  reason: collision with root package name */
        private final int f5963e = 2;

        /* renamed from: f  reason: collision with root package name */
        float[] f5964f;

        /* renamed from: g  reason: collision with root package name */
        double[] f5965g;

        /* renamed from: h  reason: collision with root package name */
        float[] f5966h;

        /* renamed from: i  reason: collision with root package name */
        float[] f5967i;

        /* renamed from: j  reason: collision with root package name */
        float[] f5968j;

        /* renamed from: k  reason: collision with root package name */
        float[] f5969k;

        /* renamed from: l  reason: collision with root package name */
        int f5970l;

        /* renamed from: m  reason: collision with root package name */
        b f5971m;

        /* renamed from: n  reason: collision with root package name */
        double[] f5972n;

        /* renamed from: o  reason: collision with root package name */
        double[] f5973o;

        /* renamed from: p  reason: collision with root package name */
        float f5974p;

        c(int i10, String str, int i11, int i12) {
            l lVar = new l();
            this.f5960b = lVar;
            this.f5970l = i10;
            this.f5959a = i11;
            lVar.g(i10, str);
            this.f5964f = new float[i12];
            this.f5965g = new double[i12];
            this.f5966h = new float[i12];
            this.f5967i = new float[i12];
            this.f5968j = new float[i12];
            this.f5969k = new float[i12];
        }

        public double a() {
            return this.f5972n[1];
        }

        public double b(float f10) {
            b bVar = this.f5971m;
            if (bVar != null) {
                double d10 = (double) f10;
                bVar.g(d10, this.f5973o);
                this.f5971m.d(d10, this.f5972n);
            } else {
                double[] dArr = this.f5973o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = (double) f10;
            double e10 = this.f5960b.e(d11, this.f5972n[1]);
            double d12 = this.f5960b.d(d11, this.f5972n[1], this.f5973o[1]);
            double[] dArr2 = this.f5973o;
            return dArr2[0] + (e10 * dArr2[2]) + (d12 * this.f5972n[2]);
        }

        public double c(float f10) {
            b bVar = this.f5971m;
            if (bVar != null) {
                bVar.d((double) f10, this.f5972n);
            } else {
                double[] dArr = this.f5972n;
                dArr[0] = (double) this.f5967i[0];
                dArr[1] = (double) this.f5968j[0];
                dArr[2] = (double) this.f5964f[0];
            }
            double[] dArr2 = this.f5972n;
            return dArr2[0] + (this.f5960b.e((double) f10, dArr2[1]) * this.f5972n[2]);
        }

        public void d(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f5965g[i10] = ((double) i11) / 100.0d;
            this.f5966h[i10] = f10;
            this.f5967i[i10] = f11;
            this.f5968j[i10] = f12;
            this.f5964f[i10] = f13;
        }

        public void e(float f10) {
            this.f5974p = f10;
            int length = this.f5965g.length;
            int[] iArr = new int[2];
            iArr[1] = 3;
            iArr[0] = length;
            double[][] dArr = (double[][]) Array.newInstance(Double.TYPE, iArr);
            float[] fArr = this.f5964f;
            this.f5972n = new double[(fArr.length + 2)];
            this.f5973o = new double[(fArr.length + 2)];
            if (this.f5965g[0] > 0.0d) {
                this.f5960b.a(0.0d, this.f5966h[0]);
            }
            double[] dArr2 = this.f5965g;
            int length2 = dArr2.length - 1;
            if (dArr2[length2] < 1.0d) {
                this.f5960b.a(1.0d, this.f5966h[length2]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = (double) this.f5967i[i10];
                dArr3[1] = (double) this.f5968j[i10];
                dArr3[2] = (double) this.f5964f[i10];
                this.f5960b.a(this.f5965g[i10], this.f5966h[i10]);
            }
            this.f5960b.f();
            double[] dArr4 = this.f5965g;
            this.f5971m = dArr4.length > 1 ? b.a(0, dArr4, dArr) : null;
        }
    }

    private static class d {
        private d() {
        }

        private static int a(int[] iArr, float[] fArr, int i10, int i11) {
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

        static void b(int[] iArr, float[] fArr, int i10, int i11) {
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
                    int a10 = a(iArr, fArr, i14, i15);
                    int i16 = i12 + 1;
                    iArr2[i12] = a10 - 1;
                    int i17 = i16 + 1;
                    iArr2[i16] = i14;
                    int i18 = i17 + 1;
                    iArr2[i17] = i15;
                    i12 = i18 + 1;
                    iArr2[i18] = a10 + 1;
                }
            }
        }

        private static void c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    private static class e {
        private e() {
        }

        private static int a(int[] iArr, float[] fArr, float[] fArr2, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, fArr2, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, fArr2, i13, i11);
            return i13;
        }

        static void b(int[] iArr, float[] fArr, float[] fArr2, int i10, int i11) {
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
                    int a10 = a(iArr, fArr, fArr2, i14, i15);
                    int i16 = i12 + 1;
                    iArr2[i12] = a10 - 1;
                    int i17 = i16 + 1;
                    iArr2[i16] = i14;
                    int i18 = i17 + 1;
                    iArr2[i17] = i15;
                    i12 = i18 + 1;
                    iArr2[i18] = a10 + 1;
                }
            }
        }

        private static void c(int[] iArr, float[] fArr, float[] fArr2, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
            float f11 = fArr2[i10];
            fArr2[i10] = fArr2[i11];
            fArr2[i11] = f11;
        }
    }

    public static class f extends h {

        /* renamed from: i  reason: collision with root package name */
        String f5975i;

        /* renamed from: j  reason: collision with root package name */
        int f5976j;

        public f(String str) {
            this.f5975i = str;
            this.f5976j = v.c.a(str);
        }

        public void h(androidx.constraintlayout.core.motion.e eVar, float f10) {
            eVar.b(this.f5976j, a(f10));
        }

        public void l(androidx.constraintlayout.core.motion.e eVar, float f10, double d10, double d11) {
            eVar.Q(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    static class g {

        /* renamed from: a  reason: collision with root package name */
        int f5977a;

        /* renamed from: b  reason: collision with root package name */
        float f5978b;

        /* renamed from: c  reason: collision with root package name */
        float f5979c;

        /* renamed from: d  reason: collision with root package name */
        float f5980d;

        /* renamed from: e  reason: collision with root package name */
        float f5981e;

        public g(int i10, float f10, float f11, float f12, float f13) {
            this.f5977a = i10;
            this.f5978b = f13;
            this.f5979c = f11;
            this.f5980d = f10;
            this.f5981e = f12;
        }
    }

    public static h d(String str) {
        return str.equals("pathRotate") ? new f(str) : new b(str);
    }

    public float a(float f10) {
        return (float) this.f5948b.c(f10);
    }

    public b b() {
        return this.f5947a;
    }

    public float c(float f10) {
        return (float) this.f5948b.b(f10);
    }

    /* access modifiers changed from: protected */
    public void e(Object obj) {
    }

    public void f(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        int i13 = i12;
        this.f5953g.add(new g(i10, f10, f11, f12, f13));
        if (i13 != -1) {
            this.f5952f = i13;
        }
        this.f5950d = i11;
        this.f5951e = str;
    }

    public void g(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        int i13 = i12;
        this.f5953g.add(new g(i10, f10, f11, f12, f13));
        if (i13 != -1) {
            this.f5952f = i13;
        }
        this.f5950d = i11;
        e(obj);
        this.f5951e = str;
    }

    public void h(androidx.constraintlayout.core.motion.e eVar, float f10) {
    }

    public void i(String str) {
        this.f5949c = str;
    }

    public void j(float f10) {
        int size = this.f5953g.size();
        if (size != 0) {
            Collections.sort(this.f5953g, new a());
            double[] dArr = new double[size];
            int[] iArr = new int[2];
            iArr[1] = 3;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            this.f5948b = new c(this.f5950d, this.f5951e, this.f5952f, size);
            Iterator<g> it2 = this.f5953g.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                g next = it2.next();
                float f11 = next.f5980d;
                dArr[i10] = ((double) f11) * 0.01d;
                double[] dArr3 = dArr2[i10];
                float f12 = next.f5978b;
                dArr3[0] = (double) f12;
                float f13 = next.f5979c;
                dArr3[1] = (double) f13;
                float f14 = next.f5981e;
                dArr3[2] = (double) f14;
                this.f5948b.d(i10, next.f5977a, f11, f13, f14, f12);
                i10++;
                dArr2 = dArr2;
            }
            double[][] dArr4 = dArr2;
            this.f5948b.e(f10);
            this.f5947a = b.a(0, dArr, dArr2);
        }
    }

    public boolean k() {
        return this.f5952f == 1;
    }

    public String toString() {
        String str = this.f5949c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<g> it2 = this.f5953g.iterator();
        while (it2.hasNext()) {
            g next = it2.next();
            str = str + "[" + next.f5977a + " , " + decimalFormat.format((double) next.f5978b) + "] ";
        }
        return str;
    }
}
