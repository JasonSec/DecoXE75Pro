package com.tplink.tpm5.component.more.optimization.avira.view;

import androidx.fragment.app.Fragment;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.optimization.avira.viewmodel.h;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationActivity;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationGuideFragment;

public class NetworkOptimizationArivaActivity extends NetworkOptimizationActivity<h> {
    /* access modifiers changed from: protected */
    public Fragment n2(Integer num) {
        if (num.intValue() == 0) {
            return new NetworkOptimizationGuideFragment();
        }
        if (num.intValue() == 1) {
            return NetworkOptimizationArivaDetailFragment.k2(0);
        }
        if (num.intValue() == 2) {
            return NetworkOptimizationArivaDetailFragment.k2(1);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public Class<h> o2() {
        return h.class;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        p.t().A2(true);
    }
}
