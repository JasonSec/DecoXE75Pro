package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IotWhiteListAddViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private a f41999c;

    /* renamed from: d  reason: collision with root package name */
    private b f42000d;

    /* renamed from: e  reason: collision with root package name */
    private c0 f42001e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f42002f = new SingleLiveEvent<>();

    @Inject
    public IotWhiteListAddViewModel(m0 m0Var, a aVar, b bVar, c0 c0Var) {
        super(m0Var);
        this.f41999c = aVar;
        this.f42000d = bVar;
        this.f42001e = c0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(io.reactivex.disposables.b bVar) throws Exception {
        this.f42002f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f42002f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Throwable th2) throws Exception {
        this.f42002f.n(Boolean.FALSE);
    }

    public void j(List<SimpleClientBean> list) {
        this.f42000d.i0(list).R(new d3(this)).L0(new e3(this), new f3(this));
    }

    public LiveData<Boolean> k() {
        return this.f42002f;
    }

    public Map<String, IotClientBean> l() {
        return this.f41999c.z();
    }

    public List<SimpleClientBean> m() {
        return this.f42000d.b();
    }

    public List<SimpleClientBean> n() {
        return this.f42000d.V();
    }

    public int o() {
        return this.f42000d.Z();
    }

    public boolean p() {
        return this.f42001e.b();
    }

    public boolean q(int i10) {
        return n().size() + i10 > this.f42000d.Z();
    }
}
