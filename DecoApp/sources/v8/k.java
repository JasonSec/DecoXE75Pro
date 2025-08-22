package v8;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f52326a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52327b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f52328c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52329d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f52330e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52331f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FragmentContainerView f52332g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f52333h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52334i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f52335j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RelativeLayout f52336k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final CoordinatorLayout f52337l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final FragmentContainerView f52338m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final LinearLayout f52339n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPRefreshLayout f52340o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final h f52341p;

    private k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView2, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView3, @NonNull NestedScrollView nestedScrollView, @NonNull RelativeLayout relativeLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull FragmentContainerView fragmentContainerView2, @NonNull LinearLayout linearLayout, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull h hVar) {
        this.f52326a = coordinatorLayout;
        this.f52327b = tPConstraintCardView;
        this.f52328c = button;
        this.f52329d = textView;
        this.f52330e = constraintLayout;
        this.f52331f = textView2;
        this.f52332g = fragmentContainerView;
        this.f52333h = tPLoadingIndicator;
        this.f52334i = textView3;
        this.f52335j = nestedScrollView;
        this.f52336k = relativeLayout;
        this.f52337l = coordinatorLayout2;
        this.f52338m = fragmentContainerView2;
        this.f52339n = linearLayout;
        this.f52340o = tPRefreshLayout;
        this.f52341p = hVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0097, code lost:
        r1 = com.tplink.apps.feature.smart.management.c.e.topBar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.k a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = com.tplink.apps.feature.smart.management.c.e.banner_container_fl
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.btn_start
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.Button r6 = (android.widget.Button) r6
            if (r6 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.device_empty_add_tips
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.device_empty_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.device_empty_tips
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.iot_client_fcv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.fragment.app.FragmentContainerView r10 = (androidx.fragment.app.FragmentContainerView) r10
            if (r10 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.loading_indicator
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.indicator.TPLoadingIndicator r11 = (com.tplink.design.indicator.TPLoadingIndicator) r11
            if (r11 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.manager_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.nested_scroll_view
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            androidx.core.widget.NestedScrollView r13 = (androidx.core.widget.NestedScrollView) r13
            if (r13 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.pag_view
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.RelativeLayout r14 = (android.widget.RelativeLayout) r14
            if (r14 == 0) goto L_0x00ab
            r15 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r15 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r15
            int r1 = com.tplink.apps.feature.smart.management.c.e.smart_action_fcv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            androidx.fragment.app.FragmentContainerView r16 = (androidx.fragment.app.FragmentContainerView) r16
            if (r16 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.smart_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.LinearLayout r17 = (android.widget.LinearLayout) r17
            if (r17 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.smart_refresh_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.layout.TPRefreshLayout r18 = (com.tplink.design.layout.TPRefreshLayout) r18
            if (r18 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.management.c.e.topBar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00ab
            a7.h r19 = a7.h.a(r2)
            v8.k r0 = new v8.k
            r3 = r0
            r4 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
        L_0x00ab:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.k.a(android.view.View):v8.k");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f52326a;
    }
}
