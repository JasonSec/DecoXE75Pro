package com.tplink.apps.feature.smart.management.client.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class SmartClientLinkPriorityViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private a f40373c;

    /* renamed from: d  reason: collision with root package name */
    private b f40374d;

    /* renamed from: e  reason: collision with root package name */
    private final io.reactivex.disposables.a f40375e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f40376f = new f0<>();

    @Inject
    public SmartClientLinkPriorityViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        this.f40373c = aVar;
        this.f40374d = bVar;
        this.f40375e = new io.reactivex.disposables.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(io.reactivex.disposables.b bVar) throws Exception {
        this.f40376f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f40376f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f40376f.n(Boolean.FALSE);
    }

    public List<IotClientBean> j() {
        return this.f40373c.o();
    }

    public List<i5.a> k() {
        return this.f40374d.S();
    }

    public String l(String str, Context context) {
        for (i5.a next : this.f40374d.S()) {
            if (next.a().equals(str)) {
                return w8.a.k(next, context);
            }
        }
        return "";
    }

    public LiveData<Boolean> m() {
        return this.f40376f;
    }

    public boolean n() {
        return this.f40374d.g();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f40375e.e();
    }

    public void r(IotClientBean iotClientBean) {
        this.f40375e.b(this.f40373c.a(Arrays.asList(new IotClientBean[]{iotClientBean})).R(new g(this)).L0(new h(this), new i(this)));
    }
}
