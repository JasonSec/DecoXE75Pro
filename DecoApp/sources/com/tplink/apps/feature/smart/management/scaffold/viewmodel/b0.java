package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import ol.g;

public final /* synthetic */ class b0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent2 f40672a;

    public /* synthetic */ b0(SingleLiveEvent2 singleLiveEvent2) {
        this.f40672a = singleLiveEvent2;
    }

    public final void accept(Object obj) {
        this.f40672a.n((ShortcutSetBean) obj);
    }
}
