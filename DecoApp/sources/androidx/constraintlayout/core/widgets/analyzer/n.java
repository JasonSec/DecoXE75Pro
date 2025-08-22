package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.b;
import androidx.constraintlayout.core.widgets.d;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class n {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f6663g = false;

    /* renamed from: h  reason: collision with root package name */
    static int f6664h;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<ConstraintWidget> f6665a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    int f6666b;

    /* renamed from: c  reason: collision with root package name */
    boolean f6667c = false;

    /* renamed from: d  reason: collision with root package name */
    int f6668d;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<a> f6669e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f6670f = -1;

    class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<ConstraintWidget> f6671a;

        /* renamed from: b  reason: collision with root package name */
        int f6672b;

        /* renamed from: c  reason: collision with root package name */
        int f6673c;

        /* renamed from: d  reason: collision with root package name */
        int f6674d;

        /* renamed from: e  reason: collision with root package name */
        int f6675e;

        /* renamed from: f  reason: collision with root package name */
        int f6676f;

        /* renamed from: g  reason: collision with root package name */
        int f6677g;

        public a(ConstraintWidget constraintWidget, e eVar, int i10) {
            this.f6671a = new WeakReference<>(constraintWidget);
            this.f6672b = eVar.O(constraintWidget.Q);
            this.f6673c = eVar.O(constraintWidget.R);
            this.f6674d = eVar.O(constraintWidget.S);
            this.f6675e = eVar.O(constraintWidget.T);
            this.f6676f = eVar.O(constraintWidget.U);
            this.f6677g = i10;
        }

        public void a() {
            ConstraintWidget constraintWidget = this.f6671a.get();
            if (constraintWidget != null) {
                constraintWidget.p1(this.f6672b, this.f6673c, this.f6674d, this.f6675e, this.f6676f, this.f6677g);
            }
        }
    }

    public n(int i10) {
        int i11 = f6664h;
        f6664h = i11 + 1;
        this.f6666b = i11;
        this.f6668d = i10;
    }

    private boolean e(ConstraintWidget constraintWidget) {
        return this.f6665a.contains(constraintWidget);
    }

    private String h() {
        int i10 = this.f6668d;
        return i10 == 0 ? "Horizontal" : i10 == 1 ? "Vertical" : i10 == 2 ? "Both" : "Unknown";
    }

    private int k(int i10, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour z10 = constraintWidget.z(i10);
        if (z10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || z10 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || z10 == ConstraintWidget.DimensionBehaviour.FIXED) {
            return i10 == 0 ? constraintWidget.m0() : constraintWidget.D();
        }
        return -1;
    }

    private int q(e eVar, ArrayList<ConstraintWidget> arrayList, int i10) {
        int O;
        ConstraintAnchor constraintAnchor;
        d dVar = (d) arrayList.get(0).U();
        eVar.Y();
        dVar.g(eVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).g(eVar, false);
        }
        if (i10 == 0 && dVar.M1 > 0) {
            b.b(dVar, eVar, arrayList, 0);
        }
        if (i10 == 1 && dVar.N1 > 0) {
            b.b(dVar, eVar, arrayList, 1);
        }
        try {
            eVar.T();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f6669e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f6669e.add(new a(arrayList.get(i12), eVar, i10));
        }
        if (i10 == 0) {
            O = eVar.O(dVar.Q);
            constraintAnchor = dVar.S;
        } else {
            O = eVar.O(dVar.R);
            constraintAnchor = dVar.T;
        }
        int O2 = eVar.O(constraintAnchor);
        eVar.Y();
        return O2 - O;
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.f6665a.contains(constraintWidget)) {
            return false;
        }
        this.f6665a.add(constraintWidget);
        return true;
    }

    public void b() {
        if (this.f6669e != null && this.f6667c) {
            for (int i10 = 0; i10 < this.f6669e.size(); i10++) {
                this.f6669e.get(i10).a();
            }
        }
    }

    public void c(ArrayList<n> arrayList) {
        int size = this.f6665a.size();
        if (this.f6670f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                n nVar = arrayList.get(i10);
                if (this.f6670f == nVar.f6666b) {
                    m(this.f6668d, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void d() {
        this.f6665a.clear();
    }

    public int f() {
        return this.f6666b;
    }

    public int g() {
        return this.f6668d;
    }

    public boolean i(n nVar) {
        for (int i10 = 0; i10 < this.f6665a.size(); i10++) {
            if (nVar.e(this.f6665a.get(i10))) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f6667c;
    }

    public int l(e eVar, int i10) {
        if (this.f6665a.size() == 0) {
            return 0;
        }
        return q(eVar, this.f6665a, i10);
    }

    public void m(int i10, n nVar) {
        Iterator<ConstraintWidget> it2 = this.f6665a.iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            nVar.a(next);
            int f10 = nVar.f();
            if (i10 == 0) {
                next.S0 = f10;
            } else {
                next.T0 = f10;
            }
        }
        this.f6670f = nVar.f6666b;
    }

    public void n(boolean z10) {
        this.f6667c = z10;
    }

    public void o(int i10) {
        this.f6668d = i10;
    }

    public int p() {
        return this.f6665a.size();
    }

    public String toString() {
        String str = h() + " [" + this.f6666b + "] <";
        Iterator<ConstraintWidget> it2 = this.f6665a.iterator();
        while (it2.hasNext()) {
            str = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + it2.next().y();
        }
        return str + " >";
    }
}
