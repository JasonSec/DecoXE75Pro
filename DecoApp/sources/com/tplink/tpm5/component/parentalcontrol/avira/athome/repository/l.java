package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.InsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.InsightLocalDataResult;
import ol.g;

public final /* synthetic */ class l implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f75414b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InsightLocalDataParams f75415c;

    public /* synthetic */ l(u0 u0Var, boolean z10, InsightLocalDataParams insightLocalDataParams) {
        this.f75413a = u0Var;
        this.f75414b = z10;
        this.f75415c = insightLocalDataParams;
    }

    public final void accept(Object obj) {
        this.f75413a.O1(this.f75414b, this.f75415c, (InsightLocalDataResult) obj);
    }
}
