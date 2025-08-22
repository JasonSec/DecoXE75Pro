package of;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.tpm5.base.g;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import xd.b;

public class w extends g {

    /* renamed from: b  reason: collision with root package name */
    private final TCAccountRepository f67484b = ((TCAccountRepository) c.a(AppCloudNetworkService.o(), TCAccountRepository.class));

    /* renamed from: c  reason: collision with root package name */
    private final f0<Boolean> f67485c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<Integer> f67486d = new f0<>();

    public w(@NotNull @NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    private String m() {
        String f12 = this.f67484b.f1();
        return b.i(f12) ? ExtensionsKt.m(getApplication()) : f12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(io.reactivex.disposables.b bVar) throws Exception {
        this.f67486d.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Integer num) throws Exception {
        int i10;
        int intValue = num.intValue();
        if (intValue != 0) {
            i10 = -20623;
            if (!(intValue == 1 || intValue == 2 || intValue != 3)) {
                i10 = -20602;
            }
        } else {
            i10 = -20600;
        }
        this.f67486d.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f67486d.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        this.f67485c.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        f0<Boolean> f0Var;
        Boolean bool;
        if (th2 instanceof CloudException) {
            int errCode = ((CloudException) th2).getErrCode();
            if (errCode == -21002) {
                this.f67486d.n(Integer.valueOf(errCode));
            }
            if (errCode == -20623) {
                f0Var = this.f67485c;
                bool = null;
            } else {
                return;
            }
        } else {
            f0Var = this.f67485c;
            bool = Boolean.FALSE;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f67485c.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f67486d.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f67485c.n(Boolean.FALSE);
        }
    }

    public void i(String str) {
        this.f67484b.K(str, m()).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new p(this)).subscribe(new q(this), new r(this));
    }

    public void j() {
        this.f67484b.f5(TCAccountRepository.f56005v).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<Integer> k() {
        return this.f67486d;
    }

    public LiveData<Boolean> l() {
        return this.f67485c;
    }

    public LiveData<Boolean> n() {
        return this.f67484b.j5();
    }

    public void v(String str) {
        this.f67484b.s(str, m.a(Locale.getDefault())).N0(io.reactivex.schedulers.b.d()).L0(new u(this), new v(this));
    }

    public void w(String str) {
        this.f67484b.T1(str, m.a(Locale.getDefault()), m()).N0(io.reactivex.schedulers.b.d()).L0(new s(this), new t(this));
    }

    public void x() {
        this.f67484b.t5();
    }
}
