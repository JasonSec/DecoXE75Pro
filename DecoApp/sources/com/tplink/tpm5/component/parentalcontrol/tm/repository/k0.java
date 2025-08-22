package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerDefaultWebsiteParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerDefaultWebsiteResult;
import ol.g;

public final /* synthetic */ class k0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OwnerDefaultWebsiteParams f75826c;

    public /* synthetic */ k0(u0 u0Var, Context context, OwnerDefaultWebsiteParams ownerDefaultWebsiteParams) {
        this.f75824a = u0Var;
        this.f75825b = context;
        this.f75826c = ownerDefaultWebsiteParams;
    }

    public final void accept(Object obj) {
        this.f75824a.k1(this.f75825b, this.f75826c, (OwnerDefaultWebsiteResult) obj);
    }
}
