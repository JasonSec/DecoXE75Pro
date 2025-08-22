package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33904a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33905b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f33906c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final r f33907d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final s f33908e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33909f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33910g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f33911h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f33912i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final v f33913j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f33914k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f33915l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f33916m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextField f33917n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f33918o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final w f33919p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final v f33920q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final x f33921r;

    private h(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout, @NonNull r rVar, @NonNull s sVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull v vVar, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull w wVar, @NonNull v vVar2, @NonNull x xVar) {
        this.f33904a = nestedScrollView;
        this.f33905b = tPConstraintCardView;
        this.f33906c = constraintLayout;
        this.f33907d = rVar;
        this.f33908e = sVar;
        this.f33909f = tPConstraintCardView2;
        this.f33910g = tPTwoLineItemView;
        this.f33911h = tPConstraintCardView3;
        this.f33912i = tPSingleLineItemView;
        this.f33913j = vVar;
        this.f33914k = button;
        this.f33915l = tPConstraintCardView4;
        this.f33916m = tPSingleLineItemView2;
        this.f33917n = tPTextField;
        this.f33918o = textView;
        this.f33919p = wVar;
        this.f33920q = vVar2;
        this.f33921r = xVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
        r1 = com.tplink.apps.feature.internet.c.b.l2tp_ppt_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a2, code lost:
        r1 = com.tplink.apps.feature.internet.c.b.pppoe_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        r1 = com.tplink.apps.feature.internet.c.b.ds_lite_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o7.h a(@androidx.annotation.NonNull android.view.View r22) {
        /*
            r0 = r22
            int r1 = com.tplink.apps.feature.internet.c.b.cc_mtu_size
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.cl_mtu_size
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.ds_lite_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.r r7 = o7.r.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.dynamic_ip_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.s r8 = o7.s.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.internet_connection_type_card
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.internet_connection_type_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPTwoLineItemView r10 = (com.tplink.design.list.TPTwoLineItemView) r10
            if (r10 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.internet_ignore_ping_card
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.internet_ignore_ping_item
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPSingleLineItemView r12 = (com.tplink.design.list.TPSingleLineItemView) r12
            if (r12 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.l2tp_ppt_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.v r13 = o7.v.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.mp_delete_profile_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.Button r14 = (android.widget.Button) r14
            if (r14 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.mp_internet_advance_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.mp_internet_advance_item
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.mtu_size
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.text.TPTextField r17 = (com.tplink.design.text.TPTextField) r17
            if (r17 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.mtu_size_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00d0
            int r1 = com.tplink.apps.feature.internet.c.b.pppoe_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.w r19 = o7.w.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.pptp_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.v r20 = o7.v.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.static_ip_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00d0
            o7.x r21 = o7.x.a(r2)
            o7.h r1 = new o7.h
            r3 = r1
            r4 = r0
            androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r1
        L_0x00d0:
            android.content.res.Resources r0 = r22.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.h.a(android.view.View):o7.h");
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_ipv4_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33904a;
    }
}
