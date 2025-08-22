package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33555a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33556b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33557c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33558d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f33559e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33560f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f33561g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f33562h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33563i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33564j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33565k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f33566l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f33567m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f33568n;

    private u(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView2, @NonNull g gVar) {
        this.f33555a = constraintLayout;
        this.f33556b = tPSingleLineItemView;
        this.f33557c = tPConstraintCardView;
        this.f33558d = tPTwoLineItemView;
        this.f33559e = recyclerView;
        this.f33560f = tPTwoLineItemView2;
        this.f33561g = tPSingleLineItemView2;
        this.f33562h = tPConstraintCardView2;
        this.f33563i = tPConstraintCardView3;
        this.f33564j = tPTwoLineItemView3;
        this.f33565k = textView;
        this.f33566l = tPConstraintCardView4;
        this.f33567m = textView2;
        this.f33568n = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.u a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.all_smart_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.all_smart_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_control_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_device_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.effective_item
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.manually_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.manually_set_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.power_mode_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.power_save_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.smart_mode
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.smart_mode_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.smart_mode_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009d
            a7.g r17 = a7.g.a(r2)
            j7.u r1 = new j7.u
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r1
        L_0x009d:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.u.a(android.view.View):j7.u");
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_smart_settings, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33555a;
    }
}
