package com.github.mikephil.charting.formatter;

import com.alibaba.android.arouter.utils.b;
import java.text.DecimalFormat;

public class d extends l {

    /* renamed from: a  reason: collision with root package name */
    protected DecimalFormat f20626a;

    /* renamed from: b  reason: collision with root package name */
    protected int f20627b;

    public d(int i10) {
        m(i10);
    }

    public String h(float f10) {
        return this.f20626a.format((double) f10);
    }

    public int l() {
        return this.f20627b;
    }

    public void m(int i10) {
        this.f20627b = i10;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0) {
                stringBuffer.append(b.f17338h);
            }
            stringBuffer.append("0");
        }
        this.f20626a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }
}
