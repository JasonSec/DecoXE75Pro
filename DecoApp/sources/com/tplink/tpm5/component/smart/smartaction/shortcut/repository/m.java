package com.tplink.tpm5.component.smart.smartaction.shortcut.repository;

import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSetResultBean;
import ol.g;

public final /* synthetic */ class m implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f79347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f79348b;

    public /* synthetic */ m(q qVar, String str) {
        this.f79347a = qVar;
        this.f79348b = str;
    }

    public final void accept(Object obj) {
        this.f79347a.Q(this.f79348b, (OneClickSetResultBean) obj);
    }
}
