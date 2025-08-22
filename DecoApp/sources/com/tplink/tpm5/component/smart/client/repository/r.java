package com.tplink.tpm5.component.smart.client.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.data.iot.client.model.base.IotThermostatBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueLightBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestOccupancyTagBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestSensorBean;
import com.tplink.apps.data.iot.client.model.base.nest.NestThermostatBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraLightBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraLightStripBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraSensorBean;
import com.tplink.apps.data.iot.client.model.base.tpra.TpraSwitchBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.bo.CloudAccountBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus;
import com.tplink.tpm5.component.smart.client.repository.bo.IotBlackListBean;
import com.tplink.tpm5.component.smart.client.repository.bo.IotExposeUtil;
import com.tplink.tpm5.component.smart.client.repository.bo.IotReflexObjectUtil;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceScanParams;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceStatus;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.IotProductProfileBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.ModuleBean;
import com.tplink.tpm5.component.smart.client.repository.bo.params.AccountSyncParam;
import com.tplink.tpm5.component.smart.client.repository.bo.params.AddIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.DeleteNestAccountParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.IdentifyIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.IotProductProfileParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.IotTssParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.ModifyIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.ObtainIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.RemoveIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.params.ScanIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.result.IotClientListResult;
import com.tplink.tpm5.component.smart.client.repository.bo.result.IotTssResult;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.schedulers.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ld.c;
import z4.a;

public class r extends d {
    private static final String A = "MeshIoTDeviceModel";
    private static final String B = "1";

    /* renamed from: v  reason: collision with root package name */
    private static final int f79082v = 0;

    /* renamed from: w  reason: collision with root package name */
    private static final int f79083w = 1;

    /* renamed from: x  reason: collision with root package name */
    private static final int f79084x = 2;

    /* renamed from: y  reason: collision with root package name */
    private static final int f79085y = 3;

    /* renamed from: z  reason: collision with root package name */
    private static final String f79086z = "iot_device_list";

    /* renamed from: a  reason: collision with root package name */
    private IotProductProfileBean f79087a = new IotProductProfileBean();

    /* renamed from: b  reason: collision with root package name */
    private List<IotClientBean> f79088b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, IotClientBean> f79089c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, BaseIotDeviceBean> f79090d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, BaseIotDeviceBean> f79091e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private final List<IotClientBean> f79092f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<IotClientBean> f79093g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f79094h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f79095i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<c<Boolean>> f79096j = new SingleLiveEvent<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<List<IotClientBean>> f79097k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<IotProductProfileBean> f79098l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final io.reactivex.subjects.c<k<List<IotClientBean>>> f79099m = PublishSubject.l();

    /* renamed from: n  reason: collision with root package name */
    private int f79100n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f79101o = 0;

    /* renamed from: p  reason: collision with root package name */
    private int f79102p = 0;

    /* renamed from: q  reason: collision with root package name */
    private int f79103q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f79104r = 0;

    /* renamed from: s  reason: collision with root package name */
    private int f79105s = 0;

    /* renamed from: t  reason: collision with root package name */
    private int f79106t = 0;

    /* renamed from: u  reason: collision with root package name */
    private boolean f79107u = false;

    protected r(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
        J0();
    }

    private void A(List<IotDeviceScanParams> list) {
        this.f79092f.clear();
        this.f79090d.clear();
        for (IotDeviceScanParams next : list) {
            if (EnumIotModuleType.HUE == x.w(next.getModule()) && EnumIotCategoryType.HUEBRIDGE == x.v(next.getCategory())) {
                this.f79093g.clear();
                this.f79091e.clear();
            }
        }
    }

    private IotClientBean B(IotClientBean iotClientBean) {
        List<IotClientBean> list;
        if (iotClientBean == null || iotClientBean.getIot_client_id() == null || iotClientBean.getModule() == null || (list = this.f79088b) == null || list.size() <= 0) {
            return null;
        }
        for (IotClientBean next : this.f79088b) {
            if (iotClientBean.isSameClient(next)) {
                return next.clone();
            }
        }
        return null;
    }

    private void B1(IotClientBean iotClientBean) {
        List<IotClientBean> list;
        if (iotClientBean != null && iotClientBean.getIot_client_id() != null && iotClientBean.getModule() != null && (list = this.f79088b) != null && list.size() > 0) {
            for (int i10 = 0; i10 < this.f79088b.size(); i10++) {
                IotClientBean iotClientBean2 = this.f79088b.get(i10);
                if (K0(iotClientBean, iotClientBean2)) {
                    String structure_id = ((NestOccupancyTagBean) iotClientBean).getStructure_id();
                    String structure_id2 = ((a) iotClientBean2).getStructure_id();
                    if (!TextUtils.isEmpty(structure_id2) && structure_id2.equals(structure_id)) {
                        this.f79088b.set(i10, iotClientBean);
                        return;
                    }
                }
                if (iotClientBean.isSameClient(iotClientBean2)) {
                    this.f79088b.set(i10, iotClientBean);
                    return;
                }
            }
        }
    }

    private float C(float f10) {
        return (float) Math.round((f10 * 1.8f) + 32.0f);
    }

    private String C0(String str) {
        return (!TextUtils.isEmpty(str) && T(str) > 0) ? str : "1";
    }

    private void C1() {
        this.f79106t = 0;
        this.f79100n = 0;
        this.f79101o = 0;
        this.f79102p = 0;
        this.f79103q = 0;
        this.f79104r = 0;
        this.f79105s = 0;
    }

    private void E1(List<BaseIotDeviceBean> list) {
        if (list != null) {
            saveToDatabase(f79086z, list);
        }
    }

