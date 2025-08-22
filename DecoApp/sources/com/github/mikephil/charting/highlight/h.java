package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.PieRadarChartBase;
import java.util.ArrayList;
import java.util.List;

public abstract class h<T extends PieRadarChartBase> implements f {

    /* renamed from: a  reason: collision with root package name */
    protected T f20652a;

    /* renamed from: b  reason: collision with root package name */
    protected List<d> f20653b = new ArrayList();

    public h(T t10) {
        this.f20652a = t10;
    }

    public d a(float f10, float f11) {
        if (this.f20652a.X(f10, f11) > this.f20652a.getRadius()) {
            return null;
        }
        float Y = this.f20652a.Y(f10, f11);
        T t10 = this.f20652a;
        if (t10 instanceof PieChart) {
            Y /= t10.getAnimator().i();
        }
        int Z = this.f20652a.Z(Y);
        if (Z < 0 || Z >= this.f20652a.getData().w().f1()) {
            return null;
        }
        return b(Z, f10, f11);
    }

    /* access modifiers changed from: protected */
    public abstract d b(int i10, float f10, float f11);
}
