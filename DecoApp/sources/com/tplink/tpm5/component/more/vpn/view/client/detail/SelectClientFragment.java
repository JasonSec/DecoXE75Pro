package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.SelectClientAdapter;
import com.tplink.tpm5.component.more.vpn.bean.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.js;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u0018j\b\u0012\u0004\u0012\u00020\u001e`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006#"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/detail/SelectClientFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/js;", "Lkotlin/d1;", "C3", "E3", "G3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "z3", "q3", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "V1", "Lkotlin/p;", "B3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/SelectClientAdapter;", "b2", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/SelectClientAdapter;", "clientAdapter", "Ljava/util/ArrayList;", "Lcom/tplink/tpm5/component/more/vpn/bean/a;", "Lkotlin/collections/ArrayList;", "i2", "Ljava/util/ArrayList;", "unselectedClientList", "", "v2", "addClientList", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectClientFragment extends BaseMvvmModalSheet<js> {

    /* renamed from: w2  reason: collision with root package name */
    private static c f69623w2;
    @NotNull
    private final p V1 = r.a(new SelectClientFragment$viewModel$2(this));
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public SelectClientAdapter f69624b2;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public final ArrayList<a> f69625i2 = new ArrayList<>();
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private final ArrayList<String> f69626v2 = new ArrayList<>();

    /* access modifiers changed from: private */
    public static final void A3(SelectClientFragment selectClientFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(selectClientFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        selectClientFragment.B3().L(new VPNClientInfoBean((Boolean) null, (Boolean) null, (ServerSettingBean) null, new ClientAccessBean("list", (List<String>) null, selectClientFragment.f69626v2, (List<String>) null), 7, (u) null), selectClientFragment.getActivity() != null && (selectClientFragment.getActivity() instanceof VPNClientActivity));
        selectClientFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public final VPNClientViewModel B3() {
        return (VPNClientViewModel) this.V1.getValue();
    }

    private final void C3() {
        SelectClientAdapter selectClientAdapter = new SelectClientAdapter(this.f69625i2);
        this.f69624b2 = selectClientAdapter;
        selectClientAdapter.h(new h(this));
        SelectClientAdapter selectClientAdapter2 = this.f69624b2;
        SelectClientAdapter selectClientAdapter3 = null;
        if (selectClientAdapter2 == null) {
            f0.S("clientAdapter");
            selectClientAdapter2 = null;
        }
        selectClientAdapter2.setHasStableIds(true);
        ((js) Y2()).f83056c.setItemAnimator((RecyclerView.ItemAnimator) null);
        RecyclerView recyclerView = ((js) Y2()).f83056c;
        SelectClientAdapter selectClientAdapter4 = this.f69624b2;
        if (selectClientAdapter4 == null) {
            f0.S("clientAdapter");
        } else {
            selectClientAdapter3 = selectClientAdapter4;
        }
        recyclerView.setAdapter(selectClientAdapter3);
    }

    /* access modifiers changed from: private */
    public static final void D3(SelectClientFragment selectClientFragment, View view) {
        Boolean bool;
        if (f69623w2 == null) {
            f69623w2 = new c();
        }
        if (!f69623w2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/detail/SelectClientFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(selectClientFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.ClientInfoBean");
            a aVar = (a) tag;
            aVar.m(!aVar.k());
            SelectClientAdapter selectClientAdapter = selectClientFragment.f69624b2;
            if (selectClientAdapter == null) {
                f0.S("clientAdapter");
                selectClientAdapter = null;
            }
            selectClientAdapter.notifyDataSetChanged();
            if (aVar.k()) {
                selectClientFragment.f69626v2.add(aVar.h());
            } else {
                selectClientFragment.f69626v2.remove(aVar.h());
            }
            if (selectClientFragment.f69626v2.isEmpty()) {
                selectClientFragment.o2(Integer.valueOf(R.string.common_add));
                bool = Boolean.FALSE;
            } else {
                selectClientFragment.n2(selectClientFragment.getString(R.string.block_list_add, String.valueOf(selectClientFragment.f69626v2.size())));
                bool = Boolean.TRUE;
            }
            selectClientFragment.h2(bool);
            ((js) selectClientFragment.Y2()).f83056c.announceForAccessibility(selectClientFragment.getString(R.string.ada_vpn_client_selected, Integer.valueOf(selectClientFragment.f69626v2.size())));
        }
    }

    private final void E3() {
        B3().k0().j(getViewLifecycleOwner(), new g(new SelectClientFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void F3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void G3() {
        if (this.f69625i2.isEmpty()) {
            ((js) Y2()).f83055b.setVisibility(0);
            ((js) Y2()).f83056c.setVisibility(8);
            return;
        }
        ((js) Y2()).f83055b.setVisibility(8);
        ((js) Y2()).f83056c.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.parent_control_select_device_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_add));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_select_device));
        V1(new f(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        C3();
        E3();
        B3().Y0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z3 */
    public js G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        js a10 = js.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
