package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.a;
import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.HashMap;
import java.util.HashSet;

public abstract class b implements v {

    /* renamed from: m  reason: collision with root package name */
    public static int f5825m = -1;

    /* renamed from: n  reason: collision with root package name */
    public static final String f5826n = "alpha";

    /* renamed from: o  reason: collision with root package name */
    public static final String f5827o = "elevation";

    /* renamed from: p  reason: collision with root package name */
    public static final String f5828p = "rotationZ";

    /* renamed from: q  reason: collision with root package name */
    public static final String f5829q = "rotationX";

    /* renamed from: r  reason: collision with root package name */
    public static final String f5830r = "transitionPathRotate";

    /* renamed from: s  reason: collision with root package name */
    public static final String f5831s = "scaleX";

    /* renamed from: t  reason: collision with root package name */
    public static final String f5832t = "scaleY";

    /* renamed from: u  reason: collision with root package name */
    public static final String f5833u = "translationX";

    /* renamed from: v  reason: collision with root package name */
    public static final String f5834v = "translationY";

    /* renamed from: w  reason: collision with root package name */
    public static final String f5835w = "CUSTOM";

    /* renamed from: x  reason: collision with root package name */
    public static final String f5836x = "visibility";

    /* renamed from: h  reason: collision with root package name */
    public int f5837h;

    /* renamed from: i  reason: collision with root package name */
    int f5838i;

    /* renamed from: j  reason: collision with root package name */
    String f5839j = null;

    /* renamed from: k  reason: collision with root package name */
    public int f5840k;

    /* renamed from: l  reason: collision with root package name */
    public HashMap<String, a> f5841l;

    public b() {
        int i10 = f5825m;
        this.f5837h = i10;
        this.f5838i = i10;
    }

    public boolean b(int i10, float f10) {
        return false;
    }

    public boolean c(int i10, boolean z10) {
        return false;
    }

    public boolean d(int i10, String str) {
        if (i10 != 101) {
            return false;
        }
        this.f5839j = str;
        return true;
    }

    public abstract void e(HashMap<String, o> hashMap);

    /* renamed from: f */
    public abstract b clone();

    public b g(b bVar) {
        this.f5837h = bVar.f5837h;
        this.f5838i = bVar.f5838i;
        this.f5839j = bVar.f5839j;
        this.f5840k = bVar.f5840k;
        return this;
    }

    public abstract void h(HashSet<String> hashSet);

    public int i() {
        return this.f5837h;
    }

    /* access modifiers changed from: package-private */
    public boolean j(String str) {
        String str2 = this.f5839j;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void k(String str, int i10, float f10) {
        this.f5841l.put(str, new a(str, i10, f10));
    }

    public void l(String str, int i10, int i11) {
        this.f5841l.put(str, new a(str, i10, i11));
    }

    public void m(String str, int i10, String str2) {
        this.f5841l.put(str, new a(str, i10, str2));
    }

    public void n(String str, int i10, boolean z10) {
        this.f5841l.put(str, new a(str, i10, z10));
    }

    public void o(int i10) {
        this.f5837h = i10;
    }

    public void p(HashMap<String, Integer> hashMap) {
    }

    public b q(int i10) {
        this.f5838i = i10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean r(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    /* access modifiers changed from: package-private */
    public float s(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public boolean setValue(int i10, int i11) {
        if (i10 != 100) {
            return false;
        }
        this.f5837h = i11;
        return true;
    }

    /* access modifiers changed from: package-private */
    public int t(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
