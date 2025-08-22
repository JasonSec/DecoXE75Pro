package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class h extends ConstraintWidget implements g {
    public ConstraintWidget[] A1 = new ConstraintWidget[4];
    public int B1 = 0;

    public void a(ConstraintWidget constraintWidget) {
        if (constraintWidget != this && constraintWidget != null) {
            int i10 = this.B1 + 1;
            ConstraintWidget[] constraintWidgetArr = this.A1;
            if (i10 > constraintWidgetArr.length) {
                this.A1 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
            }
            ConstraintWidget[] constraintWidgetArr2 = this.A1;
            int i11 = this.B1;
            constraintWidgetArr2[i11] = constraintWidget;
            this.B1 = i11 + 1;
        }
    }

    public void b() {
        this.B1 = 0;
        Arrays.fill(this.A1, (Object) null);
    }

    public void c(d dVar) {
    }

    public void k2(ArrayList<n> arrayList, int i10, n nVar) {
        for (int i11 = 0; i11 < this.B1; i11++) {
            nVar.a(this.A1[i11]);
        }
        for (int i12 = 0; i12 < this.B1; i12++) {
            androidx.constraintlayout.core.widgets.analyzer.h.a(this.A1[i12], i10, arrayList, nVar);
        }
    }

    public int l2(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.B1; i13++) {
            ConstraintWidget constraintWidget = this.A1[i13];
            if (i10 == 0 && (i12 = constraintWidget.S0) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = constraintWidget.T0) != -1) {
                return i11;
            }
        }
        return -1;
    }

    public void n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.n(constraintWidget, hashMap);
        h hVar = (h) constraintWidget;
        this.B1 = 0;
        int i10 = hVar.B1;
        for (int i11 = 0; i11 < i10; i11++) {
            a(hashMap.get(hVar.A1[i11]));
        }
    }
}
