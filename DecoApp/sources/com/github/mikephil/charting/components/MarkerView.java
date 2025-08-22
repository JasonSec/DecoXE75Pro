package com.github.mikephil.charting.components;

import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import java.lang.ref.WeakReference;

public class MarkerView extends RelativeLayout implements d {

    /* renamed from: a  reason: collision with root package name */
    private g f20508a = new g();

    /* renamed from: b  reason: collision with root package name */
    private g f20509b = new g();

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<Chart> f20510c;

    public MarkerView(Context context, int i10) {
        super(context);
        setupLayoutResource(i10);
    }

    private void setupLayoutResource(int i10) {
        View inflate = LayoutInflater.from(getContext()).inflate(i10, this);
        inflate.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        inflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        inflate.layout(0, 0, inflate.getMeasuredWidth(), inflate.getMeasuredHeight());
    }

    public void a(Canvas canvas, float f10, float f11) {
        g b10 = b(f10, f11);
        int save = canvas.save();
        canvas.translate(f10 + b10.f20847c, f11 + b10.f20848d);
        draw(canvas);
        canvas.restoreToCount(save);
    }

    public g b(float f10, float f11) {
        g offset = getOffset();
        g gVar = this.f20509b;
        gVar.f20847c = offset.f20847c;
        gVar.f20848d = offset.f20848d;
        Chart chartView = getChartView();
        float width = (float) getWidth();
        float height = (float) getHeight();
        g gVar2 = this.f20509b;
        float f12 = gVar2.f20847c;
        if (f10 + f12 < 0.0f) {
            gVar2.f20847c = -f10;
        } else if (chartView != null && f10 + width + f12 > ((float) chartView.getWidth())) {
            this.f20509b.f20847c = (((float) chartView.getWidth()) - f10) - width;
        }
        g gVar3 = this.f20509b;
        float f13 = gVar3.f20848d;
        if (f11 + f13 < 0.0f) {
            gVar3.f20848d = -f11;
        } else if (chartView != null && f11 + height + f13 > ((float) chartView.getHeight())) {
            this.f20509b.f20848d = (((float) chartView.getHeight()) - f11) - height;
        }
        return this.f20509b;
    }

    public void c(Entry entry, d dVar) {
        measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public Chart getChartView() {
        WeakReference<Chart> weakReference = this.f20510c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public g getOffset() {
        return this.f20508a;
    }

    public void setChartView(Chart chart) {
        this.f20510c = new WeakReference<>(chart);
    }

    public void setOffset(float f10, float f11) {
        g gVar = this.f20508a;
        gVar.f20847c = f10;
        gVar.f20848d = f11;
    }

    public void setOffset(g gVar) {
        this.f20508a = gVar;
        if (gVar == null) {
            this.f20508a = new g();
        }
    }
}
