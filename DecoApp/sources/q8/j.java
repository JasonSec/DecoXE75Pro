package q8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51720a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f51721b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f51722c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f51723d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51724e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51725f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ProgressBar f51726g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f51727h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f51728i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f51729j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f51730k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f51731l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51732m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f51733n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f51734o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f51735p;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull g gVar, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView5) {
        this.f51720a = constraintLayout;
        this.f51721b = tPConstraintCardView;
        this.f51722c = group;
        this.f51723d = tPBlankView;
        this.f51724e = textView;
        this.f51725f = textView2;
        this.f51726g = progressBar;
        this.f51727h = tPConstraintCardView2;
        this.f51728i = tPConstraintCardView3;
        this.f51729j = recyclerView;
        this.f51730k = tPConstraintCardView4;
        this.f51731l = textView3;
        this.f51732m = textView4;
        this.f51733n = gVar;
        this.f51734o = tPSingleLineItemView;
        this.f51735p = textView5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q8.j a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.cv_delete_info
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.group_history_info
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.constraintlayout.widget.Group r6 = (androidx.constraintlayout.widget.Group) r6
            if (r6 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.no_ports_blank_view
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.blank.TPBlankView r7 = (com.tplink.design.blank.TPBlankView) r7
            if (r7 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.open_ports_data_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.open_ports_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.pb_scan
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.ProgressBar r10 = (android.widget.ProgressBar) r10
            if (r10 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.port_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.port_result_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.recyclerview_scan_port
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            androidx.recyclerview.widget.RecyclerView r13 = (androidx.recyclerview.widget.RecyclerView) r13
            if (r13 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.target_host_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
            if (r14 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.target_host_data_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.target_host_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b5
            a7.g r17 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_delete_info
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.list.TPSingleLineItemView r18 = (com.tplink.design.list.TPSingleLineItemView) r18
            if (r18 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.security.norton.c.C0342c.tv_test_time
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00b5
            q8.j r1 = new q8.j
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b5:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.j.a(android.view.View):q8.j");
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_fragment_port_checker_scan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51720a;
    }
}
