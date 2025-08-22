package bh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.more.easymesh.repository.d;
import java.util.ArrayList;
import java.util.List;

public class b extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f53686e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final d0<List<GenericDevice>> f53687f;

    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<GenericDevice>> d0Var = new d0<>();
        this.f53687f = d0Var;
        d0Var.r(this.f60585c.w(), new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(GenericNetwork genericNetwork) {
        d0<List<GenericDevice>> d0Var;
        ArrayList arrayList;
        if (genericNetwork == null || genericNetwork.j().isEmpty()) {
            d0Var = this.f53687f;
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (GenericDevice next : genericNetwork.j()) {
                if (next.isAgentDevice()) {
                    arrayList.add(next);
                }
            }
            d0Var = this.f53687f;
        }
        d0Var.n(arrayList);
    }

    public LiveData<List<GenericDevice>> d() {
        return this.f53687f;
    }

    public LiveData<k<EasyMeshInfoBean>> e() {
        return this.f53686e.h();
    }

    public void f() {
        this.f53686e.i().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public String g() {
        return this.f60585c.r();
    }

    public boolean h() {
        return this.f60585c.w3();
    }

    public boolean i() {
        return this.f60585c.P();
    }

    public void k(boolean z10) {
        this.f53686e.l(new EasyMeshInfoBean(z10)).N0(io.reactivex.schedulers.b.d()).J0();
    }
}
