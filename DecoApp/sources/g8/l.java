package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47375a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47376b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47377c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Layer f47378d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47379e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Layer f47380f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f47381g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f47382h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f47383i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f47384j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final CirqueTimePickerClockView f47385k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f47386l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f47387m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f47388n;

    private l(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Layer layer, @NonNull TextView textView3, @NonNull Layer layer2, @NonNull TextView textView4, @NonNull NestedScrollView nestedScrollView2, @NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull CirqueTimePickerClockView cirqueTimePickerClockView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f47375a = nestedScrollView;
        this.f47376b = textView;
        this.f47377c = textView2;
        this.f47378d = layer;
        this.f47379e = textView3;
        this.f47380f = layer2;
        this.f47381g = textView4;
        this.f47382h = nestedScrollView2;
        this.f47383i = materialCardView;
        this.f47384j = materialCardView2;
        this.f47385k = cirqueTimePickerClockView;
        this.f47386l = tPConstraintCardView;
        this.f47387m = tPSingleLineItemView;
        this.f47388n = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007f, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.l a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bed_time_begin_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bed_time_end_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.constraintlayout.helper.widget.Layer r7 = (androidx.constraintlayout.helper.widget.Layer) r7
            if (r7 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.get_up_item
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.getup_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.constraintlayout.helper.widget.Layer r9 = (androidx.constraintlayout.helper.widget.Layer) r9
            if (r9 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.go_to_bed_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0093
            r11 = r0
            androidx.core.widget.NestedScrollView r11 = (androidx.core.widget.NestedScrollView) r11
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.switch_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.google.android.material.card.MaterialCardView r12 = (com.google.android.material.card.MaterialCardView) r12
            if (r12 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.sync_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.google.android.material.card.MaterialCardView r13 = (com.google.android.material.card.MaterialCardView) r13
            if (r13 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_picker_clock_view
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView r14 = (com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView) r14
            if (r14 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_picker_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_switch_item
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x0093
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0093
            a7.g r17 = a7.g.a(r2)
            g8.l r0 = new g8.l
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
        L_0x0093:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.l.a(android.view.View):g8.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_bedtime_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47375a;
    }
}
