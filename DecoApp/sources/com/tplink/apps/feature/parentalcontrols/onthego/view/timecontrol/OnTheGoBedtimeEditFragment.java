package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import androidx.lifecycle.a1;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class OnTheGoBedtimeEditFragment extends a {
    public static OnTheGoBedtimeEditFragment o2(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putString(AtHomeBaseActivity.S, str);
        OnTheGoBedtimeEditFragment onTheGoBedtimeEditFragment = new OnTheGoBedtimeEditFragment();
        onTheGoBedtimeEditFragment.setArguments(bundle);
        return onTheGoBedtimeEditFragment;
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
