package com.tplink.tpm5.component.more.dmz.repository;

import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f62529a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DMZSetting f62530b;

    public /* synthetic */ b(e eVar, DMZSetting dMZSetting) {
        this.f62529a = eVar;
        this.f62530b = dMZSetting;
    }

    public final Object call() {
        return this.f62529a.l(this.f62530b);
    }
}
