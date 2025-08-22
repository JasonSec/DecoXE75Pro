package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceTopologyParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.SignalLevelListResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ol.g;
import org.jetbrains.annotations.NotNull;

public class x3 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c0 f74011e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<SignalLevelListResult> f74012f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f74013g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private String f74014h;

    /* renamed from: i  reason: collision with root package name */
    private GenericDevice f74015i;

    public x3(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SignalLevelListResult o(Map map) {
        return (SignalLevelListResult) map.get(this.f74014h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(DeviceIdParams deviceIdParams, b bVar) throws Exception {
        this.f74014h = deviceIdParams.getDeviceId();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(b bVar) throws Exception {
        this.f74013g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        this.f74013g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f74013g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f74013g.n(1);
        }
    }

    public LiveData<GenericNetwork> h() {
        return this.f60585c.w();
    }

    public String i() {
        return this.f74014h;
    }

    public List<GenericDevice> j(GenericNetwork genericNetwork) {
        if (genericNetwork == null) {
            return null;
        }
        List<GenericDevice> j10 = genericNetwork.j();
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : j10) {
            if (!next.isAgentDevice()) {
                if (next.getDeviceId().equals(this.f74014h)) {
                    this.f74015i = next;
                } else {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public LiveData<SignalLevelListResult> k() {
        return r0.b(this.f74011e.P(), new w3(this));
    }

    public void l(DeviceIdParams deviceIdParams) {
        z<SignalLevelListResult> doOnSubscribe = this.f74011e.Y(deviceIdParams).doOnSubscribe(new u3(this, deviceIdParams));
        f0<SignalLevelListResult> f0Var = this.f74012f;
        Objects.requireNonNull(f0Var);
        doOnSubscribe.subscribe((g<? super SignalLevelListResult>) new v3(f0Var));
    }

    public DeviceTopologyBean m() {
        return ld.b.h(this.f74015i);
    }

    public LiveData<Integer> n() {
        return this.f74013g;
    }

    public void t(DeviceTopologyParams deviceTopologyParams) {
        this.f74011e.L0(deviceTopologyParams).R(new r3(this)).L0(new s3(this), new t3(this));
    }
}
