package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47457a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f47458b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47459c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewStub f47460d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47461e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialCardView f47462f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f47463g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f47464h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f47465i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f47466j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f47467k;

    private o(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull MaterialCardView materialCardView3, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f47457a = linearLayout;
        this.f47458b = materialCardView;
        this.f47459c = tPSingleLineItemView;
        this.f47460d = viewStub;
        this.f47461e = textView;
        this.f47462f = materialCardView2;
        this.f47463g = recyclerView;
        this.f47464h = tPSingleLineItemView2;
        this.f47465i = materialCardView3;
        this.f47466j = gVar;
        this.f47467k = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.o a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.add_limit_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.google.android.material.card.MaterialCardView r4 = (com.google.android.material.card.MaterialCardView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.add_limit_tw
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            android.view.ViewStub r6 = (android.view.ViewStub) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.allow_description_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            com.google.android.material.card.MaterialCardView r8 = (com.google.android.material.card.MaterialCardView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.enable_sw
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.switch_cv
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.google.android.material.card.MaterialCardView r11 = (com.google.android.material.card.MaterialCardView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r12 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            com.tplink.design.text.TPTextView r13 = (com.tplink.design.text.TPTextView) r13
            if (r13 == 0) goto L_0x0079
            g8.o r0 = new g8.o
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
        throw new UnsupportedOperationException("Method not decompiled: g8.o.a(android.view.View):g8.o");
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_dpi_app_limits, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47457a;
    }
}
