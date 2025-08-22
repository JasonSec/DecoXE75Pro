package ai;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceRebootResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c0 f53569e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f53570f = new f0<>();

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(b bVar) throws Exception {
        this.f53570f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(DeviceRebootResult deviceRebootResult) throws Exception {
        this.f53570f.n(Integer.valueOf(deviceRebootResult.getRebootTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        this.f53570f.n(1);
    }

    public List<GenericDevice> f() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.i()) {
            if (!next.isAgentDevice() || (!this.f60585c.t3() && ld.b.Y(next))) {
                arrayList.add(next);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public LiveData<Integer> g() {
        return this.f53570f;
    }

    public long h() {
        return this.f53569e.W();
    }

    public long i() {
        return this.f53569e.Z();
    }

    public void m(List<String> list, boolean z10) {
        this.f53569e.F0(list, z10).doOnSubscribe(new a(this)).subscribe(new b(this), new c(this));
    }

    public void n() {
        this.f53569e.Q0(0);
        this.f53569e.P0(0);
    }

    public void o(long j10) {
        this.f53569e.P0(j10);
    }

    public void p(long j10) {
        this.f53569e.Q0(j10);
    }
}
