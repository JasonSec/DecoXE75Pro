package com.tplink.apps.feature.nat.portforwarding.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y7.f;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H\u0002J \u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0016R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00109\u001a\u0010\u0012\f\u0012\n 6*\u0004\u0018\u00010505048\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/f;", "Lkotlin/d1;", "N2", "O2", "H2", "", "res", "E2", "(Ljava/lang/Boolean;)V", "y2", "Lcom/tplink/apps/data/nat/portforwarding/model/c;", "list", "", "portForwardingInfoId", "F2", "Landroid/view/View;", "view", "S2", "U2", "Q2", "D2", "Landroid/os/Bundle;", "savedInstanceState", "x2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "addMenuItem", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingViewModel;", "W", "Lkotlin/p;", "C2", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/c;", "X", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/c;", "enablePortRecyclerAdapter", "Y", "disablePortRecyclerAdapter", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "Z", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "selectedRemoveItem", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "b1", "Landroidx/activity/result/g;", "launcher", "<init>", "()V", "i1", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingActivity extends Hilt_PortForwardingActivity<f> {
    private static c V1 = null;
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final a f32735i1 = new a((u) null);
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f32736v1 = "port_item";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f32737x1 = "delete_item";

    /* renamed from: y1  reason: collision with root package name */
    public static final int f32738y1 = -3;
    @Nullable
    private MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(PortForwardingViewModel.class), new PortForwardingActivity$special$$inlined$viewModels$default$2(this), new PortForwardingActivity$special$$inlined$viewModels$default$1(this), new PortForwardingActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @Nullable
    private com.tplink.apps.feature.nat.portforwarding.adapter.c X;
    @Nullable
    private com.tplink.apps.feature.nat.portforwarding.adapter.c Y;
    @Nullable
    private PortForwardingInfo Z;
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f32739b1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingActivity$a;", "", "", "DELETE_ITEM", "Ljava/lang/String;", "PORT_ITEM", "", "RESULT_OK_DELETE_ITEM", "I", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((PortForwardingInfo) t10).getServiceName(), ((PortForwardingInfo) t11).getServiceName());
        }
    }

    public PortForwardingActivity() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new f(this));
        f0.o(registerForActivityResult, "registerForActivityResul…tem(it) }\n        }\n    }");
        this.f32739b1 = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void A2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final PortForwardingViewModel C2() {
        return (PortForwardingViewModel) this.W.getValue();
    }

    /* access modifiers changed from: private */
    public final void D2(String str) {
        F2(C2().A().f(), str);
    }

    /* access modifiers changed from: private */
    public final void E2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            ((f) J1()).f35326f.setVisibility(8);
            ((f) J1()).f35325e.setVisibility(8);
            ((f) J1()).f35322b.setVisibility(0);
            ((f) J1()).f35322b.setLoading(true);
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setVisible(true ^ C2().D());
            }
            ((f) J1()).f35322b.setLoading(false);
        } else if (f0.g(bool, Boolean.FALSE)) {
            MenuItem menuItem3 = this.S;
            if (menuItem3 != null) {
                menuItem3.setVisible(false);
            }
            ((f) J1()).f35322b.setLoading(false);
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            View findViewById = findViewById(16908290);
            f0.o(findViewById, "findViewById(android.R.id.content)");
            String string = getString(c.e.mp_wl_port_forwarding_failed_to_load_page_tip);
            f0.o(string, "getString(R.string.mp_wl…_failed_to_load_page_tip)");
            companion.b(findViewById, string, PortForwardingActivity$handleGetPortForwardingListEvent$1.f32740a);
        }
    }

    private final void F2(com.tplink.apps.data.nat.portforwarding.model.c cVar, String str) {
        int i10;
        if (cVar != null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(!C2().D());
            }
            C2().t().clear();
            C2().s().clear();
            ArrayList<PortForwardingInfo> i11 = cVar.i();
            if (i11.size() > 1) {
                y.n0(i11, new b());
            }
            Iterator<T> it2 = cVar.i().iterator();
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                PortForwardingInfo portForwardingInfo = (PortForwardingInfo) it2.next();
                c8.b bVar = new c8.b(PortForwardingInfo.copy$default(portForwardingInfo, (Boolean) null, (String) null, (String) null, (EnumPortForwardingServiceType) null, (String) null, (String) null, (String) null, (String) null, (EnumPortForwardingProtocol) null, FrameMetricsAggregator.f8108u, (Object) null), false, 2, (u) null);
                if (f0.g(str, bVar.e().getPortForwardingId())) {
                    bVar.g(true);
                }
                (f0.g(portForwardingInfo.getEnable(), Boolean.TRUE) ? C2().t() : C2().s()).add(bVar);
            }
            com.tplink.apps.feature.nat.portforwarding.adapter.c cVar2 = this.X;
            if (cVar2 != null) {
                cVar2.h(CollectionsKt___CollectionsKt.Q5(C2().t()));
            }
            com.tplink.apps.feature.nat.portforwarding.adapter.c cVar3 = this.Y;
            if (cVar3 != null) {
                cVar3.h(CollectionsKt___CollectionsKt.Q5(C2().s()));
            }
            ((f) J1()).f35322b.setVisibility(cVar.i().isEmpty() ? 0 : 8);
            ((f) J1()).f35326f.setVisibility(C2().t().isEmpty() ? 8 : 0);
            RecyclerView recyclerView = ((f) J1()).f35325e;
            if (C2().s().isEmpty()) {
                i10 = 8;
            }
            recyclerView.setVisibility(i10);
        }
    }

    static /* synthetic */ void G2(PortForwardingActivity portForwardingActivity, com.tplink.apps.data.nat.portforwarding.model.c cVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        portForwardingActivity.F2(cVar, str);
    }

    private final void H2() {
        this.Y = new com.tplink.apps.feature.nat.portforwarding.adapter.c();
        this.X = new com.tplink.apps.feature.nat.portforwarding.adapter.c();
        ((f) J1()).f35325e.setAdapter(this.Y);
        ((f) J1()).f35326f.setAdapter(this.X);
        com.tplink.apps.feature.nat.portforwarding.adapter.c cVar = this.X;
        if (cVar != null) {
            cVar.q(new g(this));
        }
        com.tplink.apps.feature.nat.portforwarding.adapter.c cVar2 = this.X;
        if (cVar2 != null) {
            cVar2.p(new h(this));
        }
        com.tplink.apps.feature.nat.portforwarding.adapter.c cVar3 = this.Y;
        if (cVar3 != null) {
            cVar3.q(new i(this));
        }
        com.tplink.apps.feature.nat.portforwarding.adapter.c cVar4 = this.Y;
        if (cVar4 != null) {
            cVar4.p(new j(this));
        }
        if (!C2().D()) {
            ((f) J1()).f35322b.setBlankActionClickListener(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final boolean I2(PortForwardingActivity portForwardingActivity, View view) {
        f0.p(portForwardingActivity, "this$0");
        if (portForwardingActivity.C2().D()) {
            return false;
        }
        f0.o(view, "view");
        portForwardingActivity.S2(view);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void J2(PortForwardingActivity portForwardingActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingActivity", "initAdapters$lambda$3", new Object[]{view}))) {
            f0.p(portForwardingActivity, "this$0");
            Intent intent = new Intent(portForwardingActivity, PortForwardingEditActivity.class);
            Object tag = view.getTag();
            PortForwardingInfo portForwardingInfo = null;
            c8.b bVar = tag instanceof c8.b ? (c8.b) tag : null;
            if (bVar != null) {
                portForwardingInfo = bVar.e();
            }
            intent.putExtra("port_item", portForwardingInfo);
            portForwardingActivity.f32739b1.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean K2(PortForwardingActivity portForwardingActivity, View view) {
        f0.p(portForwardingActivity, "this$0");
        if (portForwardingActivity.C2().D()) {
            return false;
        }
        f0.o(view, "view");
        portForwardingActivity.S2(view);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void L2(PortForwardingActivity portForwardingActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingActivity", "initAdapters$lambda$5", new Object[]{view}))) {
            f0.p(portForwardingActivity, "this$0");
            Intent intent = new Intent(portForwardingActivity, PortForwardingEditActivity.class);
            Object tag = view.getTag();
            PortForwardingInfo portForwardingInfo = null;
            c8.b bVar = tag instanceof c8.b ? (c8.b) tag : null;
            if (bVar != null) {
                portForwardingInfo = bVar.e();
            }
            intent.putExtra("port_item", portForwardingInfo);
            portForwardingActivity.f32739b1.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final void M2(PortForwardingActivity portForwardingActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingActivity", "initAdapters$lambda$6", new Object[]{view}))) {
            f0.p(portForwardingActivity, "this$0");
            if (!portForwardingActivity.C2().D()) {
                PortForwardingAddSheet portForwardingAddSheet = new PortForwardingAddSheet();
                FragmentManager B0 = portForwardingActivity.B0();
                f0.o(B0, "supportFragmentManager");
                portForwardingAddSheet.show(B0, PortForwardingAddSheet.class.getName());
            }
        }
    }

    private final void N2() {
        C2().w();
    }

    private final void O2() {
        String string = getString(C2().C());
        f0.o(string, "getString(viewModel.getTitleRes())");
        setTitle(string);
        TPBlankView tPBlankView = ((f) J1()).f35322b;
        int i10 = c.e.mp_wl_port_forwarding_list_empty_tip;
        String string2 = getString(i10, new Object[]{string});
        f0.o(string2, "getString(\n             …   titleStr\n            )");
        tPBlankView.setBlankLabel((CharSequence) string2);
        if (!C2().D()) {
            TPBlankView tPBlankView2 = ((f) J1()).f35322b;
            String string3 = getString(c.e.mp_wl_port_forwarding_add_rule, new Object[]{string});
            f0.o(string3, "getString(\n             …itleStr\n                )");
            tPBlankView2.setBlankActionText((CharSequence) string3);
        } else {
            TPBlankView tPBlankView3 = ((f) J1()).f35322b;
            tPBlankView3.setBlankLabel((CharSequence) getString(i10, new Object[]{string}) + getString(c.e.mp_wl_port_forwarding_read_only_note));
        }
        H2();
    }

    /* access modifiers changed from: private */
    public static final void P2(PortForwardingActivity portForwardingActivity, ActivityResult activityResult) {
        f0.p(portForwardingActivity, "this$0");
        if (activityResult.c() == -3 && activityResult.b() != null) {
            Intent b10 = activityResult.b();
            PortForwardingInfo portForwardingInfo = null;
            Object serializableExtra = b10 != null ? b10.getSerializableExtra("delete_item") : null;
            if (serializableExtra instanceof PortForwardingInfo) {
                portForwardingInfo = (PortForwardingInfo) serializableExtra;
            }
            portForwardingActivity.Z = portForwardingInfo;
            if (portForwardingInfo != null) {
                portForwardingActivity.C2().n(portForwardingInfo);
            }
        }
    }

    private final void Q2() {
        new x2.b(this).m(c.e.mp_wl_port_forwarding_port_rule_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new e(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void R2(PortForwardingActivity portForwardingActivity, DialogInterface dialogInterface, int i10) {
        f0.p(portForwardingActivity, "this$0");
        PortForwardingInfo portForwardingInfo = portForwardingActivity.Z;
        if (portForwardingInfo != null) {
            portForwardingActivity.C2().n(portForwardingInfo);
        }
        dialogInterface.dismiss();
    }

    private final void S2(View view) {
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        tPListPopupWindow.k(new TPSimplePopupAdapter(context2, u.l(new TPSimplePopupMenuItem(c.k.common_delete, 0)))).o(new b(this, view)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void T2(PortForwardingActivity portForwardingActivity, View view, AdapterView adapterView, View view2, int i10, long j10) {
        f0.p(portForwardingActivity, "this$0");
        f0.p(view, "$view");
        if (i10 == 0) {
            Object tag = view.getTag();
            PortForwardingInfo portForwardingInfo = null;
            c8.b bVar = tag instanceof c8.b ? (c8.b) tag : null;
            if (bVar != null) {
                portForwardingInfo = bVar.e();
            }
            portForwardingActivity.Z = portForwardingInfo;
            portForwardingActivity.Q2();
        }
    }

    private final void U2() {
        new x2.b(this).n(getString(c.e.mp_wl_port_forwarding_list_max_count_tip, new Object[]{Integer.valueOf(C2().B())})).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private final void y2() {
        C2().v().j(this, new a(new PortForwardingActivity$doSubscribeViewModel$1(this)));
        C2().A().j(this, new c(new PortForwardingActivity$doSubscribeViewModel$2(this)));
        C2().u().j(this, new d(new PortForwardingActivity$doSubscribeViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        N2();
        O2();
        y2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        MenuItem findItem = menu != null ? menu.findItem(c.g.common_add) : null;
        this.S = findItem;
        if (findItem != null) {
            findItem.setVisible(!C2().D());
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001d, code lost:
        r3 = r3.i();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onOptionsItemSelected(@org.jetbrains.annotations.NotNull android.view.MenuItem r3) {
        /*
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.f0.p(r3, r0)
            int r0 = r3.getItemId()
            int r1 = com.tplink.apps.design.c.g.common_add
            if (r0 != r1) goto L_0x004c
            com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel r3 = r2.C2()
            androidx.lifecycle.LiveData r3 = r3.A()
            java.lang.Object r3 = r3.f()
            com.tplink.apps.data.nat.portforwarding.model.c r3 = (com.tplink.apps.data.nat.portforwarding.model.c) r3
            if (r3 == 0) goto L_0x0028
            java.util.ArrayList r3 = r3.i()
            if (r3 == 0) goto L_0x0028
            int r3 = r3.size()
            goto L_0x0029
        L_0x0028:
            r3 = 0
        L_0x0029:
            com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel r0 = r2.C2()
            int r0 = r0.B()
            if (r3 < r0) goto L_0x0037
            r2.U2()
            goto L_0x004a
        L_0x0037:
            com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet r3 = new com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet
            r3.<init>()
            androidx.fragment.app.FragmentManager r0 = r2.B0()
            java.lang.String r1 = "supportFragmentManager"
            kotlin.jvm.internal.f0.o(r0, r1)
            java.lang.String r1 = "PortForwardingAddSheet"
            r3.show(r0, r1)
        L_0x004a:
            r3 = 1
            return r3
        L_0x004c:
            boolean r3 = super.onOptionsItemSelected(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.view.PortForwardingActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x2 */
    public f t1(@Nullable Bundle bundle) {
        f c10 = f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
