package com.tplink.apps.design.view.flow.template;

import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;

public interface f<T extends PagerPageViewModel<R>, R extends ParcelableViewModel> extends g {
    int n();

    void q();

    d<T, R> r();
}
