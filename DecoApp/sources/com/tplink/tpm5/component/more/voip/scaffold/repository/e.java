package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.RuleBean;
import ol.o;

public final /* synthetic */ class e implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RuleBean f68797b;

    public /* synthetic */ e(p pVar, RuleBean ruleBean) {
        this.f68796a = pVar;
        this.f68797b = ruleBean;
    }

    public final Object apply(Object obj) {
        return this.f68796a.Q(this.f68797b, (Boolean) obj);
    }
}
