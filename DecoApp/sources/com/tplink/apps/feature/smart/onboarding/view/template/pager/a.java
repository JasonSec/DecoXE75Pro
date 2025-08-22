package com.tplink.apps.feature.smart.onboarding.view.template.pager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.d;
import com.tplink.apps.design.view.flow.template.h;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import java.util.Collections;
import java.util.List;

public abstract class a implements d<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> {

    /* renamed from: a  reason: collision with root package name */
    public static final String f41834a = "MODAL_SCREEN_WIRE_IN_GUIDE";

    /* renamed from: b  reason: collision with root package name */
    public static final String f41835b = "MODAL_SCREEN_OUTDOOR_GUIDE";

    /* renamed from: c  reason: collision with root package name */
    public static final String f41836c = "MODAL_SCREEN_DEAD_END";

    /* renamed from: d  reason: collision with root package name */
    public static final String f41837d = "TEXT_DESCRIPTION_HELP_LINK";

    /* renamed from: e  reason: collision with root package name */
    public static final String f41838e = "RESET_DEVICE_HELP_LINK";

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        return Collections.emptyList();
    }

    public Fragment c(Context context, String str) {
        return null;
    }

    public d7.a<DefaultPagerPageViewModel<IoTPageViewModel>, IoTPageViewModel> d(Fragment fragment, FragmentManager fragmentManager, h hVar) {
        return new com.tplink.apps.design.view.flow.pager.a(fragment, fragmentManager, this, hVar);
    }

    @NonNull
    /* renamed from: f */
    public PagerPageFragment<IoTPageViewModel> e(FragmentManager fragmentManager, DefaultPagerPageViewModel<IoTPageViewModel> defaultPagerPageViewModel) {
        PagerPageFragment<IoTPageViewModel> s12 = PagerPageFragment.s1(fragmentManager, defaultPagerPageViewModel);
        return s12 == null ? IoTPageBaseFragment.v1(defaultPagerPageViewModel) : s12;
    }
}
