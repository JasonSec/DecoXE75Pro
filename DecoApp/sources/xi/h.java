package xi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: e  reason: collision with root package name */
    private final v0 f87521e = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f87522f = new SingleLiveEvent2<>();

    public h(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map o(k kVar) {
        return (kVar == null || kVar.c() == null) ? new HashMap() : ((ContactInfoResult) kVar.c()).getContactMap();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(b bVar) throws Exception {
        this.f87522f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() throws Exception {
        this.f87522f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f87522f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f87522f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f87522f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f87522f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        this.f87522f.n(1);
    }

    public LiveData<Map<String, String>> j() {
        return r0.b(this.f87521e.R(), new a());
    }

    public LiveData<k<EmergencyBean>> k() {
        return this.f87521e.Z();
    }

    public LiveData<Integer> l() {
        return this.f87522f;
    }

    public void m() {
        this.f87521e.a0().subscribe();
    }

    public boolean n() {
        return this.f60585c.p8();
    }

    public void v(boolean z10) {
        EmergencyBean emergencyBean = new EmergencyBean();
        emergencyBean.setEnable(Boolean.valueOf(z10));
        this.f87521e.s1(emergencyBean).J0();
    }

    public void w(String str, String str2) {
        EmergencyBean.EmergencyNumberBean emergencyNumberBean = new EmergencyBean.EmergencyNumberBean(str, str2);
        EmergencyBean emergencyBean = new EmergencyBean();
        emergencyBean.setNumberList(Collections.singletonList(emergencyNumberBean));
        this.f87521e.a1(emergencyBean).R(new e(this)).M(new f(this)).O(new g(this)).J0();
    }

    public void x(int i10) {
        EmergencyBean emergencyBean = new EmergencyBean();
        emergencyBean.setNoOperationTime(Integer.valueOf(i10));
        this.f87521e.s1(emergencyBean).R(new b(this)).M(new c(this)).O(new d(this)).J0();
    }
}
