package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeItemBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.PowerModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import ol.g;

public class m extends d {

    /* renamed from: l  reason: collision with root package name */
    private static final String f62705l = "EcoModeAdvanced";

    /* renamed from: m  reason: collision with root package name */
    private static final String f62706m = "mEcoModeAdvanced";

    /* renamed from: a  reason: collision with root package name */
    private EcoModeAdvancedBean f62707a;

    /* renamed from: b  reason: collision with root package name */
    private EcoModeAdvancedBean f62708b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<EcoModeAdvancedBean>> f62709c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<SavingPowerPeriodBean>> f62710d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<EcoDeviceListResult>> f62711e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, EcoModeItemBean> f62712f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Pair<String, SavingPowerPeriodBean>> f62713g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private Pair<String, SavingPowerPeriodBean> f62714h = null;

    /* renamed from: i  reason: collision with root package name */
    private b f62715i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f62716j = false;

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, SavingPowerPeriodBean> f62717k = new HashMap();

    protected m(c cVar) {
        super(cVar);
        loadFromDatabase(f62706m, EcoModeAdvancedBean.class).p1(new l(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SavingPowerPeriodBean A(String str, SavingPowerPeriodBean savingPowerPeriodBean) throws Exception {
        Pair<String, SavingPowerPeriodBean> pair = new Pair<>(str, savingPowerPeriodBean);
        this.f62714h = pair;
        this.f62713g.n(pair);
        q(str, savingPowerPeriodBean);
        return savingPowerPeriodBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(String str, b bVar) throws Exception {
        SavingPowerPeriodBean savingPowerPeriodBean = this.f62717k.get(str);
        if (savingPowerPeriodBean != null) {
            Pair<String, SavingPowerPeriodBean> pair = new Pair<>(str, savingPowerPeriodBean);
            this.f62714h = pair;
            this.f62713g.n(pair);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ EcoModeAdvancedBean C(EcoModeAdvancedBean ecoModeAdvancedBean) throws Exception {
        EcoModeAdvancedBean ecoModeAdvancedBean2 = this.f62707a;
        long j10 = 0;
        if (!(ecoModeAdvancedBean2 == null || ecoModeAdvancedBean2.getTimeStamp() == null || this.f62707a.getTimeStamp().longValue() == 0)) {
            j10 = this.f62707a.getTimeStamp().longValue();
            int currentTimeMillis = ((int) (System.currentTimeMillis() - j10)) / 1000;
            if (currentTimeMillis > 0 && currentTimeMillis < 60) {
                Q(60 - currentTimeMillis);
            }
        }
        this.f62707a = ecoModeAdvancedBean;
        ecoModeAdvancedBean.setTimeStamp(Long.valueOf(j10));
        this.f62708b = (EcoModeAdvancedBean) a.a(this.f62707a);
        T();
        return this.f62707a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(EcoModeAdvancedBean ecoModeAdvancedBean) throws Exception {
        this.f62707a = ecoModeAdvancedBean;
        this.f62708b = (EcoModeAdvancedBean) a.a(ecoModeAdvancedBean);
        this.f62709c.n(k.m(this.f62707a));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(EcoModeAdvancedBean ecoModeAdvancedBean, b bVar) throws Exception {
        U(ecoModeAdvancedBean);
        this.f62709c.n(k.k(this.f62707a));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        EcoModeAdvancedBean ecoModeAdvancedBean = (EcoModeAdvancedBean) a.a(this.f62708b);
        this.f62707a = ecoModeAdvancedBean;
        this.f62709c.n(k.a(ecoModeAdvancedBean, th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f62707a.setTimeStamp(Long.valueOf(System.currentTimeMillis()));
        this.f62708b = (EcoModeAdvancedBean) a.a(this.f62707a);
        this.f62709c.n(k.m(this.f62707a));
        Q(60);
        saveToDatabase(f62706m, this.f62707a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Long l10) throws Exception {
        this.f62709c.n(k.m(this.f62707a));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Boolean bool, Boolean bool2, String str, Throwable th2) throws Exception {
        M(bool, bool2, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(b bVar) throws Exception {
        saveToDatabase(f62706m, this.f62707a);
        this.f62709c.n(k.m(this.f62707a));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(b bVar) throws Exception {
        saveToDatabase(f62706m, this.f62707a);
        this.f62709c.n(k.m(this.f62707a));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Boolean bool, Boolean bool2, Throwable th2) throws Exception {
        N(bool, bool2);
    }

    private void M(Boolean bool, Boolean bool2, String str) {
        EcoModeItemBean ecoModeItemBean;
        if (str != null && !str.isEmpty() && (ecoModeItemBean = this.f62712f.get(str)) != null) {
            ecoModeItemBean.setActive(bool2);
            ecoModeItemBean.setCanSkipSchedule(bool);
            saveToDatabase(f62706m, this.f62707a);
            this.f62709c.n(k.m(this.f62707a));
        }
    }

    private void N(Boolean bool, Boolean bool2) {
        this.f62707a.setActive(bool2);
        this.f62707a.setCanSkipSchedule(bool);
        this.f62708b.setActive(bool2);
        this.f62708b.setCanSkipSchedule(bool);
        saveToDatabase(f62706m, this.f62707a);
        this.f62709c.n(k.m(this.f62707a));
    }

    private void Q(int i10) {
        b bVar = this.f62715i;
        if (bVar != null) {
            bVar.dispose();
            this.f62715i = null;
        }
        this.f62715i = z.timer((long) i10, TimeUnit.SECONDS).doOnNext(new c(this)).subscribe();
    }

    private void T() {
        EcoModeAdvancedBean ecoModeAdvancedBean = this.f62707a;
        if (ecoModeAdvancedBean != null && ecoModeAdvancedBean.getEcoModeList() != null && !this.f62707a.getEcoModeList().isEmpty()) {
            this.f62712f.clear();
            Iterator<EcoModeItemBean> it2 = this.f62707a.getEcoModeList().iterator();
            while (it2.hasNext()) {
                EcoModeItemBean next = it2.next();
                String deviceId = next != null ? next.getDeviceId() : "";
                if (deviceId != null && !deviceId.isEmpty()) {
                    this.f62712f.put(deviceId, next);
                }
            }
        }
    }

    private EcoModeAdvancedBean U(@NonNull EcoModeAdvancedBean ecoModeAdvancedBean) {
        if (this.f62707a == null) {
            this.f62707a = new EcoModeAdvancedBean();
        }
        this.f62707a.setEcoMode(Boolean.TRUE);
        this.f62707a.setAllSet(ecoModeAdvancedBean.getAllSet());
        if (ecoModeAdvancedBean.getEnable() != null) {
            this.f62707a.setEnable(ecoModeAdvancedBean.getEnable());
        }
        if (ecoModeAdvancedBean.getHasSetEcoModeAuto() != null) {
            this.f62707a.setHasSetEcoModeAuto(ecoModeAdvancedBean.getHasSetEcoModeAuto());
        }
        if (ecoModeAdvancedBean.getPowerModeBean() != null) {
            if (this.f62707a.getPowerModeBean() == null) {
                this.f62707a.setPowerModeBean(new PowerModeAdvancedBean());
            }
            W(ecoModeAdvancedBean.getPowerModeBean());
            V(ecoModeAdvancedBean);
        }
        if (ecoModeAdvancedBean.getEcoModeList() != null && !ecoModeAdvancedBean.getEcoModeList().isEmpty()) {
            for (EcoModeItemBean next : ecoModeAdvancedBean.getEcoModeList()) {
                EcoModeItemBean ecoModeItemBean = this.f62712f.get(next.getDeviceId());
                if (ecoModeItemBean != null) {
                    ecoModeItemBean.merge(next);
                }
            }
        }
        return this.f62707a;
    }

    private void V(EcoModeAdvancedBean ecoModeAdvancedBean) {
        if (ecoModeAdvancedBean.getPowerModeBean().getDailyTime() != null) {
            this.f62707a.getPowerModeBean().setDailyTime(ecoModeAdvancedBean.getPowerModeBean().getDailyTime());
        }
        if (ecoModeAdvancedBean.getPowerModeBean().getWorkdayConfigure() != null) {
            this.f62707a.getPowerModeBean().setWorkdayConfigure(ecoModeAdvancedBean.getPowerModeBean().getWorkdayConfigure());
        }
        if (ecoModeAdvancedBean.getPowerModeBean().getWorkdayTime() != null) {
            this.f62707a.getPowerModeBean().setWorkdayTime(ecoModeAdvancedBean.getPowerModeBean().getWorkdayTime());
        }
        if (ecoModeAdvancedBean.getPowerModeBean().getWeekendTime() != null) {
            this.f62707a.getPowerModeBean().setWeekendTime(ecoModeAdvancedBean.getPowerModeBean().getWeekendTime());
        }
        if (ecoModeAdvancedBean.getPowerModeBean().getCustomTime() != null) {
            this.f62707a.getPowerModeBean().setCustomTime(ecoModeAdvancedBean.getPowerModeBean().getCustomTime());
        }
    }

    private void W(PowerModeAdvancedBean powerModeAdvancedBean) {
        if (powerModeAdvancedBean.getType() != null) {
            this.f62707a.getPowerModeBean().setType(powerModeAdvancedBean.getType());
        }
        if (powerModeAdvancedBean.getScheduleMode() != null) {
            this.f62707a.getPowerModeBean().setScheduleMode(powerModeAdvancedBean.getScheduleMode());
        }
    }

    private void q(String str, SavingPowerPeriodBean savingPowerPeriodBean) {
        if (str != null && savingPowerPeriodBean != null) {
            this.f62717k.put(str, savingPowerPeriodBean);
        }
    }

    public void O(boolean z10) {
        this.f62716j = z10;
    }

    public io.reactivex.a P(EcoModeAdvancedBean ecoModeAdvancedBean) {
        return postRequestForSet(r.f56388o8, ecoModeAdvancedBean, Boolean.class).t0().R(new i(this, ecoModeAdvancedBean)).O(new j(this)).M(new k(this));
    }

    public io.reactivex.a R(String str) {
        Boolean bool;
        EcoDeviceBean ecoDeviceBean = (str == null || str.isEmpty()) ? null : new EcoDeviceBean(str);
        EcoModeItemBean ecoModeItemBean = this.f62712f.get(str);
        Boolean bool2 = Boolean.FALSE;
        if (ecoModeItemBean != null) {
            Boolean canSkipSchedule = ecoModeItemBean.getCanSkipSchedule();
            bool = ecoModeItemBean.getActive();
            ecoModeItemBean.setActive(bool2);
            ecoModeItemBean.setCanSkipSchedule(bool2);
            bool2 = canSkipSchedule;
        } else {
            bool = bool2;
        }
        return postRequestForSet(r.f56366m8, ecoDeviceBean, Boolean.class).U(new e(this)).S(new f(this, bool2, bool, str)).t1(io.reactivex.schedulers.b.d()).t0();
    }

    public io.reactivex.a S() {
        if (this.f62707a == null) {
            this.f62707a = new EcoModeAdvancedBean();
        }
        if (this.f62708b == null) {
            this.f62708b = new EcoModeAdvancedBean();
        }
        Boolean canSkipSchedule = this.f62707a.getCanSkipSchedule();
        Boolean active = this.f62707a.getActive();
        EcoModeAdvancedBean ecoModeAdvancedBean = this.f62707a;
        Boolean bool = Boolean.FALSE;
        ecoModeAdvancedBean.setActive(bool);
        this.f62707a.setCanSkipSchedule(bool);
        this.f62708b.setActive(bool);
        this.f62708b.setCanSkipSchedule(bool);
        return postRequestForSet(r.f56366m8, null, Boolean.class).U(new g(this)).S(new h(this, canSkipSchedule, active)).t1(io.reactivex.schedulers.b.d()).t0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62705l;
    }

    public LiveData<Pair<String, SavingPowerPeriodBean>> r() {
        return this.f62713g;
    }

    public z<SavingPowerPeriodBean> s(String str) {
        EcoDeviceBean ecoDeviceBean;
        if (str == null || str.isEmpty()) {
            ecoDeviceBean = null;
        } else {
            ecoDeviceBean = new EcoDeviceBean();
            ecoDeviceBean.setDeviceId(str);
        }
        return postRequestForGet(r.f56355l8, ecoDeviceBean, SavingPowerPeriodBean.class, new a(this, str), (g<Throwable>) null, (String) null, (f0) null).U(new d(this, str)).N1();
    }

    public z<EcoDeviceListResult> t() {
        return postRequestForGet((short) r.f56399p8, null, EcoDeviceListResult.class, this.f62711e).N1();
    }

    public LiveData<k<EcoDeviceListResult>> u() {
        return this.f62711e;
    }

    public z<EcoModeAdvancedBean> v() {
        return postRequestForGet(r.f56377n8, null, EcoModeAdvancedBean.class, new b(this), (g<Throwable>) null, f62706m, this.f62709c).N1();
    }

    public LiveData<k<EcoModeAdvancedBean>> w() {
        return this.f62709c;
    }

    public z<SavingPowerPeriodBean> x() {
        return postRequestForGet((short) r.f56355l8, null, SavingPowerPeriodBean.class, this.f62710d).N1();
    }

    public LiveData<k<SavingPowerPeriodBean>> y() {
        return this.f62710d;
    }

    public boolean z() {
        return this.f62716j;
    }
}
