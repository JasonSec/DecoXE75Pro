package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.RuleIdResult;
import ol.o;

public final /* synthetic */ class g implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68806a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RuleBean f68807b;

    public /* synthetic */ g(p pVar, RuleBean ruleBean) {
        this.f68806a = pVar;
        this.f68807b = ruleBean;
    }

    public final Object apply(Object obj) {
        return this.f68806a.K(this.f68807b, (RuleIdResult) obj);
    }
}
