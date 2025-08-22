package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.app.Application;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002R\u001a\u0010\n\u001a\u00020\u00068\u0004X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/q2;", "Lcom/tplink/tpm5/component/core/h;", "", "e", "f", "d", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "c", "()Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "meshVPNClientRepository", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class q2 extends h {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final MeshVPNClientRepository f70279e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q2(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
        d a10 = t.a(this.f60585c, MeshVPNClientRepository.class);
        f0.o(a10, "create(\n        mMeshNet…ository::class.java\n    )");
        this.f70279e = (MeshVPNClientRepository) a10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final MeshVPNClientRepository c() {
        return this.f70279e;
    }

    public final boolean d() {
        MeshVPNClientRepository meshVPNClientRepository = this.f70279e;
        Application application = getApplication();
        f0.o(application, "getApplication()");
        return meshVPNClientRepository.f0(application);
    }

    public final boolean e() {
        return this.f60585c.O8();
    }

    public final boolean f() {
        return this.f60585c.T8();
    }
}
