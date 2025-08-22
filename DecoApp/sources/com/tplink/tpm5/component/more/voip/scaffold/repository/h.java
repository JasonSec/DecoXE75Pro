package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.RuleRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.RuleIdRemoveResult;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f68813a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RuleRemoveParams f68814b;

    public /* synthetic */ h(p pVar, RuleRemoveParams ruleRemoveParams) {
        this.f68813a = pVar;
        this.f68814b = ruleRemoveParams;
    }

    public final Object apply(Object obj) {
        return this.f68813a.T(this.f68814b, (RuleIdRemoveResult) obj);
    }
}
