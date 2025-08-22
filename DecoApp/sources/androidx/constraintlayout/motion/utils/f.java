package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class f extends t {

    /* renamed from: p  reason: collision with root package name */
    private static final String f6875p = "ViewTimeCycle";

    static class a extends f {
        a() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setAlpha(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    public static class b extends f {

        /* renamed from: q  reason: collision with root package name */
        String f6876q;

        /* renamed from: r  reason: collision with root package name */
        SparseArray<ConstraintAttribute> f6877r;

        /* renamed from: s  reason: collision with root package name */
        SparseArray<float[]> f6878s = new SparseArray<>();

        /* renamed from: t  reason: collision with root package name */
        float[] f6879t;

        /* renamed from: u  reason: collision with root package name */
        float[] f6880u;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f6876q = str.split(AppInfo.f17638o)[1];
            this.f6877r = sparseArray;
        }

        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void f(int i10) {
            int size = this.f6877r.size();
            int p10 = this.f6877r.valueAt(0).p();
            double[] dArr = new double[size];
            int i11 = p10 + 2;
            this.f6879t = new float[i11];
            this.f6880u = new float[p10];
            int[] iArr = new int[2];
            iArr[1] = i11;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i12 = 0; i12 < size; i12++) {
                int keyAt = this.f6877r.keyAt(i12);
                float[] valueAt = this.f6878s.valueAt(i12);
                dArr[i12] = ((double) keyAt) * 0.01d;
                this.f6877r.valueAt(i12).l(this.f6879t);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f6879t;
                    if (i13 >= fArr.length) {
                        break;
                    }
                    dArr2[i12][i13] = (double) fArr[i13];
                    i13++;
                }
                double[] dArr3 = dArr2[i12];
                dArr3[p10] = (double) valueAt[0];
                dArr3[p10 + 1] = (double) valueAt[1];
            }
            this.f6080a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            View view2 = view;
            long j11 = j10;
            this.f6080a.e((double) f10, this.f6879t);
            float[] fArr = this.f6879t;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j12 = j11 - this.f6088i;
            if (Float.isNaN(this.f6089j)) {
                float a10 = gVar.a(view2, this.f6876q, 0);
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
                float[] fArr2 = this.f6880u;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f6087h;
                float f14 = this.f6879t[i10];
                this.f6087h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * a11) + f12;
                i10++;
            }
            a.b(this.f6877r.valueAt(0), view2, this.f6880u);
            if (f11 != 0.0f) {
                this.f6087h = true;
            }
            return this.f6087h;
        }

        public void k(int i10, ConstraintAttribute constraintAttribute, float f10, int i11, float f11) {
            this.f6877r.append(i10, constraintAttribute);
            this.f6878s.append(i10, new float[]{f10, f11});
            this.f6081b = Math.max(this.f6081b, i11);
        }
    }

    static class c extends f {
        c() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setElevation(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    public static class d extends f {
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            return this.f6087h;
        }

        public boolean k(View view, androidx.constraintlayout.core.motion.utils.g gVar, float f10, long j10, double d10, double d11) {
            view.setRotation(g(f10, j10, view, gVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f6087h;
        }
    }

    static class e extends f {

        /* renamed from: q  reason: collision with root package name */
        boolean f6881q = false;

        e() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            Method method;
            View view2 = view;
            if (view2 instanceof MotionLayout) {
                ((MotionLayout) view2).setProgress(g(f10, j10, view, gVar));
            } else if (this.f6881q) {
                return false;
            } else {
                try {
                    method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
                } catch (NoSuchMethodException unused) {
                    this.f6881q = true;
                    method = null;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, new Object[]{Float.valueOf(g(f10, j10, view, gVar))});
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        Log.e(f.f6875p, "unable to setProgress", e10);
                    }
                }
            }
            return this.f6087h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.utils.f$f  reason: collision with other inner class name */
    static class C0049f extends f {
        C0049f() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotation(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class g extends f {
        g() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotationX(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class h extends f {
        h() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotationY(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class i extends f {
        i() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setScaleX(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class j extends f {
        j() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setScaleY(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class k extends f {
        k() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationX(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class l extends f {
        l() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationY(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    static class m extends f {
        m() {
        }

        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationZ(g(f10, j10, view, gVar));
            return this.f6087h;
        }
    }

    public static f h(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    public static f i(String str, long j10) {
        f fVar;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7009i)) {
                    c10 = 8;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 9;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 10;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 11;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                fVar = new g();
                break;
            case 1:
                fVar = new h();
                break;
            case 2:
                fVar = new k();
                break;
            case 3:
                fVar = new l();
                break;
            case 4:
                fVar = new m();
                break;
            case 5:
                fVar = new e();
                break;
            case 6:
                fVar = new i();
                break;
            case 7:
                fVar = new j();
                break;
            case 8:
                fVar = new C0049f();
                break;
            case 9:
                fVar = new c();
                break;
            case 10:
                fVar = new d();
                break;
            case 11:
                fVar = new a();
                break;
            default:
                return null;
        }
        fVar.d(j10);
        return fVar;
    }

    public float g(float f10, long j10, View view, androidx.constraintlayout.core.motion.utils.g gVar) {
        long j11 = j10;
        View view2 = view;
        androidx.constraintlayout.core.motion.utils.g gVar2 = gVar;
        this.f6080a.e((double) f10, this.f6086g);
        float[] fArr = this.f6086g;
        float f11 = fArr[1];
        int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i10 == 0) {
            this.f6087h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f6089j)) {
            float a10 = gVar2.a(view2, this.f6085f, 0);
            this.f6089j = a10;
            if (Float.isNaN(a10)) {
                this.f6089j = 0.0f;
            }
        }
        float f12 = (float) ((((double) this.f6089j) + ((((double) (j11 - this.f6088i)) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.f6089j = f12;
        gVar2.b(view2, this.f6085f, 0, f12);
        this.f6088i = j11;
        float f13 = this.f6086g[0];
        float a11 = (a(this.f6089j) * f13) + this.f6086g[2];
        this.f6087h = (f13 == 0.0f && i10 == 0) ? false : true;
        return a11;
    }

    public abstract boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar);
}
