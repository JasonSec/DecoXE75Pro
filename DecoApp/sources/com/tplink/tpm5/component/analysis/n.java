package com.tplink.tpm5.component.analysis;

import com.tplink.tpm5.component.analysis.bean.WanConnectionAnalysisBean;
import ol.g;

public final /* synthetic */ class n implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f59681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59682b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WanConnectionAnalysisBean f59683c;

    public /* synthetic */ n(p pVar, String str, WanConnectionAnalysisBean wanConnectionAnalysisBean) {
        this.f59681a = pVar;
        this.f59682b = str;
        this.f59683c = wanConnectionAnalysisBean;
    }

    public final void accept(Object obj) {
        this.f59681a.K(this.f59682b, this.f59683c, (Long) obj);
    }
}
