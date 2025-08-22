package com.tplink.tpm5.component.more.camerasecurity.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.BlockPeriodBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.LocalOnlyModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.params.BlockPeriodParams;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public class g extends d {

    /* renamed from: g  reason: collision with root package name */
    private static final String f61501g = "CameraSecurity";

    /* renamed from: h  reason: collision with root package name */
    private static final String f61502h = "mCameraSecurityBean";

    /* renamed from: i  reason: collision with root package name */
    private static final String f61503i = "mBlockPeriodBean";

    /* renamed from: a  reason: collision with root package name */
    private CameraSecurityBean f61504a;

    /* renamed from: b  reason: collision with root package name */
    private BlockPeriodBean f61505b;

    /* renamed from: c  reason: collision with root package name */
    private TimeBlockBean f61506c = new TimeBlockBean();

    /* renamed from: d  reason: collision with root package name */
    private int f61507d = 16;

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<CameraSecurityBean>> f61508e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<BlockPeriodBean>> f61509f = new f0<>();

    public g(c cVar) {
        super(cVar);
        y();
        loadFromDatabase(f61502h, CameraSecurityBean.class).p1(new f(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z C(Long l10) throws Exception {
        return s();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BlockPeriodBean D(BlockPeriodBean blockPeriodBean) throws Exception {
        this.f61505b = blockPeriodBean;
        return blockPeriodBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CameraSecurityBean E(CameraSecurityBean cameraSecurityBean) throws Exception {
        this.f61504a = cameraSecurityBean;
        this.f61507d = cameraSecurityBean.getTriggerClientMaxCount().intValue();
        if (!(cameraSecurityBean.getHomeMode() == null || cameraSecurityBean.getHomeMode().getTimingBlock() == null)) {
            this.f61506c.merge(cameraSecurityBean.getHomeMode().getTimingBlock());
        }
        return this.f61504a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(CameraSecurityBean cameraSecurityBean) throws Exception {
        this.f61504a = cameraSecurityBean;
        this.f61508e.n(k.m(cameraSecurityBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CameraSecurityBean G(CameraSecurityBean cameraSecurityBean, Boolean bool) throws Exception {
        return I(cameraSecurityBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CameraSecurityBean H(Throwable th2) throws Exception {
        return this.f61504a;
    }

    private CameraSecurityBean I(CameraSecurityBean cameraSecurityBean) {
        if (this.f61504a == null) {
            this.f61504a = new CameraSecurityBean();
        }
        this.f61504a.merge(cameraSecurityBean);
        List<CameraClientBean> l10 = l();
        if (l10 != null) {
            List<String> v10 = v();
            for (int size = l10.size() - 1; size >= 0; size--) {
                if (v10.contains(l10.get(size).getMac())) {
                    l10.remove(size);
                }
            }
        }
        return this.f61504a;
    }

    private void y() {
        TimeBlockBean timeBlockBean = this.f61506c;
        Boolean bool = Boolean.TRUE;
        timeBlockBean.setEnable(bool);
        this.f61506c.setMode("daily");
        this.f61506c.setDaily(new TimeBlockModeBean(1200, 450));
        this.f61506c.setWeekend(new TimeBlockModeBean(bool, 1200, 450));
        this.f61506c.setWorkday(new TimeBlockModeBean(bool, 1200, 450));
    }

    public boolean A() {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        return (cameraSecurityBean == null || cameraSecurityBean.getHomeMode() == null || this.f61504a.getHomeMode().isInternetBlocked() == null || !this.f61504a.getHomeMode().isInternetBlocked().booleanValue()) ? false : true;
    }

    public boolean B() {
        return ((c) this.networkContext).N1();
    }

    public a J(CameraSecurityBean cameraSecurityBean) {
        return postRequestForSet(r.I7, cameraSecurityBean, Boolean.class, CameraSecurityBean.class, Boolean.TRUE, (Callable) null, new a(this, cameraSecurityBean), new b(this), f61502h, this.f61508e).t0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f61501g;
    }

    public a k(int i10) {
        return z.timer((long) i10, TimeUnit.SECONDS).flatMap(new c(this)).ignoreElements();
    }

    public List<CameraClientBean> l() {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (cameraSecurityBean == null || cameraSecurityBean.getHomeMode() == null || this.f61504a.getHomeMode().getAutoBlock() == null || this.f61504a.getHomeMode().getAutoBlock().getTriggerClientList() == null) {
            return null;
        }
        return this.f61504a.getHomeMode().getAutoBlock().getTriggerClientList();
    }

    public int m() {
        return this.f61507d;
    }

    public LiveData<k<BlockPeriodBean>> n() {
        return this.f61509f;
    }

    public z<BlockPeriodBean> o(BlockPeriodParams blockPeriodParams) {
        return postRequestForGet(r.J7, blockPeriodParams, BlockPeriodBean.class, new d(this), (ol.g<Throwable>) null, f61503i, this.f61509f).N1();
    }

    public TimeBlockBean p() {
        return this.f61506c;
    }

    public List<String> q() {
        ArrayList arrayList = new ArrayList();
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (!(cameraSecurityBean == null || cameraSecurityBean.getHomeMode() == null)) {
            HomeModeBean homeMode = this.f61504a.getHomeMode();
            if (!(homeMode.getStatus() == null || !"blocked".equals(homeMode.getStatus()) || homeMode.getCameraList() == null)) {
                for (CameraClientBean mac : homeMode.getCameraList()) {
                    arrayList.add(mac.getMac());
                }
            }
            LocalOnlyModeBean localOnlyMode = this.f61504a.getLocalOnlyMode();
            if (!(localOnlyMode.isEnable() == null || !Boolean.TRUE.equals(localOnlyMode.isEnable()) || localOnlyMode.getCameraList() == null)) {
                for (CameraClientBean mac2 : localOnlyMode.getCameraList()) {
                    arrayList.add(mac2.getMac());
                }
            }
        }
        return arrayList;
    }

    public LiveData<k<CameraSecurityBean>> r() {
        return this.f61508e;
    }

    public z<CameraSecurityBean> s() {
        return postRequestForGet(r.H7, null, CameraSecurityBean.class, new e(this), (ol.g<Throwable>) null, f61502h, this.f61508e).N1();
    }

    public CameraClientBean t(String str) {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (cameraSecurityBean != null) {
            return cameraSecurityBean.getCameraByMac(str);
        }
        return null;
    }

    public List<CameraClientBean> u() {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (cameraSecurityBean == null || cameraSecurityBean.getHomeModeClients() == null) {
            return null;
        }
        return this.f61504a.getHomeModeClients();
    }

    public List<String> v() {
        ArrayList arrayList = new ArrayList();
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (!(cameraSecurityBean == null || cameraSecurityBean.getHomeModeClients() == null)) {
            for (CameraClientBean mac : this.f61504a.getHomeModeClients()) {
                arrayList.add(mac.getMac());
            }
        }
        return arrayList;
    }

    public List<CameraClientBean> w() {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (cameraSecurityBean == null || cameraSecurityBean.getLocalOnlyClients() == null) {
            return null;
        }
        return this.f61504a.getLocalOnlyClients();
    }

    public List<String> x() {
        ArrayList arrayList = new ArrayList();
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (!(cameraSecurityBean == null || cameraSecurityBean.getLocalOnlyClients() == null)) {
            for (CameraClientBean mac : this.f61504a.getLocalOnlyClients()) {
                arrayList.add(mac.getMac());
            }
        }
        return arrayList;
    }

    public boolean z(List<String> list) {
        CameraSecurityBean cameraSecurityBean = this.f61504a;
        if (cameraSecurityBean == null || cameraSecurityBean.getHomeMode() == null || this.f61504a.getHomeMode().getAutoBlock() == null || this.f61504a.getHomeMode().getAutoBlock().getTriggerClientList() == null) {
            return !list.isEmpty();
        }
        List<CameraClientBean> triggerClientList = this.f61504a.getHomeMode().getAutoBlock().getTriggerClientList();
        if (list.isEmpty()) {
            return !triggerClientList.isEmpty();
        }
        int i10 = 0;
        for (CameraClientBean mac : triggerClientList) {
            if (!list.contains(mac.getMac())) {
                return true;
            }
            i10++;
        }
        return i10 != list.size();
    }
}
