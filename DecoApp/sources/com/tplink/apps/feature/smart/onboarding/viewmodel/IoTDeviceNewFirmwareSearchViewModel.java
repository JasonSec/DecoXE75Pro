package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import c5.e;
import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.EnumIotScanStatus;
import com.tplink.apps.data.iot.client.model.IoTClientGroupBean;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.devicescan.IotClientExtraBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTDeviceNewFirmwareSearchViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: r  reason: collision with root package name */
    private static final int f41938r = 15;

    /* renamed from: s  reason: collision with root package name */
    private static final int f41939s = 0;

    /* renamed from: e  reason: collision with root package name */
    private a f41940e;

    /* renamed from: f  reason: collision with root package name */
    private b f41941f;

    /* renamed from: g  reason: collision with root package name */
    private int f41942g = 10;

    /* renamed from: h  reason: collision with root package name */
    private final io.reactivex.disposables.a f41943h = new io.reactivex.disposables.a();

    /* renamed from: i  reason: collision with root package name */
    private boolean f41944i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f41945j;

    /* renamed from: k  reason: collision with root package name */
    private String f41946k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f41947l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f41948m;

    /* renamed from: n  reason: collision with root package name */
    private final List<IotClientBean> f41949n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    private final List<IotClientBean> f41950o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41951p = new SingleLiveEvent2<>();

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f41952q = new SingleLiveEvent2<>();

    @Inject
    public IoTDeviceNewFirmwareSearchViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        this.f41940e = aVar;
        this.f41941f = bVar;
    }

    private void B(i iVar) {
        i Z;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0(c.f77932j) && (Z = t10.Z(c.f77932j)) != null && Z.K()) {
                k t11 = Z.t();
                if (t11.d0("inherit_status")) {
                    this.f41945j = t11.Z("inherit_status").f();
                }
            }
        }
    }

    private int C(List<com.tplink.apps.data.iot.client.model.a> list) {
        boolean z10;
        com.tplink.apps.data.iot.client.model.a next;
        int i10;
        Iterator<com.tplink.apps.data.iot.client.model.a> it2 = list.iterator();
        while (true) {
            z10 = true;
            if (!it2.hasNext()) {
                return 1;
            }
            next = it2.next();
            if (next == null || (!G(next.h()) && !E(next))) {
            }
        }
        B(next.h());
        this.f41950o.clear();
        this.f41950o.addAll(y(next, list));
        Iterator<IotClientBean> it3 = this.f41950o.iterator();
        loop1:
        while (true) {
            i10 = 2;
            while (true) {
                if (!it3.hasNext()) {
                    break loop1;
                }
                IotClientBean next2 = it3.next();
                if (!next2.needUpdateIoTFirmware()) {
                    z10 = false;
                    break loop1;
                } else if (EnumIotModuleType.TPRA.equals(next2.getModule())) {
                    i10 = 5;
                }
            }
        }
        if (z10) {
            return i10;
        }
        return 0;
    }

    private boolean D() {
        return this.f41997c.getMatterOnboardingBean().c() >= 0;
    }

    private boolean E(com.tplink.apps.data.iot.client.model.a aVar) {
        IotClientBean c10 = com.tplink.apps.data.iot.client.model.c.c(aVar);
        return (c10 instanceof y4.a) && com.tplink.apps.data.iot.client.util.b.c(((y4.a) c10).getMatterIotNodeId()) == this.f41997c.getMatterOnboardingBean().c();
    }

    private boolean G(i iVar) {
        if (this.f41946k == null || iVar == null || !iVar.K()) {
            return false;
        }
        k t10 = iVar.t();
        if (!t10.d0("mac")) {
            return false;
        }
        return this.f41946k.replace(":", "-").equals(t10.Z("mac").G().replace(":", "-")) || !this.f41948m;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(List list) throws Exception {
        SingleLiveEvent2<Boolean> singleLiveEvent2;
        Boolean bool;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                singleLiveEvent2 = this.f41951p;
                bool = null;
                break;
            }
            IotClientBean iotClientBean = (IotClientBean) it2.next();
            if (this.f41997c.getIotDeiceMac() != null && iotClientBean.getIot_client_id() != null && iotClientBean.getIot_client_id().replace(":", "-").contains(this.f41997c.getIotDeiceMac().replace(":", "-"))) {
                this.f41949n.clear();
                this.f41949n.addAll(z(iotClientBean, list));
                singleLiveEvent2 = this.f41951p;
                bool = Boolean.TRUE;
                break;
            }
        }
        singleLiveEvent2.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f41951p.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int M(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        return iotClientBean.getGroup().getIndex() - iotClientBean2.getGroup().getIndex();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int N(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        return iotClientBean.getGroup().getIndex() - iotClientBean2.getGroup().getIndex();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Boolean bool) throws Exception {
        w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f41952q.n(1);
        U();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(c5.b bVar) throws Exception {
        if (bVar.c() == EnumIotScanStatus.IDLE) {
            this.f41952q.n(Integer.valueOf(C(bVar.a())));
            U();
        }
    }

    private boolean R() {
        return !J() || F() || this.f41997c.getIotDeiceMac() == null || this.f41997c.getIotDeiceMac().isEmpty() || D();
    }

    private List<c5.c> r() {
        EnumIotModuleType next;
        EnumIotModuleType enumIotModuleType;
        ArrayList arrayList = new ArrayList();
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41998d;
        if (ioTOnboardingDeviceModel != null) {
            Iterator<EnumIotModuleType> it2 = ioTOnboardingDeviceModel.getTargetModuleList().iterator();
            while (it2.hasNext() && ((next = it2.next()) != (enumIotModuleType = EnumIotModuleType.TAPO) || this.f41941f.E())) {
                c5.c cVar = new c5.c();
                cVar.g(next);
                cVar.e(this.f41998d.getBrandVendor() == IotBrandVendor.OTHER ? EnumIotCategoryType.ALL : v());
                cVar.h(Integer.valueOf(this.f41998d.getSubcategory()));
                EnumIotModuleType module = this.f41998d.getModule();
                EnumIotModuleType enumIotModuleType2 = EnumIotModuleType.HUE;
                if (module == enumIotModuleType2 && "light".equals(this.f41998d.getCategoryType())) {
                    IotClientExtraBean iotClientExtraBean = new IotClientExtraBean();
                    iotClientExtraBean.setHue_bridge_id(this.f41997c.getHueBridgeId());
                    cVar.f(iotClientExtraBean);
                }
                if (this.f41998d.getModule() == enumIotModuleType2 && this.f41997c.getHueBridgeId() != null && !this.f41997c.getHueBridgeId().isEmpty()) {
                    cVar.e(EnumIotCategoryType.LIGHT);
                    IotClientExtraBean iotClientExtraBean2 = new IotClientExtraBean();
                    iotClientExtraBean2.setHue_bridge_id(this.f41997c.getHueBridgeId());
                    cVar.f(iotClientExtraBean2);
                }
                if (next == enumIotModuleType && this.f41947l && this.f41941f.l()) {
                    c5.a aVar = new c5.a();
                    aVar.b(true);
                    IotClientExtraBean iotClientExtraBean3 = new IotClientExtraBean();
                    iotClientExtraBean3.setQuick_setup(aVar);
                    cVar.f(iotClientExtraBean3);
                }
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.data.iot.client.model.EnumIotCategoryType v() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel.v():com.tplink.apps.data.iot.client.model.EnumIotCategoryType");
    }

    public List<IotClientBean> A() {
        return this.f41950o;
    }

    public boolean F() {
        return Objects.equals(this.f41997c.getDeviceModel().getAddDeviceType(), AddDeviceType.ADD_TP_LINK_DEVICE_LOCAL) || Objects.equals(this.f41997c.getDeviceModel().getAddDeviceType(), AddDeviceType.ADD_TP_LINK_DEVICE_OLD_FIRMWARE);
    }

    public boolean H() {
        return this.f41945j;
    }

    public boolean I() {
        return this.f41944i;
    }

    public boolean J() {
        return Objects.equals(this.f41997c.getDeviceModel().getDeviceBrand(), IoTOnboardingDeviceModel.IoTBrand.TP_LINK);
    }

    public void S() {
        this.f41943h.b(z.just(Boolean.TRUE).delay(D() ? 0 : 15, TimeUnit.SECONDS).subscribe(new h1(this)));
    }

    public void T() {
        this.f41944i = false;
        List<c5.c> r10 = r();
        e eVar = new e();
        eVar.a().addAll(r10);
        this.f41943h.b(this.f41940e.u(eVar).doOnError(new k1(this)).doOnNext(new l1(this)).subscribe());
    }

    public void U() {
        this.f41944i = true;
        List<c5.c> r10 = r();
        e eVar = new e();
        eVar.a().addAll(r10);
        this.f41940e.A(eVar).J0();
    }

    public void j(IoTOnboardingCriteria ioTOnboardingCriteria) {
        super.j(ioTOnboardingCriteria);
        this.f41947l = ioTOnboardingCriteria.isNeedGetInherit();
        this.f41946k = ioTOnboardingCriteria.getIotDeiceMac();
        this.f41948m = !ioTOnboardingCriteria.getDeviceModel().isBleSupported();
    }

    public void s() {
        this.f41943h.e();
    }

    public List<IotClientBean> t() {
        return this.f41949n;
    }

    public LiveData<Boolean> u() {
        return this.f41951p;
    }

    public void w() {
        if (D()) {
            this.f41951p.n(null);
        } else if (R()) {
            this.f41951p.n(Boolean.FALSE);
        } else {
            this.f41943h.b(this.f41940e.g().doOnNext(new i1(this)).doOnError(new j1(this)).subscribe());
        }
    }

    public LiveData<Integer> x() {
        return this.f41952q;
    }

    public List<IotClientBean> y(com.tplink.apps.data.iot.client.model.a aVar, List<com.tplink.apps.data.iot.client.model.a> list) {
        ArrayList<com.tplink.apps.data.iot.client.model.a> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(aVar);
        arrayList2.add(com.tplink.apps.data.iot.client.model.c.c(aVar));
        String n10 = aVar.n();
        EnumIotModuleType s10 = aVar.s();
        IoTClientGroupBean j10 = aVar.j();
        if (j10 == null) {
            return arrayList2;
        }
        if (list != null) {
            for (com.tplink.apps.data.iot.client.model.a next : list) {
                if ((n10 == null || !n10.equals(next.n()) || s10 == null || !s10.equals(next.s())) && next.j() != null && j10.getId().equals(next.j().getId())) {
                    arrayList.add(next);
                }
            }
        }
        arrayList2.clear();
        for (com.tplink.apps.data.iot.client.model.a c10 : arrayList) {
            arrayList2.add(com.tplink.apps.data.iot.client.model.c.c(c10));
        }
        Collections.sort(arrayList2, new f1());
        return arrayList2;
    }

    public List<IotClientBean> z(IotClientBean iotClientBean, List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iotClientBean);
        String iot_client_id = iotClientBean.getIot_client_id();
        EnumIotModuleType module = iotClientBean.getModule();
        IoTClientGroupBean group = iotClientBean.getGroup();
        if (group == null) {
            return arrayList;
        }
        if (list != null) {
            for (IotClientBean next : list) {
                if ((iot_client_id == null || !iot_client_id.equals(next.getIot_client_id()) || module == null || !module.equals(next.getModule())) && next.getGroup() != null && group.getId().equals(next.getGroup().getId())) {
                    arrayList.add(next);
                }
            }
        }
        Collections.sort(arrayList, new g1());
        return arrayList;
    }
}
