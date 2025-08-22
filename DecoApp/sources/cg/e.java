package cg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f53726e = ((j) c.a(this.f60585c.g(), NbuNotificationIntegratedRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private boolean f53727f = true;

    /* renamed from: g  reason: collision with root package name */
    private final f0<List<NotificationInfoResult>> f53728g = new f0<>();

    public e(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 k(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? this.f53726e.n0(this.f60585c.B(), this.f60585c.g().d().getToken()) : z.error((Throwable) new NbuCloudException(-9999, (String) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar) throws Exception {
        this.f53728g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(List list) throws Exception {
        this.f53727f = true;
        this.f53728g.n(list);
        p.t().o2(this.f60585c, list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th2) throws Exception {
        boolean z10;
        if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            if (!(nbuCloudException.getErrorCode() == -4001 || nbuCloudException.getErrorCode() == -4009)) {
                z10 = true;
                this.f53727f = z10;
                this.f53728g.n(Collections.emptyList());
            }
        }
        z10 = false;
        this.f53727f = z10;
        this.f53728g.n(Collections.emptyList());
    }

    public LiveData<List<NotificationInfoResult>> g() {
        return this.f53728g;
    }

    public void h() {
        String str;
        String str2;
        String str3;
        GenericDevice j10 = this.f60585c.j();
        if (j10 != null) {
            str2 = j10.getFirmwareVersion();
            str = j10.getHwId();
            str3 = j10.getOemId();
        } else {
            str2 = null;
            str3 = null;
            str = null;
        }
        this.f53726e.e1(this.f60585c.B(), str2, str, str3).flatMap(new a(this)).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new b(this)).subscribe(new c(this), new d(this));
    }

    public boolean i() {
        return this.f53726e.V1(this.f60585c.C() + this.f60585c.x());
    }

    public boolean j() {
        return this.f53727f;
    }
}
