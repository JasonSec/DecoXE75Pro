package com.tplink.tpm5.component.more.macclone.repository;

import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacCloneBean f63766a;

    public /* synthetic */ a(MacCloneBean macCloneBean) {
        this.f63766a = macCloneBean;
    }

    public final Object call() {
        return e.n(this.f63766a);
    }
}
