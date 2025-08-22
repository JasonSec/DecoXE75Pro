package hj;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import com.tplink.tpm5.component.more.wifischedule.repository.e;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;

public class c extends h {

    /* renamed from: h  reason: collision with root package name */
    public static final int f86983h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f86984i = 420;

    /* renamed from: e  reason: collision with root package name */
    private final e f86985e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f86986f = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f86987g = new f0<>();

    public c(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    private boolean g() {
        return this.f60585c.q6() && !this.f60585c.Y0();
    }

    private boolean j() {
        return "band24_off".equals(this.f60585c.J0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() throws Exception {
        this.f86987g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Throwable th2) throws Exception {
        this.f86987g.n(Boolean.FALSE);
    }

    public LiveData<k<WifiScheduleBean>> e() {
        return this.f86985e.i();
    }

    public LiveData<Boolean> f() {
        return this.f86987g;
    }

    public boolean h() {
        return this.f60585c.q9() && this.f86986f.K0();
    }

    public boolean i(boolean z10, int i10, int i11, boolean z11) {
        k f10 = e().f();
        if (f10 == null || f10.c() == null) {
            return false;
        }
        if (((WifiScheduleBean) f10.c()).getTimeBegin() == null || ((WifiScheduleBean) f10.c()).getTimeEnd() == null || ((WifiScheduleBean) f10.c()).isEnableBand24() == null) {
            return true;
        }
        return (z10 == ((WifiScheduleBean) f10.c()).isEnable() && i10 == ((WifiScheduleBean) f10.c()).getTimeBegin().intValue() && i11 == ((WifiScheduleBean) f10.c()).getTimeEnd().intValue() && z11 == ((WifiScheduleBean) f10.c()).isEnableBand24().booleanValue()) ? false : true;
    }

    public boolean k() {
        return j() && g();
    }

    public void n(boolean z10, int i10, int i11, boolean z11) {
        this.f86985e.o(z10 ? new WifiScheduleBean(true, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z11)) : new WifiScheduleBean(false)).L0(new a(this), new b(this));
    }
}
