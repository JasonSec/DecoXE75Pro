package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.HashMap;
import java.util.HashSet;

public class e extends b {
    static final String L = "KeyPosition";
    protected static final float M = 20.0f;
    public static final int N = 2;
    public static final int O = 1;
    public static final int P = 0;
    static final int Q = 2;
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public int I;
    private float J;
    private float K;

    /* renamed from: y  reason: collision with root package name */
    public int f5851y;

    /* renamed from: z  reason: collision with root package name */
    public String f5852z = null;

    public e() {
        int i10 = b.f5825m;
        this.f5851y = i10;
        this.A = i10;
        this.B = 0;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = Float.NaN;
        this.I = 0;
        this.J = Float.NaN;
        this.K = Float.NaN;
        this.f5840k = 2;
    }

    private void u(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = 0.0f;
        float f17 = Float.isNaN(this.E) ? 0.0f : this.E;
        float f18 = Float.isNaN(this.H) ? 0.0f : this.H;
        float f19 = Float.isNaN(this.F) ? 0.0f : this.F;
        if (!Float.isNaN(this.G)) {
            f16 = this.G;
        }
        this.J = (float) ((int) (f10 + (f17 * f14) + (f16 * f15)));
        this.K = (float) ((int) (f11 + (f14 * f18) + (f15 * f19)));
    }

    private void v(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = this.E;
        float f17 = this.F;
        this.J = f10 + (f14 * f16) + ((-f15) * f17);
        this.K = f11 + (f15 * f16) + (f14 * f17);
    }

    private void x(int i10, int i11) {
        float f10 = this.E;
        float f11 = (float) 0;
        this.J = (((float) (i10 - 0)) * f10) + f11;
        this.K = (((float) (i11 - 0)) * f10) + f11;
    }

    public boolean A(int i10, int i11, androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11) {
        w(i10, i11, eVar.a(), eVar.b(), eVar2.a(), eVar2.b());
        return Math.abs(f10 - this.J) < 20.0f && Math.abs(f11 - this.K) < 20.0f;
    }

    public void B(androidx.constraintlayout.core.motion.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, androidx.constraintlayout.core.motion.utils.e eVar3, float f10, float f11, String[] strArr, float[] fArr) {
        int i10 = this.I;
        if (i10 == 1) {
            D(eVar2, eVar3, f10, f11, strArr, fArr);
        } else if (i10 != 2) {
            C(eVar2, eVar3, f10, f11, strArr, fArr);
        } else {
            E(eVar, eVar2, eVar3, f10, f11, strArr, fArr);
        }
    }

    /* access modifiers changed from: package-private */
    public void C(androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11, String[] strArr, float[] fArr) {
        float a10 = eVar.a();
        float b10 = eVar.b();
        float a11 = eVar2.a() - a10;
        float b11 = eVar2.b() - b10;
        String str = strArr[0];
        if (str != null) {
            float f12 = (f10 - a10) / a11;
            if ("percentX".equals(str)) {
                fArr[0] = f12;
                fArr[1] = (f11 - b10) / b11;
                return;
            }
            fArr[1] = f12;
            fArr[0] = (f11 - b10) / b11;
            return;
        }
        strArr[0] = "percentX";
        fArr[0] = (f10 - a10) / a11;
        strArr[1] = "percentY";
        fArr[1] = (f11 - b10) / b11;
    }

    /* access modifiers changed from: package-private */
    public void D(androidx.constraintlayout.core.motion.utils.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, float f10, float f11, String[] strArr, float[] fArr) {
        float a10 = eVar.a();
        float b10 = eVar.b();
        float a11 = eVar2.a() - a10;
        float b11 = eVar2.b() - b10;
        float hypot = (float) Math.hypot((double) a11, (double) b11);
        if (((double) hypot) < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f12 = a11 / hypot;
        float f13 = b11 / hypot;
        float f14 = f11 - b10;
        float f15 = f10 - a10;
        float f16 = ((f12 * f14) - (f15 * f13)) / hypot;
        float f17 = ((f12 * f15) + (f13 * f14)) / hypot;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            strArr[1] = "percentY";
            fArr[0] = f17;
            fArr[1] = f16;
        } else if ("percentX".equals(str)) {
            fArr[0] = f17;
            fArr[1] = f16;
        }
    }

    /* access modifiers changed from: package-private */
    public void E(androidx.constraintlayout.core.motion.e eVar, androidx.constraintlayout.core.motion.utils.e eVar2, androidx.constraintlayout.core.motion.utils.e eVar3, float f10, float f11, String[] strArr, float[] fArr) {
        eVar2.a();
        eVar2.b();
        eVar3.a();
        eVar3.b();
        androidx.constraintlayout.core.motion.e m10 = eVar.m();
        int C2 = m10.C();
        int j10 = m10.j();
        String str = strArr[0];
        if (str != null) {
            float f12 = f10 / ((float) C2);
            if ("percentX".equals(str)) {
                fArr[0] = f12;
                fArr[1] = f11 / ((float) j10);
                return;
            }
            fArr[1] = f12;
            fArr[0] = f11 / ((float) j10);
            return;
        }
        strArr[0] = "percentX";
        fArr[0] = f10 / ((float) C2);
        strArr[1] = "percentY";
        fArr[1] = f11 / ((float) j10);
    }

    public int a(String str) {
        return v.g.a(str);
    }

    public boolean b(int i10, float f10) {
        switch (i10) {
            case 503:
                this.C = f10;
                return true;
            case 504:
                break;
            case v.g.f6258m /*505*/:
                this.C = f10;
                break;
            case v.g.f6259n /*506*/:
                this.E = f10;
                return true;
            case v.g.f6260o /*507*/:
                this.F = f10;
                return true;
            default:
                return super.b(i10, f10);
        }
        this.D = f10;
        return true;
    }

    public boolean d(int i10, String str) {
        if (i10 != 501) {
            return super.d(i10, str);
        }
        this.f5852z = str.toString();
        return true;
    }

    public void e(HashMap<String, o> hashMap) {
    }

    /* renamed from: f */
    public b clone() {
        return new e().g(this);
    }

    public b g(b bVar) {
        super.g(bVar);
        e eVar = (e) bVar;
        this.f5852z = eVar.f5852z;
        this.A = eVar.A;
        this.B = eVar.B;
        this.C = eVar.C;
        this.D = Float.NaN;
        this.E = eVar.E;
        this.F = eVar.F;
        this.G = eVar.G;
        this.H = eVar.H;
        this.J = eVar.J;
        this.K = eVar.K;
        return this;
    }

    public void h(HashSet<String> hashSet) {
    }

    public boolean setValue(int i10, int i11) {
        if (i10 == 100) {
            this.f5837h = i11;
            return true;
        } else if (i10 == 508) {
            this.f5851y = i11;
            return true;
        } else if (i10 != 510) {
            return super.setValue(i10, i11);
        } else {
            this.I = i11;
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void w(int i10, int i11, float f10, float f11, float f12, float f13) {
        int i12 = this.I;
        if (i12 == 1) {
            v(f10, f11, f12, f13);
        } else if (i12 != 2) {
            u(f10, f11, f12, f13);
        } else {
            x(i10, i11);
        }
    }

    /* access modifiers changed from: package-private */
    public float y() {
        return this.J;
    }

    /* access modifiers changed from: package-private */
    public float z() {
        return this.K;
    }
}
