package com.tplink.tpm5.component.more.lab;

import android.app.Application;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002R#\u0010\t\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/lab/LaboratoryFeatureViewModel;", "Lcom/tplink/tpm5/component/core/h;", "", "e", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "d", "()Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "meshVPNClientRepository", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class LaboratoryFeatureViewModel extends h {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f63566e = r.a(new LaboratoryFeatureViewModel$meshVPNClientRepository$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LaboratoryFeatureViewModel(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
    }

    private final MeshVPNClientRepository d() {
        return (MeshVPNClientRepository) this.f63566e.getValue();
    }

    public final boolean e() {
        if (!this.f60585c.O8()) {
            return false;
        }
        MeshVPNClientRepository d10 = d();
        Application application = getApplication();
        f0.o(application, "getApplication()");
        if (d10.d0(application)) {
            return false;
        }
        return this.f60585c.L8() || this.f60585c.f9();
    }
}
