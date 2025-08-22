package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;

public class j extends l {
    public void g(e eVar, boolean z10) {
        super.g(eVar, z10);
        if (this.B1 > 0) {
            ConstraintWidget constraintWidget = this.A1[0];
            constraintWidget.S0();
            ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
            constraintWidget.j(type, this, type);
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
            constraintWidget.j(type2, this, type2);
            ConstraintAnchor.Type type3 = ConstraintAnchor.Type.TOP;
            constraintWidget.j(type3, this, type3);
            ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
            constraintWidget.j(type4, this, type4);
        }
    }

    public void v2(int i10, int i11, int i12, int i13) {
        boolean z10 = false;
        int s22 = s2() + t2() + 0;
        int u22 = u2() + r2() + 0;
        if (this.B1 > 0) {
            s22 += this.A1[0].m0();
            u22 += this.A1[0].D();
        }
        int max = Math.max(Q(), s22);
        int max2 = Math.max(P(), u22);
        if (i10 != 1073741824) {
            i11 = i10 == Integer.MIN_VALUE ? Math.min(max, i11) : i10 == 0 ? max : 0;
        }
        if (i12 != 1073741824) {
            i13 = i12 == Integer.MIN_VALUE ? Math.min(max2, i13) : i12 == 0 ? max2 : 0;
        }
        A2(i11, i13);
        c2(i11);
        y1(i13);
        if (this.B1 > 0) {
            z10 = true;
        }
        z2(z10);
    }
}
