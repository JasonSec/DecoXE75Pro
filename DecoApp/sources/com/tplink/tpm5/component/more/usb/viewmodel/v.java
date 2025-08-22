package com.tplink.tpm5.component.more.usb.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.params.UsbDeviceListEjectParams;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDevicesEjectResult;
import com.tplink.tpm5.component.more.usb.repository.o;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ol.g;
import org.jetbrains.annotations.NotNull;

public class v extends h {

    /* renamed from: e  reason: collision with root package name */
    private final o f65787e = ((o) t.a(this.f60585c, o.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f65788f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final a f65789g = new a();

    public v(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public z<Boolean> C(int i10) {
        return this.f65787e.w().flatMap(new n(System.currentTimeMillis(), i10)).repeatWhen(new o()).subscribeOn(b.d());
    }

    private z<?> m() {
        return this.f65787e.Y().flatMap(new u(this));
    }

    /* access modifiers changed from: private */
    public void r(UsbDevicesEjectResult usbDevicesEjectResult) {
        List<UsbDevicesEjectResult.UsbDeviceEjectBean> usbDeviceEjectErrorList = usbDevicesEjectResult.getUsbDeviceEjectErrorList();
        if (usbDeviceEjectErrorList != null) {
            for (UsbDevicesEjectResult.UsbDeviceEjectBean ejectErrorCode : usbDeviceEjectErrorList) {
                if (ejectErrorCode.getEjectErrorCode() != 0) {
                    this.f65788f.n(Boolean.FALSE);
                    return;
                }
            }
        }
        this.f65788f.n(Boolean.TRUE);
        this.f65787e.v().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(io.reactivex.disposables.b bVar) throws Exception {
        this.f65788f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f65788f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(io.reactivex.disposables.b bVar) throws Exception {
        this.f65788f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f65788f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 z(long j10, int i10, UsbDeviceListResult usbDeviceListResult) throws Exception {
        Throwable appException;
        if (!"scanning".equals(usbDeviceListResult.getState())) {
            appException = new AppException();
        } else if (System.currentTimeMillis() - j10 <= ((long) i10) * 1000) {
            return z.empty();
        } else {
            appException = new TPGeneralNetworkException(-1);
        }
        return z.error(appException);
    }

    public void D() {
        if (t()) {
            this.f65789g.b(m().subscribe());
        } else {
            this.f65787e.x().subscribe();
        }
    }

    public Map<GenericDevice, List<UsbDeviceBean>> E(List<UsbDeviceBean> list) {
        List<GenericDevice> i10 = this.f60585c.i();
        HashMap hashMap = new HashMap();
        for (GenericDevice next : i10) {
            hashMap.put(next.getDeviceId(), next);
        }
        String B = this.f60585c.B();
        HashMap hashMap2 = new HashMap();
        for (UsbDeviceBean next2 : list) {
            GenericDevice genericDevice = (GenericDevice) (next2.getDeviceId() != null ? hashMap.get(next2.getDeviceId()) : hashMap.get(B));
            if (genericDevice != null) {
                List list2 = (List) hashMap2.get(genericDevice);
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap2.put(genericDevice, list2);
                }
                list2.add(next2);
            }
        }
        return hashMap2;
    }

    public void l(String str, String str2) {
        q qVar;
        z<UsbDevicesEjectResult> zVar;
        g gVar;
        if (str2 == null) {
            zVar = this.f65787e.r(Collections.singletonList(str)).doOnSubscribe(new p(this));
            qVar = new q(this);
            gVar = new r(this);
        } else {
            zVar = this.f65787e.s(Collections.singletonList(new UsbDeviceListEjectParams.UsbEjectParamsBean(str, str2))).doOnSubscribe(new s(this));
            qVar = new q(this);
            gVar = new t(this);
        }
        zVar.subscribe(qVar, gVar);
    }

    public void n() {
        Object obj;
        ArrayList arrayList = new ArrayList(4);
        if (t()) {
            arrayList.add(this.f65787e.w());
            obj = this.f65787e.A();
        } else {
            arrayList.add(this.f65787e.x());
            obj = this.f65787e.z();
        }
        arrayList.add(obj);
        if (s()) {
            arrayList.add(this.f65787e.v());
        }
        this.f65789g.b(z.mergeDelayError(arrayList, 2).subscribe());
    }

    public LiveData<k<TimeMachineListResult>> o() {
        return this.f65787e.u();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f65789g.e();
    }

    public LiveData<Boolean> p() {
        return this.f65788f;
    }

    public LiveData<k<UsbDeviceListResult>> q() {
        return this.f65787e.y();
    }

    public boolean s() {
        return this.f60585c.r8() && this.f60585c.j7();
    }

    public boolean t() {
        return this.f60585c.C8() && this.f60585c.j7();
    }

    public boolean u() {
        return this.f60585c.D8();
    }
}
