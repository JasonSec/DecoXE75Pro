package com.tplink.tpm5.component.network.device.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import ik.b;

public class TPLineChartCpuUsageMarkView extends MarkerView {

    /* renamed from: d  reason: collision with root package name */
    private Context f73525d;

    /* renamed from: e  reason: collision with root package name */
    private final TextView f73526e = ((TextView) findViewById(R.id.cpu_usage_tv));

    /* renamed from: f  reason: collision with root package name */
    private Paint f73527f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    private g f73528g = new g();

    public TPLineChartCpuUsageMarkView(Context context) {
        super(context, R.layout.layout_cpu_usage_mark_view);
        this.f73525d = context;
    }

    public void a(Canvas canvas, float f10, float f11) {
        super.a(canvas, f10, f11);
        this.f73527f.setColor(ContextCompat.getColor(this.f73525d, R.color.device_resource_gray_alpha_12));
        this.f73527f.setStrokeWidth((float) a.b(this.f73525d, 0.5f));
        this.f73527f.setStyle(Paint.Style.FILL);
        this.f73527f.setAntiAlias(true);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, b10.f20848d + f11 + ((float) getHeight()), f10, (float) (getChartView().getHeight() - a.b(this.f73525d, 16.0f)), this.f73527f);
        }
        this.f73527f.setColor(b.c(this.f73525d, R.color.color_report_1bcfed_ff));
        this.f73527f.setStrokeWidth((float) a.b(this.f73525d, 2.0f));
        canvas.drawCircle(f10, f11, (float) a.b(this.f73525d, 3.0f), this.f73527f);
        this.f73527f.setColor(b.c(this.f73525d, R.color.tpds_color_surface));
        canvas.drawCircle(f10, f11, (float) a.b(this.f73525d, 2.0f), this.f73527f);
    }

    public g b(float f10, float f11) {
        g offset = getOffset();
        g gVar = this.f73528g;
        float f12 = offset.f20847c;
        gVar.f20847c = f12;
        gVar.f20848d = offset.f20848d;
        if (f12 + f10 < 0.0f) {
            gVar.f20847c = -f10;
        } else if (getChartView() != null && ((float) getWidth()) + f10 + this.f73528g.f20847c > ((float) getChartView().getWidth())) {
            this.f73528g.f20847c = (((float) getChartView().getWidth()) - f10) - ((float) getWidth());
        }
        g gVar2 = this.f73528g;
        if (gVar2.f20848d + f11 < 0.0f) {
            gVar2.f20848d = -f11;
        } else if (getChartView() != null && ((float) getHeight()) + f11 + this.f73528g.f20848d > ((float) getChartView().getHeight())) {
            this.f73528g.f20848d = (((float) getChartView().getHeight()) - f11) - ((float) getHeight());
        }
        return this.f73528g;
    }

    public void c(Entry entry, d dVar) {
        this.f73526e.setText(this.f73525d.getString(R.string.common_percent_float, new Object[]{String.valueOf((int) entry.d())}));
        super.c(entry, dVar);
    }

    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }
}
