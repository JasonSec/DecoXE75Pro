package com.tplink.apps.feature.nat.porttriggering.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b?\u0010@J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0014\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0019\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\nJ\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u0019\u0010\u0019\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u0012\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016R\u0018\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010>\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010:0:098\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/f;", "Lkotlin/d1;", "P2", "Q2", "L2", "", "res", "I2", "(Ljava/lang/Boolean;)V", "z2", "Lcom/tplink/apps/data/nat/porttriggering/model/c;", "list", "J2", "Landroid/view/View;", "view", "U2", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "bean", "H2", "success", "X2", "W2", "S2", "G2", "Landroid/os/Bundle;", "savedInstanceState", "y2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "addMenuItem", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel;", "W", "Lkotlin/p;", "F2", "()Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "X", "E2", "()Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "editViewModel", "Ld8/c;", "Y", "Ld8/c;", "enablePortRecyclerAdapter", "Z", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "selectedRemoveItem", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "b1", "Landroidx/activity/result/g;", "launcher", "<init>", "()V", "i1", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortTriggeringActivity extends Hilt_PortTriggeringActivity<f> {
    private static c V1 = null;
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final a f32916i1 = new a((u) null);
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f32917v1 = "port_item";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f32918x1 = "delete_item";

    /* renamed from: y1  reason: collision with root package name */
    public static final int f32919y1 = -3;
    @Nullable
    private MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(PortTriggeringViewModel.class), new PortTriggeringActivity$special$$inlined$viewModels$default$2(this), new PortTriggeringActivity$special$$inlined$viewModels$default$1(this), new PortTriggeringActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @NotNull
    private final p X = new ViewModelLazy(n0.d(PortTriggeringEditViewModel.class), new PortTriggeringActivity$special$$inlined$viewModels$default$5(this), new PortTriggeringActivity$special$$inlined$viewModels$default$4(this), new PortTriggeringActivity$special$$inlined$viewModels$default$6((gm.a) null, this));
    @Nullable
    private d8.c Y;
    @Nullable
    private PortTriggeringInfo Z;
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f32920b1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringActivity$a;", "", "", "DELETE_ITEM", "Ljava/lang/String;", "PORT_ITEM", "", "RESULT_OK_DELETE_ITEM", "I", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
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
            String str;
            String serviceType = ((PortTriggeringInfo) t10).getServiceType();
            String str2 = null;
            if (serviceType != null) {
                Locale locale = Locale.getDefault();
                f0.o(locale, "getDefault()");
                str = serviceType.toUpperCase(locale);
                f0.o(str, "this as java.lang.String).toUpperCase(locale)");
            } else {
                str = null;
            }
            String serviceType2 = ((PortTriggeringInfo) t11).getServiceType();
            if (serviceType2 != null) {
                Locale locale2 = Locale.getDefault();
                f0.o(locale2, "getDefault()");
                str2 = serviceType2.toUpperCase(locale2);
                f0.o(str2, "this as java.lang.String).toUpperCase(locale)");
            }
            return b.g(str, str2);
        }
    }

    public PortTriggeringActivity() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new a(this));
        f0.o(registerForActivityResult, "registerForActivityResul…tem(it) }\n        }\n    }");
        this.f32920b1 = registerForActivityResult;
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

    /* access modifiers changed from: private */
    public static final void C2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final PortTriggeringEditViewModel E2() {
        return (PortTriggeringEditViewModel) this.X.getValue();
    }

    private final PortTriggeringViewModel F2() {
        return (PortTriggeringViewModel) this.W.getValue();
    }

    /* access modifiers changed from: private */
    public final void G2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            ((f) J1()).f35326f.setVisibility(8);
            ((f) J1()).f35322b.setVisibility(0);
            ((f) J1()).f35322b.setLoading(true);
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setVisible(true);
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
            companion.b(findViewById, string, PortTriggeringActivity$handleDeletePortTriggeringInfoEvent$1.f32921a);
        }
    }

    private final void H2(PortTriggeringInfo portTriggeringInfo) {
        Boolean enable = portTriggeringInfo.getEnable();
        portTriggeringInfo.setEnable(enable != null ? Boolean.valueOf(!enable.booleanValue()) : null);
        E2().N(portTriggeringInfo);
    }

    /* access modifiers changed from: private */
    public final void I2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            ((f) J1()).f35326f.setVisibility(8);
            ((f) J1()).f35322b.setVisibility(0);
            ((f) J1()).f35322b.setLoading(true);
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setVisible(true);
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
            companion.b(findViewById, string, PortTriggeringActivity$handleGetPortTriggeringListEvent$1.f32922a);
        }
    }

    /* access modifiers changed from: private */
    public final void J2(com.tplink.apps.data.nat.porttriggering.model.c cVar) {
        if (cVar != null) {
            MenuItem menuItem = this.S;
            boolean z10 = true;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            F2().r().clear();
            ArrayList<PortTriggeringInfo> f10 = cVar.f();
            if (f10 != null && f10.size() > 1) {
                y.n0(f10, new b());
            }
            ArrayList<PortTriggeringInfo> f11 = cVar.f();
            int i10 = 0;
            if (f11 != null) {
                for (PortTriggeringInfo copy$default : f11) {
                    F2().r().add(new e8.a(PortTriggeringInfo.copy$default(copy$default, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (Object) null), false, 2, (u) null));
                }
            }
            d8.c cVar2 = this.Y;
            if (cVar2 != null) {
                cVar2.h(CollectionsKt___CollectionsKt.Q5(F2().r()));
            }
            TPBlankView tPBlankView = ((f) J1()).f35322b;
            ArrayList<PortTriggeringInfo> f12 = cVar.f();
            if (f12 != null && !f12.isEmpty()) {
                z10 = false;
            }
            tPBlankView.setVisibility(z10 ? 0 : 8);
            RecyclerView recyclerView = ((f) J1()).f35326f;
            if (F2().r().isEmpty()) {
                i10 = 8;
            }
            recyclerView.setVisibility(i10);
        }
    }

    static /* synthetic */ void K2(PortTriggeringActivity portTriggeringActivity, com.tplink.apps.data.nat.porttriggering.model.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = null;
        }
        portTriggeringActivity.J2(cVar);
    }

    private final void L2() {
        this.Y = new d8.c();
        ((f) J1()).f35326f.setAdapter(this.Y);
        d8.c cVar = this.Y;
        if (cVar != null) {
            cVar.q(new f(this));
        }
        d8.c cVar2 = this.Y;
        if (cVar2 != null) {
            cVar2.p(new g(this));
        }
        ((f) J1()).f35322b.setBlankActionClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final boolean M2(PortTriggeringActivity portTriggeringActivity, View view) {
        f0.p(portTriggeringActivity, "this$0");
        f0.o(view, "view");
        portTriggeringActivity.U2(view);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void N2(PortTriggeringActivity portTriggeringActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringActivity", "initAdapters$lambda$3", new Object[]{view}))) {
            f0.p(portTriggeringActivity, "this$0");
            Intent intent = new Intent(portTriggeringActivity, PortTriggeringEditActivity.class);
            Object tag = view.getTag();
            PortTriggeringInfo portTriggeringInfo = null;
            e8.a aVar = tag instanceof e8.a ? (e8.a) tag : null;
            if (aVar != null) {
                portTriggeringInfo = aVar.e();
            }
            intent.putExtra("port_item", portTriggeringInfo);
            portTriggeringActivity.f32920b1.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public static final void O2(PortTriggeringActivity portTriggeringActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringActivity", "initAdapters$lambda$4", new Object[]{view}))) {
            f0.p(portTriggeringActivity, "this$0");
            PortTriggeringAddSheet portTriggeringAddSheet = new PortTriggeringAddSheet();
            FragmentManager B0 = portTriggeringActivity.B0();
            f0.o(B0, "supportFragmentManager");
            portTriggeringAddSheet.show(B0, PortTriggeringAddSheet.class.getName());
        }
    }

    private final void P2() {
        F2().u();
    }

    private final void Q2() {
        String string = getString(F2().A());
        f0.o(string, "getString(viewModel.getTitleRes())");
        setTitle(string);
        TPBlankView tPBlankView = ((f) J1()).f35322b;
        String string2 = getString(c.e.mp_wl_port_triggering_list_empty_tip);
        f0.o(string2, "getString(\n             …_empty_tip,\n            )");
        tPBlankView.setBlankLabel((CharSequence) string2);
        TPBlankView tPBlankView2 = ((f) J1()).f35322b;
        String string3 = getString(c.e.mp_wl_port_forwarding_add_rule, new Object[]{string});
        f0.o(string3, "getString(\n             …   titleStr\n            )");
        tPBlankView2.setBlankActionText((CharSequence) string3);
        L2();
    }

    /* access modifiers changed from: private */
    public static final void R2(PortTriggeringActivity portTriggeringActivity, ActivityResult activityResult) {
        f0.p(portTriggeringActivity, "this$0");
        if (activityResult.c() == -3 && activityResult.b() != null) {
            Intent b10 = activityResult.b();
            PortTriggeringInfo portTriggeringInfo = null;
            Object serializableExtra = b10 != null ? b10.getSerializableExtra("delete_item") : null;
            if (serializableExtra instanceof PortTriggeringInfo) {
                portTriggeringInfo = (PortTriggeringInfo) serializableExtra;
            }
            portTriggeringActivity.Z = portTriggeringInfo;
            if (portTriggeringInfo != null) {
                portTriggeringActivity.F2().n(portTriggeringInfo);
            }
        }
    }

    private final void S2() {
        new x2.b(this, c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_port_forwarding_port_rule_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new j(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void T2(PortTriggeringActivity portTriggeringActivity, DialogInterface dialogInterface, int i10) {
        f0.p(portTriggeringActivity, "this$0");
        PortTriggeringInfo portTriggeringInfo = portTriggeringActivity.Z;
        if (portTriggeringInfo != null) {
            portTriggeringActivity.F2().n(portTriggeringInfo);
        }
        dialogInterface.dismiss();
    }

    private final void U2(View view) {
        PortTriggeringInfo e10;
        Boolean enable;
        Object tag = view.getTag();
        e8.a aVar = tag instanceof e8.a ? (e8.a) tag : null;
        boolean booleanValue = (aVar == null || (e10 = aVar.e()) == null || (enable = e10.getEnable()) == null) ? false : enable.booleanValue();
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        TPSimplePopupMenuItem[] tPSimplePopupMenuItemArr = new TPSimplePopupMenuItem[2];
        tPSimplePopupMenuItemArr[0] = new TPSimplePopupMenuItem(booleanValue ? c.k.common_turn_off : c.k.common_turn_on, 0);
        tPSimplePopupMenuItemArr[1] = new TPSimplePopupMenuItem(c.k.common_delete, 0);
        tPListPopupWindow.k(new TPSimplePopupAdapter(context2, CollectionsKt__CollectionsKt.M(tPSimplePopupMenuItemArr))).o(new i(this, view)).l(d0.f9815c).s();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: e8.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo} */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v9 */
    /* JADX WARNING: type inference failed for: r2v10 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void V2(com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringActivity r12, android.view.View r13, android.widget.AdapterView r14, android.view.View r15, int r16, long r17) {
        /*
            r0 = r12
            r1 = r16
            java.lang.String r2 = "this$0"
            kotlin.jvm.internal.f0.p(r12, r2)
            java.lang.String r2 = "$view"
            r3 = r13
            kotlin.jvm.internal.f0.p(r13, r2)
            r2 = 0
            if (r1 == 0) goto L_0x002d
            r4 = 1
            if (r1 == r4) goto L_0x0015
            goto L_0x0053
        L_0x0015:
            java.lang.Object r1 = r13.getTag()
            boolean r3 = r1 instanceof e8.a
            if (r3 == 0) goto L_0x0020
            e8.a r1 = (e8.a) r1
            goto L_0x0021
        L_0x0020:
            r1 = r2
        L_0x0021:
            if (r1 == 0) goto L_0x0027
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r2 = r1.e()
        L_0x0027:
            r0.Z = r2
            r12.S2()
            goto L_0x0053
        L_0x002d:
            java.lang.Object r1 = r13.getTag()
            boolean r3 = r1 instanceof e8.a
            if (r3 == 0) goto L_0x0038
            r2 = r1
            e8.a r2 = (e8.a) r2
        L_0x0038:
            if (r2 == 0) goto L_0x0040
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = r2.e()
            if (r1 != 0) goto L_0x0050
        L_0x0040:
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = new com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 127(0x7f, float:1.78E-43)
            r11 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L_0x0050:
            r12.H2(r1)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringActivity.V2(com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringActivity, android.view.View, android.widget.AdapterView, android.view.View, int, long):void");
    }

    private final void W2() {
        new x2.b(this).n(getString(c.e.mp_wl_port_forwarding_list_max_count_tip, new Object[]{Integer.valueOf(F2().z())})).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public final void X2(Boolean bool) {
        if (f0.g(bool, Boolean.FALSE)) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            ConstraintLayout b10 = ((f) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void z2() {
        F2().t().j(this, new b(new PortTriggeringActivity$doSubscribeViewModel$1(this)));
        F2().y().j(this, new c(new PortTriggeringActivity$doSubscribeViewModel$2(this)));
        F2().s().j(this, new d(new PortTriggeringActivity$doSubscribeViewModel$3(this)));
        E2().F().j(this, new e(new PortTriggeringActivity$doSubscribeViewModel$4(this)));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        P2();
        Q2();
        z2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        this.S = menu != null ? menu.findItem(c.g.common_add) : null;
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001d, code lost:
        r3 = r3.f();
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
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel r3 = r2.F2()
            androidx.lifecycle.LiveData r3 = r3.y()
            java.lang.Object r3 = r3.f()
            com.tplink.apps.data.nat.porttriggering.model.c r3 = (com.tplink.apps.data.nat.porttriggering.model.c) r3
            if (r3 == 0) goto L_0x0028
            java.util.ArrayList r3 = r3.f()
            if (r3 == 0) goto L_0x0028
            int r3 = r3.size()
            goto L_0x0029
        L_0x0028:
            r3 = 0
        L_0x0029:
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel r0 = r2.F2()
            int r0 = r0.z()
            if (r3 < r0) goto L_0x0037
            r2.W2()
            goto L_0x004a
        L_0x0037:
            com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringAddSheet r3 = new com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringAddSheet
            r3.<init>()
            androidx.fragment.app.FragmentManager r0 = r2.B0()
            java.lang.String r1 = "supportFragmentManager"
            kotlin.jvm.internal.f0.o(r0, r1)
            java.lang.String r1 = "PortTriggeringAddSheet"
            r3.show(r0, r1)
        L_0x004a:
            r3 = 1
            return r3
        L_0x004c:
            boolean r3 = super.onOptionsItemSelected(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y2 */
    public f t1(@Nullable Bundle bundle) {
        f c10 = f.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
