package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class m1 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f73061e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final a f73062f = new a();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Integer> f73063g = new f0<>();

    public m1(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar) throws Exception {
        this.f73063g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() throws Exception {
        this.f73063g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f73063g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f73063g.n(1);
        }
    }

    public List<ClientBean> f() {
        return this.f73061e.d0();
    }

    public LiveData<GenericNetwork> g() {
        return this.f60585c.w();
    }

    public String h(LinkedDeviceBean linkedDeviceBean) {
        return com.tplink.tpm5.util.extensions.b.i(getApplication(), linkedDeviceBean);
    }

    public String i(LinkedDeviceBean linkedDeviceBean) {
        List<GenericDevice> i10 = this.f60585c.i();
        GenericDevice genericDevice = null;
        for (int i11 = 0; i11 < i10.size(); i11++) {
            if (linkedDeviceBean.getDeviceId().equals(i10.get(i11).getDeviceId())) {
                genericDevice = i10.get(i11);
            }
        }
        return genericDevice == null ? "" : genericDevice.getDeviceNickname();
    }

    public LiveData<Integer> j() {
        return this.f73063g;
    }

    public boolean k() {
        return this.f60585c.l9();
    }

    public void o(List<ClientBean> list) {
        this.f73062f.b(this.f73061e.m2(list).R(new j1(this)).L0(new k1(this), new l1(this)));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f73062f.e();
    }
}
