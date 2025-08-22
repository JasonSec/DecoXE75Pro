package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import androidx.fragment.app.Fragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileInsightsViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class OnTheGoInsightsWebsitesActivity extends c {
    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileInsightsViewModel> j2() {
        return OnTheGoProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public Fragment v2() {
        return OnTheGoInsightsWebsitesFragment.T3(this.Z, this.P, this.f36728b1);
    }
}
