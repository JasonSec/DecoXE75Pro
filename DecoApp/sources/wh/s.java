package wh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import com.tplink.tpm5.component.more.lan.repository.i;
import vd.b;

public class s extends h {

    /* renamed from: e  reason: collision with root package name */
    private final i f68306e;

    /* renamed from: f  reason: collision with root package name */
    private final d0<Boolean> f68307f;

    /* renamed from: g  reason: collision with root package name */
    private String f68308g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f68309h = "";

    /* renamed from: i  reason: collision with root package name */
    private boolean f68310i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f68311j = false;

    /* renamed from: k  reason: collision with root package name */
    private String f68312k = null;

    /* renamed from: l  reason: collision with root package name */
    private String f68313l = null;

    /* renamed from: m  reason: collision with root package name */
    private String f68314m = null;

    public s(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Boolean> d0Var = new d0<>();
        this.f68307f = d0Var;
        i iVar = (i) t.a(this.f60585c, i.class);
        this.f68306e = iVar;
        d0Var.r(iVar.q(), new r(this));
        d0Var.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(k kVar) {
        if (kVar != null && kVar.c() != null && ((LanIPResult) kVar.c()).getLanIPBean() != null) {
            int a10 = b.a(((LanIPResult) kVar.c()).getLanIPBean().getIp());
            int a11 = b.a(((LanIPResult) kVar.c()).getLanIPBean().getMask());
            this.f68308g = b.b((a11 + 1) & a10);
            this.f68309h = b.b(((a10 & a11) + (~a11)) - 1);
            this.f68307f.n(Boolean.TRUE);
        }
    }

    public String d() {
        return this.f68309h;
    }

    public String e() {
        return this.f68312k;
    }

    public LiveData<Boolean> f() {
        return this.f68307f;
    }

    public String g() {
        return this.f68313l;
    }

    public String h() {
        return this.f68314m;
    }

    public String i() {
        return this.f68308g;
    }

    public boolean j() {
        return this.f68311j;
    }

    public boolean k() {
        return this.f68310i;
    }

    public void m(boolean z10) {
        this.f68311j = z10;
    }

    public void n(boolean z10) {
        this.f68310i = z10;
    }

    public void o(String str) {
        this.f68312k = str;
    }

    public void p(String str) {
        this.f68313l = str;
    }

    public void q(String str) {
        this.f68314m = str;
    }
}
