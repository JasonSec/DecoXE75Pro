package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import c5.c;
import c5.d;
import c5.e;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.data.iot.client.model.devicescan.IotClientExtraBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTDeviceSearchViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private a f41963e;

    /* renamed from: f  reason: collision with root package name */
    private b f41964f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f41965g = false;

    /* renamed from: h  reason: collision with root package name */
    private io.reactivex.disposables.b f41966h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f41967i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<k<Integer>> f41968j = new SingleLiveEvent<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<k<d>> f41969k = new SingleLiveEvent<>();

    @Inject
    public IoTDeviceSearchViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        this.f41963e = aVar;
        this.f41964f = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(e5.a aVar) throws Exception {
        this.f41967i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f41967i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(io.reactivex.disposables.b bVar) throws Exception {
        this.f41968j.n(k.m(0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(d dVar) throws Exception {
        this.f41969k.n(k.m(dVar));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = (com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void F(java.lang.Throwable r5) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException
            r1 = 0
            if (r0 == 0) goto L_0x003d
            r0 = r5
            com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException r0 = (com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException) r0
            int r2 = r0.getErrCode()
            r3 = 1
            if (r2 == r3) goto L_0x003d
            r3 = 2
            if (r2 == r3) goto L_0x002e
            r3 = 4
            if (r2 == r3) goto L_0x001f
            com.tplink.apps.extensions.livedata.SingleLiveEvent<com.tplink.apps.extensions.resource.k<c5.d>> r0 = r4.f41969k
            com.tplink.apps.extensions.resource.k r5 = com.tplink.apps.extensions.resource.k.a(r1, r5)
            r0.n(r5)
            goto L_0x0046
        L_0x001f:
            com.tplink.apps.extensions.livedata.SingleLiveEvent<com.tplink.apps.extensions.resource.k<java.lang.Integer>> r5 = r4.f41968j
            java.lang.String r0 = r0.getDetail()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.tplink.apps.extensions.resource.k r0 = com.tplink.apps.extensions.resource.k.a(r0, r1)
            goto L_0x0043
        L_0x002e:
            com.tplink.apps.extensions.livedata.SingleLiveEvent<com.tplink.apps.extensions.resource.k<c5.d>> r5 = r4.f41969k
            com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException r0 = new com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException
            r2 = -1
            java.lang.String r3 = "need_update_iot_firmware"
            r0.<init>(r2, r3)
            com.tplink.apps.extensions.resource.k r0 = com.tplink.apps.extensions.resource.k.a(r1, r0)
            goto L_0x0043
        L_0x003d:
            com.tplink.apps.extensions.livedata.SingleLiveEvent<com.tplink.apps.extensions.resource.k<c5.d>> r5 = r4.f41969k
            com.tplink.apps.extensions.resource.k r0 = com.tplink.apps.extensions.resource.k.a(r1, r1)
        L_0x0043:
            r5.n(r0)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel.F(java.lang.Throwable):void");
    }

    private List<c> q() {
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41998d;
        if (ioTOnboardingDeviceModel == null) {
            return Collections.singletonList(new c());
        }
        if (ioTOnboardingDeviceModel.getBrandVendor() == IotBrandVendor.OTHER) {
            return p();
        }
        if (Objects.equals(this.f41998d.getDeviceBrand(), IoTOnboardingDeviceModel.IoTBrand.TP_LINK)) {
            return r();
        }
        c cVar = new c();
        cVar.g(this.f41998d.getModule());
        cVar.e(s());
        cVar.h(Integer.valueOf(this.f41998d.getSubcategory()));
        EnumIotModuleType module = this.f41998d.getModule();
        EnumIotModuleType enumIotModuleType = EnumIotModuleType.HUE;
        if (module == enumIotModuleType && "light".equals(this.f41998d.getCategoryType())) {
            IotClientExtraBean iotClientExtraBean = new IotClientExtraBean();
            iotClientExtraBean.setHue_bridge_id(this.f41997c.getHueBridgeId());
            cVar.f(iotClientExtraBean);
        }
        if (this.f41998d.getModule() == enumIotModuleType && this.f41997c.getHueBridgeId() != null && !this.f41997c.getHueBridgeId().isEmpty()) {
            cVar.e(EnumIotCategoryType.LIGHT);
            IotClientExtraBean iotClientExtraBean2 = new IotClientExtraBean();
            iotClientExtraBean2.setHue_bridge_id(this.f41997c.getHueBridgeId());
            cVar.f(iotClientExtraBean2);
        }
        return Collections.singletonList(cVar);
    }

    private List<c> r() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        cVar.e(s());
        cVar.g(EnumIotModuleType.TPRA);
        cVar.h(Integer.valueOf(this.f41998d.getSubcategory()));
        arrayList.add(cVar);
        if (z()) {
            c cVar2 = new c();
            cVar2.e(s());
            cVar2.g(EnumIotModuleType.TAPO);
            cVar2.h(Integer.valueOf(this.f41998d.getSubcategory()));
            arrayList.add(cVar2);
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.EnumIotCategoryType s() {
        /*
            r7 = this;
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r0 = r7.f41998d
            java.lang.String r0 = r0.getCategoryType()
            int r1 = r0.hashCode()
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r1) {
                case -905948230: goto L_0x004f;
                case -889473228: goto L_0x0045;
                case 3327275: goto L_0x003b;
                case 3444110: goto L_0x0031;
                case 102970646: goto L_0x0027;
                case 1111400065: goto L_0x001d;
                case 2123887279: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0059
        L_0x0013:
            java.lang.String r1 = "light_strip"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = r2
            goto L_0x005a
        L_0x001d:
            java.lang.String r1 = "huebridge"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = r3
            goto L_0x005a
        L_0x0027:
            java.lang.String r1 = "light"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = 6
            goto L_0x005a
        L_0x0031:
            java.lang.String r1 = "plug"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = r6
            goto L_0x005a
        L_0x003b:
            java.lang.String r1 = "lock"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = r5
            goto L_0x005a
        L_0x0045:
            java.lang.String r1 = "switch"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = 0
            goto L_0x005a
        L_0x004f:
            java.lang.String r1 = "sensor"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0059
            r0 = r4
            goto L_0x005a
        L_0x0059:
            r0 = -1
        L_0x005a:
            if (r0 == 0) goto L_0x0082
            if (r0 == r6) goto L_0x0082
            if (r0 == r5) goto L_0x007f
            if (r0 == r4) goto L_0x006f
            if (r0 == r3) goto L_0x006c
            if (r0 == r2) goto L_0x0069
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT
            return r0
        L_0x0069:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP
            return r0
        L_0x006c:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.HUEBRIDGE
            return r0
        L_0x006f:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r0 = r7.f41998d
            com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r0 = r0.getAddDeviceType()
            com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType r1 = com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType.ADD_DEVICE_OTHER_SMART_OCCUPANCY_TAG
            if (r0 != r1) goto L_0x007c
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG
            return r0
        L_0x007c:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR
            return r0
        L_0x007f:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK
            return r0
        L_0x0082:
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel.s():com.tplink.apps.data.iot.client.model.EnumIotCategoryType");
    }

    public boolean A() {
        return this.f41965g;
    }

    public void G(IotClientBean iotClientBean) {
        IotClientBean iotClientBean2 = new IotClientBean();
        iotClientBean2.setIot_client_id(iotClientBean.getIot_client_id());
        iotClientBean2.setModule(EnumIotModuleType.HUE);
        iotClientBean2.setCategory(EnumIotCategoryType.HUEBRIDGE);
        this.f41963e.c(iotClientBean).o(this.f41963e.e()).doOnNext(new a2(this)).doOnError(new b2(this)).subscribe();
    }

    public void H() {
        I();
    }

    public void I() {
        this.f41965g = false;
        List<c> q10 = q();
        e eVar = new e();
        eVar.a().addAll(q10);
        this.f41966h = this.f41963e.w(eVar).doOnSubscribe(new c2(this)).doOnNext(new d2(this)).doOnError(new e2(this)).subscribe();
    }

    public void J() {
        this.f41965g = true;
        io.reactivex.disposables.b bVar = this.f41966h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41966h.dispose();
        }
        List<c> q10 = q();
        e eVar = new e();
        eVar.a().addAll(q10);
        this.f41963e.A(eVar).J0();
    }

    public List<c> p() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        EnumIotCategoryType enumIotCategoryType = EnumIotCategoryType.ALL;
        cVar.e(enumIotCategoryType);
        cVar.g(EnumIotModuleType.BLE);
        cVar.h(Integer.valueOf(this.f41998d.getSubcategory()));
        c cVar2 = new c();
        cVar2.e(enumIotCategoryType);
        cVar2.g(EnumIotModuleType.ZIGBEE);
        cVar2.h(Integer.valueOf(this.f41998d.getSubcategory()));
        arrayList.add(cVar);
        arrayList.add(cVar2);
        return arrayList;
    }

    public List<IotClientBean> t() {
        return this.f41963e.q();
    }

    public LiveData<k<d>> u() {
        return this.f41969k;
    }

    public HueBridgeBean v() {
        for (HueBridgeBean next : w()) {
            if (next.getIot_client_id().equals(this.f41997c.getHueBridgeId())) {
                return next;
            }
        }
        return null;
    }

    public List<HueBridgeBean> w() {
        ArrayList arrayList = new ArrayList();
        g5.d b10 = this.f41963e.l().b(EnumIotModuleType.HUE);
        return (b10 == null || b10.c() == null || b10.c().a() == null) ? arrayList : b10.c().a().c();
    }

    public LiveData<Boolean> x() {
        return this.f41967i;
    }

    public LiveData<k<Integer>> y() {
        return this.f41968j;
    }

    public boolean z() {
        return this.f41964f.E();
    }
}
