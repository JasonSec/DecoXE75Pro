package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33288a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33289b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTimePickerView f33290c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33291d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33292e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33293f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f33294g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f33295h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f33296i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTimePickerView f33297j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f33298k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f33299l;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TextView textView, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull g gVar) {
        this.f33288a = constraintLayout;
        this.f33289b = tPSingleLineItemView;
        this.f33290c = tPTimePickerView;
        this.f33291d = tPTwoLineItemView;
        this.f33292e = tPConstraintCardView;
        this.f33293f = tPSingleLineItemView2;
        this.f33294g = tPConstraintCardView2;
        this.f33295h = group;
        this.f33296i = textView;
        this.f33297j = tPTimePickerView2;
        this.f33298k = tPTwoLineItemView2;
        this.f33299l = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.d a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.always_on_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.tplink.design.list.TPSingleLineItemView r4 = (com.tplink.design.list.TPSingleLineItemView) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.from_picker_view
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.picker.TPTimePickerView r5 = (com.tplink.design.picker.TPTimePickerView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.from_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            com.tplink.design.list.TPTwoLineItemView r6 = (com.tplink.design.list.TPTwoLineItemView) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.period_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.period_on_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_group
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            androidx.constraintlayout.widget.Group r10 = (androidx.constraintlayout.widget.Group) r10
            if (r10 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_time_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.to_picker_view
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.tplink.design.picker.TPTimePickerView r12 = (com.tplink.design.picker.TPTimePickerView) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.to_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            a7.g r14 = a7.g.a(r1)
            j7.d r0 = new j7.d
            r3 = r15
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0084:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.d.a(android.view.View):j7.d");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_activity_eco_mode_select_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33288a;
    }
}
