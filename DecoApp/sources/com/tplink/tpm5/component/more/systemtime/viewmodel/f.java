package com.tplink.tpm5.component.more.systemtime.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.systemtime.bean.SystemTimezoneBean;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import com.tplink.tpm5.component.more.systemtime.repository.c;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c f65438e = ((c) t.a(this.f60585c, c.class));

    /* renamed from: f  reason: collision with root package name */
    private b f65439f = null;

    /* renamed from: g  reason: collision with root package name */
    private final f0<Long> f65440g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f65441h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<List<SystemTimezoneBean.TimezoneInfo>> f65442i = new f0<>();

    public f(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        u();
    }

    private void l(Long l10) {
        if (this.f65439f == null) {
            this.f65439f = z.interval(0, 1, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a(this, l10.longValue() - System.currentTimeMillis()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(b bVar) throws Exception {
        this.f65441h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(SystemTimeBean systemTimeBean) throws Exception {
        if (!(systemTimeBean == null || systemTimeBean.getTime() == null)) {
            l(Long.valueOf(systemTimeBean.getTime().longValue() * 1000));
        }
        this.f65441h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        this.f65441h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(long j10, Long l10) throws Exception {
        this.f65440g.n(Long.valueOf(j10 + System.currentTimeMillis()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f65442i.n(((SystemTimezoneBean) rd.b.a().l(new BufferedReader(new InputStreamReader(getApplication().getAssets().open("mesh/systemtime/timezone.json"))), SystemTimezoneBean.class)).getTimeZoneInfoList());
    }

    private void u() {
        a.V(new b(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void h() {
        this.f65438e.g().doOnSubscribe(new c(this)).subscribe(new d(this), new e(this));
    }

    public LiveData<k<SystemTimeBean>> i() {
        return this.f65438e.h();
    }

    public LiveData<Boolean> j() {
        return this.f65441h;
    }

    public LiveData<Long> k() {
        return this.f65440g;
    }

    public LiveData<List<SystemTimezoneBean.TimezoneInfo>> m() {
        return this.f65442i;
    }

    public boolean n() {
        return !this.f60585c.P();
    }

    public boolean o() {
        return this.f60585c.g8();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        b bVar = this.f65439f;
        if (bVar != null) {
            bVar.dispose();
            this.f65439f = null;
        }
    }

    public void v(SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        k f10 = this.f65438e.h().f();
        SystemTimeBean systemTimeBean = f10 != null ? (SystemTimeBean) f10.c() : null;
        if (systemTimeBean == null || !systemTimeBean.getRegion().equals(timezoneInfo.getName()) || systemTimeBean.getTimezone().intValue() != timezoneInfo.getTimezone()) {
            SystemTimeBean systemTimeBean2 = new SystemTimeBean();
            systemTimeBean2.setRegion(timezoneInfo.getName());
            systemTimeBean2.setTimezone(Integer.valueOf(timezoneInfo.getTimezone()));
            this.f65438e.k(systemTimeBean2).J0();
        }
    }
}
