package qg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.comboport.repository.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import pg.b;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    private final a f67955e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<b> f67956f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<ng.a>> f67957g;

    public f(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<ng.a>> d0Var = new d0<>();
        this.f67957g = d0Var;
        a aVar = (a) t.a(this.f60585c, a.class);
        this.f67955e = aVar;
        d0Var.r(this.f60585c.w(), new d(this));
        d0Var.r(aVar.f(), new e(this));
    }

    /* access modifiers changed from: private */
    public void k(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            HashMap hashMap = new HashMap(genericNetwork.j().size());
            for (GenericDevice next : genericNetwork.j()) {
                hashMap.put(next.getDeviceId(), next);
            }
            ArrayList arrayList = new ArrayList();
            k f10 = this.f67955e.f().f();
            if (!(f10 == null || f10.c() == null || ((pg.a) f10.c()).a() == null)) {
                for (og.a next2 : ((pg.a) f10.c()).a()) {
                    arrayList.add(new ng.a(next2.a(), (GenericDevice) hashMap.get(next2.a()), next2));
                }
            }
            this.f67957g.n(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(k kVar) {
        k(this.f60585c.u());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(io.reactivex.disposables.b bVar) throws Exception {
        this.f67956f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        this.f67956f.n(new b(-1));
    }

    public LiveData<List<ng.a>> g() {
        return this.f67957g;
    }

    public void h() {
        this.f67955e.e().subscribe();
    }

    public LiveData<b> i() {
        return this.f67956f;
    }

    public String j() {
        return this.f60585c.B();
    }

    public boolean l() {
        return this.f60585c.o2();
    }

    public void p(String str, int i10) {
        z<b> doOnSubscribe = this.f67955e.g(new og.a(str, Integer.valueOf(i10))).doOnSubscribe(new a(this));
        f0<b> f0Var = this.f67956f;
        Objects.requireNonNull(f0Var);
        doOnSubscribe.subscribe(new b(f0Var), new c(this));
    }
}
