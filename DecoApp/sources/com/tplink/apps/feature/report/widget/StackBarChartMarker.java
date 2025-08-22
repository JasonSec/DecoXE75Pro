package com.tplink.apps.feature.report.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.format.DateFormat;
import android.widget.TextView;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.feature.report.c;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class StackBarChartMarker extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private final TextView f39084d = ((TextView) findViewById(c.e.date_tv));

    /* renamed from: e  reason: collision with root package name */
    private final TextView f39085e = ((TextView) findViewById(c.e.content_tv));

    /* renamed from: f  reason: collision with root package name */
    private final Context f39086f;

    /* renamed from: g  reason: collision with root package name */
    private final Calendar f39087g;

    /* renamed from: h  reason: collision with root package name */
    private final a.e f39088h;

    /* renamed from: i  reason: collision with root package name */
    private final Paint f39089i = new Paint();

    public StackBarChartMarker(Context context, Calendar calendar) {
        super(context, c.f.layout_barchart_marker);
        a.e h10 = a.h();
        this.f39088h = h10;
        this.f39086f = context;
        this.f39087g = (Calendar) calendar.clone();
        if (h10 != null) {
            findViewById(c.e.root_view).setBackground(h10.a(context, c.d.shape_barchart_marker_blue));
        }
        d();
    }

    private void d() {
        a.e eVar = this.f39088h;
        if (eVar != null) {
            this.f39089i.setColor(eVar.b(this.f39086f, c.C0338c.color_report_barchart_dataset_start));
        }
        this.f39089i.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(this.f39086f, 1.0f));
        this.f39089i.setStyle(Paint.Style.FILL);
        this.f39089i.setAntiAlias(true);
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f39089i);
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
        BarEntry barEntry = (BarEntry) entry;
        Calendar calendar = (Calendar) this.f39087g.clone();
        calendar.add(5, (int) (barEntry.o() - 0.5f));
        this.f39084d.setText(new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MM/dd"), Locale.getDefault()).format(calendar.getTime()));
        float[] K = barEntry.K();
        if (K != null && K.length > 1) {
            this.f39085e.setText(String.format(this.f39086f.getString(c.h.report_connected_device_stack_marker_tip), new Object[]{Integer.valueOf(((int) K[0]) + ((int) K[1])), Integer.valueOf((int) K[1])}));
        }
        super.c(entry, dVar);
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
