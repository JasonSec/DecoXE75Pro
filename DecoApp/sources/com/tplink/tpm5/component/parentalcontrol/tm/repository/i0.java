package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerDefaultWebsiteResult;
import ol.o;

public final /* synthetic */ class i0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75818a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75819b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f75820c;

    public /* synthetic */ i0(u0 u0Var, Context context, boolean z10) {
        this.f75818a = u0Var;
        this.f75819b = context;
        this.f75820c = z10;
    }

    public final Object apply(Object obj) {
        return this.f75818a.O1(this.f75819b, this.f75820c, (OwnerDefaultWebsiteResult) obj);
    }
}
