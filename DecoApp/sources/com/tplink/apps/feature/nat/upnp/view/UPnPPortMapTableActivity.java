package com.tplink.apps.feature.nat.upnp.view;

import android.os.Bundle;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.upnp.viewmodel.UPnPViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.j;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/nat/upnp/view/UPnPPortMapTableActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/j;", "Lkotlin/d1;", "t2", "n2", "", "Ld6/a;", "list", "r2", "s2", "Landroid/os/Bundle;", "savedInstanceState", "m2", "e2", "Lcom/tplink/apps/feature/nat/upnp/viewmodel/UPnPViewModel;", "S", "Lkotlin/p;", "q2", "()Lcom/tplink/apps/feature/nat/upnp/viewmodel/UPnPViewModel;", "mViewModel", "Lf8/a;", "W", "p2", "()Lf8/a;", "adapter", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class UPnPPortMapTableActivity extends Hilt_UPnPPortMapTableActivity<j> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(UPnPViewModel.class), new UPnPPortMapTableActivity$special$$inlined$viewModels$default$2(this), new UPnPPortMapTableActivity$special$$inlined$viewModels$default$1(this), new UPnPPortMapTableActivity$special$$inlined$viewModels$default$3((a) null, this));
    @NotNull
    private final p W = r.a(new UPnPPortMapTableActivity$adapter$2(this));

    private final void n2() {
        q2().w().j(this, new i(new UPnPPortMapTableActivity$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void o2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final f8.a p2() {
        return (f8.a) this.W.getValue();
    }

    private final UPnPViewModel q2() {
        return (UPnPViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void r2(List<d6.a> list) {
        p2().h(list);
        ((j) J1()).f35394b.setLoading(false);
        if (!list.isEmpty()) {
            ((j) J1()).f35395c.setVisibility(0);
            ((j) J1()).f35394b.setVisibility(8);
            return;
        }
        ((j) J1()).f35395c.setVisibility(8);
        ((j) J1()).f35394b.setVisibility(0);
    }

    private final void s2() {
        setTitle(c.e.mp_wl_port_map_table_title);
        ((j) J1()).f35395c.setAdapter(p2());
        ((j) J1()).f35395c.setLayoutManager(new LinearLayoutManager(this));
    }

    private final void t2() {
        q2().p();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        s2();
        n2();
        t2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m2 */
    public j t1(@Nullable Bundle bundle) {
        j c10 = j.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
