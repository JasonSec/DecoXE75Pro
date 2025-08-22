package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareInsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightLocalDataResult;
import ol.g;

public final /* synthetic */ class c0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75554a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f75555b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomeCareInsightLocalDataParams f75556c;

    public /* synthetic */ c0(n0 n0Var, boolean z10, HomeCareInsightLocalDataParams homeCareInsightLocalDataParams) {
        this.f75554a = n0Var;
        this.f75555b = z10;
        this.f75556c = homeCareInsightLocalDataParams;
    }

    public final void accept(Object obj) {
        this.f75554a.i1(this.f75555b, this.f75556c, (HomeCareInsightLocalDataResult) obj);
    }
}
