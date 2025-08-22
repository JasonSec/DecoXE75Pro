package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.TextView;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import ik.b;
import java.util.Calendar;
import java.util.TimeZone;
import jk.a;

public class TPBarChartFlowUploadedMarkerView extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private Context f61624d;

    /* renamed from: e  reason: collision with root package name */
    private final TextView f61625e = ((TextView) findViewById(R.id.flow_date_tv));

    /* renamed from: f  reason: collision with root package name */
    private final TextView f61626f = ((TextView) findViewById(R.id.flow_detail_tv));

    /* renamed from: g  reason: collision with root package name */
    private Paint f61627g = new Paint();

    /* renamed from: h  reason: collision with root package name */
    private g f61628h = new g();

    public TPBarChartFlowUploadedMarkerView(Context context) {
        super(context, R.layout.layout_camera_security_mark_view);
        this.f61624d = context;
        findViewById(R.id.flow_root_view).setBackground(b.e(context, R.drawable.shape_barchart_marker_yellow));
    }

    private String d(int i10) {
        double d10 = (double) i10;
        return getContext().getString(FlowUnitUtils.g(d10), new Object[]{FlowUnitUtils.r(d10)});
    }

    private void setDateText(int i10) {
        String str;
        Calendar.getInstance(TimeZone.getTimeZone("UTC")).add(5, i10);
        if (i10 != 24) {
            str = a.z(i10 * 60) + " - " + a.z((i10 + 1) * 60);
        } else {
            str = "";
        }
        this.f61625e.setText(str);
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        this.f61627g.setColor(b.c(this.f61624d, R.color.tpds_color_secondary_variant));
        this.f61627g.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(this.f61624d, 1.0f));
        this.f61627g.setStyle(Paint.Style.FILL);
        this.f61627g.setAntiAlias(true);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), this.f61627g);
        }
    }

    public g b(float f10, float f11) {
        g offset = getOffset();
        g gVar = this.f61628h;
        float f12 = offset.f20847c;
        gVar.f20847c = f12;
        gVar.f20848d = offset.f20848d;
        if (f12 + f10 < 0.0f) {
            gVar.f20847c = -f10;
        } else if (getChartView() != null && ((float) getWidth()) + f10 + this.f61628h.f20847c > ((float) getChartView().getWidth())) {
            this.f61628h.f20847c = (((float) getChartView().getWidth()) - f10) - ((float) getWidth());
        }
        g gVar2 = this.f61628h;
        if (gVar2.f20848d + f11 < 0.0f) {
            gVar2.f20848d = -f11;
        } else if (getChartView() != null && ((float) getHeight()) + f11 + this.f61628h.f20848d > ((float) getChartView().getHeight())) {
            this.f61628h.f20848d = (((float) getChartView().getHeight()) - f11) - ((float) getHeight());
        }
        return this.f61628h;
    }

    public void c(Entry entry, d dVar) {
        setDateText((int) (((BarEntry) entry).o() - 0.5f));
        this.f61626f.setText(d((int) entry.d()));
        super.c(entry, dVar);
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
