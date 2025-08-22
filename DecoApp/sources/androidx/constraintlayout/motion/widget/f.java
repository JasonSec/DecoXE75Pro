package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

public abstract class f {
    public static final String A = "motionProgress";
    public static final String B = "transitionEasing";
    public static final String C = "visibility";

    /* renamed from: f  reason: collision with root package name */
    public static int f7006f = -1;

    /* renamed from: g  reason: collision with root package name */
    public static final String f7007g = "alpha";

    /* renamed from: h  reason: collision with root package name */
    public static final String f7008h = "elevation";

    /* renamed from: i  reason: collision with root package name */
    public static final String f7009i = "rotation";

    /* renamed from: j  reason: collision with root package name */
    public static final String f7010j = "rotationX";

    /* renamed from: k  reason: collision with root package name */
    public static final String f7011k = "rotationY";

    /* renamed from: l  reason: collision with root package name */
    public static final String f7012l = "transformPivotX";

    /* renamed from: m  reason: collision with root package name */
    public static final String f7013m = "transformPivotY";

    /* renamed from: n  reason: collision with root package name */
    public static final String f7014n = "transitionPathRotate";

    /* renamed from: o  reason: collision with root package name */
    public static final String f7015o = "scaleX";

    /* renamed from: p  reason: collision with root package name */
    public static final String f7016p = "scaleY";

    /* renamed from: q  reason: collision with root package name */
    public static final String f7017q = "wavePeriod";

    /* renamed from: r  reason: collision with root package name */
    public static final String f7018r = "waveOffset";

    /* renamed from: s  reason: collision with root package name */
    public static final String f7019s = "wavePhase";

    /* renamed from: t  reason: collision with root package name */
    public static final String f7020t = "waveVariesBy";

    /* renamed from: u  reason: collision with root package name */
    public static final String f7021u = "translationX";

    /* renamed from: v  reason: collision with root package name */
    public static final String f7022v = "translationY";

    /* renamed from: w  reason: collision with root package name */
    public static final String f7023w = "translationZ";

    /* renamed from: x  reason: collision with root package name */
    public static final String f7024x = "progress";

    /* renamed from: y  reason: collision with root package name */
    public static final String f7025y = "CUSTOM";

    /* renamed from: z  reason: collision with root package name */
    public static final String f7026z = "curveFit";

    /* renamed from: a  reason: collision with root package name */
    int f7027a;

    /* renamed from: b  reason: collision with root package name */
    int f7028b;

    /* renamed from: c  reason: collision with root package name */
    String f7029c = null;

    /* renamed from: d  reason: collision with root package name */
    protected int f7030d;

    /* renamed from: e  reason: collision with root package name */
    HashMap<String, ConstraintAttribute> f7031e;

    public f() {
        int i10 = f7006f;
        this.f7027a = i10;
        this.f7028b = i10;
    }

    public abstract void a(HashMap<String, d> hashMap);

    /* renamed from: b */
    public abstract f clone();

    public f c(f fVar) {
        this.f7027a = fVar.f7027a;
        this.f7028b = fVar.f7028b;
        this.f7029c = fVar.f7029c;
        this.f7030d = fVar.f7030d;
        this.f7031e = fVar.f7031e;
        return this;
    }

    /* access modifiers changed from: package-private */
    public abstract void d(HashSet<String> hashSet);

    public int e() {
        return this.f7027a;
    }

    /* access modifiers changed from: package-private */
    public abstract void f(Context context, AttributeSet attributeSet);

    /* access modifiers changed from: package-private */
    public boolean g(String str) {
        String str2 = this.f7029c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void h(int i10) {
        this.f7027a = i10;
    }

    public void i(HashMap<String, Integer> hashMap) {
    }

    public abstract void j(String str, Object obj);

    public f k(int i10) {
        this.f7028b = i10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean l(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    /* access modifiers changed from: package-private */
    public float m(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* access modifiers changed from: package-private */
    public int n(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
