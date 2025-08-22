package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.c;
import java.io.PrintStream;
import java.util.HashMap;

public class d implements u {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f6996g = false;

    /* renamed from: h  reason: collision with root package name */
    private static final String f6997h = "DesignTool";

    /* renamed from: i  reason: collision with root package name */
    static final HashMap<Pair<Integer, Integer>, String> f6998i;

    /* renamed from: j  reason: collision with root package name */
    static final HashMap<String, String> f6999j;

    /* renamed from: a  reason: collision with root package name */
    private final MotionLayout f7000a;

    /* renamed from: b  reason: collision with root package name */
    private s f7001b;

    /* renamed from: c  reason: collision with root package name */
    private String f7002c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f7003d = null;

    /* renamed from: e  reason: collision with root package name */
    private int f7004e = -1;

    /* renamed from: f  reason: collision with root package name */
    private int f7005f = -1;

    static {
        HashMap<Pair<Integer, Integer>, String> hashMap = new HashMap<>();
        f6998i = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        f6999j = hashMap2;
        hashMap.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        hashMap.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        hashMap.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        hashMap.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        hashMap.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        hashMap.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        hashMap.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        hashMap.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        hashMap.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        hashMap.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        hashMap.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        hashMap.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        hashMap.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        hashMap2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        hashMap2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        hashMap2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        hashMap2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        hashMap2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        hashMap2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        hashMap2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        hashMap2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        hashMap2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        hashMap2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        hashMap2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        hashMap2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public d(MotionLayout motionLayout) {
        this.f7000a = motionLayout;
    }

    private static void j(int i10, c cVar, View view, HashMap<String, String> hashMap, int i11, int i12) {
        String str = f6998i.get(Pair.create(Integer.valueOf(i11), Integer.valueOf(i12)));
        String str2 = hashMap.get(str);
        if (str2 != null) {
            String str3 = f6999j.get(str);
            int k10 = str3 != null ? k(i10, hashMap.get(str3)) : 0;
            c cVar2 = cVar;
            cVar2.L(view.getId(), i11, Integer.parseInt(str2), i12, k10);
        }
    }

    private static int k(int i10, String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) (((float) (Integer.valueOf(str.substring(0, indexOf)).intValue() * i10)) / 160.0f);
    }

    private static void l(int i10, c cVar, View view, HashMap<String, String> hashMap) {
        String str = hashMap.get("layout_editor_absoluteX");
        if (str != null) {
            cVar.W0(view.getId(), k(i10, str));
        }
        String str2 = hashMap.get("layout_editor_absoluteY");
        if (str2 != null) {
            cVar.X0(view.getId(), k(i10, str2));
        }
    }

    private static void m(c cVar, View view, HashMap<String, String> hashMap, int i10) {
        String str = hashMap.get(i10 == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str == null) {
            return;
        }
        if (i10 == 0) {
            cVar.f1(view.getId(), Float.parseFloat(str));
        } else if (i10 == 1) {
            cVar.A1(view.getId(), Float.parseFloat(str));
        }
    }

    private static void n(int i10, c cVar, View view, HashMap<String, String> hashMap, int i11) {
        String str = hashMap.get(i11 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int k10 = !str.equalsIgnoreCase("wrap_content") ? k(i10, str) : -2;
            int id2 = view.getId();
            if (i11 == 0) {
                cVar.W(id2, k10);
            } else {
                cVar.P(id2, k10);
            }
        }
    }

    public String A() {
        if (!(this.f7002c == null || this.f7003d == null)) {
            float y10 = y();
            if (y10 <= 0.01f) {
                return this.f7002c;
            }
            if (y10 >= 0.99f) {
                return this.f7003d;
            }
        }
        return this.f7002c;
    }

    public boolean B() {
        return (this.f7002c == null || this.f7003d == null) ? false : true;
    }

    public void C(Object obj, String str, Object obj2) {
        if (obj instanceof f) {
            ((f) obj).j(str, obj2);
            this.f7000a.T0();
            this.f7000a.f6926w2 = true;
        }
    }

