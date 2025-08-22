package com.tplink.apps.feature.security.homeshield.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import b7.b;
import com.github.mikephil.charting.components.MarkerView;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J \u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/security/homeshield/view/TPBarChartDateMarkerView;", "Lcom/github/mikephil/charting/components/MarkerView;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/d;", "highlight", "Lkotlin/d1;", "c", "", "posX", "posY", "Lcom/github/mikephil/charting/utils/g;", "b", "getOffset", "Landroid/graphics/Canvas;", "canvas", "a", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "d", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "getResourcesDelegate", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "setResourcesDelegate", "(Lcom/tplink/apps/architecture/lifecycle/a$e;)V", "resourcesDelegate", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "dateText", "f", "timesText", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class TPBarChartDateMarkerView extends MarkerView {
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a.e f39315d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final TextView f39316e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final TextView f39317f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TPBarChartDateMarkerView(@NotNull Context context) {
        super(context, c.d.layout_tp_bar_chart_date_marker_view);
        f0.p(context, "context");
        View findViewById = findViewById(c.C0341c.date_tv);
        f0.o(findViewById, "findViewById(R.id.date_tv)");
        this.f39316e = (TextView) findViewById;
        View findViewById2 = findViewById(c.C0341c.times_tv);
        f0.o(findViewById2, "findViewById(R.id.times_tv)");
        this.f39317f = (TextView) findViewById2;
    }

    public void a(@NotNull Canvas canvas, float f10, float f11) {
        int i10;
        f0.p(canvas, "canvas");
        super.a(canvas, f10, f11);
        Paint paint = new Paint();
        a.e eVar = this.f39315d;
        if (eVar != null) {
            Context context = getContext();
            f0.o(context, "context");
            i10 = eVar.b(context, c.a.antivirus_security_bar_chart_click);
        } else {
            i10 = ContextCompat.getColor(getContext(), c.a.antivirus_security_bar_chart_click);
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
        String str;
        f0.p(entry, "e");
        f0.p(dVar, "highlight");
        this.f39316e.setText(b.h(6 - ((int) entry.o())));
        TextView textView = this.f39317f;
        if (((int) entry.d()) == 1) {
            str = getContext().getString(c.k.home_care_antivirus_time_num, new Object[]{Integer.valueOf((int) entry.d())});
        } else {
            str = getContext().getString(c.k.home_care_antivirus_times_num, new Object[]{Integer.valueOf((int) entry.d())});
        }
        textView.setText(str);
        super.c(entry, dVar);
    }

    @NotNull
    public g getOffset() {
        return new g(((float) (-getWidth())) / 2.0f, (float) (-getChartView().getHeight()));
    }

    @Nullable
    public final a.e getResourcesDelegate() {
        return this.f39315d;
    }

    public final void setResourcesDelegate(@Nullable a.e eVar) {
        this.f39315d = eVar;
    }
}
