package com.github.mikephil.charting.formatter;

import java.util.Collection;

public class h extends l {

    /* renamed from: a  reason: collision with root package name */
    private String[] f20628a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    private int f20629b = 0;

    public h() {
    }

    public h(Collection<String> collection) {
        if (collection != null) {
            m((String[]) collection.toArray(new String[collection.size()]));
        }
    }

    public h(String[] strArr) {
        if (strArr != null) {
            m(strArr);
        }
    }

    public String h(float f10) {
        int round = Math.round(f10);
        return (round < 0 || round >= this.f20629b || round != ((int) f10)) ? "" : this.f20628a[round];
    }

    public String[] l() {
        return this.f20628a;
    }

    public void m(String[] strArr) {
        if (strArr == null) {
            strArr = new String[0];
        }
        this.f20628a = strArr;
        this.f20629b = strArr.length;
    }
}
