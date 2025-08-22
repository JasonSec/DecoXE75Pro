package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.e;
import androidx.constraintlayout.core.motion.utils.i;
import androidx.constraintlayout.core.motion.utils.v;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

public abstract class o {

    /* renamed from: f  reason: collision with root package name */
    private static final String f6031f = "SplineSet";

    /* renamed from: a  reason: collision with root package name */
    protected b f6032a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f6033b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    protected float[] f6034c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    private int f6035d;

    /* renamed from: e  reason: collision with root package name */
    private String f6036e;

    private static class a extends o {

        /* renamed from: g  reason: collision with root package name */
        String f6037g;

        /* renamed from: h  reason: collision with root package name */
        long f6038h;

        public a(String str, long j10) {
            this.f6037g = str;
            this.f6038h = j10;
        }

        public void h(v vVar, float f10) {
            vVar.b(vVar.a(this.f6037g), a(f10));
        }
    }

    public static class b extends o {

        /* renamed from: g  reason: collision with root package name */
        String f6039g;

        /* renamed from: h  reason: collision with root package name */
        i.a f6040h;

        /* renamed from: i  reason: collision with root package name */
        float[] f6041i;

        public b(String str, i.a aVar) {
            this.f6039g = str.split(AppInfo.f17638o)[1];
            this.f6040h = aVar;
        }

        public void g(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void j(int i10) {
            int f10 = this.f6040h.f();
            int h10 = this.f6040h.g(0).h();
            double[] dArr = new double[f10];
            this.f6041i = new float[h10];
            int[] iArr = new int[2];
            iArr[1] = h10;
            iArr[0] = f10;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i11 = 0; i11 < f10; i11++) {
                int d10 = this.f6040h.d(i11);
                CustomAttribute g10 = this.f6040h.g(i11);
                dArr[i11] = ((double) d10) * 0.01d;
                g10.e(this.f6041i);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f6041i;
                    if (i12 >= fArr.length) {
                        break;
                    }
                    dArr2[i11][i12] = (double) fArr[i12];
                    i12++;
                }
            }
            this.f6032a = b.a(i10, dArr, dArr2);
        }

        public void k(int i10, CustomAttribute customAttribute) {
            this.f6040h.a(i10, customAttribute);
        }

        public void l(androidx.constraintlayout.core.state.o oVar, float f10) {
            this.f6032a.e((double) f10, this.f6041i);
            oVar.z(this.f6040h.g(0), this.f6041i);
        }
    }

    public static class c extends o {

        /* renamed from: g  reason: collision with root package name */
        String f6042g;

        /* renamed from: h  reason: collision with root package name */
        i.b f6043h;

        /* renamed from: i  reason: collision with root package name */
        float[] f6044i;

        public c(String str, i.b bVar) {
            this.f6042g = str.split(AppInfo.f17638o)[1];
            this.f6043h = bVar;
        }

        public void g(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void h(v vVar, float f10) {
            l((e) vVar, f10);
        }

        public void j(int i10) {
            int f10 = this.f6043h.f();
            int r10 = this.f6043h.g(0).r();
            double[] dArr = new double[f10];
            this.f6044i = new float[r10];
            int[] iArr = new int[2];
            iArr[1] = r10;
            iArr[0] = f10;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i11 = 0; i11 < f10; i11++) {
                int d10 = this.f6043h.d(i11);
                androidx.constraintlayout.core.motion.a g10 = this.f6043h.g(i11);
                dArr[i11] = ((double) d10) * 0.01d;
                g10.o(this.f6044i);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f6044i;
                    if (i12 >= fArr.length) {
                        break;
                    }
                    dArr2[i11][i12] = (double) fArr[i12];
                    i12++;
                }
            }
            this.f6032a = b.a(i10, dArr, dArr2);
        }

        public void k(int i10, androidx.constraintlayout.core.motion.a aVar) {
            this.f6043h.a(i10, aVar);
        }

        public void l(e eVar, float f10) {
            this.f6032a.e((double) f10, this.f6044i);
            this.f6043h.g(0).w(eVar, this.f6044i);
        }
    }

    private static class d {
        private d() {
        }

        static void a(int[] iArr, float[] fArr, int i10, int i11) {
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

        private static int b(int[] iArr, float[] fArr, int i10, int i11) {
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

        private static void c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    public static o d(String str, i.a aVar) {
        return new b(str, aVar);
    }

    public static o e(String str, i.b bVar) {
        return new c(str, bVar);
    }

    public static o f(String str, long j10) {
        return new a(str, j10);
    }

    public float a(float f10) {
        return (float) this.f6032a.c((double) f10, 0);
    }

    public b b() {
        return this.f6032a;
    }

    public float c(float f10) {
        return (float) this.f6032a.f((double) f10, 0);
    }

    public void g(int i10, float f10) {
        int[] iArr = this.f6033b;
        if (iArr.length < this.f6035d + 1) {
            this.f6033b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f6034c;
            this.f6034c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f6033b;
        int i11 = this.f6035d;
        iArr2[i11] = i10;
        this.f6034c[i11] = f10;
        this.f6035d = i11 + 1;
    }

    public void h(v vVar, float f10) {
        vVar.b(v.a.a(this.f6036e), a(f10));
    }

    public void i(String str) {
        this.f6036e = str;
    }

    public void j(int i10) {
        int i11 = this.f6035d;
        if (i11 != 0) {
            d.a(this.f6033b, this.f6034c, 0, i11 - 1);
            int i12 = 1;
            for (int i13 = 1; i13 < this.f6035d; i13++) {
                int[] iArr = this.f6033b;
                if (iArr[i13 - 1] != iArr[i13]) {
                    i12++;
                }
            }
            double[] dArr = new double[i12];
            int[] iArr2 = new int[2];
            iArr2[1] = 1;
            iArr2[0] = i12;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr2);
            int i14 = 0;
            for (int i15 = 0; i15 < this.f6035d; i15++) {
                if (i15 > 0) {
                    int[] iArr3 = this.f6033b;
                    if (iArr3[i15] == iArr3[i15 - 1]) {
                    }
                }
                dArr[i14] = ((double) this.f6033b[i15]) * 0.01d;
                dArr2[i14][0] = (double) this.f6034c[i15];
                i14++;
            }
            this.f6032a = b.a(i10, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f6036e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f6035d; i10++) {
            str = str + "[" + this.f6033b[i10] + " , " + decimalFormat.format((double) this.f6034c[i10]) + "] ";
        }
        return str;
    }
}
