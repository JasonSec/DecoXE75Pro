package hi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.smartdhcp.repository.bo.SmartDHCPBean;
import com.tplink.tpm5.component.more.smartdhcp.repository.e;
import org.jetbrains.annotations.NotNull;

public class b extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f66221e = ((e) t.a(this.f60585c, e.class));

    public b(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean g(k kVar) {
        return Boolean.valueOf((kVar == null || kVar.c() == null || !((SmartDHCPBean) kVar.c()).isEnable()) ? false : true);
    }

    public void d(boolean z10) {
        this.f66221e.i(z10).J0();
    }

    public void e() {
        this.f66221e.j().subscribe();
    }

    public LiveData<Boolean> f() {
        return r0.b(this.f66221e.k(), new a());
    }
}
