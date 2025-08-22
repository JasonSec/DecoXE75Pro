package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.IotBrandProfileBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import g5.c;
import g5.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTProductBrandSelectViewModel extends BaseSavedStateViewModel {

    /* renamed from: n  reason: collision with root package name */
    private static final String f42031n = "IoTProductBrandSelectViewModel";

    /* renamed from: c  reason: collision with root package name */
    private a f42032c;

    /* renamed from: d  reason: collision with root package name */
    private b f42033d;

    /* renamed from: e  reason: collision with root package name */
    private c0 f42034e;

    /* renamed from: f  reason: collision with root package name */
    private d0 f42035f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f42036g = false;

    /* renamed from: h  reason: collision with root package name */
    private e5.a f42037h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<EnumIotModuleType, IotBrandProfileBean> f42038i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f42039j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<k<e5.a>> f42040k;

    /* renamed from: l  reason: collision with root package name */
    private final androidx.lifecycle.d0<List<IotBrandProfileBean>> f42041l;

    /* renamed from: m  reason: collision with root package name */
    private io.reactivex.disposables.b f42042m;

    @Inject
    public IoTProductBrandSelectViewModel(m0 m0Var, a aVar, b bVar, c0 c0Var, d0 d0Var) {
        super(m0Var);
        f0<k<e5.a>> f0Var = new f0<>();
        this.f42040k = f0Var;
        androidx.lifecycle.d0<List<IotBrandProfileBean>> d0Var2 = new androidx.lifecycle.d0<>();
        this.f42041l = d0Var2;
        this.f42042m = null;
        this.f42032c = aVar;
        this.f42033d = bVar;
        this.f42034e = c0Var;
        this.f42035f = d0Var;
        x(aVar.l());
        d0Var2.r(f0Var, new k(this));
    }

    private List<String> A() {
        ArrayList arrayList = new ArrayList();
        if (this.f42033d.Y()) {
            arrayList.add("light");
        }
        if (F()) {
            arrayList.add(IoTOnboardingDeviceModel.IotCategory.SWITCH);
            arrayList.add(IoTOnboardingDeviceModel.IotCategory.PLUG);
        }
        if (D()) {
            arrayList.add(IoTOnboardingDeviceModel.IotCategory.LOCK);
        }
        if (E()) {
            arrayList.add(IoTOnboardingDeviceModel.IotCategory.SENSOR);
        }
        return arrayList;
    }

    private boolean D() {
        return this.f42033d.F();
    }

    private boolean E() {
        return this.f42033d.F();
    }

    private boolean F() {
        return this.f42033d.F() || this.f42033d.s() || this.f42033d.E();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List L(List list) {
        return A();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(e5.a aVar) throws Exception {
        this.f42040k.n(k.m(aVar));
        this.f42036g = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f42040k.n(k.a(null, th2));
        this.f42036g = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O() throws Exception {
        this.f42039j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f42039j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(k kVar) {
        if (kVar != null && kVar.e() == ResourceStatus.SUCCESS) {
            x((e5.a) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int R(Map map, IotBrandProfileBean iotBrandProfileBean, IotBrandProfileBean iotBrandProfileBean2) {
        if (iotBrandProfileBean.getModuleType() == null || iotBrandProfileBean2.getModuleType() == null) {
            return 0;
        }
        Integer num = (Integer) map.get(iotBrandProfileBean.getModuleType());
        Integer num2 = (Integer) map.get(iotBrandProfileBean2.getModuleType());
        if (num == null || num2 == null) {
            return 0;
        }
        return num.intValue() - num2.intValue();
    }

    private void W(List<IotBrandProfileBean> list) {
        HashMap hashMap = new HashMap();
        hashMap.put(EnumIotModuleType.TAPO, 1);
        hashMap.put(EnumIotModuleType.TPRA, 2);
        hashMap.put(EnumIotModuleType.HUE, 3);
        hashMap.put(EnumIotModuleType.NEST, 4);
        hashMap.put(EnumIotModuleType.MATTER, 5);
        hashMap.put(EnumIotModuleType.OTHER, 6);
        Collections.sort(list, new h(hashMap));
    }

    private void n() {
        io.reactivex.disposables.b bVar = this.f42042m;
        if (bVar != null && !bVar.isDisposed()) {
            this.f42042m.dispose();
            this.f42042m = null;
        }
    }

    private void x(e5.a aVar) {
        this.f42037h = this.f42032c.l();
        if (this.f42033d.s()) {
            y(EnumIotModuleType.TPRA, aVar);
        }
        if (this.f42033d.E()) {
            y(EnumIotModuleType.TAPO, aVar);
        }
        if (this.f42033d.W()) {
            y(EnumIotModuleType.HUE, aVar);
        }
        if (this.f42033d.F() || this.f42033d.j0()) {
            y(EnumIotModuleType.OTHER, aVar);
        }
        if (this.f42033d.z()) {
            y(EnumIotModuleType.MATTER, aVar);
        }
        ArrayList arrayList = new ArrayList(this.f42038i.values());
        W(arrayList);
        this.f42041l.n(arrayList);
    }

    private void y(EnumIotModuleType enumIotModuleType, e5.a aVar) {
        IotBrandProfileBean iotBrandProfileBean = this.f42038i.get(enumIotModuleType);
        if (iotBrandProfileBean == null) {
            iotBrandProfileBean = new IotBrandProfileBean(enumIotModuleType, 0);
            this.f42038i.put(enumIotModuleType, iotBrandProfileBean);
        }
        z(iotBrandProfileBean, aVar != null ? aVar.b(enumIotModuleType) : null);
    }

    private void z(IotBrandProfileBean iotBrandProfileBean, d dVar) {
        if (iotBrandProfileBean != null) {
            iotBrandProfileBean.setBadgeNumber(dVar != null ? dVar.b() : 0);
        }
    }

    public boolean B() {
        return this.f42039j.f() != null;
    }

    public boolean C() {
        return this.f42039j.f() != null && this.f42039j.f().booleanValue();
    }

    public boolean G() {
        return this.f42033d.E();
    }

    public boolean H() {
        return this.f42036g;
    }

    public boolean I() {
        return this.f42033d.h0();
    }

    public boolean J() {
        return i5.b.k(this.f42033d.N(), !this.f42033d.o());
    }

    public boolean K() {
        return i5.b.m(this.f42033d.N(), !this.f42033d.o());
    }

    public boolean S() {
        return i5.b.o(this.f42033d.N());
    }

    public boolean T() {
        return i5.b.l(this.f42033d.N(), !this.f42033d.o());
    }

    public boolean U() {
        if (!this.f42033d.o()) {
            return false;
        }
        return i5.b.u(this.f42033d.N(), !this.f42033d.o());
    }

    public boolean V() {
        return i5.b.v(this.f42033d.N(), !this.f42033d.o());
    }

    public void o() {
        td.a.l(f42031n, "fetchMatterLatestPAA");
        this.f42035f.d().N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        n();
    }

    public LiveData<List<IotBrandProfileBean>> p() {
        return this.f42041l;
    }

    public LiveData<List<String>> q() {
        return r0.b(this.f42041l, new l(this));
    }

    public c r() {
        d b10 = t().b(EnumIotModuleType.HUE);
        if (b10 == null || b10.c() == null) {
            return null;
        }
        return b10.c().a();
    }

    public void s() {
        this.f42032c.e().doOnNext(new i(this)).doOnError(new j(this)).subscribe();
    }

    public e5.a t() {
        e5.a l10 = this.f42032c.l();
        this.f42037h = l10;
        return l10;
    }

    public LiveData<k<e5.a>> u() {
        return this.f42040k;
    }

    public void v() {
        this.f42042m = this.f42033d.C().M(new f(this)).O(new g(this)).J0();
    }

    public LiveData<Boolean> w() {
        return this.f42039j;
    }
}
