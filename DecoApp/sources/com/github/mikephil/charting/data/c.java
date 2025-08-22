package com.github.mikephil.charting.data;

import java.util.List;
import m2.b;

public abstract class c<T extends b<? extends Entry>> extends k<T> {
    public c() {
    }

    public c(List<T> list) {
        super(list);
    }

    public c(T... tArr) {
        super(tArr);
    }
}
