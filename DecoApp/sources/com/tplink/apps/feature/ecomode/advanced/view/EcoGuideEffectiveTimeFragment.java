package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.j;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/j;", "Lkotlin/d1;", "C1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "p", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideEffectiveTimeFragment extends Hilt_EcoGuideEffectiveTimeFragment<j> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f30334p = new a((u) null);
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f30335q = "alwaysOn";

    /* renamed from: r  reason: collision with root package name */
    private static c f30336r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30337o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuideEffectiveTimeFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideEffectiveTimeFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideEffectiveTimeFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment$a;", "", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment;", "a", "", "ALWAYS_ON", "Ljava/lang/String;", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideEffectiveTimeFragment a() {
            return new EcoGuideEffectiveTimeFragment();
        }
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel B1() {
        return (EcoModeViewModel) this.f30337o.getValue();
    }

    private final void C1() {
        ((j) N0()).f33388f.getActionLoading().setVisibility(8);
        ((j) N0()).f33388f.getEndIcon().setVisibility(0);
        ((j) N0()).f33388f.setOnClickListener(new f(this));
        ((j) N0()).f33389g.setOnClickListener(new g(this));
        ((j) N0()).f33390h.setOnClickListener(new h(this));
        ((j) N0()).f33385c.setOnClickListener(new i(this));
        if (B1().N2()) {
            ((j) N0()).f33389g.setVisibility(8);
            ((j) N0()).f33390h.setVisibility(8);
            ((j) N0()).f33385c.setVisibility(0);
        } else {
            ((j) N0()).f33389g.setVisibility(0);
            ((j) N0()).f33390h.setVisibility(0);
            ((j) N0()).f33385c.setVisibility(8);
        }
        TextView textView = ((j) N0()).f33386d;
        f0.o(textView, "viewBinding.tvEffectiveTip1");
        g.g(textView).t();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        if (r4 == null) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void D1(com.tplink.apps.feature.ecomode.advanced.view.EcoGuideEffectiveTimeFragment r3, android.view.View r4) {
        /*
            sb.c r0 = f30336r
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            f30336r = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r4
            java.lang.String r4 = "com/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment"
            java.lang.String r2 = "initView$lambda$1"
            sb.d r4 = sb.d.b(r4, r2, r0)
            sb.c r0 = f30336r
            boolean r4 = r0.b(r4)
            if (r4 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r4)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.B1()
            java.lang.String r4 = r4.z1()
            java.lang.String r0 = "always"
            if (r4 != 0) goto L_0x003f
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.B1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.P1()
        L_0x003b:
            r4.setScheduleMode(r0)
            goto L_0x0051
        L_0x003f:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.B1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r4 = r4.i1()
            if (r4 == 0) goto L_0x004e
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.getPowerMode()
            goto L_0x004f
        L_0x004e:
            r4 = 0
        L_0x004f:
            if (r4 != 0) goto L_0x003b
        L_0x0051:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r3.B1()
            r4.G0()
            t1.c r4 = r3.N0()
            j7.j r4 = (j7.j) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f33388f
            android.widget.ImageView r4 = r4.getEndIcon()
            r0 = 8
            r4.setVisibility(r0)
            t1.c r3 = r3.N0()
            j7.j r3 = (j7.j) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f33388f
            com.tplink.design.indicator.TPLoadingIndicator r3 = r3.getActionLoading()
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuideEffectiveTimeFragment.D1(com.tplink.apps.feature.ecomode.advanced.view.EcoGuideEffectiveTimeFragment, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void E1(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment, View view) {
        if (f30336r == null) {
            f30336r = new c();
        }
        if (!f30336r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoGuideEffectiveTimeFragment, "this$0");
            ecoGuideEffectiveTimeFragment.B1().P1().setBeyondScheduleMode("auto");
            ecoGuideEffectiveTimeFragment.B1().t1().n(4);
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment, View view) {
        if (f30336r == null) {
            f30336r = new c();
        }
        if (!f30336r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoGuideEffectiveTimeFragment, "this$0");
            ecoGuideEffectiveTimeFragment.B1().P1().setBeyondScheduleMode("off");
            ecoGuideEffectiveTimeFragment.B1().t1().n(4);
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment, View view) {
        if (f30336r == null) {
            f30336r = new c();
        }
        if (!f30336r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideEffectiveTimeFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoGuideEffectiveTimeFragment, "this$0");
            ecoGuideEffectiveTimeFragment.B1().t1().n(4);
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ j x1(EcoGuideEffectiveTimeFragment ecoGuideEffectiveTimeFragment) {
        return (j) ecoGuideEffectiveTimeFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j c10 = j.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        C1();
        B1().p1().j(getViewLifecycleOwner(), new e(new EcoGuideEffectiveTimeFragment$subscribeViewModel$1(this)));
    }
}
