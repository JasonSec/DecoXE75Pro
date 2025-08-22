package com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import i8.i;
import org.libpag.PAGFile;

@AndroidEntryPoint
public class KidShieldLocationGetFragment extends b<i> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f37866u = "pag/parentalcontrol/pag_kid_shield_location_get.pag";

    private void M1() {
        ((i) this.f28066b).f48060f.setComposition(PAGFile.Load(getResources().getAssets(), f37866u));
        ((i) this.f28066b).f48060f.setRepeatCount(0);
        ((i) this.f28066b).f48060f.play();
    }

    public static KidShieldLocationGetFragment N1(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        KidShieldLocationGetFragment kidShieldLocationGetFragment = new KidShieldLocationGetFragment();
        kidShieldLocationGetFragment.setArguments(bundle);
        return kidShieldLocationGetFragment;
    }

    /* access modifiers changed from: protected */
    public void E1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public i q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return i.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        M1();
        ((i) this.f28066b).f48061g.setText(getString(c.f.parent_control_kids_location_get_tip, this.f37728l.getProfileName()));
        g.g(((i) this.f28066b).f48061g).t();
    }
}