    public void D(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.f7002c != str) {
            this.f7002c = str;
            this.f7003d = null;
            MotionLayout motionLayout = this.f7000a;
            if (motionLayout.I == null) {
                motionLayout.I = this.f7001b;
            }
            int O0 = motionLayout.O0(str);
            this.f7004e = O0;
            if (O0 != 0) {
                if (O0 == this.f7000a.getStartState()) {
                    this.f7000a.setProgress(0.0f);
                } else {
                    if (O0 != this.f7000a.getEndState()) {
                        this.f7000a.e1(O0);
                    }
                    this.f7000a.setProgress(1.0f);
                }
            }
            this.f7000a.requestLayout();
        }
    }

    public void E(String str, String str2) {
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I == null) {
            motionLayout.I = this.f7001b;
        }
        int O0 = motionLayout.O0(str);
        int O02 = this.f7000a.O0(str2);
        this.f7000a.setTransition(O0, O02);
        this.f7004e = O0;
        this.f7005f = O02;
        this.f7002c = str;
        this.f7003d = str2;
    }

    public void F(Object obj, int i10) {
        o oVar;
        if ((obj instanceof View) && (oVar = this.f7000a.f6906i1.get(obj)) != null) {
            oVar.S(i10);
            this.f7000a.invalidate();
        }
    }

    public long a() {
        return this.f7000a.getTransitionTimeMs();
    }

    public int b(int i10, String str, Object obj, float[] fArr, int i11, float[] fArr2, int i12) {
        o oVar;
        View view = (View) obj;
        if (i10 != 0) {
            MotionLayout motionLayout = this.f7000a;
            if (motionLayout.I == null || view == null || (oVar = motionLayout.f6906i1.get(view)) == null) {
                return -1;
            }
        } else {
            oVar = null;
        }
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            int t10 = this.f7000a.I.t() / 16;
            oVar.f(fArr2, t10);
            return t10;
        } else if (i10 == 2) {
            int t11 = this.f7000a.I.t() / 16;
            oVar.e(fArr2, (int[]) null);
            return t11;
        } else if (i10 != 3) {
            return -1;
        } else {
            int t12 = this.f7000a.I.t() / 16;
            return oVar.l(str, fArr2, i12);
        }
    }

    public Boolean c(Object obj, Object obj2, float f10, float f11, String[] strArr, float[] fArr) {
        if (!(obj instanceof k)) {
            return Boolean.FALSE;
        }
        View view = (View) obj2;
        this.f7000a.f6906i1.get(view).N(view, (k) obj, f10, f11, strArr, fArr);
        this.f7000a.T0();
        this.f7000a.f6926w2 = true;
        return Boolean.TRUE;
    }

    public boolean d(Object obj, int i10, int i11, float f10, float f11) {
        if (!(obj instanceof View)) {
            return false;
        }
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I != null) {
            o oVar = motionLayout.f6906i1.get(obj);
            MotionLayout motionLayout2 = this.f7000a;
            int i12 = (int) (motionLayout2.f6932y1 * 100.0f);
            if (oVar != null) {
                View view = (View) obj;
                if (motionLayout2.I.S(view, i12)) {
                    float y10 = oVar.y(2, f10, f11);
                    float y11 = oVar.y(5, f10, f11);
                    this.f7000a.I.l0(view, i12, "motion:percentX", Float.valueOf(y10));
                    this.f7000a.I.l0(view, i12, "motion:percentY", Float.valueOf(y11));
                    this.f7000a.T0();
                    this.f7000a.u0(true);
                    this.f7000a.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public void e(float f10) {
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I == null) {
            motionLayout.I = this.f7001b;
        }
        motionLayout.setProgress(f10);
        this.f7000a.u0(true);
        this.f7000a.requestLayout();
        this.f7000a.invalidate();
    }

    public void f(Object obj, int i10, String str, Object obj2) {
        s sVar = this.f7000a.I;
        if (sVar != null) {
            sVar.l0((View) obj, i10, str, obj2);
            MotionLayout motionLayout = this.f7000a;
            motionLayout.f6907i2 = ((float) i10) / 100.0f;
            motionLayout.V1 = 0.0f;
            motionLayout.T0();
            this.f7000a.u0(true);
        }
    }

    public void g(int i10, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap hashMap = (HashMap) obj2;
        int O0 = this.f7000a.O0(str);
        c o10 = this.f7000a.I.o(O0);
        if (o10 != null) {
            o10.E(view.getId());
            n(i10, o10, view, hashMap, 0);
            n(i10, o10, view, hashMap, 1);
            int i11 = i10;
            c cVar = o10;
            View view2 = view;
            HashMap hashMap2 = hashMap;
            j(i11, cVar, view2, hashMap2, 6, 6);
            j(i11, cVar, view2, hashMap2, 6, 7);
            j(i11, cVar, view2, hashMap2, 7, 7);
            j(i11, cVar, view2, hashMap2, 7, 6);
            j(i11, cVar, view2, hashMap2, 1, 1);
            j(i11, cVar, view2, hashMap2, 1, 2);
            j(i11, cVar, view2, hashMap2, 2, 2);
            j(i11, cVar, view2, hashMap2, 2, 1);
            j(i11, cVar, view2, hashMap2, 3, 3);
            j(i11, cVar, view2, hashMap2, 3, 4);
            j(i11, cVar, view2, hashMap2, 4, 3);
            j(i11, cVar, view2, hashMap2, 4, 4);
            j(i11, cVar, view2, hashMap2, 5, 5);
            m(o10, view, hashMap, 0);
            m(o10, view, hashMap, 1);
            l(i10, o10, view, hashMap);
            this.f7000a.j1(O0, o10);
            this.f7000a.requestLayout();
        }
    }

    public float h(Object obj, int i10, float f10, float f11) {
        o oVar;
        if ((obj instanceof View) && (oVar = this.f7000a.f6906i1.get((View) obj)) != null) {
            return oVar.y(i10, f10, f11);
        }
        return 0.0f;
    }

    public Object i(Object obj, float f10, float f11) {
        o oVar;
        View view = (View) obj;
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I == null) {
            return -1;
        }
        if (view == null || (oVar = motionLayout.f6906i1.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return oVar.B(viewGroup.getWidth(), viewGroup.getHeight(), f10, f11);
    }

    public void o(boolean z10) {
        this.f7000a.n0(z10);
    }

    public void p(String str) {
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I == null) {
            motionLayout.I = this.f7001b;
        }
        int O0 = motionLayout.O0(str);
        PrintStream printStream = System.out;
        printStream.println(" dumping  " + str + " (" + O0 + ")");
        try {
            this.f7000a.I.o(O0).g0(this.f7000a.I, new int[0]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public int q(Object obj, float[] fArr) {
        s sVar = this.f7000a.I;
        if (sVar == null) {
            return -1;
        }
        int t10 = sVar.t() / 16;
        o oVar = this.f7000a.f6906i1.get(obj);
        if (oVar == null) {
            return 0;
        }
        oVar.e(fArr, (int[]) null);
        return t10;
    }

    public int r(Object obj, float[] fArr, int i10) {
        MotionLayout motionLayout = this.f7000a;
        if (motionLayout.I == null) {
            return -1;
        }
        o oVar = motionLayout.f6906i1.get(obj);
        if (oVar == null) {
            return 0;
        }
        oVar.f(fArr, i10);
        return i10;
    }

    public void s(Object obj, float[] fArr) {
        s sVar = this.f7000a.I;
        if (sVar != null) {
            int t10 = sVar.t() / 16;
            o oVar = this.f7000a.f6906i1.get(obj);
            if (oVar != null) {
                oVar.h(fArr, t10);
            }
        }
    }

    public String t() {
        int endState = this.f7000a.getEndState();
        if (this.f7005f == endState) {
            return this.f7003d;
        }
        String C0 = this.f7000a.C0(endState);
        if (C0 != null) {
            this.f7003d = C0;
            this.f7005f = endState;
        }
        return C0;
    }

    public int u(Object obj, int i10, int[] iArr) {
        o oVar = this.f7000a.f6906i1.get((View) obj);
        if (oVar == null) {
            return 0;
        }
        return oVar.x(i10, iArr);
    }

    public int v(Object obj, int[] iArr, float[] fArr) {
        o oVar = this.f7000a.f6906i1.get((View) obj);
        if (oVar == null) {
            return 0;
        }
        return oVar.z(iArr, fArr);
    }

    public Object w(int i10, int i11, int i12) {
        MotionLayout motionLayout = this.f7000a;
        s sVar = motionLayout.I;
        if (sVar == null) {
            return null;
        }
        return sVar.y(motionLayout.getContext(), i10, i11, i12);
    }

    public Object x(Object obj, int i10, int i11) {
        if (this.f7000a.I == null) {
            return null;
        }
        int id2 = ((View) obj).getId();
        MotionLayout motionLayout = this.f7000a;
        return motionLayout.I.y(motionLayout.getContext(), i10, id2, i11);
    }

    public float y() {
        return this.f7000a.getProgress();
    }

    public String z() {
        int startState = this.f7000a.getStartState();
        if (this.f7004e == startState) {
            return this.f7002c;
        }
        String C0 = this.f7000a.C0(startState);
        if (C0 != null) {
            this.f7002c = C0;
            this.f7004e = startState;
        }
        return this.f7000a.C0(startState);
    }
}
