package com.github.mikephil.charting.formatter;

import com.alibaba.android.arouter.utils.b;
import com.github.mikephil.charting.data.BarEntry;
import java.text.DecimalFormat;

public class k extends l {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20636a;

    /* renamed from: b  reason: collision with root package name */
    private String f20637b;

    /* renamed from: c  reason: collision with root package name */
    private DecimalFormat f20638c;

    public k(boolean z10, String str, int i10) {
        this.f20636a = z10;
        this.f20637b = str;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0) {
                stringBuffer.append(b.f17338h);
            }
            stringBuffer.append("0");
        }
        this.f20638c = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }

    public String e(float f10, BarEntry barEntry) {
        float[] K;
        if (this.f20636a || (K = barEntry.K()) == null) {
            return this.f20638c.format((double) f10) + this.f20637b;
        } else if (K[K.length - 1] != f10) {
            return "";
        } else {
            return this.f20638c.format((double) barEntry.d()) + this.f20637b;
        }
    }
}
