package com.tplink.tpm5.component.network.scaffold.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.g0;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;

public final /* synthetic */ class e0 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LiveData f75029b;

    public /* synthetic */ e0(s1 s1Var, LiveData liveData) {
        this.f75028a = s1Var;
        this.f75029b = liveData;
    }

    public final void a(Object obj) {
        this.f75028a.D2(this.f75029b, (NetworkConnectionResult) obj);
    }
}
