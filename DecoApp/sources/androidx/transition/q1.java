package androidx.transition;

import android.view.View;

public abstract class q1 extends l0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f14732a = "android:visibilityPropagation:visibility";

    /* renamed from: b  reason: collision with root package name */
    private static final String f14733b = "android:visibilityPropagation:center";

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f14734c = {f14732a, f14733b};

    private static int d(p0 p0Var, int i10) {
        int[] iArr;
        if (p0Var == null || (iArr = (int[]) p0Var.f14718a.get(f14733b)) == null) {
            return -1;
        }
        return iArr[i10];
    }

    public void a(p0 p0Var) {
        View view = p0Var.f14719b;
        Integer num = (Integer) p0Var.f14718a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        p0Var.f14718a.put(f14732a, num);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = round;
        iArr[0] = round + (view.getWidth() / 2);
        int round2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = round2;
        iArr[1] = round2 + (view.getHeight() / 2);
        p0Var.f14718a.put(f14733b, iArr);
    }

    public String[] b() {
        return f14734c;
    }

    public int e(p0 p0Var) {
        Integer num;
        if (p0Var == null || (num = (Integer) p0Var.f14718a.get(f14732a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(p0 p0Var) {
        return d(p0Var, 0);
    }

    public int g(p0 p0Var) {
        return d(p0Var, 1);
    }
}