    private float F(float f10) {
        return ((float) Math.round(((f10 - 32.0f) / 1.8f) * 2.0f)) / 2.0f;
    }

    private void F0(IotBlackListBean iotBlackListBean) {
        if (iotBlackListBean != null && iotBlackListBean.getData() != null) {
            for (IotBlackListBean.IotBlackInfoBean next : iotBlackListBean.getData()) {
                if (EnumIotModuleType.fromString(next.getModule()) == EnumIotModuleType.TPRA) {
                    this.f79094h.clear();
                    this.f79094h.addAll(G(next.getDetailList()));
                }
                if (EnumIotModuleType.fromString(next.getModule()) == EnumIotModuleType.TAPO) {
                    this.f79095i.clear();
                    this.f79095i.addAll(G(next.getDetailList()));
                }
            }
        }
    }

    private List<String> G(List<IotBlackListBean.IotBlackInfoBean.IotBlackDetailBean> list) {
        EnumComponent targetComponentSupport;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (IotBlackListBean.IotBlackInfoBean.IotBlackDetailBean next : list) {
                IotBlackListBean.IotBlackInfoBean.IotBlackDetailBean.IoTBlackDetailInvalidConditionBean invalidCondition = next.getInvalidCondition();
                if (invalidCondition == null || (targetComponentSupport = invalidCondition.getTargetComponentSupport()) == null || !EnumComponent.IOT_LIGHT_STRIP.equals(targetComponentSupport) || !((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).n5()) {
                    arrayList.add(next.getModel());
                }
            }
        }
        return arrayList;
    }

    private BaseIotDeviceBean G1(BaseIotDeviceBean baseIotDeviceBean, IotClientBean iotClientBean) {
        com.google.gson.k kVar = new com.google.gson.k();
        if (baseIotDeviceBean.getDetail() != null) {
            kVar = baseIotDeviceBean.getDetail().t();
        }
        baseIotDeviceBean.setDetail(x(kVar, iotClientBean));
        return baseIotDeviceBean;
    }

