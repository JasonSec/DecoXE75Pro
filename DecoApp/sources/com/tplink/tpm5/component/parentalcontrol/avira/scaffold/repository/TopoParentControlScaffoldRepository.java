package com.tplink.tpm5.component.parentalcontrol.avira.scaffold.repository;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import i6.a;
import io.reactivex.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR#\u0010\u0016\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001a\u001a\n \u0012*\u0004\u0018\u00010\u00170\u00178BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/scaffold/repository/TopoParentControlScaffoldRepository;", "Li6/a;", "", "d", "a", "c", "Lio/reactivex/z;", "", "f", "pagePosition", "Lkotlin/d1;", "e", "g", "b", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "j", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "familyCareRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "i", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoParentControlScaffoldRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f75674a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f75675b = r.a(new TopoParentControlScaffoldRepository$familyCareRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f75676c = r.a(new TopoParentControlScaffoldRepository$clientRepository$2(this));

    @Inject
    public TopoParentControlScaffoldRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f75674a = cVar;
    }

    private final k0 i() {
        return (k0) this.f75676c.getValue();
    }

    private final u0 j() {
        return (u0) this.f75675b.getValue();
    }

    public boolean a() {
        return this.f75674a.P();
    }

    public void b() {
        i().s2(this.f75674a.z());
    }

    public boolean c() {
        if (this.f75674a.e4() || this.f75674a.d4()) {
            return false;
        }
        int J0 = j().J0();
        return (AviraFeatureLimitResult.isFeatureSupport(J0) && AviraFeatureLimitResult.isFeatureFreeVisible(J0) && !AviraFeatureLimitResult.isFeatureFree(J0)) || this.f75674a.M6();
    }

    public boolean d() {
        return this.f75674a.m7() || this.f75674a.W3();
    }

    public void e(int i10) {
        j().H2(i10);
    }

    @NotNull
    public z<Integer> f() {
        z<Integer> w22 = j().w2();
        f0.o(w22, "familyCareRepository.loadShowTab()");
        return w22;
    }

    @NotNull
    public z<Boolean> g() {
        z<Boolean> f12 = i().f1(this.f75674a.z());
        f0.o(f12, "clientRepository.isFirst…rkContext.getNetworkId())");
        return f12;
    }
}
