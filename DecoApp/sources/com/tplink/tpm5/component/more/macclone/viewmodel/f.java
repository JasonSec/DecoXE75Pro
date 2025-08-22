package com.tplink.tpm5.component.more.macclone.viewmodel;

import com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import ol.g;

public final /* synthetic */ class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f63805a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumMacCloneMode f63806b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MacCloneBean f63807c;

    public /* synthetic */ f(h hVar, EnumMacCloneMode enumMacCloneMode, MacCloneBean macCloneBean) {
        this.f63805a = hVar;
        this.f63806b = enumMacCloneMode;
        this.f63807c = macCloneBean;
    }

    public final void accept(Object obj) {
        this.f63805a.u(this.f63806b, this.f63807c, (Throwable) obj);
    }
}
