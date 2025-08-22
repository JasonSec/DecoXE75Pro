package com.tplink.tpm5.component.more.firmware.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tmp.bean.TMPResult;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareV3Result;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateProgressBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateSyncBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateTimeBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2;
import com.tplink.tpm5.component.network.message.repository.p;
import io.reactivex.e0;
import io.reactivex.z;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import ol.g;
import rd.b;
import td.a;

public class m extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f62897e = "Rel. 00000";

    /* renamed from: f  reason: collision with root package name */
    private static final String f62898f = "1.0.5 Build 20170119 Rel. 40433";

    /* renamed from: g  reason: collision with root package name */
    private static final int f62899g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f62900h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f62901i = 2;

    /* renamed from: j  reason: collision with root package name */
    private static final String f62902j = "M5INDHW";

    /* renamed from: k  reason: collision with root package name */
    private static final String f62903k = "M5";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<AutoUpdateBean>> f62904a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final f0<LatestFirmwareV3Result> f62905b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private AutoUpdateBean f62906c;

    /* renamed from: d  reason: collision with root package name */
    private final List<LatestFirmwareBean> f62907d = new CopyOnWriteArrayList();

    protected m(c cVar) {
        super(cVar);
    }

    private String E(String str) {
        return "M5INDHW".equals(str) ? "M5" : str;
    }

    private boolean H() {
        AutoUpdateBean autoUpdateBean = this.f62906c;
        return autoUpdateBean != null && Boolean.TRUE.equals(autoUpdateBean.getEnableAutoUpdate());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r5.isNeedToUpgrade() != false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002c, code lost:
        if (r5.isNeedToDownload() != false) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean L(com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean r5, int r6) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L_0x0010
            java.lang.String r2 = r5.getDeviceModel()
            boolean r2 = xd.b.i(r2)
            if (r2 != 0) goto L_0x0010
            r2 = r1
            goto L_0x0011
        L_0x0010:
            r2 = r0
        L_0x0011:
            if (r6 == r1) goto L_0x0020
            r3 = 2
            if (r6 == r3) goto L_0x0017
            goto L_0x0030
        L_0x0017:
            if (r2 == 0) goto L_0x002f
            boolean r5 = r5.isNeedToUpgrade()
            if (r5 == 0) goto L_0x002f
            goto L_0x002e
        L_0x0020:
            if (r2 == 0) goto L_0x002f
            boolean r6 = r5.isNeedToUpgrade()
            if (r6 == 0) goto L_0x002f
            boolean r5 = r5.isNeedToDownload()
            if (r5 == 0) goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            r2 = r0
        L_0x0030:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.firmware.repository.m.L(com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean, int):boolean");
    }

    private boolean M() {
        for (LatestFirmwareBean isNeedToUpgrade : this.f62907d) {
            if (isNeedToUpgrade.isNeedToUpgrade()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Q(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? x() : w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(List list) throws Exception {
        this.f62907d.clear();
        this.f62907d.addAll(list);
        p();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AutoUpdateBean S(AutoUpdateBean autoUpdateBean) throws Exception {
        this.f62906c = autoUpdateBean;
        return autoUpdateBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 T(LatestFirmwareBean latestFirmwareBean) throws Exception {
        GenericDevice j10 = ((c) this.networkContext).j();
        if (j10 != null) {
            latestFirmwareBean.setDeviceModel(j10.getDeviceModel());
            latestFirmwareBean.setHwId(j10.getHwId());
            latestFirmwareBean.setOemId(j10.getOemId());
        }
        return z.just(Collections.singletonList(latestFirmwareBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LatestFirmwareV3Result U(LatestFirmwareV3Result latestFirmwareV3Result) throws Exception {
        this.f62905b.n(latestFirmwareV3Result);
        return latestFirmwareV3Result;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getDetail() != null) {
                a.g("TMP_APPV2_OP_FWLIST_LATEST_GET", tMPException.getDetail());
                this.f62905b.n((LatestFirmwareV3Result) ((TMPResult) b.a().o(tMPException.getDetail(), new rd.a(TMPResult.class, new Class[]{LatestFirmwareV3Result.class}, (Type) null))).getResult());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AutoUpdateBean X(Throwable th2) throws Exception {
        return this.f62906c;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean Y(AutoUpdateBean autoUpdateBean) throws Exception {
        return autoUpdateBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AutoUpdateBean Z(AutoUpdateBean autoUpdateBean, Boolean bool) throws Exception {
        this.f62906c = autoUpdateBean;
        return autoUpdateBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(io.reactivex.disposables.b bVar) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
    }

    private void p() {
        boolean z10;
        Iterator<LatestFirmwareBean> it2 = this.f62907d.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().isNeedToUpgrade()) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            List<LatestFirmwareBean> B = B();
            Timestamp timestamp = new Timestamp(System.currentTimeMillis() / 1000);
            p pVar = (p) t.a((c) this.networkContext, p.class);
            for (LatestFirmwareBean next : B) {
                pVar.v(xd.a.e(next.getVersion()), timestamp.getTime(), new LatestFirmwareContentV2(xd.a.e(next.getReleaseNote()), next.getDeviceModel(), next.getVersion()));
            }
            pVar.n0();
        }
    }

    private List<LatestFirmwareBean> y(List<LatestFirmwareBean> list, int i10) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (LatestFirmwareBean next : list) {
            if (L(next, i10)) {
                String str = E(next.getDeviceModel()) + next.getOemId() + next.getHwId();
                if (linkedHashMap.get(str) == null) {
                    linkedHashMap.put(str, next);
                }
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public List<LatestFirmwareBean> A() {
        return y(this.f62907d, 1);
    }

    public List<LatestFirmwareBean> B() {
        return y(this.f62907d, 2);
    }

    public Map<String, Long> C() {
        boolean z10;
        String str = ((c) this.networkContext).B() + ((c) this.networkContext).x();
        HashMap hashMap = new HashMap();
        for (LatestFirmwareBean next : this.f62907d) {
            if (next.getReleaseDate() != null && !next.getReleaseDate().isEmpty()) {
                long timeInMillis = pd.a.D("yyyy-MM-dd", next.getReleaseDate()).getTimeInMillis();
                if (timeInMillis != 0) {
                    hashMap.put(str + next.getOemId() + next.getHwId(), Long.valueOf(timeInMillis));
                }
            }
        }
        Iterator it2 = hashMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (!this.mNetworkDataStoreDAO.n0((String) entry.getKey(), ((Long) entry.getValue()).longValue())) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return null;
        }
        this.mAppDataStoreDAO.D1(false);
        return hashMap;
    }

    public z<UpdateProgressBean> D() {
        return postRequestForGet(r.H, null, UpdateProgressBean.class).N1();
    }

    public boolean F() {
        for (GenericDevice tmpDevice : ((c) this.networkContext).i()) {
            TmpGenericDevice tmpDevice2 = tmpDevice.getTmpDevice();
            if (tmpDevice2 != null && !xd.b.i(tmpDevice2.getDeviceSoftwareVer()) && tmpDevice2.getDeviceSoftwareVer().contains(f62897e)) {
                return true;
            }
        }
        return false;
    }

    public boolean G() {
        HashMap hashMap = new HashMap();
        for (LatestFirmwareBean next : this.f62907d) {
            hashMap.put(next.getHwId() + next.getOemId(), next);
        }
        for (GenericDevice next2 : ((c) this.networkContext).i()) {
            TmpGenericDevice tmpDevice = next2.getTmpDevice();
            if (tmpDevice != null && !xd.b.i(tmpDevice.getDeviceSoftwareVer())) {
                String deviceSoftwareVer = tmpDevice.getDeviceSoftwareVer();
                if (!deviceSoftwareVer.equalsIgnoreCase(f62898f) && !deviceSoftwareVer.contains(f62897e)) {
                    LatestFirmwareBean latestFirmwareBean = (LatestFirmwareBean) hashMap.get(next2.getHwId() + next2.getOemId());
                    if (latestFirmwareBean != null && !xd.b.i(latestFirmwareBean.getVersion()) && latestFirmwareBean.getVersion().equalsIgnoreCase(deviceSoftwareVer)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean I(List<TMPDeviceBaseBean> list) {
        HashMap hashMap = new HashMap();
        for (LatestFirmwareBean next : this.f62907d) {
            if (next.isNeedForceUpgrade() || next.isForceUpgradeNeeded()) {
                return true;
            }
            hashMap.put(next.getHwId() + next.getOemId(), next);
        }
        for (TMPDeviceBaseBean next2 : list) {
            if (next2 instanceof TMPDeviceBean) {
                TMPDeviceBean tMPDeviceBean = (TMPDeviceBean) next2;
                String softwareVer = next2.getSoftwareVer();
                LatestFirmwareBean latestFirmwareBean = (LatestFirmwareBean) hashMap.get(tMPDeviceBean.getHwId() + tMPDeviceBean.getOemId());
                if (EnumGroupStatus.DISCONNECTED != tMPDeviceBean.getGroupStatus() && !xd.b.i(softwareVer) && latestFirmwareBean != null && latestFirmwareBean.isNeedToUpgrade()) {
                    if (f62898f.equalsIgnoreCase(softwareVer) || softwareVer.contains(f62897e)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean J() {
        if (((c) this.networkContext).v8() && H()) {
            return false;
        }
        for (LatestFirmwareBean updateType : this.f62907d) {
            if (updateType.getUpdateType() >= 2) {
                return true;
            }
        }
        return false;
    }

    public boolean K(List<TMPDeviceBaseBean> list) {
        if (((c) this.networkContext).v8() && H()) {
            return false;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (LatestFirmwareBean next : this.f62907d) {
            hashMap.put(next.getHwId() + next.getOemId(), next);
        }
        for (TMPDeviceBaseBean next2 : list) {
            if (next2 instanceof TMPDeviceBean) {
                TMPDeviceBean tMPDeviceBean = (TMPDeviceBean) next2;
                String softwareVer = next2.getSoftwareVer();
                String str = tMPDeviceBean.getHwId() + tMPDeviceBean.getOemId();
                LatestFirmwareBean latestFirmwareBean = (LatestFirmwareBean) hashMap.get(str);
                if (EnumGroupStatus.DISCONNECTED != tMPDeviceBean.getGroupStatus() && !xd.b.i(softwareVer) && latestFirmwareBean != null && latestFirmwareBean.isNeedToUpgrade()) {
                    String str2 = (String) hashMap2.get(str);
                    if (xd.b.i(str2)) {
                        hashMap2.put(str, softwareVer);
                    } else if (!softwareVer.equals(str2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean N() {
        if (((c) this.networkContext).v8() && H()) {
            return false;
        }
        for (LatestFirmwareBean updateType : this.f62907d) {
            if (updateType.getUpdateType() >= 1) {
                return true;
            }
        }
        return false;
    }

    public boolean O() {
        return this.mAppDataStoreDAO.x0();
    }

    public boolean P() {
        return (this.f62905b.f() == null || this.f62905b.f().getUpgradeFailOperationMode() == null) ? false : true;
    }

    public io.reactivex.a b0(AutoUpdateBean autoUpdateBean) {
        return postRequestForSet(r.Z3, autoUpdateBean, Boolean.class, AutoUpdateBean.class, Boolean.TRUE, new h(autoUpdateBean), new i(this, autoUpdateBean), new j(this), (String) null, this.f62904a).t0();
    }

    public void c0(boolean z10) {
        this.mAppDataStoreDAO.D1(z10);
    }

    public void d0(String str, long j10) {
        this.mNetworkDataStoreDAO.s1(str, j10);
    }

    public boolean e0() {
        AutoUpdateBean autoUpdateBean;
        if (!((c) this.networkContext).v8() || (autoUpdateBean = this.f62906c) == null || !Boolean.TRUE.equals(autoUpdateBean.getEnableAutoUpdate())) {
            return M();
        }
        return false;
    }

    public z<UpdateTimeBean> f0() {
        return postRequestForGet(r.G, null, UpdateTimeBean.class).U(new a(this)).N1();
    }

    public z<List<LatestFirmwareBean>> q() {
        c cVar = (c) this.networkContext;
        Objects.requireNonNull(cVar);
        return z.fromCallable(new d(cVar)).flatMap(new e(this)).doOnNext(new f(this));
    }

    public io.reactivex.a r() {
        return postRequestForGet(r.f56435t0, null, Boolean.class).t0();
    }

    public z<AutoUpdateBean> s() {
        return postRequestForGet(r.Y3, null, AutoUpdateBean.class, new c(this), (g<Throwable>) null, (String) null, this.f62904a).N1();
    }

    public LiveData<k<AutoUpdateBean>> t() {
        return this.f62904a;
    }

    public z<UpdateSyncBean> u() {
        return postRequestForGet(r.D2, null, UpdateSyncBean.class).N1();
    }

    public List<LatestFirmwareBean> v() {
        return this.f62907d;
    }

    public z<List<LatestFirmwareBean>> w() {
        return postRequestForGet(r.F, null, LatestFirmwareBean.class).f0(new g(this));
    }

    public z<List<LatestFirmwareBean>> x() {
        return postRequestForGet(r.H1, null, LatestFirmwareV3Result.class, new k(this), new l(this), (String) null, (f0) null).f0(new b());
    }

    public List<LatestFirmwareBean> z() {
        return y(this.f62907d, 0);
    }
}
