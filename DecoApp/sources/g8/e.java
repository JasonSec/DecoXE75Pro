package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47229a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f47230b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f47231c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f47232d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47233e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f47234f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47235g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f47236h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f47237i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f47238j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialCardView f47239k;

    private e(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull g gVar, @NonNull TextView textView, @NonNull MaterialCardView materialCardView2) {
        this.f47229a = linearLayout;
        this.f47230b = tPSingleLineItemView;
        this.f47231c = materialCardView;
        this.f47232d = tPSingleLineItemView2;
        this.f47233e = tPSingleLineItemView3;
        this.f47234f = recyclerView;
        this.f47235g = tPSingleLineItemView4;
        this.f47236h = tPConstraintCardView;
        this.f47237i = gVar;
        this.f47238j = textView;
        this.f47239k = materialCardView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.e a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.item_weekday_set
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.tplink.design.list.TPSingleLineItemView r4 = (com.tplink.design.list.TPSingleLineItemView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.limit_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_custom_item
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_every_day_item
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_weekday_item
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            com.tplink.design.list.TPSingleLineItemView r9 = (com.tplink.design.list.TPSingleLineItemView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_mode_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            com.tplink.design.card.TPConstraintCardView r10 = (com.tplink.design.card.TPConstraintCardView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r11 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_content_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_set_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            com.google.android.material.card.MaterialCardView r13 = (com.google.android.material.card.MaterialCardView) r13
            if (r13 == 0) goto L_0x0079
            g8.e r0 = new g8.e
            r3 = r14
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0079:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.e.a(android.view.View):g8.e");
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_dpi_set_limits, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47229a;
    }
}
