package y7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35420a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f35421b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f35422c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35423d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f35424e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f35425f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f35426g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialButton f35427h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f35428i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35429j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f35430k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f35431l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f35432m;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull MaterialButton materialButton, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull g gVar) {
        this.f35420a = constraintLayout;
        this.f35421b = barrier;
        this.f35422c = group;
        this.f35423d = tPConstraintCardView;
        this.f35424e = tPTextField;
        this.f35425f = tPTextField2;
        this.f35426g = tPTextField3;
        this.f35427h = materialButton;
        this.f35428i = tPTwoLineItemView;
        this.f35429j = tPTwoLineItemView2;
        this.f35430k = tPConstraintCardView2;
        this.f35431l = tPConstraintCardView3;
        this.f35432m = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r1 = com.tplink.apps.feature.nat.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y7.m a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.nat.c.b.barrier
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Barrier r5 = (androidx.constraintlayout.widget.Barrier) r5
            if (r5 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.client_binding_items_group
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.constraintlayout.widget.Group r6 = (androidx.constraintlayout.widget.Group) r6
            if (r6 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.client_ip_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.client_ip_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.text.TPTextField r8 = (com.tplink.design.text.TPTextField) r8
            if (r8 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.custom_ip_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.text.TPTextField r9 = (com.tplink.design.text.TPTextField) r9
            if (r9 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.custom_mac_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.text.TPTextField r10 = (com.tplink.design.text.TPTextField) r10
            if (r10 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.delete_rule_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.google.android.material.button.MaterialButton r11 = (com.google.android.material.button.MaterialButton) r11
            if (r11 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.device_mac_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPTwoLineItemView r12 = (com.tplink.design.list.TPTwoLineItemView) r12
            if (r12 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.device_name_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.nat.c.b.ip_and_mac_input_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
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
            y7.m r1 = new y7.m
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
        throw new UnsupportedOperationException("Method not decompiled: y7.m.a(android.view.View):y7.m");
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_fragment_ip_mac_binding_detail_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35420a;
    }
}
