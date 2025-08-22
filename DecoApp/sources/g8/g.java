package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f47269a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f47270b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CollapsingToolbarLayout f47271c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewStub f47272d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f47273e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f47274f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f47275g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ShapeableImageView f47276h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f47277i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f47278j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialToolbar f47279k;

    private g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull ViewStub viewStub, @NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ShapeableImageView shapeableImageView, @NonNull TPTextView tPTextView, @NonNull NestedScrollView nestedScrollView, @NonNull MaterialToolbar materialToolbar) {
        this.f47269a = coordinatorLayout;
        this.f47270b = appBarLayout;
        this.f47271c = collapsingToolbarLayout;
        this.f47272d = viewStub;
        this.f47273e = view;
        this.f47274f = constraintLayout;
        this.f47275g = tPUnderlineButton;
        this.f47276h = shapeableImageView;
        this.f47277i = tPTextView;
        this.f47278j = nestedScrollView;
        this.f47279k = materialToolbar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_bg_iv;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.g a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.app_bar
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.collapse_tl
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.google.android.material.appbar.CollapsingToolbarLayout r5 = (com.google.android.material.appbar.CollapsingToolbarLayout) r5
            if (r5 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.content_view_stub
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            android.view.ViewStub r6 = (android.view.ViewStub) r6
            if (r6 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_bg_iv
            android.view.View r7 = t1.d.a(r14, r0)
            if (r7 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_cl
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_edit_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            com.tplink.design.button.TPUnderlineButton r9 = (com.tplink.design.button.TPUnderlineButton) r9
            if (r9 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_iv
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            com.google.android.material.imageview.ShapeableImageView r10 = (com.google.android.material.imageview.ShapeableImageView) r10
            if (r10 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.profile_name_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.text.TPTextView r11 = (com.tplink.design.text.TPTextView) r11
            if (r11 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.scroll_view
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            androidx.core.widget.NestedScrollView r12 = (androidx.core.widget.NestedScrollView) r12
            if (r12 == 0) goto L_0x0075
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            com.google.android.material.appbar.MaterialToolbar r13 = (com.google.android.material.appbar.MaterialToolbar) r13
            if (r13 == 0) goto L_0x0075
            g8.g r0 = new g8.g
            r3 = r14
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0075:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.g.a(android.view.View):g8.g");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_parent_control_profile_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f47269a;
    }
}
