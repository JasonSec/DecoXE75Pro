package ad;

import androidx.lifecycle.f0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserInfo;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private IAMRepository f53496a;

    /* renamed from: b  reason: collision with root package name */
    private f0<CanaryUserInfo> f53497b = new f0<>();

    public p(IAMRepository iAMRepository) {
        this.f53496a = iAMRepository;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(CanaryUserStatus canaryUserStatus) throws Exception {
        if (canaryUserStatus == null || canaryUserStatus.getResult() == null || canaryUserStatus.getResult().isEmpty()) {
            this.f53497b.n(null);
        } else {
            this.f53497b.n(canaryUserStatus.getResult().get(0));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Throwable th2) throws Exception {
        this.f53497b.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(CanaryUserStatus canaryUserStatus) throws Exception {
        if (canaryUserStatus == null || canaryUserStatus.getResult() == null || canaryUserStatus.getResult().isEmpty()) {
            this.f53497b.n(null);
        } else {
            this.f53497b.n(canaryUserStatus.getResult().get(0));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th2) throws Exception {
        this.f53497b.n(null);
    }

    public f0<CanaryUserInfo> e() {
        return this.f53497b;
    }

    public void f(String str) {
        this.f53496a.h4(str).doOnNext(new n(this)).doOnError(new o(this)).subscribe();
    }

    public void g(String str) {
        this.f53496a.h4(str).doOnNext(new l(this)).doOnError(new m(this)).subscribe();
    }
}
