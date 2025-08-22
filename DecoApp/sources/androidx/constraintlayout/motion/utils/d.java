package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import io.netty.util.internal.StringUtil;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class d extends androidx.constraintlayout.core.motion.utils.o {

    /* renamed from: g  reason: collision with root package name */
    private static final String f6865g = "ViewSpline";

    static class a extends d {
        a() {
        }

        public void m(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    public static class b extends d {

        /* renamed from: h  reason: collision with root package name */
        String f6866h;

        /* renamed from: i  reason: collision with root package name */
        SparseArray<ConstraintAttribute> f6867i;

        /* renamed from: j  reason: collision with root package name */
        float[] f6868j;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f6866h = str.split(AppInfo.f17638o)[1];
            this.f6867i = sparseArray;
        }

        public void g(int i10, float f10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void j(int i10) {
            int size = this.f6867i.size();
            int p10 = this.f6867i.valueAt(0).p();
            double[] dArr = new double[size];
            this.f6868j = new float[p10];
            int[] iArr = new int[2];
            iArr[1] = p10;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i11 = 0; i11 < size; i11++) {
                dArr[i11] = ((double) this.f6867i.keyAt(i11)) * 0.01d;
                this.f6867i.valueAt(i11).l(this.f6868j);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f6868j;
                    if (i12 >= fArr.length) {
                        break;
                    }
                    dArr2[i11][i12] = (double) fArr[i12];
                    i12++;
                }
            }
            this.f6032a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        public void m(View view, float f10) {
            this.f6032a.e((double) f10, this.f6868j);
            a.b(this.f6867i.valueAt(0), view, this.f6868j);
        }

        public void n(int i10, ConstraintAttribute constraintAttribute) {
            this.f6867i.append(i10, constraintAttribute);
        }
    }

    static class c extends d {
        c() {
        }

        public void m(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.utils.d$d  reason: collision with other inner class name */
    public static class C0048d extends d {
        public void m(View view, float f10) {
        }

        public void n(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    static class e extends d {
        e() {
        }

        public void m(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    static class f extends d {
        f() {
        }

        public void m(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    static class g extends d {

        /* renamed from: h  reason: collision with root package name */
        boolean f6869h = false;

        g() {
        }

        public void m(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
            } else if (!this.f6869h) {
                try {
                    method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
                } catch (NoSuchMethodException unused) {
                    this.f6869h = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, new Object[]{Float.valueOf(a(f10))});
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        Log.e(d.f6865g, "unable to setProgress", e10);
                    }
                }
            }
        }
    }

    static class h extends d {
        h() {
        }

        public void m(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    static class i extends d {
        i() {
        }

        public void m(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    static class j extends d {
        j() {
        }

        public void m(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    static class k extends d {
        k() {
        }

        public void m(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    static class l extends d {
        l() {
        }

        public void m(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    static class m extends d {
        m() {
        }

        public void m(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    static class n extends d {
        n() {
        }

        public void m(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    static class o extends d {
        o() {
        }

        public void m(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static d k(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    public static d l(String str) {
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
            case -797520672:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7020t)) {
                    c10 = 8;
                    break;
                }
                break;
            case -760884510:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7012l)) {
                    c10 = 9;
                    break;
                }
                break;
            case -760884509:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7013m)) {
                    c10 = 10;
                    break;
                }
                break;
            case -40300674:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7009i)) {
                    c10 = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 12;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 14;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = 15;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new i();
            case 1:
                return new j();
            case 2:
                return new m();
            case 3:
                return new n();
            case 4:
                return new o();
            case 5:
                return new g();
            case 6:
                return new k();
            case 7:
                return new l();
            case 8:
                return new a();
            case 9:
                return new e();
            case 10:
                return new f();
            case 11:
                return new h();
            case 12:
                return new c();
            case 13:
                return new C0048d();
            case 14:
                return new a();
            case 15:
                return new a();
            default:
                return null;
        }
    }

    public abstract void m(View view, float f10);
}
