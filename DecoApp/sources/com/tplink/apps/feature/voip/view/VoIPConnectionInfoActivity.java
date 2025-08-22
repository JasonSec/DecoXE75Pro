package com.tplink.apps.feature.voip.view;

import aa.a;
import android.os.Bundle;
import androidx.lifecycle.ViewModelLazy;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.voip.c;
import com.tplink.apps.feature.voip.viewmodel.VoIPProfileListViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/voip/view/VoIPConnectionInfoActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Laa/a;", "Lkotlin/d1;", "q2", "", "ipv4Accessible", "ipv6Accessible", "t2", "Landroid/os/Bundle;", "savedInstanceState", "n2", "e2", "Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "S", "Lkotlin/p;", "p2", "()Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "mViewModel", "Lz9/a;", "W", "o2", "()Lz9/a;", "mAdapter", "<init>", "()V", "voip_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class VoIPConnectionInfoActivity extends Hilt_VoIPConnectionInfoActivity<a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(VoIPProfileListViewModel.class), new VoIPConnectionInfoActivity$special$$inlined$viewModels$default$2(this), new VoIPConnectionInfoActivity$special$$inlined$viewModels$default$1(this), new VoIPConnectionInfoActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @NotNull
    private final p W = r.a(new VoIPConnectionInfoActivity$mAdapter$2(this));

    private final z9.a o2() {
        return (z9.a) this.W.getValue();
    }

    private final VoIPProfileListViewModel p2() {
        return (VoIPProfileListViewModel) this.S.getValue();
    }

    private final void q2() {
        ((a) J1()).f35520b.f22378b.setTitle(c.C0369c.mp_wl_voip_connection_info);
        ((a) J1()).f35522d.setAdapter(o2());
        new d(((a) J1()).f35521c, ((a) J1()).f35522d, new h()).a();
    }

    /* access modifiers changed from: private */
    public static final void r2(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.d.mp_wl_common_ipv4 : c.d.mp_wl_common_ipv6);
    }

    /* access modifiers changed from: private */
    public static final void s2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void t2(boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(1L);
        }
        if (z11) {
            arrayList.add(2L);
        }
        o2().y(arrayList);
        ((a) J1()).f35521c.setVisibility(arrayList.size() < 2 ? 8 : 0);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2();
        p2().D();
        p2().v().j(this, new g(new VoIPConnectionInfoActivity$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: n2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
