package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.h;
import com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.DeviceInfoBean;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import com.tplink.apps.feature.smart.onboarding.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import g5.d;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTTPLinkDeviceCategoryViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final a f42043c;

    /* renamed from: d  reason: collision with root package name */
    private final b f42044d;

    /* renamed from: e  reason: collision with root package name */
    private final h f42045e;

    /* renamed from: f  reason: collision with root package name */
    private final c f42046f;

    /* renamed from: g  reason: collision with root package name */
    private final io.reactivex.disposables.a f42047g = new io.reactivex.disposables.a();

    /* renamed from: h  reason: collision with root package name */
    private final f0<List<x8.a>> f42048h;

    /* renamed from: i  reason: collision with root package name */
    private List<DeviceIotTssBean> f42049i;

    @Inject
    public IoTTPLinkDeviceCategoryViewModel(m0 m0Var, a aVar, b bVar, h hVar, c cVar) {
        super(m0Var);
        this.f42043c = aVar;
        this.f42044d = bVar;
        this.f42045e = hVar;
        this.f42046f = cVar;
        this.f42048h = new f0<>();
    }

    private boolean F(IotClientBean iotClientBean, g5.a aVar) {
        if (iotClientBean.getCategory() != aVar.b()) {
            return false;
        }
        if (iotClientBean.getCategory() == EnumIotCategoryType.LIGHT || iotClientBean.getCategory() == EnumIotCategoryType.LIGHT_STRIP) {
            return true;
        }
        return iotClientBean.getSubcategory().intValue() == (aVar.c() & 4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G(Map map) throws Exception {
        List<i5.b> N = this.f42044d.N();
        if (!(N != null && !N.isEmpty())) {
            this.f42044d.C().J0();
        } else if (y()) {
            ArrayList arrayList = new ArrayList();
            n(arrayList, (List) map.get("Tapo"));
            U(arrayList);
            P(arrayList);
        }
        return z.error((Throwable) new Exception());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 H(long j10, Throwable th2) throws Exception {
        return System.currentTimeMillis() - j10 < 120000 ? z.timer(10, TimeUnit.SECONDS) : z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List J() throws Exception {
        return this.f42049i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(x8.a aVar, List list) throws Exception {
        i5.a d02 = this.f42044d.d0();
        R(d02.b(), d02.f(), d02.e(), list, aVar.b());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List L(List list) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(List list) throws Exception {
        i5.a d02 = this.f42044d.d0();
        S(d02.b(), d02.f(), d02.e(), list, false);
    }

    private void O(IotProfileBean iotProfileBean) {
        EnumIotModuleType enumIotModuleType;
        IotClientBean iotDeviceBean = iotProfileBean.getIotDeviceBean();
        EnumIotModuleType module = iotProfileBean.getIotDeviceBean().getModule();
        EnumIotModuleType enumIotModuleType2 = EnumIotModuleType.TPRA;
        int i10 = 0;
        if (module == enumIotModuleType2 || iotProfileBean.getIotDeviceBean().getModule() == null) {
            Iterator<g5.a> it2 = t(enumIotModuleType2).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                g5.a next = it2.next();
                if (F(iotDeviceBean, next)) {
                    i10 = 0 + next.a();
                    iotProfileBean.putNewModule(EnumIotModuleType.TPRA);
                    break;
                }
            }
        }
        if (A() && (iotProfileBean.getIotDeviceBean().getModule() == (enumIotModuleType = EnumIotModuleType.TAPO) || iotProfileBean.getIotDeviceBean().getModule() == null)) {
            Iterator<g5.a> it3 = t(enumIotModuleType).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                g5.a next2 = it3.next();
                if (F(iotDeviceBean, next2)) {
                    i10 += next2.a();
                    iotProfileBean.putNewModule(EnumIotModuleType.TAPO);
                    break;
                }
            }
        }
        iotProfileBean.setBadgeNumber(i10);
    }

    private void P(List<DeviceIotTssBean> list) {
        if (this.f42049i == null) {
            this.f42049i = list;
            this.f42048h.n(o(list));
            return;
        }
        ArrayList arrayList = new ArrayList(this.f42049i);
        HashSet hashSet = new HashSet();
        for (DeviceIotTssBean deviceMac : list) {
            hashSet.add(deviceMac.getDeviceMac());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            DeviceIotTssBean deviceIotTssBean = (DeviceIotTssBean) it2.next();
            if (hashSet.contains(deviceIotTssBean.getDeviceMac())) {
                hashSet.remove(deviceIotTssBean.getDeviceMac());
            } else {
                it2.remove();
            }
        }
        Iterator<DeviceIotTssBean> it3 = list.iterator();
        while (it3.hasNext()) {
            if (!hashSet.contains(it3.next().getDeviceMac())) {
                it3.remove();
            }
        }
        arrayList.addAll(list);
        this.f42049i = arrayList;
        this.f42048h.n(o(arrayList));
    }

    private void R(String str, String str2, String str3, List<DeviceIotTssBean> list, List<DeviceIotTssBean> list2) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DeviceIotTssBean deviceMac : list2) {
            hashSet.add(deviceMac.getDeviceMac());
        }
        for (DeviceIotTssBean next : list) {
            arrayList.add(new DeviceInfoBean(next.getDeviceModel(), next.getDeviceHwVer(), hashSet.contains(next.getDeviceMac())));
        }
        e("CategoryTSS", "ActionAddIoT", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
    }

    private void S(String str, String str2, String str3, List<DeviceIotTssBean> list, boolean z10) {
        DeviceInfoBean deviceInfoBean = new DeviceInfoBean(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        for (DeviceIotTssBean next : list) {
            arrayList.add(new DeviceInfoBean(next.getDeviceModel(), next.getDeviceHwVer(), (String) null));
        }
        e("CategoryTSS", z10 ? "ActionFoundIoT" : "ActionScanIoT", new IotOnBoardingAnalysisBean(deviceInfoBean, (List<DeviceInfoBean>) arrayList).toString());
    }

    private void U(List<DeviceIotTssBean> list) {
        if (list != null && !list.isEmpty()) {
            z.fromCallable(new u(list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new v(this));
        }
    }

    private void n(List<DeviceIotTssBean> list, List<TssDeviceBean> list2) {
        if (list2 != null && !list2.isEmpty()) {
            for (TssDeviceBean next : list2) {
                String str = "IoT";
                List<TssNetworkBean> C = this.f42046f.C(next.getDeviceMac(), str, false);
                if (C.isEmpty()) {
                    str = "tssV1";
                    C = this.f42046f.C(next.getDeviceMac(), str, false);
                }
                if (C != null && !C.isEmpty()) {
                    list.add(new DeviceIotTssBean(next, C.get(0).getSsid(), str));
                }
            }
        }
    }

    @NonNull
    private List<x8.a> o(List<DeviceIotTssBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            if (this.f42044d.B()) {
                HashMap hashMap = new HashMap();
                for (DeviceIotTssBean next : list) {
                    x8.a aVar = (x8.a) hashMap.get(next.getDeviceModel());
                    if (aVar == null) {
                        aVar = new x8.a();
                    }
                    aVar.a(next);
                    hashMap.put(next.getDeviceModel(), aVar);
                }
                arrayList.addAll(hashMap.values());
            } else {
                for (DeviceIotTssBean singletonList : list) {
                    arrayList.add(new x8.a(Collections.singletonList(singletonList)));
                }
            }
        }
        return arrayList;
    }

    private IotProfileBean q(EnumIotModuleType enumIotModuleType, Context context) {
        IotProfileBean iotProfileBean = new IotProfileBean();
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setCategory(EnumIotCategoryType.LIGHT);
        iotClientBean.setSubcategory(0);
        iotClientBean.setModule(enumIotModuleType);
        iotProfileBean.setIotDeviceBean(iotClientBean);
        O(iotProfileBean);
        iotProfileBean.setName(context.getString(c.i.mp_iot_category_name_bulb));
        iotProfileBean.setIotBrandVendor(IotBrandVendor.TPLINK);
        return iotProfileBean;
    }

    private IotProfileBean r(EnumIotModuleType enumIotModuleType, Context context) {
        IotProfileBean iotProfileBean = new IotProfileBean();
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setCategory(EnumIotCategoryType.LIGHT_STRIP);
        iotClientBean.setSubcategory(0);
        iotClientBean.setModule(enumIotModuleType);
        iotProfileBean.setIotDeviceBean(iotClientBean);
        O(iotProfileBean);
        iotProfileBean.setName(context.getString(c.i.mp_iot_category_name_light_strips));
        iotProfileBean.setIotBrandVendor(IotBrandVendor.TPLINK);
        return iotProfileBean;
    }

    private IotProfileBean s(EnumIotModuleType enumIotModuleType, Context context) {
        IotProfileBean iotProfileBean = new IotProfileBean();
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setCategory(EnumIotCategoryType.SWITCH);
        iotClientBean.setSubcategory(4);
        iotClientBean.setModule(enumIotModuleType);
        iotProfileBean.setIotDeviceBean(iotClientBean);
        O(iotProfileBean);
        iotProfileBean.setName(context.getString(c.i.mp_iot_category_name_plug));
        iotProfileBean.setIotBrandVendor(IotBrandVendor.TPLINK);
        return iotProfileBean;
    }

    private List<g5.a> t(EnumIotModuleType enumIotModuleType) {
        ArrayList arrayList = new ArrayList();
        d b10 = this.f42043c.l().b(enumIotModuleType);
        return (b10 == null || b10.c() == null) ? arrayList : b10.c().b();
    }

    private IotProfileBean u(EnumIotModuleType enumIotModuleType, Context context) {
        IotProfileBean iotProfileBean = new IotProfileBean();
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setCategory(EnumIotCategoryType.SWITCH);
        iotClientBean.setSubcategory(0);
        iotClientBean.setModule(enumIotModuleType);
        iotProfileBean.setIotDeviceBean(iotClientBean);
        O(iotProfileBean);
        iotProfileBean.setName(context.getString(c.i.mp_iot_category_name_switch));
        iotProfileBean.setIotBrandVendor(IotBrandVendor.TPLINK);
        return iotProfileBean;
    }

    private boolean y() {
        List<i5.b> N = this.f42044d.N();
        if (N == null) {
            return false;
        }
        Iterator<i5.b> it2 = N.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        i5.b next = it2.next();
        return next.j() && i5.b.a(next.c());
    }

    public boolean A() {
        return this.f42044d.E();
    }

    public boolean B() {
        return this.f42044d.L();
    }

    public boolean C() {
        return this.f42044d.s();
    }

    public boolean D() {
        return this.f42044d.B();
    }

    public boolean E() {
        return this.f42044d.A();
    }

    public void N(ImageView imageView, @NonNull TssResourceBean tssResourceBean) {
        this.f42045e.a(imageView, tssResourceBean);
    }

    public void Q() {
        this.f42047g.e();
    }

    public void T(x8.a aVar) {
        z.fromCallable(new p(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new q(this, aVar));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        Q();
        super.onCleared();
    }

    public void p() {
        Q();
        if (this.f42044d.A()) {
            this.f42047g.b(this.f42046f.n().subscribeOn(io.reactivex.schedulers.b.d()).flatMap(new r(this)).retryWhen(new s(System.currentTimeMillis())).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
        }
    }

    public List<IotProfileBean> v(EnumIotModuleType enumIotModuleType, Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(q(enumIotModuleType, context));
        if (this.f42044d.Y()) {
            arrayList.add(r(enumIotModuleType, context));
        }
        arrayList.add(s(enumIotModuleType, context));
        arrayList.add(u(enumIotModuleType, context));
        return arrayList;
    }

    public int w() {
        List<DeviceIotTssBean> list = this.f42049i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public LiveData<List<x8.a>> x() {
        return this.f42048h;
    }

    public boolean z() {
        return this.f42044d.l();
    }
}
