package com.tplink.tpm5.component.more.optimization.tm.view;

import androidx.fragment.app.Fragment;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationActivity;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationGuideFragment;
import com.tplink.tpm5.component.more.optimization.tm.viewmodel.j;

public class NetworkOptimizationTMActivity extends NetworkOptimizationActivity<j> {
    /* access modifiers changed from: protected */
    public Fragment n2(Integer num) {
        if (num.intValue() == 0) {
            return new NetworkOptimizationGuideFragment();
        }
        if (num.intValue() == 1) {
            return NetworkOptimizationTMDetailFragment.g2(0);
        }
        if (num.intValue() == 2) {
            return NetworkOptimizationTMDetailFragment.g2(1);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public Class<j> o2() {
        return j.class;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        p.t().A2(false);
    }
}
