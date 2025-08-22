package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.HashSet;

public class l extends h {
    private int C1 = 0;
    private int D1 = 0;
    private int E1 = 0;
    private int F1 = 0;
    private int G1 = 0;
    private int H1 = 0;
    private int I1 = 0;
    private int J1 = 0;
    private boolean K1 = false;
    private int L1 = 0;
    private int M1 = 0;
    protected b.a N1 = new b.a();
    b.C0044b O1 = null;

    public void A2(int i10, int i11) {
        this.L1 = i10;
        this.M1 = i11;
    }

    public void B2(int i10) {
        this.E1 = i10;
        this.C1 = i10;
        this.F1 = i10;
        this.D1 = i10;
        this.G1 = i10;
        this.H1 = i10;
    }

    public void C2(int i10) {
        this.D1 = i10;
    }

    public void D2(int i10) {
        this.H1 = i10;
    }

    public void E2(int i10) {
        this.E1 = i10;
        this.I1 = i10;
    }

    public void F2(int i10) {
        this.F1 = i10;
        this.J1 = i10;
    }

    public void G2(int i10) {
        this.G1 = i10;
        this.I1 = i10;
        this.J1 = i10;
    }

    public void H2(int i10) {
        this.C1 = i10;
    }

    public void c(d dVar) {
        n2();
    }

    public void m2(boolean z10) {
        int i10 = this.G1;
        if (i10 <= 0 && this.H1 <= 0) {
            return;
        }
        if (z10) {
            this.I1 = this.H1;
            this.J1 = i10;
            return;
        }
        this.I1 = i10;
        this.J1 = this.H1;
    }

    public void n2() {
        for (int i10 = 0; i10 < this.B1; i10++) {
            ConstraintWidget constraintWidget = this.A1[i10];
            if (constraintWidget != null) {
                constraintWidget.I1(true);
            }
        }
    }

    public boolean o2(HashSet<ConstraintWidget> hashSet) {
        for (int i10 = 0; i10 < this.B1; i10++) {
            if (hashSet.contains(this.A1[i10])) {
                return true;
            }
        }
        return false;
    }

    public int p2() {
        return this.M1;
    }

    public int q2() {
        return this.L1;
    }

    public int r2() {
        return this.D1;
    }

    public int s2() {
        return this.I1;
    }

    public int t2() {
        return this.J1;
    }

    public int u2() {
        return this.C1;
    }

    public void v2(int i10, int i11, int i12, int i13) {
    }

    /* access modifiers changed from: protected */
    public void w2(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        while (this.O1 == null && U() != null) {
            this.O1 = ((d) U()).G2();
        }
        b.a aVar = this.N1;
        aVar.f6616a = dimensionBehaviour;
        aVar.f6617b = dimensionBehaviour2;
        aVar.f6618c = i10;
        aVar.f6619d = i11;
        this.O1.b(constraintWidget, aVar);
        constraintWidget.c2(this.N1.f6620e);
        constraintWidget.y1(this.N1.f6621f);
        constraintWidget.x1(this.N1.f6623h);
        constraintWidget.g1(this.N1.f6622g);
    }

    /* access modifiers changed from: protected */
    public boolean x2() {
        ConstraintWidget constraintWidget = this.f6530c0;
        b.C0044b G2 = constraintWidget != null ? ((d) constraintWidget).G2() : null;
        if (G2 == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.B1) {
                return true;
            }
            ConstraintWidget constraintWidget2 = this.A1[i10];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof f)) {
                ConstraintWidget.DimensionBehaviour z11 = constraintWidget2.z(0);
                ConstraintWidget.DimensionBehaviour z12 = constraintWidget2.z(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (z11 != dimensionBehaviour || constraintWidget2.f6569w == 1 || z12 != dimensionBehaviour || constraintWidget2.f6571x == 1) {
                    z10 = false;
                }
                if (!z10) {
                    if (z11 == dimensionBehaviour) {
                        z11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (z12 == dimensionBehaviour) {
                        z12 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    b.a aVar = this.N1;
                    aVar.f6616a = z11;
                    aVar.f6617b = z12;
                    aVar.f6618c = constraintWidget2.m0();
                    this.N1.f6619d = constraintWidget2.D();
                    G2.b(constraintWidget2, this.N1);
                    constraintWidget2.c2(this.N1.f6620e);
                    constraintWidget2.y1(this.N1.f6621f);
                    constraintWidget2.g1(this.N1.f6622g);
                }
            }
            i10++;
        }
    }

    public boolean y2() {
        return this.K1;
    }

    /* access modifiers changed from: protected */
    public void z2(boolean z10) {
        this.K1 = z10;
    }
}
