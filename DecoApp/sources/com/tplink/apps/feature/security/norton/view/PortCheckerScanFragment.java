package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.security.norton.adapter.u;
import com.tplink.apps.feature.security.norton.bean.PortItemViewType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import gm.a;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.e;
import q8.j;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerScanFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lq8/j;", "Lkotlin/d1;", "G1", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E1", "l1", "", "m", "onDestroy", "Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "j", "Lkotlin/p;", "F1", "()Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "viewModel", "Lcom/tplink/apps/feature/security/norton/adapter/u;", "k", "Lcom/tplink/apps/feature/security/norton/adapter/u;", "adapter", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerScanFragment extends BaseMvvmFragment<j> {

    /* renamed from: l  reason: collision with root package name */
    private static c f39818l;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f39819j = FragmentViewModelLazyKt.h(this, n0.d(PortCheckerViewModel.class), new PortCheckerScanFragment$special$$inlined$activityViewModels$default$1(this), new PortCheckerScanFragment$special$$inlined$activityViewModels$default$2((a) null, this), new PortCheckerScanFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public u f39820k;

    public static final /* synthetic */ j C1(PortCheckerScanFragment portCheckerScanFragment) {
        return (j) portCheckerScanFragment.N0();
    }

    /* access modifiers changed from: private */
    public final PortCheckerViewModel F1() {
        return (PortCheckerViewModel) this.f39819j.getValue();
    }

    private final void G1() {
        String str;
        TextView textView;
        e eVar;
        j1(((j) N0()).f51733n.f22378b);
        ((j) N0()).f51733n.f22378b.setTitle(c.g.mp_hs_security_norton_scanning);
        ((j) N0()).f51733n.f22378b.setNavigationOnClickListener(new y0(this));
        ((j) N0()).f51722c.setVisibility(8);
        this.f39820k = new u();
        ((j) N0()).f51729j.setAdapter(this.f39820k);
        ((j) N0()).f51731l.setText(F1().getTargetHost());
        ((j) N0()).f51724e.setText(String.valueOf(F1().V().g().size()));
        Collection f10 = F1().getOpenPortInfoList().f();
        if (f10 == null || f10.isEmpty()) {
            ((j) N0()).f51728i.setVisibility(8);
            ((j) N0()).f51723d.setVisibility(0);
        } else {
            ((j) N0()).f51728i.setVisibility(0);
            ((j) N0()).f51723d.setVisibility(8);
            u uVar = this.f39820k;
            if (uVar != null) {
                ArrayList<e> f11 = F1().getOpenPortInfoList().f();
                f0.m(f11);
                uVar.e(f11);
            }
            ArrayList f12 = F1().getOpenPortInfoList().f();
            Integer num = null;
            if (((f12 == null || (eVar = (e) f12.get(0)) == null) ? null : eVar.h()) == PortItemViewType.FOOTER) {
                textView = ((j) N0()).f51724e;
                ArrayList f13 = F1().getOpenPortInfoList().f();
                str = String.valueOf((f13 != null ? f13.size() : 1) - 1);
            } else {
                textView = ((j) N0()).f51724e;
                ArrayList f14 = F1().getOpenPortInfoList().f();
                if (f14 != null) {
                    num = Integer.valueOf(f14.size());
                }
                str = String.valueOf(num);
            }
            textView.setText(str);
        }
        ((j) N0()).f51734o.setOnClickListener(new c1(this));
    }

    /* access modifiers changed from: private */
    public static final void H1(PortCheckerScanFragment portCheckerScanFragment, View view) {
        if (f39818l == null) {
            f39818l = new sb.c();
        }
        if (!f39818l.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerScanFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(portCheckerScanFragment, "this$0");
            if (f0.g(portCheckerScanFragment.F1().S().f(), Boolean.TRUE)) {
                portCheckerScanFragment.J1();
            } else {
                f.a(portCheckerScanFragment).s0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(PortCheckerScanFragment portCheckerScanFragment, View view) {
        if (f39818l == null) {
            f39818l = new sb.c();
        }
        if (!f39818l.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerScanFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(portCheckerScanFragment, "this$0");
            String targetHost = portCheckerScanFragment.F1().getTargetHost();
            if (targetHost != null) {
                portCheckerScanFragment.F1().D(targetHost);
                f.a(portCheckerScanFragment).s0();
            }
        }
    }

    private final void J1() {
        Context context = getContext();
        if (context != null) {
            b bVar = new b(context);
            bVar.J(c.g.mp_hs_security_norton_stop_scan_and_exit);
            bVar.m(c.g.mp_hs_security_norton_scan_not_finish);
            bVar.B(c.g.mp_hs_security_norton_stop_scan, new d1(this, context));
            bVar.s(getString(c.k.common_cancel), new e1());
            bVar.O();
        }
    }

    /* access modifiers changed from: private */
    public static final void K1(PortCheckerScanFragment portCheckerScanFragment, Context context, DialogInterface dialogInterface, int i10) {
        f0.p(portCheckerScanFragment, "this$0");
        f0.p(context, "$it");
        portCheckerScanFragment.F1().B0(context);
        dialogInterface.dismiss();
        f.a(portCheckerScanFragment).s0();
    }

    /* access modifiers changed from: private */
    public static final void L1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j d10 = j.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        G1();
        SingleLiveEvent<Integer> P = F1().P();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        P.j(viewLifecycleOwner, new f1(new PortCheckerScanFragment$subscribeViewModel$1(this)));
        F1().W().j(this, new g1(new PortCheckerScanFragment$subscribeViewModel$2(this)));
        F1().X().j(this, new h1(new PortCheckerScanFragment$subscribeViewModel$3(this)));
        F1().Y().j(this, new i1(new PortCheckerScanFragment$subscribeViewModel$4(this)));
        F1().M().j(this, new j1(new PortCheckerScanFragment$subscribeViewModel$5(this)));
        F1().getScanProgress().j(this, new k1(new PortCheckerScanFragment$subscribeViewModel$6(this)));
        F1().S().j(this, new z0(new PortCheckerScanFragment$subscribeViewModel$7(this)));
        F1().getOpenPortInfoList().j(this, new a1(new PortCheckerScanFragment$subscribeViewModel$8(this)));
        SingleLiveEvent<String> Z = F1().Z();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        Z.j(viewLifecycleOwner2, new b1(new PortCheckerScanFragment$subscribeViewModel$9(this)));
    }

    public boolean m() {
        if (f0.g(F1().S().f(), Boolean.TRUE)) {
            J1();
            return true;
        }
        f.a(this).s0();
        return true;
    }

    public void onDestroy() {
        Context context = getContext();
        if (context != null) {
            F1().B0(context);
        }
        super.onDestroy();
    }
}
