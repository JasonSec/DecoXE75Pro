package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;

public final class s1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53215a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53216b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f53217c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialToolbar f53218d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final a2 f53219e;

    private s1(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull MaterialToolbar materialToolbar, @NonNull a2 a2Var) {
        this.f53215a = constraintLayout;
        this.f53216b = appBarLayout;
        this.f53217c = button;
        this.f53218d = materialToolbar;
        this.f53219e = a2Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.tv_ntest;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.s1 a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.appbar
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.btn_done
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r8, r0)
            r6 = r1
            com.google.android.material.appbar.MaterialToolbar r6 = (com.google.android.material.appbar.MaterialToolbar) r6
            if (r6 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.tv_ntest
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            y8.a2 r7 = y8.a2.a(r1)
            y8.s1 r0 = new y8.s1
            r3 = r8
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.s1.a(android.view.View):y8.s1");
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_light_strip_placement_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53215a;
    }
}
