package com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import b7.a;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import dagger.hilt.android.AndroidEntryPoint;
import i8.g;

@AndroidEntryPoint
public class KidShieldAuthorizationGuideDetailFragment extends a<g> {

    /* renamed from: v  reason: collision with root package name */
    public static final String f37856v = "model_type";

    /* renamed from: w  reason: collision with root package name */
    public static final String f37857w = "Android";

    /* renamed from: x  reason: collision with root package name */
    public static final String f37858x = "iOS";

    /* renamed from: y  reason: collision with root package name */
    private static final String f37859y = "pag/parentalcontrol/pag_kid_shield_location_open_ios.pag";

    /* renamed from: z  reason: collision with root package name */
    private static final String f37860z = "pag/parentalcontrol/pag_kid_shield_location_open_android.pag";

    /* renamed from: u  reason: collision with root package name */
    private String f37861u = "Android";

    private void M1() {
        ((g) this.f28066b).f48035k.setComposition(a.j(requireContext(), "Android".equals(this.f37861u) ? f37860z : f37859y));
        ((g) this.f28066b).f48035k.setRepeatCount(0);
        ((g) this.f28066b).f48035k.play();
    }

    public static KidShieldAuthorizationGuideDetailFragment N1(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        bundle.putString("model_type", str3);
        KidShieldAuthorizationGuideDetailFragment kidShieldAuthorizationGuideDetailFragment = new KidShieldAuthorizationGuideDetailFragment();
        kidShieldAuthorizationGuideDetailFragment.setArguments(bundle);
        return kidShieldAuthorizationGuideDetailFragment;
    }

    /* access modifiers changed from: protected */
    public void E1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public g q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return g.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null && getArguments().containsKey("model_type")) {
            this.f37861u = getArguments().getString("model_type");
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        M1();
        int i10 = 0;
        ((g) this.f28066b).f48026b.setVisibility("Android".equals(this.f37861u) ? 0 : 8);
        Group group = ((g) this.f28066b).f48031g;
        if ("Android".equals(this.f37861u)) {
            i10 = 8;
        }
        group.setVisibility(i10);
    }
}
