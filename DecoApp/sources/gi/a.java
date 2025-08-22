package gi;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.smartantenna.repository.MeshSmartAntennaRepository;
import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\u000bR\u001c\u0010\u0010\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0019"}, d2 = {"Lgi/a;", "Lcom/tplink/tpm5/component/core/h;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/smartantenna/repository/bo/CoverageTypeBean;", "c", "Lkotlin/d1;", "d", "", "type", "f", "", "e", "Lcom/tplink/tpm5/component/more/smartantenna/repository/MeshSmartAntennaRepository;", "kotlin.jvm.PlatformType", "Lcom/tplink/tpm5/component/more/smartantenna/repository/MeshSmartAntennaRepository;", "smartAntennaRepository", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private final MeshSmartAntennaRepository f66166e = ((MeshSmartAntennaRepository) t.a(this.f60585c, MeshSmartAntennaRepository.class));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
    }

    @NotNull
    public final LiveData<k<CoverageTypeBean>> c() {
        return this.f66166e.j();
    }

    public final void d() {
        this.f66166e.k().subscribe();
    }

    public final boolean e() {
        return this.f60585c.L7();
    }

    public final void f(@NotNull String str) {
        f0.p(str, "type");
        this.f66166e.m(str).J0();
    }
}
