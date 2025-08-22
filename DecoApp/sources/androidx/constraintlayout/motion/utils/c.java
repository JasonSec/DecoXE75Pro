package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import io.netty.util.internal.StringUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class c extends androidx.constraintlayout.core.motion.utils.h {

    /* renamed from: i  reason: collision with root package name */
    private static final String f6861i = "ViewOscillator";

    static class a extends c {
        a() {
        }

        public void m(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    static class b extends c {

        /* renamed from: j  reason: collision with root package name */
        float[] f6862j = new float[1];

        /* renamed from: k  reason: collision with root package name */
        protected ConstraintAttribute f6863k;

        b() {
        }

        /* access modifiers changed from: protected */
        public void e(Object obj) {
            this.f6863k = (ConstraintAttribute) obj;
        }

        public void m(View view, float f10) {
            this.f6862j[0] = a(f10);
            a.b(this.f6863k, view, this.f6862j);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.utils.c$c  reason: collision with other inner class name */
    static class C0047c extends c {
        C0047c() {
        }

        public void m(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class d extends c {
        public void m(View view, float f10) {
        }

        public void n(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    static class e extends c {

        /* renamed from: j  reason: collision with root package name */
        boolean f6864j = false;

        e() {
        }

        public void m(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
            } else if (!this.f6864j) {
                try {
                    method = view.getClass().getMethod("setProgress", new Class[]{Float.TYPE});
                } catch (NoSuchMethodException unused) {
                    this.f6864j = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, new Object[]{Float.valueOf(a(f10))});
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        Log.e(c.f6861i, "unable to setProgress", e10);
                    }
                }
            }
        }
    }

    static class f extends c {
        f() {
        }

        public void m(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    static class g extends c {
        g() {
        }

        public void m(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    static class h extends c {
        h() {
        }

        public void m(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    static class i extends c {
        i() {
        }

        public void m(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    static class j extends c {
        j() {
        }

        public void m(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    static class k extends c {
        k() {
        }

        public void m(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    static class l extends c {
        l() {
        }

        public void m(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    static class m extends c {
        m() {
        }

        public void m(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static c l(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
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
            case -40300674:
                if (str.equals(androidx.constraintlayout.motion.widget.f.f7009i)) {
                    c10 = 9;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 10;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 12;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new g();
            case 1:
                return new h();
            case 2:
                return new k();
            case 3:
                return new l();
            case 4:
                return new m();
            case 5:
                return new e();
            case 6:
                return new i();
            case 7:
                return new j();
            case 8:
                return new a();
            case 9:
                return new f();
            case 10:
                return new C0047c();
            case 11:
                return new d();
            case 12:
                return new a();
            case 13:
                return new a();
            default:
                return null;
        }
    }

    public abstract void m(View view, float f10);
}
