package com.github.mikephil.charting.data;

import java.util.List;
import m2.k;

public class s extends c<k> {
    public s() {
    }

    public s(List<k> list) {
        super(list);
    }

    public s(k... kVarArr) {
        super((T[]) kVarArr);
    }

    public float Q() {
        float f10 = 0.0f;
        for (T C : this.f20614i) {
            float C2 = C.C();
            if (C2 > f10) {
                f10 = C2;
            }
        }
        return f10;
    }
}
