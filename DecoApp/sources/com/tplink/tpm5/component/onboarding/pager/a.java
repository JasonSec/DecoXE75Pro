package com.tplink.tpm5.component.onboarding.pager;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.onboarding.template.g;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;

public class a<T extends ParcelableViewModel> extends sj.a<DefaultPagerPageViewModel<T>, T> {
    public a(Fragment fragment, FragmentManager fragmentManager, c<DefaultPagerPageViewModel<T>, T> cVar, g gVar) {
        super(fragment, fragmentManager, cVar, gVar);
    }
}
