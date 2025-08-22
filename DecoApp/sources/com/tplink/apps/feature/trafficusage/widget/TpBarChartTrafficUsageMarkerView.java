package com.tplink.apps.feature.trafficusage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.trafficusage.c;
import pb.b;

public class TpBarChartTrafficUsageMarkerView extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private final TextView f43455d;

    /* renamed from: e  reason: collision with root package name */
    private final ImageView f43456e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f43457f;

    /* renamed from: g  reason: collision with root package name */
    private final ImageView f43458g;

    /* renamed from: h  reason: collision with root package name */
    private final TextView f43459h;

    /* renamed from: i  reason: collision with root package name */
    private final Paint f43460i = new Paint();

    /* renamed from: j  reason: collision with root package name */
    private final Context f43461j;

    /* renamed from: k  reason: collision with root package name */
    private final String f43462k;

    /* renamed from: l  reason: collision with root package name */
    private long f43463l;

    /* renamed from: m  reason: collision with root package name */
    private int f43464m = -1;

    public TpBarChartTrafficUsageMarkerView(Context context, String str, long j10) {
        super(context, c.d.mp_gc_layout_traffic_usage_mark_view);
        this.f43461j = context;
        this.f43462k = str;
        this.f43463l = j10;
        this.f43455d = (TextView) findViewById(c.C0364c.date_tv);
        this.f43456e = (ImageView) findViewById(c.C0364c.download_detail_iv);
        this.f43457f = (TextView) findViewById(c.C0364c.download_detail_tv);
        this.f43458g = (ImageView) findViewById(c.C0364c.upload_detail_iv);
        this.f43459h = (TextView) findViewById(c.C0364c.upload_detail_tv);
        findViewById(c.C0364c.root_view).setBackground(ContextCompat.getDrawable(context, c.b.mp_gc_shape_barchart_marker_primary));
    }

    private CharSequence d(float f10) {
        a H;
        Context context;
        int f11;
        String q10;
        if (f10 < 1024000.0f) {
            H = a.H();
            context = this.f43461j;
            double d10 = (double) f10;
            f11 = FlowUnitUtils.f(d10);
            q10 = FlowUnitUtils.k(d10);
        } else {
            H = a.H();
            context = this.f43461j;
            double d11 = (double) f10;
            f11 = FlowUnitUtils.f(d11);
            q10 = FlowUnitUtils.q(d11);
        }
        return H.g(context, f11, q10, 14);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String e(int r6) {
        /*
            r5 = this;
            java.lang.String r0 = "UTC"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            long r1 = r5.f43463l
            r0.setTimeInMillis(r1)
            java.lang.String r1 = r5.f43462k
            int r2 = r1.hashCode()
            r3 = 99228(0x1839c, float:1.39048E-40)
            r4 = 1
            if (r2 == r3) goto L_0x002b
            r3 = 3645428(0x379ff4, float:5.108333E-39)
            if (r2 == r3) goto L_0x0021
            goto L_0x0035
        L_0x0021:
            java.lang.String r2 = "week"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0035
            r1 = 0
            goto L_0x0036
        L_0x002b:
            java.lang.String r2 = "day"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0035
            r1 = r4
            goto L_0x0036
        L_0x0035:
            r1 = -1
        L_0x0036:
            if (r1 == 0) goto L_0x0061
            r0 = 24
            if (r6 == r0) goto L_0x005e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r6 * 60
            java.lang.String r1 = b7.b.y(r1)
            r0.append(r1)
            java.lang.String r1 = " - "
            r0.append(r1)
            int r6 = r6 + r4
            int r6 = r6 * 60
            java.lang.String r6 = b7.b.y(r6)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
        L_0x005e:
            java.lang.String r6 = ""
            return r6
        L_0x0061:
            java.util.Calendar r6 = b7.b.I(r0, r6)
            long r0 = r6.getTimeInMillis()
            r5.f43463l = r0
            java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat
            java.lang.String r0 = "EEEE, MM/dd"
            java.util.Locale r1 = java.util.Locale.getDefault()
            r6.<init>(r0, r1)
            java.util.Date r0 = new java.util.Date
            long r1 = r5.f43463l
            r0.<init>(r1)
            java.lang.String r6 = r6.format(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.widget.TpBarChartTrafficUsageMarkerView.e(int):java.lang.String");
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        this.f43460i.setColor(ContextCompat.getColor(this.f43461j, b.e.tpds_color_primary));
        this.f43460i.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(this.f43461j, 1.0f));
        this.f43460i.setStyle(Paint.Style.FILL);
        this.f43460i.setAntiAlias(true);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f43460i);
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
        if (this.f43464m != ((int) (entry.o() - 0.5f))) {
            int o10 = (int) (entry.o() - 0.5f);
            this.f43464m = o10;
            this.f43455d.setText(e(o10));
            float[] K = ((BarEntry) entry).K();
            if (K[0] >= 0.0f) {
                this.f43456e.setVisibility(0);
                this.f43457f.setVisibility(0);
                this.f43457f.setText(d(K[0]));
            } else {
                this.f43456e.setVisibility(8);
                this.f43457f.setVisibility(8);
            }
            if (K[1] >= 0.0f) {
                this.f43458g.setVisibility(0);
                this.f43459h.setVisibility(0);
                this.f43459h.setText(d(K[1]));
            } else {
                this.f43458g.setVisibility(8);
                this.f43459h.setVisibility(8);
            }
            super.c(entry, dVar);
        }
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
