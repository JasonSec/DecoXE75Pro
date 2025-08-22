package com.tplink.apps.feature.report.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import b7.b;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.report.c;
import com.tplink.libtputility.platform.a;

public class BarChartMarkerView extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private final ConstraintLayout f39059d;

    /* renamed from: e  reason: collision with root package name */
    private final TextView f39060e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f39061f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f39062g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f39063h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f39064i;

    public BarChartMarkerView(Context context) {
        this(context, false);
    }

    public BarChartMarkerView(Context context, boolean z10) {
        super(context, c.f.layout_barchart_marker);
        this.f39063h = new Paint();
        this.f39059d = (ConstraintLayout) findViewById(c.e.root_view);
        this.f39060e = (TextView) findViewById(c.e.date_tv);
        this.f39061f = (TextView) findViewById(c.e.content_tv);
        this.f39062g = context;
        this.f39064i = z10;
        d();
    }

    private void d() {
        this.f39063h.setColor(ContextCompat.getColor(this.f39062g, this.f39064i ? c.C0338c.color_report_barchart_marke_blue : c.C0338c.color_report_yellow));
        this.f39063h.setStrokeWidth((float) a.b(this.f39062g, 1.0f));
        this.f39063h.setStyle(Paint.Style.FILL);
        this.f39063h.setAntiAlias(true);
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        this.f39059d.setBackgroundResource(this.f39064i ? c.d.shape_barchart_marker_blue : c.d.shape_barchart_marker);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f39063h);
        }
    }

    public g b(float f10, float f11) {
        float height;
        g offset = getOffset();
        g gVar = new g();
        float f12 = offset.f20847c;
        gVar.f20847c = f12;
        gVar.f20848d = offset.f20848d;
        if (f12 + f10 < 0.0f) {
            gVar.f20847c = -f10;
        } else if (getChartView() != null && ((float) getWidth()) + f10 + gVar.f20847c > ((float) getChartView().getWidth())) {
            gVar.f20847c = (((float) getChartView().getWidth()) - f10) - ((float) getWidth());
        }
        if (gVar.f20848d + f11 < 0.0f) {
            height = -f11;
        } else {
            if (getChartView() != null && ((float) getHeight()) + f11 + gVar.f20848d > ((float) getChartView().getHeight())) {
                height = (((float) getChartView().getHeight()) - f11) - ((float) getHeight());
            }
            return gVar;
        }
        gVar.f20848d = height;
        return gVar;
    }

    public void c(Entry entry, d dVar) {
        TextView textView;
        String str;
        BarEntry barEntry = (BarEntry) entry;
        td.a.f(String.valueOf(barEntry.o()));
        this.f39060e.setText(getChartView().getXAxis().H().h((float) (((double) barEntry.o()) - 0.5d)));
        this.f39060e.append(" - ");
        String h10 = getChartView().getXAxis().H().h((float) (((double) barEntry.o()) + 0.5d));
        if (h10.isEmpty()) {
            h10 = getChartView().getXAxis().H().h(0.0f);
        }
        this.f39060e.append(h10);
        float d10 = barEntry.d();
        if (this.f39064i) {
            textView = this.f39061f;
            str = b.q(this.f39062g, (int) d10);
        } else {
            textView = this.f39061f;
            double d11 = (double) ((long) d10);
            str = this.f39062g.getString(FlowUnitUtils.f(d11), new Object[]{FlowUnitUtils.q(d11)});
        }
        textView.setText(str);
        super.c(entry, dVar);
    }

    public boolean e() {
        return this.f39064i;
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
