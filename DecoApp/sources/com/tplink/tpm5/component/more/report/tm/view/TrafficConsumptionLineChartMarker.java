package com.tplink.tpm5.component.more.report.tm.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.format.DateFormat;
import android.widget.TextView;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import ik.b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class TrafficConsumptionLineChartMarker extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private final TextView f64553d = ((TextView) findViewById(R.id.date_tv));

    /* renamed from: e  reason: collision with root package name */
    private final TextView f64554e = ((TextView) findViewById(R.id.content_tv));

    /* renamed from: f  reason: collision with root package name */
    private final Context f64555f;

    /* renamed from: g  reason: collision with root package name */
    private final Calendar f64556g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f64557h = new Paint();

    public TrafficConsumptionLineChartMarker(Context context, Calendar calendar) {
        super(context, R.layout.layout_barchart_marker);
        this.f64555f = context;
        this.f64556g = (Calendar) calendar.clone();
        d();
        findViewById(R.id.root_view).setBackground(b.e(context, R.drawable.shape_barchart_marker_blue));
    }

    private void d() {
        this.f64557h.setColor(b.c(this.f64555f, R.color.color_report_1bcfed_ff));
        this.f64557h.setStrokeWidth((float) a.b(this.f64555f, 1.0f));
        this.f64557h.setStyle(Paint.Style.FILL);
        this.f64557h.setAntiAlias(true);
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f64557h);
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
        Calendar calendar = (Calendar) this.f64556g.clone();
        calendar.add(5, (int) (entry.o() + 0.5f));
        this.f64553d.setText(new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MM/dd"), Locale.getDefault()).format(calendar.getTime()));
        this.f64554e.setText(FlowUnitUtils.h(this.f64555f, Double.valueOf((double) entry.d())));
        super.c(entry, dVar);
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
