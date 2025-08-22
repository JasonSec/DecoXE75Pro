package s7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34896a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34897b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f34898c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f34899d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f34900e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f34901f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f34902g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f34903h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f34904i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f34905j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final NestedScrollView f34906k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f34907l;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull NestedScrollView nestedScrollView, @NonNull g gVar) {
        this.f34896a = constraintLayout;
        this.f34897b = tPConstraintCardView;
        this.f34898c = tPTwoLineItemView;
        this.f34899d = tPSingleLineItemView;
        this.f34900e = tPTwoLineItemView2;
        this.f34901f = tPTwoLineItemView3;
        this.f34902g = tPTwoLineItemView4;
        this.f34903h = tPTwoLineItemView5;
        this.f34904i = tPTwoLineItemView6;
        this.f34905j = tPSingleLineItemView2;
        this.f34906k = nestedScrollView;
        this.f34907l = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        r0 = com.tplink.apps.feature.ip.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static s7.i a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.ip.c.b.cv_lan_setting
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_connection_type
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.list.TPTwoLineItemView r5 = (com.tplink.design.list.TPTwoLineItemView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_flow_control
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_gateway
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_ip
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_primary_dns
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_secondary_dns
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            com.tplink.design.list.TPTwoLineItemView r10 = (com.tplink.design.list.TPTwoLineItemView) r10
            if (r10 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_subnet_mask
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.item_title
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.sv_main
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            androidx.core.widget.NestedScrollView r13 = (androidx.core.widget.NestedScrollView) r13
            if (r13 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            a7.g r14 = a7.g.a(r1)
            s7.i r0 = new s7.i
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
        throw new UnsupportedOperationException("Method not decompiled: s7.i.a(android.view.View):s7.i");
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_lan_setting_ap_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34896a;
    }
}
