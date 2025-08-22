package com.tplink.apps.feature.smart.onboarding.view.template.pager;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.apps.design.view.flow.template.b;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.e;

public class IoTPageBaseFragment extends PagerPageFragment<IoTPageViewModel> {
    public static IoTPageBaseFragment v1(PagerPageViewModel<IoTPageViewModel> pagerPageViewModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", pagerPageViewModel);
        IoTPageBaseFragment ioTPageBaseFragment = new IoTPageBaseFragment();
        ioTPageBaseFragment.setArguments(bundle);
        return ioTPageBaseFragment;
    }

    public boolean m() {
        return this.f29658k == null ? super.m() : super.m();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public b<IoTPageViewModel> p1(View view) {
        return new e(view);
    }

    /* access modifiers changed from: protected */
    public PagerPageViewModel<IoTPageViewModel> q1(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (PagerPageViewModel) bundle.getParcelable("EXTRA_PAGE_VIEW_MODEL");
    }
}
