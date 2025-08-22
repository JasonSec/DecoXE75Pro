package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.image.TPImageView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.widget.ArcView;
import com.tplink.lib.networktoolsbox.ui.monitor.view.TPNestedScrollView;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f66478a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f66479b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPImageView f66480c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageButton f66481d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f66482e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final FrameLayout f66483f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ArcView f66484g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final CoordinatorLayout f66485h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPNestedScrollView f66486i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final View f66487j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPMaterialToolBar f66488k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f66489l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RecyclerView f66490m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f66491n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66492o;

    private k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPImageView tPImageView, @NonNull ImageButton imageButton, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull FrameLayout frameLayout, @NonNull ArcView arcView, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TPNestedScrollView tPNestedScrollView, @NonNull View view, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView2) {
        this.f66478a = coordinatorLayout;
        this.f66479b = appBarLayout;
        this.f66480c = tPImageView;
        this.f66481d = imageButton;
        this.f66482e = tPCollapsingToolbarLayout;
        this.f66483f = frameLayout;
        this.f66484g = arcView;
        this.f66485h = coordinatorLayout2;
        this.f66486i = tPNestedScrollView;
        this.f66487j = view;
        this.f66488k = tPMaterialToolBar;
        this.f66489l = textView;
        this.f66490m = recyclerView;
        this.f66491n = constraintLayout;
        this.f66492o = textView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0052, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.space;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.k a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.lib.networktoolsbox.c.i.appbar
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
            if (r5 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.bg_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.image.TPImageView r6 = (com.tplink.design.image.TPImageView) r6
            if (r6 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.close_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.ImageButton r7 = (android.widget.ImageButton) r7
            if (r7 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.ctl_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.layout.TPCollapsingToolbarLayout r8 = (com.tplink.design.layout.TPCollapsingToolbarLayout) r8
            if (r8 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.fragment_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            if (r9 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.monitor_back_end_view
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.lib.networktoolsbox.common.widget.ArcView r10 = (com.tplink.lib.networktoolsbox.common.widget.ArcView) r10
            if (r10 == 0) goto L_0x009c
            r11 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r11
            int r1 = com.tplink.lib.networktoolsbox.c.i.scrollview
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.lib.networktoolsbox.ui.monitor.view.TPNestedScrollView r12 = (com.tplink.lib.networktoolsbox.ui.monitor.view.TPNestedScrollView) r12
            if (r12 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.space
            android.view.View r13 = t1.d.a(r0, r1)
            if (r13 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.topbar.TPMaterialToolBar r14 = (com.tplink.design.topbar.TPMaterialToolBar) r14
            if (r14 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_wifi_info
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_grid
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            androidx.recyclerview.widget.RecyclerView r16 = (androidx.recyclerview.widget.RecyclerView) r16
            if (r16 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_rl
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            androidx.constraintlayout.widget.ConstraintLayout r17 = (androidx.constraintlayout.widget.ConstraintLayout) r17
            if (r17 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x009c
            ic.k r0 = new ic.k
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r0
        L_0x009c:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.k.a(android.view.View):ic.k");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_monitor, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f66478a;
    }
}
