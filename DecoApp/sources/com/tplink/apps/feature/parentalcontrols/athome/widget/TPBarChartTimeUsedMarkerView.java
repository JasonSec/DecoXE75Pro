package com.tplink.apps.feature.parentalcontrols.athome.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.format.DateFormat;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import com.tplink.design.layout.TPContrastLayout;
import com.tplink.design.text.TPTextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import pb.b;

public class TPBarChartTimeUsedMarkerView extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private final Context f37553d;

    /* renamed from: e  reason: collision with root package name */
    private final String f37554e;

    /* renamed from: f  reason: collision with root package name */
    private final long f37555f;

    /* renamed from: g  reason: collision with root package name */
    private final TPTextView f37556g;

    /* renamed from: h  reason: collision with root package name */
    private final TPTextView f37557h;

    /* renamed from: i  reason: collision with root package name */
    private final TPContrastLayout f37558i;

    /* renamed from: j  reason: collision with root package name */
    private Paint f37559j;

    /* renamed from: k  reason: collision with root package name */
    boolean f37560k;

    /* renamed from: l  reason: collision with root package name */
    private a.e f37561l;

    public TPBarChartTimeUsedMarkerView(Context context, String str, long j10, a.e eVar) {
        super(context, c.e.layout_parent_control_mark_view);
        this.f37560k = false;
        this.f37553d = context;
        this.f37554e = str;
        this.f37555f = j10;
        this.f37561l = eVar;
        e();
        this.f37556g = (TPTextView) findViewById(c.d.date_tv);
        this.f37557h = (TPTextView) findViewById(c.d.detail_tv);
        TPContrastLayout tPContrastLayout = (TPContrastLayout) findViewById(c.d.root_view);
        this.f37558i = tPContrastLayout;
        tPContrastLayout.setBackgroundResource(c.C0330c.shape_barchart_marker_primary);
    }

    public TPBarChartTimeUsedMarkerView(Context context, String str, long j10, boolean z10, a.e eVar) {
        super(context, c.e.layout_parent_control_mark_view);
        this.f37553d = context;
        this.f37554e = str;
        this.f37555f = j10;
        this.f37560k = z10;
        this.f37561l = eVar;
        e();
        TPTextView tPTextView = (TPTextView) findViewById(c.d.date_tv);
        this.f37556g = tPTextView;
        TPTextView tPTextView2 = (TPTextView) findViewById(c.d.detail_tv);
        this.f37557h = tPTextView2;
        TPContrastLayout tPContrastLayout = (TPContrastLayout) findViewById(c.d.root_view);
        this.f37558i = tPContrastLayout;
        tPTextView.setTextColor(d(b.e.tpds_color_text_color_secondary));
        int i10 = b.e.tpds_color_text_color_primary;
        tPTextView.setTextColorResourceHighContrast(ContextCompat.getColorStateList(context, i10));
        tPTextView2.setTextColor(d(i10));
        tPTextView.setTextColorResourceHighContrast(ContextCompat.getColorStateList(context, i10));
        tPContrastLayout.setBackgroundResource(c.C0330c.shape_barchart_marker_secondary);
    }

    private int d(int i10) {
        a.e eVar = this.f37561l;
        Integer valueOf = eVar != null ? Integer.valueOf(eVar.b(this.f37553d, i10)) : null;
        return valueOf != null ? valueOf.intValue() : ContextCompat.getColor(this.f37553d, i10);
    }

    private void e() {
        Paint paint = new Paint();
        this.f37559j = paint;
        paint.setColor(d(this.f37560k ? c.b.antivirus_security_bar_chart_click : c.b.parent_control_bar_chart_click));
        this.f37559j.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(this.f37553d, 1.0f));
        this.f37559j.setStyle(Paint.Style.FILL);
        this.f37559j.setAntiAlias(true);
    }

    private String f(int i10) {
        int i11;
        int i12 = i10 / 60;
        if (i12 > 0 && (i11 = i10 % 60) > 0) {
            return getContext().getString(c.k.common_placeholder_within_blank, new Object[]{String.format("%s%s", new Object[]{Integer.valueOf(i12), getContext().getString(c.k.parent_control_time_limit_dail_time_hour)}), String.format("%s%s", new Object[]{Integer.valueOf(i11), getContext().getString(c.k.smart_time_picker_min)})});
        } else if (i12 > 0) {
            return String.format("%s%s", new Object[]{Integer.valueOf(i12), getContext().getString(c.k.parent_control_time_limit_dail_time_hour)});
        } else {
            int i13 = i10 % 60;
            if (i13 > 0) {
                return String.format("%s%s", new Object[]{Integer.valueOf(i13), getContext().getString(c.k.smart_time_picker_min)});
            }
            return "--" + getContext().getString(c.k.smart_time_picker_min);
        }
    }

    private void setDateText(int i10) {
        String str;
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTimeInMillis(this.f37555f);
        instance.add(5, i10);
        if (AtHomeInsightsModeFragment.X.equals(this.f37554e)) {
            if (i10 != 24) {
                str = b7.b.y(i10 * 60) + " - " + b7.b.y((i10 + 1) * 60);
            } else {
                str = "";
            }
            this.f37556g.setText(str);
            return;
        }
        this.f37556g.setText(new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MM/dd"), Locale.getDefault()).format(instance.getTime()));
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f37559j);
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
        setDateText((int) (barEntry.o() - 0.5f));
        float[] K = barEntry.K();
        if (!this.f37560k || K == null) {
            this.f37557h.setText(f((int) entry.d()));
        } else {
            this.f37557h.setText(f((int) K[0]));
        }
        super.c(entry, dVar);
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
