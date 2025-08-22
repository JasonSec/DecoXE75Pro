package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.os.Bundle;
import androidx.lifecycle.a1;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeYoutubeRestrictedFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;

public class OnTheGoYoutubeRestrictedFragment extends AtHomeYoutubeRestrictedFragment {

    /* renamed from: q  reason: collision with root package name */
    private String f37757q = "";

    public static OnTheGoYoutubeRestrictedFragment Q1(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoYoutubeRestrictedFragment onTheGoYoutubeRestrictedFragment = new OnTheGoYoutubeRestrictedFragment();
        onTheGoYoutubeRestrictedFragment.setArguments(bundle);
        return onTheGoYoutubeRestrictedFragment;
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_YOUTUBE_RESTRICTED;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_EXIT);
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_ENTRY);
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null) {
            this.f37757q = getArguments().getString(OnTheGoBaseFragment.f37725o);
        }
        ((OnTheGoProfileDetailViewModel) this.f36480l).e5(this.f37757q);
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
