package com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel;

import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import ol.g;

public final /* synthetic */ class k implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartShortcutViewModel f42818a;

    public /* synthetic */ k(SmartShortcutViewModel smartShortcutViewModel) {
        this.f42818a = smartShortcutViewModel;
    }

    public final void accept(Object obj) {
        this.f42818a.X((ShortcutSceneBean) obj);
    }
}
