package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.c;
import java.util.ArrayList;

public class m extends ConstraintWidget {
    public ArrayList<ConstraintWidget> A1 = new ArrayList<>();

    public m() {
    }

    public m(int i10, int i11) {
        super(i10, i11);
    }

    public m(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    public void Q1(int i10, int i11) {
        super.Q1(i10, i11);
        int size = this.A1.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.A1.get(i12).Q1(Y(), Z());
        }
    }

    public void R0() {
        this.A1.clear();
        super.R0();
    }

    public void W0(c cVar) {
        super.W0(cVar);
        int size = this.A1.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.A1.get(i10).W0(cVar);
        }
    }

    public void a(ConstraintWidget constraintWidget) {
        this.A1.add(constraintWidget);
        if (constraintWidget.U() != null) {
            ((m) constraintWidget.U()).o2(constraintWidget);
        }
        constraintWidget.S1(this);
    }

    public void k2(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget a10 : constraintWidgetArr) {
            a(a10);
        }
    }

    public ArrayList<ConstraintWidget> l2() {
        return this.A1;
    }

    public d m2() {
        ConstraintWidget U = U();
        d dVar = this instanceof d ? (d) this : null;
        while (U != null) {
            ConstraintWidget U2 = U.U();
            if (U instanceof d) {
                dVar = (d) U;
            }
            U = U2;
        }
        return dVar;
    }

    public void n2() {
        ArrayList<ConstraintWidget> arrayList = this.A1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = this.A1.get(i10);
                if (constraintWidget instanceof m) {
                    ((m) constraintWidget).n2();
                }
            }
        }
    }

    public void o2(ConstraintWidget constraintWidget) {
        this.A1.remove(constraintWidget);
        constraintWidget.R0();
    }

    public void p2() {
        this.A1.clear();
    }
}
