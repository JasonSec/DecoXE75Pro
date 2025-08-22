package com.tplink.apps.feature.report.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;

public class TPPieChartMarkerView extends MarkerView {

    /* renamed from: l  reason: collision with root package name */
    private static final int f39090l = Color.parseColor("#9036444B");

    /* renamed from: d  reason: collision with root package name */
    private final float f39091d;

    /* renamed from: e  reason: collision with root package name */
    private final float f39092e;

    /* renamed from: f  reason: collision with root package name */
    private final float f39093f;

    /* renamed from: g  reason: collision with root package name */
    private final TextView f39094g;

    /* renamed from: h  reason: collision with root package name */
    private final TextView f39095h;

    /* renamed from: i  reason: collision with root package name */
    private final int f39096i;

    /* renamed from: j  reason: collision with root package name */
    private final Paint f39097j;

    /* renamed from: k  reason: collision with root package name */
    private final Path f39098k;

    public TPPieChartMarkerView(Context context) {
        this(context, c.i.Widget_MP_MarkerView);
    }

    public TPPieChartMarkerView(Context context, int i10) {
        super(context, c.f.layout_tp_line_chart_marker_view);
        this.f39091d = k.e(3.0f);
        this.f39092e = k.e(4.0f);
        this.f39093f = k.e(4.0f);
        this.f39097j = new Paint();
        this.f39098k = new Path();
        this.f39094g = (TextView) findViewById(c.e.tv_date);
        this.f39095h = (TextView) findViewById(c.e.tv_count);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.j.TPPieChartMarkerView);
        this.f39096i = obtainStyledAttributes.getColor(c.j.TPPieChartMarkerView_markerBorderColor, f39090l);
        obtainStyledAttributes.recycle();
        d();
    }

    private void d() {
        this.f39097j.setStyle(Paint.Style.FILL);
        this.f39097j.setAntiAlias(true);
        this.f39097j.setColor(this.f39096i);
    }

    public void a(Canvas canvas, float f10, float f11) {
        float width = (float) getWidth();
        float height = (float) getHeight();
        g b10 = b(f10, f11);
        int save = canvas.save();
        float f12 = width / 2.0f;
        canvas.translate((f10 + b10.f20847c) - f12, ((f11 + b10.f20848d) - height) - this.f39091d);
        this.f39098k.reset();
        this.f39098k.moveTo(f12 - b10.f20847c, height);
        this.f39098k.lineTo((f12 - this.f39093f) - b10.f20847c, height - this.f39092e);
        this.f39098k.lineTo((this.f39093f + f12) - b10.f20847c, height - this.f39092e);
        this.f39098k.lineTo(f12 - b10.f20847c, height);
        canvas.drawPath(this.f39098k, this.f39097j);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, width, height - this.f39092e), k.e(2.0f), k.e(2.0f), this.f39097j);
        draw(canvas);
        canvas.restoreToCount(save);
    }

    public g b(float f10, float f11) {
        g offset = getOffset();
        offset.f20847c = 0.0f;
        return offset;
    }

    public void c(Entry entry, d dVar) {
        String str;
        TextView textView;
        PieEntry pieEntry = (PieEntry) entry;
        if (((int) entry.d()) > 1) {
            textView = this.f39095h;
            str = getContext().getString(c.k.qos_devices_connt_unit, new Object[]{Integer.valueOf((int) entry.d())});
        } else {
            textView = this.f39095h;
            str = getContext().getString(c.k.qos_device_connt_unit, new Object[]{Integer.valueOf((int) entry.d())});
        }
        textView.setText(str);
        this.f39094g.setText(pieEntry.t());
        super.c(entry, dVar);
    }
}
