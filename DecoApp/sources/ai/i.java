package ai;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.rebootschedule.repository.bo.RebootScheduleBean;
import com.tplink.tpm5.component.more.rebootschedule.repository.c;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import io.reactivex.disposables.b;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import jk.a;
import org.jetbrains.annotations.NotNull;

public class i extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c f53574e = ((c) t.a(this.f60585c, c.class));

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.systemtime.repository.c f53575f = ((com.tplink.tpm5.component.more.systemtime.repository.c) t.a(this.f60585c, com.tplink.tpm5.component.more.systemtime.repository.c.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f53576g = new SingleLiveEvent<>();

    public i(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ RebootScheduleBean m(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (RebootScheduleBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f53576g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f53576g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f53576g.n(Boolean.FALSE);
    }

    public LiveData<RebootScheduleBean> g() {
        return r0.b(this.f53574e.h(), new e());
    }

    public LiveData<Boolean> h() {
        return this.f53576g;
    }

    public void i() {
        this.f53574e.i().subscribe();
    }

    public Calendar j() {
        Calendar L = a.L();
        k f10 = this.f53575f.h().f();
        SystemTimeBean systemTimeBean = f10 != null ? (SystemTimeBean) f10.c() : null;
        if (systemTimeBean == null || systemTimeBean.getTime() == null || systemTimeBean.getRegion() == null) {
            return L;
        }
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(systemTimeBean.getRealRegion()));
        instance.setTime(new Date(systemTimeBean.getTime().longValue() * 1000));
        return instance;
    }

    public void k() {
        if (this.f60585c.h8()) {
            this.f53575f.g().subscribe();
        }
    }

    public boolean l(boolean z10, boolean z11, int i10, int i11) {
        RebootScheduleBean g10 = this.f53574e.g();
        if (g10 != null && z10 == g10.isEnable() && g10.getSetting() != null && z11 == "every_day".equals(g10.getSetting().getMode())) {
            return (!z11 && (g10.getSetting().getDay() == null || i10 != g10.getSetting().getDay().intValue())) || i11 != g10.getSetting().getTime();
        }
        return true;
    }

    public void q(RebootScheduleBean rebootScheduleBean) {
        this.f53574e.l(rebootScheduleBean).R(new f(this)).L0(new g(this), new h(this));
    }
}
