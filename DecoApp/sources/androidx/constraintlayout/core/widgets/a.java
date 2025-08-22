package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

public class a extends h {
    public static final int G1 = 0;
    public static final int H1 = 1;
    public static final int I1 = 2;
    public static final int J1 = 3;
    private static final boolean K1 = true;
    private static final boolean L1 = false;
    private int C1 = 0;
    private boolean D1 = true;
    private int E1 = 0;
    boolean F1 = false;

    public a() {
    }

    public a(String str) {
        j1(str);
    }

    public boolean G0() {
        return this.F1;
    }

    public boolean H0() {
        return this.F1;
    }

    public void g(e eVar, boolean z10) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z11;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        int i10;
        int i11;
        int i12;
        SolverVariable solverVariable2;
        int i13;
        ConstraintAnchor[] constraintAnchorArr2 = this.Y;
        constraintAnchorArr2[0] = this.Q;
        constraintAnchorArr2[2] = this.R;
        constraintAnchorArr2[1] = this.S;
        constraintAnchorArr2[3] = this.T;
        int i14 = 0;
        while (true) {
            constraintAnchorArr = this.Y;
            if (i14 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i14];
            constraintAnchor2.f6497i = eVar.u(constraintAnchor2);
            i14++;
        }
        int i15 = this.C1;
        if (i15 >= 0 && i15 < 4) {
            ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i15];
            if (!this.F1) {
                m2();
            }
            if (this.F1) {
                this.F1 = false;
                int i16 = this.C1;
                if (i16 == 0 || i16 == 1) {
                    eVar.f(this.Q.f6497i, this.f6540h0);
                    solverVariable2 = this.S.f6497i;
                    i13 = this.f6540h0;
                } else if (i16 == 2 || i16 == 3) {
                    eVar.f(this.R.f6497i, this.f6542i0);
                    solverVariable2 = this.T.f6497i;
                    i13 = this.f6542i0;
                } else {
                    return;
                }
                eVar.f(solverVariable2, i13);
                return;
            }
            int i17 = 0;
            while (true) {
                if (i17 >= this.B1) {
                    z11 = false;
                    break;
                }
                ConstraintWidget constraintWidget = this.A1[i17];
                if ((this.D1 || constraintWidget.h()) && ((((i11 = this.C1) == 0 || i11 == 1) && constraintWidget.H() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.Q.f6494f != null && constraintWidget.S.f6494f != null) || (((i12 = this.C1) == 2 || i12 == 3) && constraintWidget.j0() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.R.f6494f != null && constraintWidget.T.f6494f != null))) {
                    z11 = true;
                } else {
                    i17++;
                }
            }
            z11 = true;
            boolean z12 = this.Q.m() || this.S.m();
            boolean z13 = this.R.m() || this.T.m();
            int i18 = !(!z11 && (((i10 = this.C1) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
            for (int i19 = 0; i19 < this.B1; i19++) {
                ConstraintWidget constraintWidget2 = this.A1[i19];
                if (this.D1 || constraintWidget2.h()) {
                    SolverVariable u10 = eVar.u(constraintWidget2.Y[this.C1]);
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.Y;
                    int i20 = this.C1;
                    ConstraintAnchor constraintAnchor4 = constraintAnchorArr3[i20];
                    constraintAnchor4.f6497i = u10;
                    ConstraintAnchor constraintAnchor5 = constraintAnchor4.f6494f;
                    int i21 = (constraintAnchor5 == null || constraintAnchor5.f6492d != this) ? 0 : constraintAnchor4.f6495g + 0;
                    if (i20 == 0 || i20 == 2) {
                        eVar.j(constraintAnchor3.f6497i, u10, this.E1 - i21, z11);
                    } else {
                        eVar.h(constraintAnchor3.f6497i, u10, this.E1 + i21, z11);
                    }
                    eVar.e(constraintAnchor3.f6497i, u10, this.E1 + i21, i18);
                }
            }
            int i22 = this.C1;
            if (i22 == 0) {
                eVar.e(this.S.f6497i, this.Q.f6497i, 0, 8);
                eVar.e(this.Q.f6497i, this.f6530c0.S.f6497i, 0, 4);
                solverVariable = this.Q.f6497i;
                constraintAnchor = this.f6530c0.Q;
            } else if (i22 == 1) {
                eVar.e(this.Q.f6497i, this.S.f6497i, 0, 8);
                eVar.e(this.Q.f6497i, this.f6530c0.Q.f6497i, 0, 4);
                solverVariable = this.Q.f6497i;
                constraintAnchor = this.f6530c0.S;
            } else if (i22 == 2) {
                eVar.e(this.T.f6497i, this.R.f6497i, 0, 8);
                eVar.e(this.R.f6497i, this.f6530c0.T.f6497i, 0, 4);
                solverVariable = this.R.f6497i;
                constraintAnchor = this.f6530c0.R;
            } else if (i22 == 3) {
                eVar.e(this.R.f6497i, this.T.f6497i, 0, 8);
                eVar.e(this.R.f6497i, this.f6530c0.R.f6497i, 0, 4);
                solverVariable = this.R.f6497i;
                constraintAnchor = this.f6530c0.T;
            } else {
                return;
            }
            eVar.e(solverVariable, constraintAnchor.f6497i, 0, 0);
        }
    }

    public boolean h() {
        return true;
    }

    public boolean m2() {
        int i10;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        ConstraintAnchor.Type type3;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.B1;
            if (i13 >= i10) {
                break;
            }
            ConstraintWidget constraintWidget = this.A1[i13];
            if ((this.D1 || constraintWidget.h()) && ((((i11 = this.C1) == 0 || i11 == 1) && !constraintWidget.G0()) || (((i12 = this.C1) == 2 || i12 == 3) && !constraintWidget.H0()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int i14 = 0;
        boolean z11 = false;
        for (int i15 = 0; i15 < this.B1; i15++) {
            ConstraintWidget constraintWidget2 = this.A1[i15];
            if (this.D1 || constraintWidget2.h()) {
                if (!z11) {
                    int i16 = this.C1;
                    if (i16 == 0) {
                        type3 = ConstraintAnchor.Type.LEFT;
                    } else if (i16 == 1) {
                        type3 = ConstraintAnchor.Type.RIGHT;
                    } else if (i16 == 2) {
                        type3 = ConstraintAnchor.Type.TOP;
                    } else {
                        if (i16 == 3) {
                            type3 = ConstraintAnchor.Type.BOTTOM;
                        }
                        z11 = true;
                    }
                    i14 = constraintWidget2.r(type3).f();
                    z11 = true;
                }
                int i17 = this.C1;
                if (i17 == 0) {
                    type2 = ConstraintAnchor.Type.LEFT;
                } else {
                    if (i17 == 1) {
                        type = ConstraintAnchor.Type.RIGHT;
                    } else if (i17 == 2) {
                        type2 = ConstraintAnchor.Type.TOP;
                    } else if (i17 == 3) {
                        type = ConstraintAnchor.Type.BOTTOM;
                    }
                    i14 = Math.max(i14, constraintWidget2.r(type).f());
                }
                i14 = Math.min(i14, constraintWidget2.r(type2).f());
            }
        }
        int i18 = i14 + this.E1;
        int i19 = this.C1;
        if (i19 == 0 || i19 == 1) {
            q1(i18, i18);
        } else {
            t1(i18, i18);
        }
        this.F1 = true;
        return true;
    }

    public void n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.n(constraintWidget, hashMap);
        a aVar = (a) constraintWidget;
        this.C1 = aVar.C1;
        this.D1 = aVar.D1;
        this.E1 = aVar.E1;
    }

    @Deprecated
    public boolean n2() {
        return this.D1;
    }

    public boolean o2() {
        return this.D1;
    }

    public int p2() {
        return this.C1;
    }

    public int q2() {
        return this.E1;
    }

    public int r2() {
        int i10 = this.C1;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    /* access modifiers changed from: protected */
    public void s2() {
        for (int i10 = 0; i10 < this.B1; i10++) {
            ConstraintWidget constraintWidget = this.A1[i10];
            if (this.D1 || constraintWidget.h()) {
                int i11 = this.C1;
                if (i11 == 0 || i11 == 1) {
                    constraintWidget.G1(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    constraintWidget.G1(1, true);
                }
            }
        }
    }

    public void t2(boolean z10) {
        this.D1 = z10;
    }

    public String toString() {
        String str = "[Barrier] " + y() + " {";
        for (int i10 = 0; i10 < this.B1; i10++) {
            ConstraintWidget constraintWidget = this.A1[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.y();
        }
        return str + "}";
    }

    public void u2(int i10) {
        this.C1 = i10;
    }

    public void v2(int i10) {
        this.E1 = i10;
    }
}
