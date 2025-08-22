package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.g;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.design.list.TPTwoLineItemView;

public class b extends g {
    public b(ProfileDpiAppAllow profileDpiAppAllow) {
        super(profileDpiAppAllow);
    }

    /* access modifiers changed from: protected */
    public void k(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(n0.f(tPTwoLineItemView.getContext(), categoryAndAppBean.getCategoryName(), categoryAndAppBean.getAppIdList().size()));
    }
}
