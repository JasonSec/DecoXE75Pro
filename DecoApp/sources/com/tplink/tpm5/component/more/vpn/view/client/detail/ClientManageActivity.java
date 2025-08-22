package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.ClientManagerAdapter;
import com.tplink.tpm5.component.more.vpn.bean.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.i1;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001fj\b\u0012\u0004\u0012\u00020\u0007` 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/ClientManageActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/i1;", "Lkotlin/d1;", "p2", "u2", "w2", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "device", "r2", "Landroid/os/Bundle;", "savedInstanceState", "n2", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "e2", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "M", "Lkotlin/p;", "o2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientManagerAdapter;", "P", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ClientManagerAdapter;", "clientAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Q", "Ljava/util/ArrayList;", "selectedClientList", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientManageActivity extends BaseMvvmActivity<i1> {
    @NotNull
    private final p M = r.a(new ClientManageActivity$viewModel$2(this));
    private ClientManagerAdapter P;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<a> Q = new ArrayList<>();

    /* access modifiers changed from: private */
    public final VPNClientViewModel o2() {
        return (VPNClientViewModel) this.M.getValue();
    }

    private final void p2() {
        setTitle(R.string.vpn_client_client_list);
        ClientManagerAdapter clientManagerAdapter = new ClientManagerAdapter(this.Q);
        this.P = clientManagerAdapter;
        clientManagerAdapter.j(new e(this));
        RecyclerView recyclerView = ((i1) J1()).f82546d;
        ClientManagerAdapter clientManagerAdapter2 = this.P;
        if (clientManagerAdapter2 == null) {
            f0.S("clientAdapter");
            clientManagerAdapter2 = null;
        }
        recyclerView.setAdapter(clientManagerAdapter2);
        TPBlankView tPBlankView = ((i1) J1()).f82547e;
        String string = getString(R.string.accessibility_no_client);
        f0.o(string, "getString(R.string.accessibility_no_client)");
        tPBlankView.setBlankImageContentDescription(string);
    }

    /* access modifiers changed from: private */
    public static final boolean q2(ClientManageActivity clientManageActivity, View view) {
        f0.p(clientManageActivity, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.ClientInfoBean");
        clientManageActivity.r2((a) tag);
        return true;
    }

    private final void r2(a aVar) {
        b bVar = new b(this);
        bVar.m(R.string.common_delete);
        bVar.B(R.string.common_ok, new c(this, aVar));
        bVar.s(getString(R.string.common_cancel), new d());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void s2(ClientManageActivity clientManageActivity, a aVar, DialogInterface dialogInterface, int i10) {
        f0.p(clientManageActivity, "this$0");
        f0.p(aVar, "$device");
        clientManageActivity.Q.remove(aVar);
        clientManageActivity.w2();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar.h());
        clientManageActivity.o2().J0(new VPNClientInfoBean((Boolean) null, (Boolean) null, (ServerSettingBean) null, new ClientAccessBean("list", (List<String>) null, (List<String>) null, arrayList), 7, (u) null));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void t2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void u2() {
        o2().k0().j(this, new b(new ClientManageActivity$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void v2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void w2() {
        ClientManagerAdapter clientManagerAdapter = this.P;
        ClientManagerAdapter clientManagerAdapter2 = null;
        if (clientManagerAdapter == null) {
            f0.S("clientAdapter");
            clientManagerAdapter = null;
        }
        if (clientManagerAdapter.getItemCount() == 0) {
            ((i1) J1()).f82547e.setVisibility(0);
            ((i1) J1()).f82545c.setVisibility(8);
        } else {
            ((i1) J1()).f82547e.setVisibility(8);
            ((i1) J1()).f82545c.setVisibility(0);
        }
        ClientManagerAdapter clientManagerAdapter3 = this.P;
        if (clientManagerAdapter3 == null) {
            f0.S("clientAdapter");
        } else {
            clientManagerAdapter2 = clientManagerAdapter3;
        }
        clientManagerAdapter2.notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        p2();
        u2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: n2 */
    public i1 t1(@Nullable Bundle bundle) {
        i1 c10 = i1.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        f0.p(menu, "menu");
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == R.id.common_add) {
            SelectClientFragment selectClientFragment = new SelectClientFragment();
            FragmentManager B0 = B0();
            f0.o(B0, "supportFragmentManager");
            selectClientFragment.show(B0, SelectClientFragment.class.getName());
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
