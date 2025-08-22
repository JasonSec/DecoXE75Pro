package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import androidx.lifecycle.a1;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.u;

@AndroidEntryPoint
public class OnTheGoOffTimeEditFragment extends c {
    public static OnTheGoOffTimeEditFragment q2(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putString(AtHomeBaseActivity.S, str);
        OnTheGoOffTimeEditFragment onTheGoOffTimeEditFragment = new OnTheGoOffTimeEditFragment();
        onTheGoOffTimeEditFragment.setArguments(bundle);
        return onTheGoOffTimeEditFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ((u) this.f28066b).f47634d.setText(c.f.kid_shield_off_time_note);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public a1 w1() {
        return getActivity() != null ? requireActivity() : this;
    }
}
