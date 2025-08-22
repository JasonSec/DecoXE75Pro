package com.tplink.apps.feature.security.homeshield.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import b7.b;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.g;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010#\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010-\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001d¨\u00062"}, d2 = {"Lcom/tplink/apps/feature/security/homeshield/view/AntivirusBarChartMarkerView;", "Lcom/github/mikephil/charting/components/MarkerView;", "", "yValue", "Lkotlin/d1;", "f", "d", "e", "Lcom/github/mikephil/charting/data/Entry;", "Lcom/github/mikephil/charting/highlight/d;", "highlight", "c", "", "posX", "posY", "Lcom/github/mikephil/charting/utils/g;", "b", "getOffset", "Landroid/graphics/Canvas;", "canvas", "a", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "getResourcesDelegate", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "setResourcesDelegate", "(Lcom/tplink/apps/architecture/lifecycle/a$e;)V", "resourcesDelegate", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "dateText", "webProtectionTimesText", "g", "intrusionPreventionTimesText", "h", "iotProtectionTimesText", "Landroidx/constraintlayout/widget/Group;", "i", "Landroidx/constraintlayout/widget/Group;", "webProtectionGroup", "j", "intrusionPreventionGroup", "k", "iotProtectionGroup", "l", "noRecordsText", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class AntivirusBarChartMarkerView extends MarkerView {
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a.e f39238d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final TextView f39239e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final TextView f39240f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final TextView f39241g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final TextView f39242h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Group f39243i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Group f39244j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Group f39245k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final TextView f39246l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AntivirusBarChartMarkerView(@NotNull Context context) {
        super(context, c.d.layout_antivirus_bar_chart_marker_view);
        f0.p(context, "context");
        View findViewById = findViewById(c.C0341c.date_tv);
        f0.o(findViewById, "findViewById(R.id.date_tv)");
        this.f39239e = (TextView) findViewById;
        View findViewById2 = findViewById(c.C0341c.web_protection_time_tv);
        f0.o(findViewById2, "findViewById(R.id.web_protection_time_tv)");
        this.f39240f = (TextView) findViewById2;
        View findViewById3 = findViewById(c.C0341c.intrusion_prevention_time_tv);
        f0.o(findViewById3, "findViewById(R.id.intrusion_prevention_time_tv)");
        this.f39241g = (TextView) findViewById3;
        View findViewById4 = findViewById(c.C0341c.iot_protection_time_tv);
        f0.o(findViewById4, "findViewById(R.id.iot_protection_time_tv)");
        this.f39242h = (TextView) findViewById4;
        View findViewById5 = findViewById(c.C0341c.web_protection_group);
        f0.o(findViewById5, "findViewById(R.id.web_protection_group)");
        this.f39243i = (Group) findViewById5;
        View findViewById6 = findViewById(c.C0341c.intrusion_prevention_group);
        f0.o(findViewById6, "findViewById(R.id.intrusion_prevention_group)");
        this.f39244j = (Group) findViewById6;
        View findViewById7 = findViewById(c.C0341c.iot_protection_group);
        f0.o(findViewById7, "findViewById(R.id.iot_protection_group)");
        this.f39245k = (Group) findViewById7;
        View findViewById8 = findViewById(c.C0341c.no_records_tv);
        f0.o(findViewById8, "findViewById(R.id.no_records_tv)");
        this.f39246l = (TextView) findViewById8;
    }

    private final void d(float[] fArr) {
        if (((int) fArr[2]) == 0) {
            this.f39244j.setVisibility(8);
            return;
        }
        this.f39244j.setVisibility(0);
        TextView textView = this.f39241g;
        Context context = getContext();
        float f10 = fArr[2];
        textView.setText(context.getString(((int) f10) == 1 ? c.k.home_care_antivirus_time_num : c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf((int) f10)}));
    }

    private final void e(float[] fArr) {
        if (((int) fArr[1]) == 0) {
            this.f39245k.setVisibility(8);
            return;
        }
        this.f39245k.setVisibility(0);
        TextView textView = this.f39242h;
        Context context = getContext();
        float f10 = fArr[1];
        textView.setText(context.getString(((int) f10) == 1 ? c.k.home_care_antivirus_time_num : c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf((int) f10)}));
    }

    private final void f(float[] fArr) {
        if (((int) fArr[0]) == 0) {
            this.f39243i.setVisibility(8);
            return;
        }
        this.f39243i.setVisibility(0);
        TextView textView = this.f39240f;
        Context context = getContext();
        float f10 = fArr[0];
        textView.setText(context.getString(((int) f10) == 1 ? c.k.home_care_antivirus_time_num : c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf((int) f10)}));
    }

    public void a(@NotNull Canvas canvas, float f10, float f11) {
        int i10;
        f0.p(canvas, "canvas");
        super.a(canvas, f10, f11);
        Paint paint = new Paint();
        a.e eVar = this.f39238d;
        if (eVar != null) {
            Context context = getContext();
            f0.o(context, "context");
            i10 = eVar.b(context, c.a.color_report_barchart_dataset_start);
        } else {
            i10 = ContextCompat.getColor(getContext(), c.a.color_report_barchart_dataset_start);
        }
        paint.setColor(i10);
        paint.setStrokeWidth((float) com.tplink.libtputility.platform.a.b(getContext(), 1.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        g b10 = b(f10, f11);
        if (f11 > b10.f20848d + f11 + ((float) getHeight())) {
            canvas.drawLine(f10, f11, f10, b10.f20848d + f11 + ((float) getHeight()), paint);
        }
    }

    @NotNull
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

    public void c(@NotNull Entry entry, @NotNull d dVar) {
        f0.p(entry, "e");
        f0.p(dVar, "highlight");
        BarEntry barEntry = (BarEntry) entry;
        float[] K = barEntry.K();
        this.f39239e.setText(b.h(6 - ((int) barEntry.o())));
        f0.o(K, "yValue");
        f(K);
        d(K);
        e(K);
        TextView textView = this.f39246l;
        int i10 = 0;
        if (!(((int) K[0]) == 0 && ((int) K[1]) == 0 && ((int) K[2]) == 0)) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        super.c(entry, dVar);
    }

    @NotNull
    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }

    @Nullable
    public final a.e getResourcesDelegate() {
        return this.f39238d;
    }

    public final void setResourcesDelegate(@Nullable a.e eVar) {
        this.f39238d = eVar;
    }
}
