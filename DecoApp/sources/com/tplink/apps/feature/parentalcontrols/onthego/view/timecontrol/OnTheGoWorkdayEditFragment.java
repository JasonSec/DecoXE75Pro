package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class OnTheGoWorkdayEditFragment extends f {
    private String G5 = "";

    public static OnTheGoWorkdayEditFragment d4(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoWorkdayEditFragment onTheGoWorkdayEditFragment = new OnTheGoWorkdayEditFragment();
        onTheGoWorkdayEditFragment.setArguments(bundle);
        return onTheGoWorkdayEditFragment;
    }

    /* access modifiers changed from: protected */
    public void R3() {
        String str;
        ProfileSummaryBean P4 = ((OnTheGoProfileDetailViewModel) this.V1).P4(this.f36482b2);
        if (P4 == null || P4.isIOSPlatform()) {
            str = String.format("%s, %s", new Object[]{getString(c.h.family_care_bed_time), getString(c.k.parent_control_time_control_and, getString(c.k.device_owner_daily_time_title), getString(c.h.family_care_off_time))});
        } else {
            str = String.format("%s, %s, %s", new Object[]{getString(c.f.parent_control_app_limits), getString(c.h.family_care_bed_time), getString(c.k.parent_control_time_control_and, getString(c.k.device_owner_daily_time_title), getString(c.h.family_care_off_time))});
        }
        this.O2.f47177j.setText(getString(c.h.parent_control_tm_edit_work_day_note, str));
    }

    /* access modifiers changed from: protected */
    public void t3() {
        super.t3();
        if (getArguments() != null && getArguments().containsKey(OnTheGoBaseFragment.f37725o)) {
            this.G5 = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
        ((OnTheGoProfileDetailViewModel) this.V1).e5(this.G5);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return OnTheGoProfileDetailViewModel.class;
    }
}
