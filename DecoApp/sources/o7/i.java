package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33922a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final t f33923b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33924c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33925d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33926e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33927f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f33928g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f33929h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33930i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33931j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f33932k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f33933l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f33934m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final u f33935n;

    private i(@NonNull NestedScrollView nestedScrollView, @NonNull t tVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull u uVar) {
        this.f33922a = nestedScrollView;
        this.f33923b = tVar;
        this.f33924c = tPConstraintCardView;
        this.f33925d = tPTwoLineItemView;
        this.f33926e = tPConstraintCardView2;
        this.f33927f = tPSingleLineItemView;
        this.f33928g = tPConstraintCardView3;
        this.f33929h = tPTwoLineItemView2;
        this.f33930i = tPConstraintCardView4;
        this.f33931j = tPTwoLineItemView3;
        this.f33932k = button;
        this.f33933l = tPConstraintCardView5;
        this.f33934m = tPSingleLineItemView2;
        this.f33935n = uVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0088, code lost:
        r1 = com.tplink.apps.feature.internet.c.b.pppoe_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o7.i a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.internet.c.b.dynamic_ip_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009e
            o7.t r5 = o7.t.a(r2)
            int r1 = com.tplink.apps.feature.internet.c.b.internet_connection_type_card
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.internet_connection_type_item
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.internet_ipv6_enable_card
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.internet_ipv6_enable_item
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.list.TPSingleLineItemView r9 = (com.tplink.design.list.TPSingleLineItemView) r9
            if (r9 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.ipv6_assigned_type_card
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.card.TPConstraintCardView r10 = (com.tplink.design.card.TPConstraintCardView) r10
            if (r10 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.ipv6_assigned_type_item
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.ipv6_dns_address_card
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.ipv6_dns_address_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.mp_delete_profile_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.Button r14 = (android.widget.Button) r14
            if (r14 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.mp_internet_advance_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.mp_internet_advance_item
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.internet.c.b.pppoe_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009e
            o7.u r17 = o7.u.a(r2)
            o7.i r1 = new o7.i
            r4 = r0
            androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r1
        L_0x009e:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.i.a(android.view.View):o7.i");
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_ipv6_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33922a;
    }
}
