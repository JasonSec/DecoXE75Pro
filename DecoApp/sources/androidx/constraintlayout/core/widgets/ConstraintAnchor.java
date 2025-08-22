package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.c;
import androidx.constraintlayout.core.widgets.analyzer.h;
import androidx.constraintlayout.core.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintAnchor {

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f6487j = false;

    /* renamed from: k  reason: collision with root package name */
    private static final int f6488k = Integer.MIN_VALUE;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<ConstraintAnchor> f6489a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f6490b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6491c;

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintWidget f6492d;

    /* renamed from: e  reason: collision with root package name */
    public final Type f6493e;

    /* renamed from: f  reason: collision with root package name */
    public ConstraintAnchor f6494f;

    /* renamed from: g  reason: collision with root package name */
    public int f6495g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f6496h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    SolverVariable f6497i;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6498a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type[] r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6498a = r0
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_X     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_Y     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f6498a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.NONE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintAnchor.a.<clinit>():void");
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f6492d = constraintWidget;
        this.f6493e = type;
    }

    private boolean s(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == i()) {
            return true;
        }
        ArrayList<ConstraintAnchor> s10 = constraintWidget.s();
        int size = s10.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintAnchor constraintAnchor = s10.get(i10);
            if (constraintAnchor.u(this) && constraintAnchor.p() && s(constraintAnchor.k().i(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    public void A(int i10) {
        this.f6490b = i10;
        this.f6491c = true;
    }

    public void B(int i10) {
        if (p()) {
            this.f6496h = i10;
        }
    }

    public void C(int i10) {
        if (p()) {
            this.f6495g = i10;
        }
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i10) {
        return b(constraintAnchor, i10, Integer.MIN_VALUE, false);
    }

    public boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            x();
            return true;
        } else if (!z10 && !v(constraintAnchor)) {
            return false;
        } else {
            this.f6494f = constraintAnchor;
            if (constraintAnchor.f6489a == null) {
                constraintAnchor.f6489a = new HashSet<>();
            }
            HashSet<ConstraintAnchor> hashSet = this.f6494f.f6489a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.f6495g = i10;
            this.f6496h = i11;
            return true;
        }
    }

    public void c(ConstraintAnchor constraintAnchor, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        ConstraintAnchor constraintAnchor2;
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor3 = this.f6494f;
        if (!(constraintAnchor3 == null || (hashSet = constraintAnchor3.f6489a) == null)) {
            hashSet.remove(this);
        }
        ConstraintAnchor constraintAnchor4 = constraintAnchor.f6494f;
        if (constraintAnchor4 != null) {
            constraintAnchor2 = hashMap.get(constraintAnchor.f6494f.f6492d).r(constraintAnchor4.l());
        } else {
            constraintAnchor2 = null;
        }
        this.f6494f = constraintAnchor2;
        ConstraintAnchor constraintAnchor5 = this.f6494f;
        if (constraintAnchor5 != null) {
            if (constraintAnchor5.f6489a == null) {
                constraintAnchor5.f6489a = new HashSet<>();
            }
            this.f6494f.f6489a.add(this);
        }
        this.f6495g = constraintAnchor.f6495g;
        this.f6496h = constraintAnchor.f6496h;
    }

    public void d(int i10, ArrayList<n> arrayList, n nVar) {
        HashSet<ConstraintAnchor> hashSet = this.f6489a;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                h.a(it2.next().f6492d, i10, arrayList, nVar);
            }
        }
    }

    public HashSet<ConstraintAnchor> e() {
        return this.f6489a;
    }

    public int f() {
        if (!this.f6491c) {
            return 0;
        }
        return this.f6490b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = r3.f6494f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int g() {
        /*
            r3 = this;
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r3.f6492d
            int r0 = r0.l0()
            r1 = 8
            if (r0 != r1) goto L_0x000c
            r0 = 0
            return r0
        L_0x000c:
            int r0 = r3.f6496h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L_0x0021
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.f6494f
            if (r0 == 0) goto L_0x0021
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.f6492d
            int r0 = r0.l0()
            if (r0 != r1) goto L_0x0021
            int r0 = r3.f6496h
            return r0
        L_0x0021:
            int r0 = r3.f6495g
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintAnchor.g():int");
    }

    public final ConstraintAnchor h() {
        switch (a.f6498a[this.f6493e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f6492d.S;
            case 3:
                return this.f6492d.Q;
            case 4:
                return this.f6492d.T;
            case 5:
                return this.f6492d.R;
            default:
                throw new AssertionError(this.f6493e.name());
        }
    }

    public ConstraintWidget i() {
        return this.f6492d;
    }

    public SolverVariable j() {
        return this.f6497i;
    }

    public ConstraintAnchor k() {
        return this.f6494f;
    }

    public Type l() {
        return this.f6493e;
    }

    public boolean m() {
        HashSet<ConstraintAnchor> hashSet = this.f6489a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (it2.next().h().p()) {
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        HashSet<ConstraintAnchor> hashSet = this.f6489a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean o() {
        return this.f6491c;
    }

    public boolean p() {
        return this.f6494f != null;
    }

    public boolean q(ConstraintWidget constraintWidget) {
        if (s(constraintWidget, new HashSet())) {
            return false;
        }
        ConstraintWidget U = i().U();
        return U == constraintWidget || constraintWidget.U() == U;
    }

    public boolean r(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return q(constraintWidget);
    }

    public boolean t() {
        switch (a.f6498a[this.f6493e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                throw new AssertionError(this.f6493e.name());
        }
    }

    public String toString() {
        return this.f6492d.y() + ":" + this.f6493e.toString();
    }

    public boolean u(ConstraintAnchor constraintAnchor) {
        Type l10 = constraintAnchor.l();
        Type type = this.f6493e;
        if (l10 == type) {
            return true;
        }
        switch (a.f6498a[type.ordinal()]) {
            case 1:
                return l10 != Type.BASELINE;
            case 2:
            case 3:
            case 7:
                return l10 == Type.LEFT || l10 == Type.RIGHT || l10 == Type.CENTER_X;
            case 4:
            case 5:
            case 6:
            case 8:
                return l10 == Type.TOP || l10 == Type.BOTTOM || l10 == Type.CENTER_Y || l10 == Type.BASELINE;
            case 9:
                return false;
            default:
                throw new AssertionError(this.f6493e.name());
        }
    }

    public boolean v(ConstraintAnchor constraintAnchor) {
        boolean z10 = false;
        if (constraintAnchor == null) {
            return false;
        }
        Type l10 = constraintAnchor.l();
        Type type = this.f6493e;
        if (l10 == type) {
            return type != Type.BASELINE || (constraintAnchor.i().q0() && i().q0());
        }
        switch (a.f6498a[type.ordinal()]) {
            case 1:
                return (l10 == Type.BASELINE || l10 == Type.CENTER_X || l10 == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z11 = l10 == Type.LEFT || l10 == Type.RIGHT;
                if (!(constraintAnchor.i() instanceof f)) {
                    return z11;
                }
                if (z11 || l10 == Type.CENTER_X) {
                    z10 = true;
                }
                return z10;
            case 4:
            case 5:
                boolean z12 = l10 == Type.TOP || l10 == Type.BOTTOM;
                if (!(constraintAnchor.i() instanceof f)) {
                    return z12;
                }
                if (z12 || l10 == Type.CENTER_Y) {
                    z10 = true;
                }
                return z10;
            case 6:
                return (l10 == Type.LEFT || l10 == Type.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f6493e.name());
        }
    }

    public boolean w() {
        switch (a.f6498a[this.f6493e.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 7:
                return false;
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                return true;
            default:
                throw new AssertionError(this.f6493e.name());
        }
    }

    public void x() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f6494f;
        if (!(constraintAnchor == null || (hashSet = constraintAnchor.f6489a) == null)) {
            hashSet.remove(this);
            if (this.f6494f.f6489a.size() == 0) {
                this.f6494f.f6489a = null;
            }
        }
        this.f6489a = null;
        this.f6494f = null;
        this.f6495g = 0;
        this.f6496h = Integer.MIN_VALUE;
        this.f6491c = false;
        this.f6490b = 0;
    }

    public void y() {
        this.f6491c = false;
        this.f6490b = 0;
    }

    public void z(c cVar) {
        SolverVariable solverVariable = this.f6497i;
        if (solverVariable == null) {
            this.f6497i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.k();
        }
    }
}
