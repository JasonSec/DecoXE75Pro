package com.github.mikephil.charting.data;

import com.github.mikephil.charting.highlight.d;
import java.util.Arrays;
import java.util.List;
import m2.j;

public class q extends k<j> {

    /* renamed from: j  reason: collision with root package name */
    private List<String> f20622j;

    public q() {
    }

    public q(List<j> list) {
        super(list);
    }

    public q(j... jVarArr) {
        super((T[]) jVarArr);
    }

    public List<String> Q() {
        return this.f20622j;
    }

    public void R(List<String> list) {
        this.f20622j = list;
    }

    public void S(String... strArr) {
        this.f20622j = Arrays.asList(strArr);
    }

    public Entry s(d dVar) {
        return ((j) k(dVar.d())).w((int) dVar.h());
    }
}
