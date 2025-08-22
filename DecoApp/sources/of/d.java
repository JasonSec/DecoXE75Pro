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

public class d extends g {

    /* renamed from: b  reason: collision with root package name */
    private final TCAccountRepository f67444b = ((TCAccountRepository) c.a(AppCloudNetworkService.o(), TCAccountRepository.class));

    /* renamed from: c  reason: collision with root package name */
    private final f0<Integer> f67445c = new f0<>();

    public d(@NotNull @NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    private String e() {
        String T3 = this.f67444b.T3();
        return b.i(T3) ? ExtensionsKt.m(getApplication()) : T3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(io.reactivex.disposables.b bVar) throws Exception {
        this.f67445c.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() throws Exception {
        this.f67445c.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f67445c.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f67445c.n(-1);
        }
    }

    public LiveData<Integer> f() {
        return this.f67445c;
    }

    public void j(String str) {
        this.f67444b.T1(str, m.a(Locale.getDefault()), e()).N0(io.reactivex.schedulers.b.d()).R(new a(this)).L0(new b(this), new c(this));
    }
}
