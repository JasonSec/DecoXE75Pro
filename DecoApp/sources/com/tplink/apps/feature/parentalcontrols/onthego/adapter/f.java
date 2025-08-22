package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.x;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.List;

public class f extends x {
    public f(List<CategoryAndAppBean> list, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        super(list, profileDpiAppLimitRule);
    }

    /* access modifiers changed from: protected */
    public void o(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(n0.f(tPTwoLineItemView.getContext(), categoryAndAppBean.getCategoryName(), categoryAndAppBean.getAppIdList().size()));
    }
}
