package com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import i8.w;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class KidShieldAuthorizationGuideFragment extends BaseMvvmModalSheet<w> {
    /* access modifiers changed from: private */
    public String V1;
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public String f37862b2;

    /* renamed from: i2  reason: collision with root package name */
    private View.OnClickListener f37863i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f37864v2;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            String u32;
            String v32;
            String str;
            if (i10 != 1) {
                u32 = KidShieldAuthorizationGuideFragment.this.V1;
                v32 = KidShieldAuthorizationGuideFragment.this.f37862b2;
                str = "iOS";
            } else {
                u32 = KidShieldAuthorizationGuideFragment.this.V1;
                v32 = KidShieldAuthorizationGuideFragment.this.f37862b2;
                str = "Android";
            }
            return KidShieldAuthorizationGuideDetailFragment.N1(u32, v32, str);
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void A3() {
        ((w) this.Y).f48186e.setAdapter(new a(this));
        ((w) this.Y).f48186e.setCurrentItem(0, true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void B3(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? c.h.parent_controls_random_mac_ios : c.h.parent_controls_random_mac_android);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f37864v2 == null) {
            this.f37864v2 = new sb.c();
        }
        if (!this.f37864v2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/guide/KidShieldAuthorizationGuideFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            View.OnClickListener onClickListener = this.f37863i2;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismissAllowingStateLoss();
        }
    }

    public static KidShieldAuthorizationGuideFragment D3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        KidShieldAuthorizationGuideFragment kidShieldAuthorizationGuideFragment = new KidShieldAuthorizationGuideFragment();
        kidShieldAuthorizationGuideFragment.setArguments(bundle);
        return kidShieldAuthorizationGuideFragment;
    }

    private void x3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getString(OnTheGoProfileCreateFragment.M3);
            this.f37862b2 = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
    }

    private void y3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.sheet_kid_shield_location_access_tab));
        U1(Boolean.FALSE);
    }

    private void z3() {
        A3();
        T t10 = this.Y;
        new com.google.android.material.tabs.d(((w) t10).f48184c, ((w) t10).f48186e, new d()).a();
    }

    public void E3(View.OnClickListener onClickListener) {
        this.f37863i2 = onClickListener;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        y3();
        x3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
        ((w) this.Y).f48183b.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public w G2(@NonNull View view, @Nullable Bundle bundle) {
        return w.a(view);
    }
}
