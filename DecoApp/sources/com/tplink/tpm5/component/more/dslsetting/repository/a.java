package com.tplink.tpm5.component.more.dslsetting.repository;

import com.tplink.tpm5.component.more.dslsetting.repository.bo.DSLSettingBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DSLSettingBean f62618a;

    public /* synthetic */ a(DSLSettingBean dSLSettingBean) {
        this.f62618a = dSLSettingBean;
    }

    public final Object call() {
        return e.l(this.f62618a);
    }
}
