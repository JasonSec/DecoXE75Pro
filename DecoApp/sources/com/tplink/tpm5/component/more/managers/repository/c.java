package com.tplink.tpm5.component.more.managers.repository;

import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f63839a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManagerConfigBean f63840b;

    public /* synthetic */ c(l lVar, ManagerConfigBean managerConfigBean) {
        this.f63839a = lVar;
        this.f63840b = managerConfigBean;
    }

    public final Object call() {
        return this.f63839a.B(this.f63840b);
    }
}
