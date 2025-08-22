package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.schedulers.b;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class i0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private BedTimeBean f76239e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f76240f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f76241g;

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76242h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final u0 f76243i = ((u0) t.a(this.f60585c, u0.class));

    public i0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(OwnerBean ownerBean) throws Exception {
        this.f76242h.n(Boolean.TRUE);
        u(ownerBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(OwnerBean ownerBean, Throwable th2) throws Exception {
        this.f76242h.n(Boolean.FALSE);
        u(ownerBean, false);
    }

    private void u(OwnerBean ownerBean, boolean z10) {
        p.t().k3(ownerBean, this.f60585c.n4(), this.f76243i.j0(ownerBean.getOwnerId()), Integer.valueOf(this.f76243i.l0(ownerBean.getOwnerId())), z10);
    }

    public void e() {
        this.f76239e = null;
    }

    public void f() {
        this.f76240f = null;
        this.f76241g = null;
    }

    public BedTimeBean g() {
        return this.f76239e;
    }

    public LiveData<Boolean> h() {
        return this.f76242h;
    }

    public Integer i() {
        return this.f76241g;
    }

    public Integer j() {
        return this.f76240f;
    }

    public boolean k(OwnerBean ownerBean) {
        BedTimeBean bedTimeBean = ownerBean.getBedTimeBean();
        if (bedTimeBean == null) {
            return true;
        }
        if (this.f76239e == null) {
            return false;
        }
        return ((!n() || (Objects.equals(Integer.valueOf(ownerBean.getWorkDayValue()), this.f76240f) && Objects.equals(Integer.valueOf(ownerBean.getWeekendValue()), this.f76241g))) && bedTimeBean.isSetupSchoolNightBedTime() == this.f76239e.isSetupSchoolNightBedTime() && bedTimeBean.getSchoolNightTimeToSleep() == this.f76239e.getSchoolNightTimeToSleep() && bedTimeBean.getSchoolNightTimeToWeekUp() == this.f76239e.getSchoolNightTimeToWeekUp() && bedTimeBean.isSetupWeekendNightBedTime() == this.f76239e.isSetupWeekendNightBedTime() && bedTimeBean.getWeekendNightTimeToSleep() == this.f76239e.getWeekendNightTimeToSleep() && bedTimeBean.getWeekendNightTimeToWeekUp() == this.f76239e.getWeekendNightTimeToWeekUp()) ? false : true;
    }

    public boolean l() {
        return this.f60585c.O6(2);
    }

    public boolean m(OwnerBean ownerBean, TimeLimitBean timeLimitBean) {
        TimeLimitBean timeLimitBean2 = ownerBean.getTimeLimitBean();
        if (timeLimitBean2 == null) {
            return true;
        }
        if (timeLimitBean == null) {
            return false;
        }
        return ((!n() || (Objects.equals(Integer.valueOf(ownerBean.getWorkDayValue()), this.f76240f) && Objects.equals(Integer.valueOf(ownerBean.getWeekendValue()), this.f76241g))) && timeLimitBean2.isWorkdayLimitTime() == timeLimitBean.isWorkdayLimitTime() && timeLimitBean2.getWorkdayDailyTime() == timeLimitBean.getWorkdayDailyTime() && timeLimitBean2.isWeekendLimitTime() == timeLimitBean.isWeekendLimitTime() && timeLimitBean2.getWeekendDailyTime() == timeLimitBean.getWeekendDailyTime()) ? false : true;
    }

    public boolean n() {
        return this.f60585c.O6(5);
    }

    public void q(OwnerBean ownerBean) {
        String ownerId = ownerBean.getOwnerId();
        TimeLimitBean timeLimitBean = ownerBean.getTimeLimitBean();
        BedTimeBean bedTimeBean = ownerBean.getBedTimeBean();
        if (n()) {
            ownerBean.setWorkday(this.f76240f);
            ownerBean.setWeekend(this.f76241g);
        }
        this.f76243i.X1(ownerId, timeLimitBean, bedTimeBean, this.f76240f, this.f76241g).M(new g0(this, ownerBean)).O(new h0(this, ownerBean)).N0(b.d()).J0();
    }

    public void r(Integer num) {
        this.f76241g = num;
    }

    public void s(Integer num) {
        this.f76240f = num;
    }

    public void t(BedTimeBean bedTimeBean) {
        this.f76239e = bedTimeBean;
    }
}
