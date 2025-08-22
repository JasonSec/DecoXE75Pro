package ci;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f53781e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final u0 f53782f = ((u0) t.a(this.f60585c, u0.class));

    public g(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public TCAccountBean c() {
        return this.f60392b.d();
    }

    public LiveData<Boolean> d() {
        return this.f53782f.x0();
    }

    public TMPMessageBean e(String str) {
        return this.f53781e.E(str);
    }
}
