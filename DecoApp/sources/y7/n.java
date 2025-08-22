package y7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35433a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f35434b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35435c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f35436d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f35437e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f35438f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f35439g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f35440h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f35441i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35442j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35443k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f35444l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f35445m;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextField tPTextField2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull g gVar) {
        this.f35433a = constraintLayout;
        this.f35434b = tPTextField;
        this.f35435c = tPConstraintCardView;
        this.f35436d = tPSingleLineItemView;
        this.f35437e = tPTwoLineItemView;
        this.f35438f = textView;
        this.f35439g = tPConstraintCardView2;
        this.f35440h = tPTwoLineItemView2;
        this.f35441i = tPTextField2;
        this.f35442j = tPTwoLineItemView3;
        this.f35443k = tPTwoLineItemView4;
        this.f35444l = tPConstraintCardView3;
        this.f35445m = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r1 = com.tplink.apps.feature.nat.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y7.n a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.nat.c.b.custom_mac_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.text.TPTextField r5 = (com.tplink.design.text.TPTextField) r5
            if (r5 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.delete_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.delete_profile_lv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.device_name_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPTwoLineItemView r8 = (com.tplink.design.list.TPTwoLineItemView) r8
            if (r8 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.ip_address_notice
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.ip_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.card.TPConstraintCardView r10 = (com.tplink.design.card.TPConstraintCardView) r10
            if (r10 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.ip_readonly_item
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.ip_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.text.TPTextField r12 = (com.tplink.design.text.TPTextField) r12
            if (r12 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.mac_readonly_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.mac_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPTwoLineItemView r14 = (com.tplink.design.list.TPTwoLineItemView) r14
            if (r14 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.name_and_mac_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0091
            a7.g r16 = a7.g.a(r2)
            y7.n r1 = new y7.n
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r1
        L_0x0091:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.n.a(android.view.View):y7.n");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_fragment_reservation_device_detail_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35433a;
    }
}
