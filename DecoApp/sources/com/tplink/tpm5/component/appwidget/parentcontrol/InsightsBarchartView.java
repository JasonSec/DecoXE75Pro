package com.tplink.tpm5.component.appwidget.parentcontrol;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.List;
import jcifs.smb.e1;
import org.apache.commons.net.nntp.h;
import td.a;

public class InsightsBarchartView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f60178a;

    /* renamed from: b  reason: collision with root package name */
    private int f60179b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f60180c = false;

    /* renamed from: d  reason: collision with root package name */
    Paint f60181d = new Paint();

    /* renamed from: e  reason: collision with root package name */
    Paint f60182e;

    /* renamed from: f  reason: collision with root package name */
    Paint f60183f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    String[] f60184g = {"60m", "30m", "0m"};

    /* renamed from: h  reason: collision with root package name */
    private List<Integer> f60185h = new ArrayList();

    public InsightsBarchartView(Context context) {
        super(context);
        this.f60181d.setARGB(255, h.f95111k, e1.Z2, 231);
        this.f60183f.setARGB(255, 153, 153, 153);
        this.f60183f.setAntiAlias(true);
        this.f60181d.setAntiAlias(true);
        this.f60182e = new Paint();
    }

    private void a(Canvas canvas) {
        double d10;
        double d11;
        int i10;
        float f10;
        float f11;
        float f12;
        Canvas canvas2 = canvas;
        float f13 = ((float) this.f60178a) / 2.4f;
        int i11 = this.f60179b;
        float f14 = ((float) i11) / 100.0f;
        float size = (((float) i11) - (24.0f * f14)) / ((float) this.f60185h.size());
        float f15 = f14 * 9.0f;
        double d12 = (double) f15;
        double d13 = (double) f14;
        double d14 = d13 * 3.7d;
        float f16 = (float) ((23.0d * d14) + d12 + ((double) size) + d13);
        float f17 = f14 * 7.0f;
        float f18 = (float) (((double) f13) * 0.4d * 0.4d);
        int i12 = 2;
        int i13 = 2;
        while (true) {
            float f19 = 0.0f;
            if (i13 < 0) {
                break;
            }
            if (i13 == 0) {
                f19 = ((float) (3 - i13)) * f14;
            }
            float f20 = f19;
            if (i13 == i12) {
                f12 = f18;
                f11 = f17;
                f10 = f14;
                this.f60181d.setARGB(255, 131, 148, 144);
            } else {
                f12 = f18;
                f11 = f17;
                f10 = f14;
                this.f60181d.setARGB(200, 131, 131, 131);
            }
            float f21 = f13 * ((float) i13);
            int i14 = i13;
            float f22 = f12;
            float f23 = size;
            float f24 = f11;
            canvas.drawLine(f15, f21, f16, f21, this.f60181d);
            this.f60183f.setTextAlign(Paint.Align.RIGHT);
            this.f60183f.setTextSize(getResources().getDisplayMetrics().density * 12.0f);
            canvas2.drawText(this.f60184g[i14], f24, f21 + f20, this.f60183f);
            i13 = i14 - 1;
            f17 = f24;
            f18 = f22;
            size = f23;
            f14 = f10;
            f16 = f16;
            i12 = 2;
        }
        float f25 = f18;
        float f26 = size;
        this.f60181d.setColor(getResources().getColor(R.color.dark_gray));
        this.f60181d.setStrokeWidth(1.0f);
        this.f60181d.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        float f27 = 2.0f;
        float f28 = f13 * 2.0f;
        canvas.drawLine(f15, 0.0f, f15, f28, this.f60181d);
        this.f60183f.setTextSize(getResources().getDisplayMetrics().density * 12.0f);
        this.f60183f.setTextAlign(Paint.Align.CENTER);
        int i15 = 0;
        int i16 = 0;
        while (i16 < this.f60185h.size()) {
            Integer num = this.f60185h.get(i16);
            if (num.intValue() < 0) {
                num = Integer.valueOf(i15);
            }
            float f29 = f26 / f27;
            int i17 = (int) ((((double) i16) * d14) + d12 + ((double) f29));
            int i18 = ((int) f29) + i17;
            int i19 = (int) f28;
            int intValue = i19 - ((int) ((f28 / 60.0f) * ((float) num.intValue())));
            if (num.intValue() > 30) {
                d11 = d12;
                d10 = d14;
                this.f60182e.setShader(new LinearGradient((float) i17, (float) i19, (float) i18, (float) intValue, getResources().getColor(R.color.parent_control_bar_chart_gradient_start), getResources().getColor(R.color.parent_control_bar_chart_gradient_end), Shader.TileMode.MIRROR));
            } else {
                d11 = d12;
                d10 = d14;
                this.f60182e.setColor(getResources().getColor(R.color.color_report_barchart_stack_bottom));
            }
            this.f60182e.setStyle(Paint.Style.FILL);
            this.f60182e.setAntiAlias(true);
            float f30 = (float) i17;
            float f31 = (float) i18;
            float f32 = (float) i19;
            canvas2.drawRoundRect(new RectF(f30, (float) intValue, f31, f32), 10.0f, 10.0f, this.f60182e);
            this.f60183f.setARGB(255, 153, 153, 153);
            if (i16 == 0) {
                canvas2.drawText("12AM", (f26 / 4.0f) + f30, f32 + f25, this.f60183f);
            }
            if (i16 == 5) {
                float f33 = f26 / 4.0f;
                float f34 = f31 + f33;
                i10 = i16;
                canvas.drawLine(f34, 0.0f, f34, f28, this.f60181d);
                canvas2.drawText("6AM", f33 + f30, f32 + f25, this.f60183f);
            } else {
                i10 = i16;
            }
            if (i10 == 11) {
                float f35 = f26 / 4.0f;
                float f36 = f31 + f35;
                canvas.drawLine(f36, 0.0f, f36, f28, this.f60181d);
                canvas2.drawText("12PM", f35 + f30, f32 + f25, this.f60183f);
            }
            if (i10 == 17) {
                float f37 = f26 / 4.0f;
                float f38 = f31 + f37;
                canvas.drawLine(f38, 0.0f, f38, f28, this.f60181d);
                canvas2.drawText("6PM", f30 + f37, f32 + f25, this.f60183f);
            }
            if (i10 == 23) {
                float f39 = f31 + (f26 / 4.0f);
                canvas.drawLine(f39, 0.0f, f39, f28, this.f60181d);
            }
            i16 = i10 + 1;
            d12 = d11;
            d14 = d10;
            f27 = 2.0f;
            i15 = 0;
        }
    }

    public void b(List<Integer> list) {
        if (list != null) {
            a.e("ParentControlProvider:updateBarchart", list.toString());
            this.f60185h = list;
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f60180c) {
            this.f60178a = getHeight();
            this.f60179b = getWidth();
        }
        a(canvas);
        postInvalidate();
    }

    public void setViewParams(int i10, int i11) {
        this.f60178a = i11;
        this.f60179b = i10;
        this.f60180c = true;
    }
}