    private List<IotClientBean> H(List<IotClientBean> list, IotClientBean iotClientBean, int i10) {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : list) {
            if (next != null) {
                IotClientBean clone = next.clone();
                if (i10 == 0) {
                    clone.setClient_mesh(iotClientBean.getClient_mesh());
                } else if (i10 == 1) {
                    clone.setSpeedLimit(iotClientBean.getSpeedLimit());
                } else if (i10 == 2) {
                    clone.setEnableIsolation(iotClientBean.getEnableIsolation());
                } else if (i10 == 3) {
                    clone.setLinkPriorityBean(iotClientBean.getLinkPriorityBean());
                }
                arrayList.add(clone);
            }
        }
        return arrayList;
    }

    private void H0(List<BaseIotDeviceBean> list) {
        this.f79092f.clear();
        this.f79090d.clear();
        for (BaseIotDeviceBean next : list) {
            IotClientBean iotDeviceBean = IotExposeUtil.toIotDeviceBean(next);
            if (!Q0(iotDeviceBean.getModule(), iotDeviceBean.getType_name())) {
                this.f79092f.add(iotDeviceBean);
                ((EnumIotModuleType.HUE == x.w(next.getModule()) && EnumIotCategoryType.HUEBRIDGE == x.v(next.getCategory())) ? this.f79091e : this.f79090d).put(iotDeviceBean.getIot_client_id() + "_" + iotDeviceBean.getModule().getName(), next);
            }
        }
        for (IotClientBean next2 : this.f79092f) {
            if (EnumIotModuleType.HUE == next2.getModule() && EnumIotCategoryType.HUEBRIDGE == next2.getCategory()) {
                this.f79093g.add(next2.clone());
            }
        }
    }

    private IotProductProfileParams I() {
        if (!((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).E5() || !((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).P()) {
            return null;
        }
        return new IotProductProfileParams(((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).w0(), ((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).x0());
    }

    private boolean I1(IotClientBean iotClientBean, String str) {
        return !TextUtils.isEmpty(str) && (!this.f79089c.containsKey(str) || !(iotClientBean == null || iotClientBean.getName() == null || str.compareToIgnoreCase(iotClientBean.getName()) >= 0));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NEST;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean K0(com.tplink.apps.data.iot.client.model.base.IotClientBean r3, com.tplink.apps.data.iot.client.model.base.IotClientBean r4) {
        /*
            r2 = this;
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = r3.getCategory()
            if (r0 != r1) goto L_0x0026
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = r4.getCategory()
            if (r0 != r1) goto L_0x0026
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NEST
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = r3.getModule()
            if (r0 != r1) goto L_0x0026
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = r4.getModule()
            if (r0 != r1) goto L_0x0026
            boolean r3 = r3 instanceof com.tplink.apps.data.iot.client.model.base.nest.NestOccupancyTagBean
            if (r3 == 0) goto L_0x0026
            boolean r3 = r4 instanceof z4.a
            if (r3 == 0) goto L_0x0026
            r3 = 1
            goto L_0x0027
        L_0x0026:
            r3 = 0
        L_0x0027:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.client.repository.r.K0(com.tplink.apps.data.iot.client.model.base.IotClientBean, com.tplink.apps.data.iot.client.model.base.IotClientBean):boolean");
    }

    private void M1(IotProductProfileBean iotProductProfileBean) {
        if (iotProductProfileBean != null) {
            EnumIotModuleType enumIotModuleType = EnumIotModuleType.HUE;
            if (iotProductProfileBean.getModule(x.h(enumIotModuleType)) != null) {
                ModuleBean module = iotProductProfileBean.getModule(x.h(enumIotModuleType));
                if (module.getDetail() != null && module.getDetail().getBridge_info() != null) {
                    List<HueBridgeBean> iotHueBridge = module.getDetail().getBridge_info().getIotHueBridge();
                    for (BaseIotDeviceBean p10 : module.getDetail().getBridge_info().getBaseBridgeList()) {
                        IotClientBean c10 = com.tplink.apps.data.iot.client.model.c.c(x.p(p10));
                        if (c10 instanceof HueBridgeBean) {
                            iotHueBridge.add((HueBridgeBean) c10);
                        }
                    }
                }
            }
        }
    }

    private void N1(@NonNull List<IotClientBean> list) {
        this.f79088b.clear();
        this.f79089c.clear();
        for (IotClientBean next : list) {
            if (next != null) {
                this.f79088b.add(next);
                String o10 = ExtensionsKt.o(next);
                IotClientBean iotClientBean = this.f79089c.get(o10);
                if (!TextUtils.isEmpty(o10) && (!this.f79089c.containsKey(o10) || !(iotClientBean == null || iotClientBean.getName() == null || o10.compareToIgnoreCase(iotClientBean.getName()) >= 0))) {
                    this.f79089c.put(o10, next);
                }
            }
        }
        this.f79099m.onNext(k.m(list));
        this.f79097k.n(K());
    }

    private boolean O1(IotClientBean iotClientBean) {
        return (iotClientBean == null || TextUtils.isEmpty(iotClientBean.getIot_client_id()) || iotClientBean.getModule() == null || iotClientBean.getClient_mesh() == null) ? false : true;
    }

    private void R0(List<IotClientBean> list) {
        for (IotClientBean innerStatus : list) {
            if ("need_pwd_to_control".equals(innerStatus.getInnerStatus())) {
                L1().N0(b.d()).J0();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0() throws Exception {
        w1();
        this.f79097k.n(K());
    }

    private int T(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(com.tplink.apps.data.iot.client.model.d dVar) throws Exception {
        A1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List U0(IotClientListResult iotClientListResult) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (BaseIotDeviceBean iotDeviceBean : iotClientListResult.getBaseIotDeviceBeanList()) {
            IotClientBean iotDeviceBean2 = IotExposeUtil.toIotDeviceBean(iotDeviceBean);
            if (!Q0(iotDeviceBean2.getModule(), iotDeviceBean2.getType_name())) {
                iotDeviceBean2.setSpace_id(C0(iotDeviceBean2.getSpace_id()));
                arrayList.add(iotDeviceBean2);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0(List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IotClientBean iotClientBean = (IotClientBean) it2.next();
            Iterator<IotClientBean> it3 = this.f79088b.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                IotClientBean next = it3.next();
                if (next.getIot_client_id().equals(iotClientBean.getIot_client_id()) && next.getModule() == iotClientBean.getModule()) {
                    iotClientBean.mergeClientBean(next);
                    this.f79088b.remove(next);
                    break;
                }
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            IotClientBean iotClientBean2 = (IotClientBean) it4.next();
            if (iotClientBean2 != null) {
                this.f79088b.add(iotClientBean2);
                String mac = iotClientBean2.getMac();
                if (I1(this.f79089c.get(mac), mac)) {
                    this.f79089c.put(mac, iotClientBean2);
                }
            }
        }
        this.f79097k.n(K());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List W0(IotClientListResult iotClientListResult) throws Exception {
        if (EnumIotScanStatus.SCANNING != iotClientListResult.getStatus()) {
            return G0(iotClientListResult.getBaseIotDeviceBeanList(), true);
        }
        throw new AppException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(List list) throws Exception {
        N1(list);
        R0(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f79099m.onNext(k.a(null, th2));
        } else {
            this.f79099m.onNext(k.a(null, (Throwable) null));
        }
        this.f79097k.n(K());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(IotProductProfileBean iotProductProfileBean) throws Exception {
        this.f79087a = iotProductProfileBean;
        M1(iotProductProfileBean);
        this.f79098l.n(this.f79087a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IotTssResult a1(IotTssResult iotTssResult) throws Exception {
        if (iotTssResult.getIotDevices() != null && !iotTssResult.getIotDevices().isEmpty()) {
            for (IotClientBean next : G0(iotTssResult.getIotDevices(), false)) {
                String o10 = ExtensionsKt.o(next);
                if (!TextUtils.isEmpty(o10) && this.f79089c.get(o10) == null) {
                    this.f79088b.add(next);
                    this.f79089c.put(o10, next);
                }
            }
            this.f79097k.n(K());
        }
        return iotTssResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IotDeviceStatus c1(IotClientListResult iotClientListResult) throws Exception {
        H0(iotClientListResult.getBaseIotDeviceBeanList());
        IotDeviceStatus iotDeviceStatus = new IotDeviceStatus();
        iotDeviceStatus.setStatus(iotClientListResult.getStatus());
        iotDeviceStatus.setWaitTime(iotClientListResult.getWaitTime());
        iotDeviceStatus.setMaxIotPerCategory(iotClientListResult.getMaxIotPerCategory());
        return iotDeviceStatus;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d1(IotClientListResult iotClientListResult) throws Exception {
        H0(iotClientListResult.getBaseIotDeviceBeanList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e1() throws Exception {
        this.f79096j.n(new c(0, Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(List list, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            this.f79096j.n(new c(tMPException.getErrCode(), tMPException.getMsg(), null));
        } else {
            this.f79096j.n(new c(1, null));
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            B1((IotClientBean) list.get(i10));
        }
        this.f79097k.n(K());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1(List list, Throwable th2) throws Exception {
        for (int i10 = 0; i10 < list.size(); i10++) {
            B1((IotClientBean) list.get(i10));
        }
        this.f79097k.n(K());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(List list) throws Exception {
        if (list != null && !list.isEmpty()) {
            this.f79088b.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.f79088b.add(com.tplink.apps.data.iot.client.model.c.c(x.p((BaseIotDeviceBean) it2.next())));
            }
            this.f79097k.n(K());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i1(List list, Throwable th2) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IotClientBean iotClientBean = (IotClientBean) it2.next();
            if (iotClientBean != null) {
                this.f79088b.add(iotClientBean);
            }
        }
        this.f79097k.n(K());
    }

    private void s1(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        float f10;
        IotThermostatBean iotThermostatBean = (IotThermostatBean) iotClientBean2;
        IotThermostatBean iotThermostatBean2 = (IotThermostatBean) iotClientBean;
        if (!TextUtils.isEmpty(iotThermostatBean.getTemp_scale()) && !TextUtils.isEmpty(iotThermostatBean2.getTemp_scale()) && !iotThermostatBean.getTemp_scale().equals(iotThermostatBean2.getTemp_scale())) {
            if ("C".equalsIgnoreCase(iotThermostatBean2.getTemp_scale())) {
                iotThermostatBean2.setAmb_temp(F(iotThermostatBean2.getAmb_temp()));
                iotThermostatBean2.setTgt_temp(F(iotThermostatBean2.getTgt_temp()));
                iotThermostatBean2.setTgt_temp_max(F(iotThermostatBean2.getTgt_temp_max()));
                f10 = F(iotThermostatBean2.getTgt_temp_min());
            } else {
                iotThermostatBean2.setAmb_temp(C(iotThermostatBean2.getAmb_temp()));
                iotThermostatBean2.setTgt_temp(C(iotThermostatBean2.getTgt_temp()));
                iotThermostatBean2.setTgt_temp_max(C(iotThermostatBean2.getTgt_temp_max()));
                f10 = C(iotThermostatBean2.getTgt_temp_min());
            }
            iotThermostatBean2.setTgt_temp_min(f10);
        }
    }

    private void t1(IdentifyIotDeviceParams identifyIotDeviceParams, IotClientBean iotClientBean) {
        identifyIotDeviceParams.setIot_client_id(iotClientBean.getIot_client_id());
        identifyIotDeviceParams.setModule(x.h(iotClientBean.getModule()));
        identifyIotDeviceParams.setCategory(x.g(iotClientBean.getCategory()));
        if (EnumIotModuleType.HUE == iotClientBean.getModule() && EnumIotCategoryType.LIGHT == iotClientBean.getCategory() && (iotClientBean instanceof HueLightBean)) {
            HueLightBean hueLightBean = (HueLightBean) iotClientBean;
            com.google.gson.k kVar = new com.google.gson.k();
            kVar.W("bridge_id", hueLightBean.getBridgeId());
            kVar.W("url", hueLightBean.getUrl());
            identifyIotDeviceParams.setDetail(kVar);
        }
    }

    private io.reactivex.a u1(ModifyIotDeviceParams modifyIotDeviceParams, List<IotClientBean> list, List<IotClientBean> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            B1(list.get(i10));
        }
        this.f79097k.n(K());
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56479x0, modifyIotDeviceParams, Boolean.class).Q(new g(this)).S(new h(this, list2)).t0();
    }

    private void v(IotClientBean iotClientBean) {
        if (iotClientBean.isOnline()) {
            this.f79106t++;
            if (iotClientBean.getLinked_device_info() != null) {
                this.f79107u = true;
            }
            if ("guest".equals(iotClientBean.getInterfaceType())) {
                this.f79102p++;
            } else if ("iot".equals(iotClientBean.getInterfaceType())) {
                this.f79104r++;
            } else {
                this.f79100n++;
            }
        } else if ("guest".equals(iotClientBean.getInterfaceType())) {
            this.f79103q++;
        } else if ("iot".equals(iotClientBean.getInterfaceType())) {
            this.f79105s++;
        } else {
            this.f79101o++;
        }
    }

    private io.reactivex.a v1(ModifyIotDeviceParams modifyIotDeviceParams, List<IotClientBean> list, List<IotClientBean> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            B1(list.get(i10));
        }
        this.f79097k.n(K());
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.G2, modifyIotDeviceParams, Boolean.class).S(new n(this, list2)).t0();
    }

    private com.google.gson.k x(com.google.gson.k kVar, IotClientBean iotClientBean) {
        com.google.gson.k kVar2 = new com.google.gson.k();
        if (kVar.d0(com.tplink.tpm5.component.quicksetup.view.common.c.f77932j)) {
            kVar2 = kVar.Z(com.tplink.tpm5.component.quicksetup.view.common.c.f77932j).t();
        }
        if (iotClientBean.getInherit() != null) {
            kVar2.S("is_inherit", iotClientBean.getInherit());
        }
        if (iotClientBean.getTime() != null) {
            kVar2.Q("time", rd.b.a().G(iotClientBean.getTime()));
        }
        if (iotClientBean.getSchedule() != null) {
            kVar2.Q("schedule", rd.b.a().G(iotClientBean.getSchedule()));
        }
        if (iotClientBean.getSystem() != null) {
            kVar2.Q("system", rd.b.a().G(iotClientBean.getSystem()));
        }
        kVar.f0(com.tplink.tpm5.component.quicksetup.view.common.c.f77932j);
        kVar.Q(com.tplink.tpm5.component.quicksetup.view.common.c.f77932j, kVar2);
        return kVar;
    }

    private ModifyIotDeviceParams y(ModifyIotDeviceParams modifyIotDeviceParams, IotClientBean iotClientBean, IotClientBean iotClientBean2, int i10) {
        IotClientBean iotClientBean3;
        if (i10 != 0) {
            if (!((i10 != 1 && i10 != 2 && i10 != 3) || (iotClientBean3 = (IotClientBean) IotReflexObjectUtil.factory(iotClientBean, iotClientBean2)) == null || iotClientBean2 == null)) {
                iotClientBean3.setIot_client_id(iotClientBean2.getIot_client_id());
                iotClientBean3.setModule(iotClientBean2.getModule());
                iotClientBean3.setCategory(iotClientBean2.getCategory());
                BaseIotDeviceBean parseIotDeviceBean = IotExposeUtil.parseIotDeviceBean(iotClientBean3);
                if (i10 == 1) {
                    com.google.gson.k kVar = new com.google.gson.k();
                    kVar.W("mac", iotClientBean.getMac());
                    parseIotDeviceBean.setDetail(kVar);
                } else if (EnumIotInetStatus.ONLINE != iotClientBean2.getInet_status()) {
                    parseIotDeviceBean.setDetail((i) null);
                }
                modifyIotDeviceParams.getIotDeviceBeans().add(parseIotDeviceBean);
            }
        } else if (O1(iotClientBean)) {
            BaseIotDeviceBean baseIotDeviceBean = new BaseIotDeviceBean();
            baseIotDeviceBean.setIot_client_id(iotClientBean.getIot_client_id());
            baseIotDeviceBean.setModule(x.h(iotClientBean.getModule()));
            baseIotDeviceBean.setClient_mesh(iotClientBean.getClient_mesh());
            modifyIotDeviceParams.getIotDeviceBeans().add(baseIotDeviceBean);
        }
        return modifyIotDeviceParams;
    }

    private boolean z(ModifyIotDeviceParams modifyIotDeviceParams, int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                for (BaseIotDeviceBean isValidForModifyAction : modifyIotDeviceParams.getIotDeviceBeans()) {
                    if (!isValidForModifyAction.isValidForModifyAction()) {
                        return false;
                    }
                }
            }
        } else if (modifyIotDeviceParams.getIotDeviceBeans().isEmpty()) {
            return false;
        }
        return true;
    }

    private List<IotClientBean> z1(List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : list) {
            if (!(next.getIot_client_id() == null || next.getModule() == null || this.f79088b == null)) {
                ArrayList arrayList2 = new ArrayList();
                for (IotClientBean next2 : this.f79088b) {
                    if (next.isSameClient(next2) || next.isSameGroupClient(next2)) {
                        arrayList.add(next2.clone());
                    } else {
                        if (K0(next, next2)) {
                            String structure_id = ((NestOccupancyTagBean) next).getStructure_id();
                            String structure_id2 = ((a) next2).getStructure_id();
                            if (!xd.b.i(structure_id2) && structure_id2.equals(structure_id)) {
                            }
                        }
                        arrayList2.add(next2);
                    }
                }
                this.f79088b = arrayList2;
            }
        }
        return arrayList;
    }

    public z<Long> A0() {
        return this.mNetworkDataStoreDAO.X();
    }

    public void A1() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotModuleType.ZIGBEE != next.getModule()) {
                arrayList.add(next);
            }
        }
        this.f79088b = arrayList;
        this.f79097k.n(K());
    }

    public IotClientBean B0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (IotClientBean next : this.f79088b) {
            if (EnumIotModuleType.TPRA == next.getModule() && ((EnumIotCategoryType.LIGHT_STRIP == next.getCategory() && ((TpraLightStripBean) next).getMac().equals(str)) || ((EnumIotCategoryType.LIGHT == next.getCategory() && ((TpraLightBean) next).getMac().equals(str)) || ((EnumIotCategoryType.SWITCH == next.getCategory() && ((TpraSwitchBean) next).getMac().equals(str)) || (EnumIotCategoryType.SENSOR == next.getCategory() && ((TpraSensorBean) next).getMac().equals(str)))))) {
                return next.clone();
            }
        }
        return null;
    }

    public io.reactivex.a D(String str) {
        DeleteNestAccountParams deleteNestAccountParams = new DeleteNestAccountParams();
        deleteNestAccountParams.setNest_token("token useless");
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.A0, deleteNestAccountParams, Boolean.class).t0().M(new a(this));
    }

    public int D0() {
        List<IotClientBean> list = this.f79088b;
        int i10 = 0;
        if (list != null && list.size() > 0) {
            for (IotClientBean module : new ArrayList(this.f79088b)) {
                if (EnumIotModuleType.ZIGBEE == module.getModule()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public void D1(boolean z10) {
        SingleLiveEvent<c<Boolean>> singleLiveEvent = this.f79096j;
        if (singleLiveEvent != null && singleLiveEvent.f() != null) {
            if (z10) {
                this.f79096j.q(null);
            } else {
                this.f79096j.n(null);
            }
        }
    }

    public z<com.tplink.apps.data.iot.client.model.d> E() {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.E1, null, com.tplink.apps.data.iot.client.model.d.class).V(new o(this)).N1();
    }

    public List<IotClientBean> E0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotModuleType.ZIGBEE == next.getModule()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public void F1() {
        this.appClient.A0();
    }

    @NonNull
    public List<IotClientBean> G0(@NonNull List<BaseIotDeviceBean> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BaseIotDeviceBean next : list) {
            IotClientBean iotDeviceBean = IotExposeUtil.toIotDeviceBean(next);
            if (!Q0(iotDeviceBean.getModule(), iotDeviceBean.getType_name())) {
                iotDeviceBean.setSpace_id(C0(iotDeviceBean.getSpace_id()));
                arrayList.add(iotDeviceBean);
                arrayList2.add(next);
            }
        }
        if (z10) {
            E1(arrayList2);
        }
        return arrayList;
    }

    public void H1(long j10) {
        this.mNetworkDataStoreDAO.q1(j10);
    }

    public io.reactivex.a I0(IotClientBean iotClientBean) {
        IdentifyIotDeviceParams identifyIotDeviceParams = new IdentifyIotDeviceParams();
        t1(identifyIotDeviceParams, iotClientBean);
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.D0, identifyIotDeviceParams, Boolean.class).t0();
    }

    public Map<String, IotClientBean> J() {
        return this.f79089c;
    }

    public void J0() {
        if (this.f79094h.isEmpty() || this.f79095i.isEmpty()) {
            try {
                F0((IotBlackListBean) rd.b.a().l(new BufferedReader(new InputStreamReader(this.mAppDataStoreDAO.p().get().getAssets().open("list_iot_black.json"))), IotBlackListBean.class));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public io.reactivex.a J1(List<IotDeviceScanParams> list) {
        A(list);
        ScanIotDeviceParams scanIotDeviceParams = new ScanIotDeviceParams();
        scanIotDeviceParams.getScan_list().addAll(list);
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.B0, scanIotDeviceParams, Boolean.class).t0();
    }

    public List<IotClientBean> K() {
        ArrayList<IotClientBean> arrayList = new ArrayList<>(this.f79088b);
        ArrayList arrayList2 = new ArrayList();
        C1();
        this.f79107u = false;
        for (IotClientBean iotClientBean : arrayList) {
            if (iotClientBean != null) {
                arrayList2.add(iotClientBean.clone());
                v(iotClientBean);
            }
        }
        return arrayList2;
    }

    public io.reactivex.a K1(List<IotDeviceScanParams> list) {
        ScanIotDeviceParams scanIotDeviceParams = new ScanIotDeviceParams();
        scanIotDeviceParams.getScan_list().addAll(list);
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.F0, scanIotDeviceParams, Boolean.class).t0();
    }

    public List<IotClientBean> L() {
        return this.f79093g;
    }

    public boolean L0() {
        return this.appClient.Q();
    }

    public io.reactivex.a L1() {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.W7, new AccountSyncParam(new CloudAccountBean(((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).w0(), ((com.tplink.libtpnetwork.mesh.context.c) this.networkContext).x0())), Boolean.class).t0();
    }

    public List<IotClientBean> M() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79092f) {
            EnumIotModuleType module = next.getModule();
            EnumIotCategoryType category = next.getCategory();
            if (EnumIotModuleType.HUE == module && EnumIotCategoryType.LIGHT == category) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public boolean M0() {
        return this.f79107u;
    }

    public List<IotClientBean> N() {
        return this.f79092f;
    }

    public boolean N0(IotClientBean iotClientBean) {
        if (!(iotClientBean instanceof NestOccupancyTagBean)) {
            return true;
        }
        String structure_id = ((NestOccupancyTagBean) iotClientBean).getStructure_id();
        return TextUtils.isEmpty(structure_id) || s0(structure_id).size() == 0;
    }

    public List<NestOccupancyTagBean> O() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79092f) {
            EnumIotModuleType module = next.getModule();
            EnumIotCategoryType category = next.getCategory();
            if (EnumIotModuleType.NEST == module && EnumIotCategoryType.OCCUPANCY_TAG == category && (next instanceof NestOccupancyTagBean)) {
                arrayList.add((NestOccupancyTagBean) next);
            }
        }
        return arrayList;
    }

    public boolean O0() {
        IotProductProfileBean i02 = i0();
        if (i02 == null) {
            return false;
        }
        return i02.isSupportUnEncryptPwdProtocol(com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.TAPO);
    }

    public List<NestSensorBean> P() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79092f) {
            EnumIotModuleType module = next.getModule();
            EnumIotCategoryType category = next.getCategory();
            if (EnumIotModuleType.NEST == module && EnumIotCategoryType.SENSOR == category && (next instanceof NestSensorBean)) {
                arrayList.add((NestSensorBean) next);
            }
        }
        return arrayList;
    }

    public boolean P0() {
        IotProductProfileBean i02 = i0();
        if (i02 == null) {
            return false;
        }
        return i02.isSupportUnEncryptPwdProtocol(com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.TPRA);
    }

    public List<NestThermostatBean> Q() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79092f) {
            EnumIotModuleType module = next.getModule();
            EnumIotCategoryType category = next.getCategory();
            if (EnumIotModuleType.NEST == module && EnumIotCategoryType.THERMOSTAT == category && (next instanceof NestThermostatBean)) {
                arrayList.add((NestThermostatBean) next);
            }
        }
        return arrayList;
    }

    public boolean Q0(EnumIotModuleType enumIotModuleType, String str) {
        return (enumIotModuleType == EnumIotModuleType.TPRA && this.f79094h.contains(str)) || (enumIotModuleType == EnumIotModuleType.TAPO && this.f79095i.contains(str));
    }

    public int R() {
        return this.f79102p;
    }

    public int S() {
        return this.f79103q;
    }

    public z<k<List<IotClientBean>>> U() {
        return this.f79099m;
    }

    public int V() {
        return this.f79104r;
    }

    public IotClientBean W(String str, String str2) {
        return p0(str, EnumIotModuleType.fromString(str2));
    }

    public z<List<IotClientBean>> X(IotClientBean iotClientBean) {
        return Y(Arrays.asList(new IotClientBean[]{iotClientBean}));
    }

    public z<List<IotClientBean>> Y(List<IotClientBean> list) {
        ObtainIotDeviceParams obtainIotDeviceParams = new ObtainIotDeviceParams();
        obtainIotDeviceParams.getIotDeviceBeans().addAll(list);
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.C0, obtainIotDeviceParams, IotClientListResult.class).x0(new i(this)).V(new j(this)).N1();
    }

    public IotClientBean Z(String str) {
        return this.f79089c.get(str);
    }

    public z<List<IotClientBean>> a0() {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.f56446u0, null, IotClientListResult.class).x0(new b(this)).V(new c(this)).S(new d(this)).N1();
    }

    public LiveData<List<IotClientBean>> b0() {
        return this.f79097k;
    }

    public LiveData<c<Boolean>> c0() {
        return this.f79096j;
    }

    public List<IotLightBean> d0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.LIGHT == next.getCategory()) {
                arrayList.add((IotLightBean) next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> e0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.LIGHT_STRIP == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> f0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.LOCK == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> g0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.OCCUPANCY_TAG == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return A;
    }

    public int h0() {
        return this.f79105s;
    }

    public IotProductProfileBean i0() {
        return this.f79087a;
    }

    public LiveData<IotProductProfileBean> j0() {
        return this.f79098l;
    }

    public io.reactivex.a j1(IotClientBean iotClientBean) {
        return k1(Collections.singletonList(iotClientBean));
    }

    public z<IotProductProfileBean> k0() {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.f56501z0, I(), IotProductProfileBean.class).V(new q(this)).N1();
    }

    public io.reactivex.a k1(List<IotClientBean> list) {
        IotClientBean B2;
        ArrayList arrayList = new ArrayList();
        ModifyIotDeviceParams modifyIotDeviceParams = new ModifyIotDeviceParams();
        for (int i10 = 0; i10 < list.size(); i10++) {
            IotClientBean iotClientBean = list.get(i10);
            IotClientBean B3 = B(iotClientBean);
            arrayList.add(B3);
            IotClientBean iotClientBean2 = (IotClientBean) IotReflexObjectUtil.factory(iotClientBean, B3);
            if (!(iotClientBean2 == null || B3 == null)) {
                iotClientBean2.setIot_client_id(B3.getIot_client_id());
                iotClientBean2.setModule(B3.getModule());
                iotClientBean2.setCategory(B3.getCategory());
                BaseIotDeviceBean parseIotDeviceBean = IotExposeUtil.parseIotDeviceBean(iotClientBean2);
                if (EnumIotInetStatus.ONLINE != B3.getInet_status()) {
                    parseIotDeviceBean.setDetail((i) null);
                }
                if (parseIotDeviceBean.isValidForModifyAction()) {
                    modifyIotDeviceParams.getIotDeviceBeans().add(parseIotDeviceBean);
                }
            }
        }
        if (!modifyIotDeviceParams.isValidForModifyAction()) {
            return io.reactivex.a.w();
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            IotClientBean iotClientBean3 = list.get(i11);
            if ((iotClientBean3 instanceof IotThermostatBean) && (B2 = B(iotClientBean3)) != null) {
                s1(iotClientBean3, B2);
            }
        }
        return u1(modifyIotDeviceParams, list, arrayList);
    }

    public List<IotSensorBean> l0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.SENSOR == next.getCategory()) {
                arrayList.add((IotSensorBean) next);
            }
        }
        return arrayList;
    }

    public void l1(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (IotClientBean next : this.f79088b) {
                if (str.equals(next.getIot_client_id())) {
                    next.setSpace_id(str2);
                    this.f79097k.n(K());
                    return;
                }
            }
        }
    }

    public List<IotSwitchBean> m0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.SWITCH == next.getCategory()) {
                arrayList.add((IotSwitchBean) next);
            }
        }
        return arrayList;
    }

    public io.reactivex.a m1(List<IotClientBean> list, int i10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, List<IotClientBean>> x02 = x0();
        ModifyIotDeviceParams modifyIotDeviceParams = new ModifyIotDeviceParams();
        for (int i11 = 0; i11 < list.size(); i11++) {
            IotClientBean iotClientBean = list.get(i11);
            String mac = iotClientBean.getMac();
            if (i10 != 2 || !TextUtils.isEmpty(mac)) {
                IotClientBean B2 = B(iotClientBean);
                List list2 = x02.get(iotClientBean.getModule().getName() + mac);
                if (list2 != null) {
                    arrayList.addAll(list2);
                    arrayList2.addAll(H(list2, iotClientBean, i10));
                } else {
                    arrayList.add(B2);
                    arrayList2.add(iotClientBean);
                }
                y(modifyIotDeviceParams, iotClientBean, B2, i10);
            }
        }
        return !z(modifyIotDeviceParams, i10) ? io.reactivex.a.w() : i10 == 0 ? v1(modifyIotDeviceParams, arrayList2, arrayList) : u1(modifyIotDeviceParams, arrayList2, arrayList);
    }

    public List<IotThermostatBean> n0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotCategoryType.THERMOSTAT == next.getCategory()) {
                arrayList.add((IotThermostatBean) next);
            }
        }
        return arrayList;
    }

    public io.reactivex.a n1(IotClientBean iotClientBean) {
        return m1(Collections.singletonList(iotClientBean), 2);
    }

    public z<IotTssResult> o0(IotTssParams iotTssParams) {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.T9, iotTssParams, IotTssResult.class).x0(new f(this)).N1();
    }

    public io.reactivex.a o1(List<IotClientBean> list) {
        return m1(list, 2);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        D1(true);
    }

    public IotClientBean p0(String str, EnumIotModuleType enumIotModuleType) {
        if (!(str == null || enumIotModuleType == null)) {
            for (IotClientBean next : this.f79088b) {
                if (str.equals(next.getIot_client_id()) && enumIotModuleType.equals(next.getModule())) {
                    return next.clone();
                }
            }
        }
        return null;
    }

    public io.reactivex.a p1(IotClientBean iotClientBean) {
        return m1(Collections.singletonList(iotClientBean), 3);
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
        super.preloadCacheData();
        this.f79088b.clear();
        this.f79097k.n(K());
        D1(false);
        loadListFromDatabase(f79086z, BaseIotDeviceBean.class).p1(new m(this));
    }

    public int q0() {
        return this.f79100n;
    }

    public io.reactivex.a q1(IotClientBean iotClientBean) {
        return m1(Collections.singletonList(iotClientBean), 0);
    }

    public int r0() {
        return this.f79101o;
    }

    public io.reactivex.a r1(IotClientBean iotClientBean) {
        return m1(Collections.singletonList(iotClientBean), 1);
    }

    public List<IotClientBean> s0(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        List<IotThermostatBean> n02 = n0();
        List<IotSensorBean> l02 = l0();
        Iterator<IotThermostatBean> it2 = n02.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            IotClientBean next = it2.next();
            if ((next instanceof NestThermostatBean) && str.equals(((NestThermostatBean) next).getStructure_id())) {
                arrayList.add(next);
                break;
            }
        }
        Iterator<IotSensorBean> it3 = l02.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            IotClientBean next2 = it3.next();
            if ((next2 instanceof NestSensorBean) && str.equals(((NestSensorBean) next2).getStructure_id())) {
                arrayList.add(next2);
                break;
            }
        }
        return arrayList;
    }

    public List<NestOccupancyTagBean> t0() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotModuleType.NEST == next.getModule() && EnumIotCategoryType.OCCUPANCY_TAG == next.getCategory() && (next instanceof NestOccupancyTagBean)) {
                arrayList.add((NestOccupancyTagBean) next);
            }
        }
        return arrayList;
    }

    public int u0() {
        return this.f79106t;
    }

    public List<IotClientBean> v0() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f79088b).iterator();
        while (it2.hasNext()) {
            IotClientBean iotClientBean = (IotClientBean) it2.next();
            if (iotClientBean.isOnline()) {
                arrayList.add(iotClientBean);
            }
        }
        return arrayList;
    }

    public io.reactivex.a w(List<IotClientBean> list) {
        AddIotDeviceParams addIotDeviceParams = new AddIotDeviceParams();
        for (IotClientBean next : list) {
            String str = next.getIot_client_id() + "_" + next.getModule().getName();
            BaseIotDeviceBean baseIotDeviceBean = this.f79091e.get(str);
            if (baseIotDeviceBean != null) {
                if (!baseIotDeviceBean.getName().equals(next.getName())) {
                    baseIotDeviceBean.setName(next.getName());
                }
                addIotDeviceParams.getIotDeviceBeanList().add(G1(baseIotDeviceBean, next));
            }
            BaseIotDeviceBean baseIotDeviceBean2 = this.f79090d.get(str);
            if (baseIotDeviceBean2 != null) {
                if (baseIotDeviceBean2.getName() == null || !baseIotDeviceBean2.getName().equals(next.getName())) {
                    baseIotDeviceBean2.setName(next.getName());
                }
                addIotDeviceParams.getIotDeviceBeanList().add(G1(baseIotDeviceBean2, next));
            }
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56468w0, addIotDeviceParams, Boolean.class).t0();
    }

    public List<IotClientBean> w0() {
        ArrayList arrayList = new ArrayList();
        ArrayList<IotClientBean> arrayList2 = new ArrayList<>(K());
        ArrayList arrayList3 = new ArrayList();
        Collections.sort(arrayList2, new k());
        for (IotClientBean iotClientBean : arrayList2) {
            String mac = iotClientBean.getMac();
            if (!xd.b.i(mac) && !arrayList3.contains(mac)) {
                arrayList.add(iotClientBean);
                arrayList3.add(mac);
            }
        }
        return arrayList;
    }

    public void w1() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f79088b) {
            if (EnumIotModuleType.NEST != next.getModule()) {
                arrayList.add(next);
            }
        }
        this.f79088b = arrayList;
    }

    public Map<String, List<IotClientBean>> x0() {
        IotClientBean B2;
        HashMap hashMap = new HashMap();
        for (IotClientBean iotClientBean : new ArrayList(K())) {
            String mac = iotClientBean.getMac();
            if (!(xd.b.i(mac) || iotClientBean.getModule() == null || (B2 = B(iotClientBean)) == null)) {
                String str = iotClientBean.getModule().getName() + mac;
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(B2);
                hashMap.put(str, list);
            }
        }
        return hashMap;
    }

    public io.reactivex.a x1(IotClientBean iotClientBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iotClientBean);
        return y1(arrayList);
    }

    public z<IotClientListResult> y0(ScanIotDeviceParams scanIotDeviceParams) {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56490y0, scanIotDeviceParams, IotClientListResult.class).V(new e(this)).N1();
    }

    public io.reactivex.a y1(List<IotClientBean> list) {
        RemoveIotDeviceParams removeIotDeviceParams = new RemoveIotDeviceParams();
        removeIotDeviceParams.getIotDeviceBeans().addAll(list);
        List<IotClientBean> z12 = z1(list);
        this.f79097k.n(K());
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56457v0, removeIotDeviceParams, Boolean.class).S(new l(this, z12)).t0();
    }

    public z<IotDeviceStatus> z0(List<IotDeviceScanParams> list) {
        ScanIotDeviceParams scanIotDeviceParams = new ScanIotDeviceParams();
        scanIotDeviceParams.getScan_list().addAll(list);
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56490y0, scanIotDeviceParams, IotClientListResult.class).x0(new p(this)).N1();
    }
}
