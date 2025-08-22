package ag;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import io.reactivex.z;

public class b extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.afc.repository.h f53563e = ((com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class));

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f53564f = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public void e() {
        z.mergeDelayError(this.f53563e.l(), (z<AfcSettingBean>) this.f53564f.n0()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void d() {
        this.f53563e.B(true).L(new a(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }
}
