package com.github.mikephil.charting.formatter;

import java.text.DecimalFormat;

public class b extends l {

    /* renamed from: a  reason: collision with root package name */
    protected DecimalFormat f20624a;

    /* renamed from: b  reason: collision with root package name */
    protected int f20625b;

    public b(int i10) {
        this.f20625b = i10;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0) {
                stringBuffer.append(com.alibaba.android.arouter.utils.b.f17338h);
            }
            stringBuffer.append("0");
        }
        this.f20624a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }

    public String h(float f10) {
        return this.f20624a.format((double) f10);
    }

    public int l() {
        return this.f20625b;
    }
}
