package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.context.TCAccountBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class e0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TCAccountBean f43673a;

    public /* synthetic */ e0(TCAccountBean tCAccountBean) {
        this.f43673a = tCAccountBean;
    }

    public final Object call() {
        return TcAccountIntegratedRepository.c4(this.f43673a);
    }
}
