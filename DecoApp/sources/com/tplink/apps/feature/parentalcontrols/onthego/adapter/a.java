package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.e;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.List;

public class a extends e {
    public a(List<CategoryAndAppBean> list, ProfileDpiAppAllow profileDpiAppAllow) {
        super(list, profileDpiAppAllow);
    }

    /* access modifiers changed from: protected */
    public void m(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(n0.f(tPTwoLineItemView.getContext(), categoryAndAppBean.getCategoryName(), categoryAndAppBean.getAppIdList().size()));
    }
}
