package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51668a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f51669b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51670c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f51671d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f51672e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f51673f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f51674g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f51675h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f51676i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f51677j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f51678k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f51679l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final a7.g f51680m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f51681n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f51682o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f51683p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f51684q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f51685r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f51686s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f51687t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f51688u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f51689v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f51690w;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull Group group, @NonNull Group group2, @NonNull Group group3, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull a7.g gVar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f51668a = constraintLayout;
        this.f51669b = button;
        this.f51670c = tPConstraintCardView;
        this.f51671d = tPTextField;
        this.f51672e = group;
        this.f51673f = group2;
        this.f51674g = group3;
        this.f51675h = imageView;
        this.f51676i = tPConstraintCardView2;
        this.f51677j = recyclerView;
        this.f51678k = constraintLayout2;
        this.f51679l = tPConstraintCardView3;
        this.f51680m = gVar;
        this.f51681n = textView;
        this.f51682o = textView2;
        this.f51683p = textView3;
        this.f51684q = textView4;
        this.f51685r = textView5;
        this.f51686s = tPSingleLineItemView;
        this.f51687t = textView6;
        this.f51688u = textView7;
        this.f51689v = textView8;
        this.f51690w = textView9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        r1 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q8.g a(@androidx.annotation.NonNull android.view.View r27) {
        /*
            r0 = r27
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.btn_scan
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.cv_select_from_client_list
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.et_target_host
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.text.TPTextField r7 = (com.tplink.design.text.TPTextField) r7
            if (r7 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.group_no_wifi
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.Group r8 = (androidx.constraintlayout.widget.Group) r8
            if (r8 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.group_recent_test
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.constraintlayout.widget.Group r9 = (androidx.constraintlayout.widget.Group) r9
            if (r9 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.group_scanning_info
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.widget.Group r10 = (androidx.constraintlayout.widget.Group) r10
            if (r10 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.iv_no_wifi
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            if (r11 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.recent_test_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.recyclerview_recent_test
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            androidx.recyclerview.widget.RecyclerView r13 = (androidx.recyclerview.widget.RecyclerView) r13
            if (r13 == 0) goto L_0x00ff
            r14 = r0
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.target_host_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.card.TPConstraintCardView r15 = (com.tplink.design.card.TPConstraintCardView) r15
            if (r15 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00ff
            a7.g r16 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_no_wifi_v1
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_no_wifi_v2
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_recent_test
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_recent_test_tips
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.TextView r20 = (android.widget.TextView) r20
            if (r20 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_scan_current_device
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_select_from_client_list
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            com.tplink.design.list.TPSingleLineItemView r22 = (com.tplink.design.list.TPSingleLineItemView) r22
            if (r22 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_tips
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            android.widget.TextView r23 = (android.widget.TextView) r23
            if (r23 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_title
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            android.widget.TextView r24 = (android.widget.TextView) r24
            if (r24 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_unconnected
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x00ff
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_wifi
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            android.widget.TextView r26 = (android.widget.TextView) r26
            if (r26 == 0) goto L_0x00ff
            q8.g r0 = new q8.g
            r3 = r0
            r4 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return r0
        L_0x00ff:
            android.content.res.Resources r0 = r27.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.g.a(android.view.View):q8.g");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_fragment_norton_port_checker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51668a;
    }
}
