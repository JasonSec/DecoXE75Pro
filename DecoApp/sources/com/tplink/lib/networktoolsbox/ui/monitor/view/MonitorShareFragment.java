package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.ToolkitAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ec.a;
import gm.l;
import ic.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/u1;", "Lkotlin/d1;", "U0", "d1", "f1", "Z0", "Y0", "T0", "W0", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "type", "V0", "e1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "R0", "G0", "onResume", "Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "f", "Lkotlin/p;", "S0", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/MonitorViewModel;", "mViewModel", "<init>", "()V", "g", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MonitorShareFragment extends BaseFragment<u1> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f54435g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static c f54436h;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54437f = r.a(new MonitorShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final MonitorShareFragment a() {
            return new MonitorShareFragment();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54438a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f54438a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorShareFragment.b.<clinit>():void");
        }
    }

    public static final /* synthetic */ u1 N0(MonitorShareFragment monitorShareFragment) {
        return (u1) monitorShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final MonitorViewModel S0() {
        return (MonitorViewModel) this.f54437f.getValue();
    }

    /* access modifiers changed from: private */
    public final void T0() {
        S0().getShowEduCard().q(Boolean.FALSE);
        TipsCardItem eduCardItem = S0().getEduCardItem();
        if (eduCardItem != null) {
            MonitorViewModel.hideCard$default(S0(), eduCardItem.getType(), false, 2, (Object) null);
        }
    }

    private final void U0() {
        ((u1) u0()).f66845c.setContentDescription(getString(c.r.tools_wifi_diagnosis_btn));
        d1();
        int i10 = 0;
        ((u1) u0()).f66863u.setVisibility((S0().isNotIndependentApp() || !S0().isVPNSupported()) ? 8 : 0);
        TPConstraintCardView tPConstraintCardView = ((u1) u0()).f66853k;
        if (!S0().isNotIndependentApp()) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        Layer layer = ((u1) u0()).f66859q;
        f0.o(layer, "mViewBinding.ratingbarLy");
        g.g(layer).r(new MonitorShareFragment$initView$1(this));
    }

    /* access modifiers changed from: private */
    public final void V0(TipsCardType tipsCardType) {
        sk.c cVar;
        String str;
        int i10 = b.f54438a[tipsCardType.ordinal()];
        if (i10 == 1) {
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.CameraDevice.PAGER_MAIN).navigation();
            cVar = sk.c.k();
            str = a.c.f66049z;
        } else if (i10 != 2) {
            if (i10 == 3) {
                com.alibaba.android.arouter.launcher.a.j().d("/wifi/Main").navigation((Activity) requireActivity(), 1000);
                cVar = sk.c.k();
                str = a.c.A;
            } else if (i10 == 4) {
                com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.VPN.PAGER_MAIN).navigation();
                cVar = sk.c.k();
                str = a.c.D;
            } else {
                return;
            }
        } else if (NetworkToolsBox.Companion.d()) {
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.SpeedTest.PAGER_MAIN).navigation((Activity) requireActivity(), 2000);
            cVar = sk.c.k();
            str = "SpeedTest";
        } else {
            return;
        }
        cVar.v(a.b.f65999e, a.C0487a.f65985u, str);
    }

    private final void W0() {
        S0().getWifiConnectAndIsDiagnosed().j(this, new n(new MonitorShareFragment$observeWifiConnectAndIsDiagnosed$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void X0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Y0() {
        TipsCardItem eduCardItem = S0().getEduCardItem();
        if (eduCardItem != null) {
            int i10 = b.f54438a[eduCardItem.getType().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3 || (i10 == 4 && !S0().isNotIndependentApp() && S0().isVPNSupported())) {
                T0();
                V0(eduCardItem.getType());
                return;
            }
            S0().hideCard(eduCardItem.getType(), false);
            S0().refreshCard();
        }
    }

    private final void Z0() {
        ((u1) u0()).f66849g.setOnClickListener(new o(this));
        ((u1) u0()).f66848f.setOnClickListener(new p(this));
        ((u1) u0()).f66847e.setOnClickListener(new q(this));
        TPConstraintCardView tPConstraintCardView = ((u1) u0()).f66847e;
        f0.o(tPConstraintCardView, "mViewBinding.eduCard");
        d h10 = g.g(tPConstraintCardView).g().r(new MonitorShareFragment$setEduCardOnClick$4(this)).h(new MonitorShareFragment$setEduCardOnClick$5(this));
        int i10 = c.r.tools_common_dismiss_label;
        String string = getString(i10);
        f0.o(string, "getString(R.string.tools_common_dismiss_label)");
        h10.q(i10, string, new MonitorShareFragment$setEduCardOnClick$6(this));
        TPConstraintCardView tPConstraintCardView2 = ((u1) u0()).f66863u;
        f0.o(tPConstraintCardView2, "mViewBinding.vpnCard");
        g.g(tPConstraintCardView2).r(new MonitorShareFragment$setEduCardOnClick$7(this));
        TPConstraintCardView tPConstraintCardView3 = ((u1) u0()).f66853k;
        f0.o(tPConstraintCardView3, "mViewBinding.guideCard");
        g.g(tPConstraintCardView3).h(new MonitorShareFragment$setEduCardOnClick$8(this));
    }

    /* access modifiers changed from: private */
    public static final void a1(MonitorShareFragment monitorShareFragment, View view) {
        if (f54436h == null) {
            f54436h = new sb.c();
        }
        if (!f54436h.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment", "setEduCardOnClick$lambda$2", new Object[]{view}))) {
            f0.p(monitorShareFragment, "this$0");
            monitorShareFragment.T0();
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(MonitorShareFragment monitorShareFragment, View view) {
        if (f54436h == null) {
            f54436h = new sb.c();
        }
        if (!f54436h.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment", "setEduCardOnClick$lambda$3", new Object[]{view}))) {
            f0.p(monitorShareFragment, "this$0");
            monitorShareFragment.Y0();
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(MonitorShareFragment monitorShareFragment, View view) {
        if (f54436h == null) {
            f54436h = new sb.c();
        }
        if (!f54436h.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/MonitorShareFragment", "setEduCardOnClick$lambda$5", new Object[]{view}))) {
            f0.p(monitorShareFragment, "this$0");
            TipsCardItem eduCardItem = monitorShareFragment.S0().getEduCardItem();
            if (eduCardItem != null) {
                Context requireContext = monitorShareFragment.requireContext();
                f0.o(requireContext, "requireContext()");
                if (g.q(requireContext)) {
                    monitorShareFragment.Y0();
                } else if (eduCardItem.getType() == TipsCardType.VPN && !monitorShareFragment.S0().isNotIndependentApp() && monitorShareFragment.S0().isVPNSupported()) {
                    monitorShareFragment.T0();
                    monitorShareFragment.V0(eduCardItem.getType());
                }
            }
        }
    }

    private final void d1() {
        Button button = ((u1) u0()).f66845c;
        f0.o(button, "mViewBinding.diagnosisBtn");
        ExtensionKt.W(button, new MonitorShareFragment$setOnClickListener$1(this, (kotlin.coroutines.c<? super MonitorShareFragment$setOnClickListener$1>) null));
        TPConstraintCardView tPConstraintCardView = ((u1) u0()).f66863u;
        f0.o(tPConstraintCardView, "mViewBinding.vpnCard");
        ExtensionKt.W(tPConstraintCardView, new MonitorShareFragment$setOnClickListener$2(this, (kotlin.coroutines.c<? super MonitorShareFragment$setOnClickListener$2>) null));
        TPConstraintCardView tPConstraintCardView2 = ((u1) u0()).f66853k;
        f0.o(tPConstraintCardView2, "mViewBinding.guideCard");
        ExtensionKt.W(tPConstraintCardView2, new MonitorShareFragment$setOnClickListener$3(this, (kotlin.coroutines.c<? super MonitorShareFragment$setOnClickListener$3>) null));
        Z0();
    }

    private final void e1() {
        GridLayoutManager gridLayoutManager;
        RecyclerView recyclerView;
        boolean G = g.G(getContext(), 0.0f, 1, (Object) null);
        ToolkitAdapter toolkitAdapter = new ToolkitAdapter(new MonitorShareFragment$setupModulesList$adapter$1(this), G);
        toolkitAdapter.g(S0().getToolkitItemList());
        ((u1) u0()).f66860r.setAdapter(toolkitAdapter);
        if (G) {
            recyclerView = ((u1) u0()).f66860r;
            gridLayoutManager = new GridLayoutManager(getContext(), 1);
        } else {
            recyclerView = ((u1) u0()).f66860r;
            gridLayoutManager = new GridLayoutManager(getContext(), 2);
        }
        recyclerView.setLayoutManager(gridLayoutManager);
    }

    private final void f1() {
        S0().getWifiName().j(this, new l(new MonitorShareFragment$subscribeToViewModel$1(this)));
        S0().getShowEduCard().j(this, new m(new MonitorShareFragment$subscribeToViewModel$2(this)));
        W0();
    }

    /* access modifiers changed from: private */
    public static final void g1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        U0();
        e1();
        f1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: R0 */
    public u1 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        u1 d10 = u1.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public void onResume() {
        super.onResume();
        S0().updateExamineHistory();
        ((u1) u0()).f66858p.setText(S0().getDiagnosisInfo().getLastDiagnosisTimeStr());
        ((u1) u0()).A.setRating(S0().getDiagnosisInfo().getWifiRating());
        ((u1) u0()).f66862t.setText(S0().getDiagnosisInfo().getWifiUpSpeed());
        ((u1) u0()).f66846d.setText(S0().getDiagnosisInfo().getWifiDownSpeed());
    }
}
