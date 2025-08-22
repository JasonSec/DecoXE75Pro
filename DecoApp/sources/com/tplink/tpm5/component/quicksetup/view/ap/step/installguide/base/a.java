package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.base;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.onboarding.template.g;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;
import java.util.Collections;
import java.util.List;

public abstract class a implements c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> {

    /* renamed from: a  reason: collision with root package name */
    public static final String f76794a = "MODAL_LED_NOT_PULSING_BLUE";

    /* renamed from: b  reason: collision with root package name */
    public static final String f76795b = "MODAL_DIFF_MODE_TIP";

    public List<DefaultPagerPageViewModel<MeshGuidePageViewModel>> a(Context context) {
        return Collections.emptyList();
    }

    public Fragment c(Context context, String str) {
        return null;
    }

    public sj.a<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> e(Fragment fragment, FragmentManager fragmentManager, g gVar) {
        return new com.tplink.tpm5.component.onboarding.pager.a(fragment, fragmentManager, this, gVar);
    }

    @NonNull
    /* renamed from: f */
    public PagerPageFragment<MeshGuidePageViewModel> d(FragmentManager fragmentManager, DefaultPagerPageViewModel<MeshGuidePageViewModel> defaultPagerPageViewModel) {
        PagerPageFragment<MeshGuidePageViewModel> r12 = PagerPageFragment.r1(fragmentManager, defaultPagerPageViewModel);
        return r12 == null ? MeshPageBaseFragment.u1(defaultPagerPageViewModel) : r12;
    }
}
