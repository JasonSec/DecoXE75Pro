package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import g5.d;
import io.reactivex.disposables.a;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@HiltViewModel
public class SetupHueDeviceViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final a f42003c = new a();

    /* renamed from: d  reason: collision with root package name */
    private k5.a f42004d;

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f42005e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<List<HueBridgeBean>> f42006f = new f0<>();

    @Inject
    public SetupHueDeviceViewModel(m0 m0Var, k5.a aVar) {
        super(m0Var);
        this.f42004d = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(e5.a aVar) throws Exception {
        this.f42006f.n(l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f42006f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(e5.a aVar) throws Exception {
        this.f42005e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f42005e.n(Boolean.FALSE);
    }

    public void k() {
        this.f42003c.b(this.f42004d.e().doOnNext(new l3(this)).doOnError(new m3(this)).subscribe());
    }

    public List<HueBridgeBean> l() {
        ArrayList arrayList = new ArrayList();
        d b10 = this.f42004d.l().b(EnumIotModuleType.HUE);
        return (b10 == null || b10.c() == null || b10.c().a() == null) ? arrayList : b10.c().a().c();
    }

    public LiveData<List<HueBridgeBean>> m() {
        return this.f42006f;
    }

    public int n() {
        d b10 = this.f42004d.l().b(EnumIotModuleType.HUE);
        if (b10 == null || b10.c() == null || b10.c().a() == null) {
            return 3;
        }
        return b10.c().a().b();
    }

    public LiveData<Boolean> o() {
        return this.f42005e;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        if (!this.f42003c.isDisposed()) {
            this.f42003c.dispose();
        }
    }

    public void t(IotClientBean iotClientBean) {
        IotClientBean iotClientBean2 = new IotClientBean();
        iotClientBean2.setIot_client_id(iotClientBean.getIot_client_id());
        iotClientBean2.setModule(EnumIotModuleType.HUE);
        iotClientBean2.setCategory(EnumIotCategoryType.HUEBRIDGE);
        this.f42003c.b(this.f42004d.c(iotClientBean).o(this.f42004d.e()).doOnNext(new j3(this)).doOnError(new k3(this)).subscribe());
    }
}
