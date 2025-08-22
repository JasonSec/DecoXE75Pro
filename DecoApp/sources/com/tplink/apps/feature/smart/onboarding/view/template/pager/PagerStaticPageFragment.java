package com.tplink.apps.feature.smart.onboarding.view.template.pager;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.b;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.e;

public class PagerStaticPageFragment extends PagerPageFragment<IoTPageViewModel> {

    /* renamed from: o  reason: collision with root package name */
    private e f41833o;

    public static PagerStaticPageFragment v1(DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_PAGE_VIEW_MODEL", defaultPagerPageViewModel);
        PagerStaticPageFragment pagerStaticPageFragment = new PagerStaticPageFragment();
        pagerStaticPageFragment.setArguments(bundle);
        return pagerStaticPageFragment;
    }

    private void w1() {
        e eVar;
        PagerPageViewModel<T> pagerPageViewModel = this.f29658k;
        if (pagerPageViewModel != null && !TextUtils.isEmpty(((IoTPageViewModel) pagerPageViewModel.e()).w()) && (eVar = this.f41833o) != null) {
            eVar.q();
        }
    }

    public void Y(h hVar) {
        this.f29659l = hVar;
    }

    public void a(int i10) {
        w1();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public b<IoTPageViewModel> p1(View view) {
        e eVar = new e(view);
        this.f41833o = eVar;
        return eVar;
    }

    /* access modifiers changed from: protected */
    public PagerPageViewModel<IoTPageViewModel> q1(Bundle bundle) {
        PagerPageViewModel<T> pagerPageViewModel = (PagerPageViewModel) bundle.getParcelable("EXTRA_PAGE_VIEW_MODEL");
        this.f29658k = pagerPageViewModel;
        return pagerPageViewModel;
    }
}
