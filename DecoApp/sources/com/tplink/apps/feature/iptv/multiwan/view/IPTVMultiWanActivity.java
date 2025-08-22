package com.tplink.apps.feature.iptv.multiwan.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lt7/a;", "Lkotlin/d1;", "o2", "Landroid/os/Bundle;", "savedInstanceState", "m2", "e2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "saveMenuItem", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "W", "Lkotlin/p;", "n2", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "<init>", "()V", "X", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVMultiWanActivity extends Hilt_IPTVMultiWanActivity<t7.a> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "page_mode_full";
    @NotNull
    public static final String Z = "page_mode_modal";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final String f31722b1 = "page_mode";
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(IPTVMultiWanParamViewModel.class), new IPTVMultiWanActivity$special$$inlined$viewModels$default$2(this), new IPTVMultiWanActivity$special$$inlined$viewModels$default$1(this), new IPTVMultiWanActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanActivity$a;", "", "", "PAGE_MODE", "Ljava/lang/String;", "PAGE_MODE_FULL", "PAGE_MODE_MODAL", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final IPTVMultiWanParamViewModel n2() {
        return (IPTVMultiWanParamViewModel) this.W.getValue();
    }

    private final void o2() {
        setTitle(c.C0298c.mp_wl_common_iptv);
        String simpleName = IPTVMultiWanFragment.class.getSimpleName();
        f0 u10 = B0().u();
        kotlin.jvm.internal.f0.o(u10, "supportFragmentManager.beginTransaction()");
        Fragment s02 = B0().s0(simpleName);
        if (s02 == null || !s02.isAdded()) {
            u10.g(c.a.iptv_container, IPTVMultiWanFragment.f31728x.a(Y), "IPTVMultiWanFragment");
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: private */
    public static final void p2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
        n2().h().j(this, new j(new IPTVMultiWanActivity$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m2 */
    public t7.a t1(@Nullable Bundle bundle) {
        t7.a c10 = t7.a.c(getLayoutInflater());
        kotlin.jvm.internal.f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu != null ? menu.findItem(c.g.common_save) : null;
        this.S = findItem;
        if (findItem != null) {
            findItem.setShowAsAction(2);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        kotlin.jvm.internal.f0.p(menuItem, "item");
        if (!kotlin.jvm.internal.f0.g(menuItem, this.S)) {
            return super.onOptionsItemSelected(menuItem);
        }
        n2().m();
        return true;
    }
}
