package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47198a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f47199b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f47200c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47201d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f47202e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialDivider f47203f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47204g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f47205h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f47206i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f47207j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f47208k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f47209l;

    private d(@NonNull LinearLayout linearLayout, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull MaterialDivider materialDivider, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull g gVar) {
        this.f47198a = linearLayout;
        this.f47199b = tPTextView;
        this.f47200c = tPConstraintCardView;
        this.f47201d = recyclerView;
        this.f47202e = button;
        this.f47203f = materialDivider;
        this.f47204g = tPSingleLineItemView;
        this.f47205h = tPSingleLineItemView2;
        this.f47206i = materialCardView;
        this.f47207j = materialCardView2;
        this.f47208k = tPTwoLineItemView;
        this.f47209l = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.d a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.categories_and_apps_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.tplink.design.text.TPTextView r4 = (com.tplink.design.text.TPTextView) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.delete_btn
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.divider
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            com.tplink.design.divider.MaterialDivider r8 = (com.tplink.design.divider.MaterialDivider) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.edit_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            com.tplink.design.list.TPSingleLineItemView r9 = (com.tplink.design.list.TPSingleLineItemView) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.enable_sw
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.switch_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            com.google.android.material.card.MaterialCardView r11 = (com.google.android.material.card.MaterialCardView) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_cv
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.google.android.material.card.MaterialCardView r12 = (com.google.android.material.card.MaterialCardView) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_tw
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            a7.g r14 = a7.g.a(r1)
            g8.d r0 = new g8.d
            r3 = r15
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: g8.d.a(android.view.View):g8.d");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_dpi_edit_limits, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47198a;
    }
}
