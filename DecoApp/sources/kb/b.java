package kb;

import androidx.annotation.NonNull;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.https.h;
import com.tplink.cloud.https.u;
import java.util.concurrent.atomic.AtomicBoolean;
import retrofit2.t;

public class b extends com.tplink.cloud.core.https.b implements h.b {

    /* renamed from: d  reason: collision with root package name */
    private final ob.b f48653d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f48654e = false;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f48655f = new AtomicBoolean(false);

    public b(@NonNull ob.b bVar) {
        super(bVar.b(), new u(bVar));
        ((u) this.f45920c).e(this);
        this.f48653d = bVar;
    }

    public void a(Throwable th2) {
        boolean z10;
        boolean isCloudStatusException = CloudException.isCloudStatusException(th2);
        if (this.f48655f.getAndSet(isCloudStatusException) && isCloudStatusException) {
            z10 = false;
        } else if (!this.f48654e && !isCloudStatusException) {
            z10 = true;
        } else {
            return;
        }
        this.f48654e = z10;
    }

    public t create() {
        return super.create();
    }

    public void i() {
        if (!this.f48654e) {
            this.f48654e = true;
        }
    }

    public boolean n() {
        return this.f48654e;
    }

    public void o(String str) {
        this.f48653d.E(str);
    }

    public void p(h.c cVar) {
        ((u) this.f45920c).f(cVar);
    }
}
