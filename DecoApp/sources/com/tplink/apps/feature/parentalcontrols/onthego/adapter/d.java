package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.m;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.design.list.TPTwoLineItemView;

public class d extends m {
    public d(ProfileDpiFilterCategory profileDpiFilterCategory) {
        super(profileDpiFilterCategory);
    }

    /* access modifiers changed from: protected */
    public void p(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(n0.f(tPTwoLineItemView.getContext(), categoryAndAppBean.getCategoryName(), categoryAndAppBean.getAppIdList().size()));
    }
}
