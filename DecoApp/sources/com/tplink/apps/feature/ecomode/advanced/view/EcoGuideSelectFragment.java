package com.tplink.apps.feature.ecomode.advanced.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import j7.e0;
import j7.m;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@AndroidEntryPoint
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/m;", "Lkotlin/d1;", "B1", "A1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "y1", "l1", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "z1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lj7/e0;", "p", "Lj7/e0;", "smartBinding", "q", "standbyBinding", "r", "customBinding", "<init>", "()V", "s", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuideSelectFragment extends Hilt_EcoGuideSelectFragment<m> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f30390s = new a((u) null);

    /* renamed from: t  reason: collision with root package name */
    public static final int f30391t = 3;

    /* renamed from: u  reason: collision with root package name */
    private static c f30392u;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30393o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuideSelectFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuideSelectFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuideSelectFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public e0 f30394p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public e0 f30395q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public e0 f30396r;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment$a;", "", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment;", "a", "", "TYPE_NUM", "I", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuideSelectFragment a() {
            return new EcoGuideSelectFragment();
        }
    }

    private final void A1() {
        TPConstraintCardView tPConstraintCardView;
        d g10;
        d r10;
        TPConstraintCardView tPConstraintCardView2;
        d g11;
        d r11;
        TPConstraintCardView tPConstraintCardView3;
        d g12;
        d r12;
        e0 e0Var = this.f30394p;
        if (!(e0Var == null || (tPConstraintCardView3 = e0Var.f33312b) == null || (g12 = g.g(tPConstraintCardView3)) == null || (r12 = g12.r(new EcoGuideSelectFragment$initAccessibility$1(this))) == null)) {
            r12.g();
        }
        e0 e0Var2 = this.f30395q;
        if (!(e0Var2 == null || (tPConstraintCardView2 = e0Var2.f33312b) == null || (g11 = g.g(tPConstraintCardView2)) == null || (r11 = g11.r(new EcoGuideSelectFragment$initAccessibility$2(this))) == null)) {
            r11.g();
        }
        e0 e0Var3 = this.f30396r;
        if (e0Var3 != null && (tPConstraintCardView = e0Var3.f33312b) != null && (g10 = g.g(tPConstraintCardView)) != null && (r10 = g10.r(new EcoGuideSelectFragment$initAccessibility$3(this))) != null) {
            r10.g();
        }
    }

    private final void B1() {
        TPConstraintCardView tPConstraintCardView;
        TPConstraintCardView tPConstraintCardView2;
        TPConstraintCardView tPConstraintCardView3;
        TPSingleLineItemView tPSingleLineItemView;
        TPSingleLineItemView tPSingleLineItemView2;
        TPSingleLineItemView tPSingleLineItemView3;
        ((m) N0()).f33445f.setText(getString(c.h.mp_ad_eco_mode_3_mode_available, 3));
        this.f30394p = ((m) N0()).f33442c;
        this.f30395q = ((m) N0()).f33443d;
        this.f30396r = ((m) N0()).f33441b;
        e0 e0Var = this.f30394p;
        if (!(e0Var == null || (tPSingleLineItemView3 = e0Var.f33314d) == null)) {
            tPSingleLineItemView3.setTitleText(c.h.mp_ad_eco_mode_smart);
        }
        e0 e0Var2 = this.f30395q;
        if (!(e0Var2 == null || (tPSingleLineItemView2 = e0Var2.f33314d) == null)) {
            tPSingleLineItemView2.setTitleText(c.h.mp_ad_eco_mode_standby);
        }
        e0 e0Var3 = this.f30396r;
        if (!(e0Var3 == null || (tPSingleLineItemView = e0Var3.f33314d) == null)) {
            tPSingleLineItemView.setTitleText(c.h.mp_ad_eco_mode_custom);
        }
        e0 e0Var4 = this.f30394p;
        TextView textView = null;
        TextView textView2 = e0Var4 != null ? e0Var4.f33313c : null;
        if (textView2 != null) {
            textView2.setText(getString(c.h.mp_ad_eco_mode_smart_tips));
        }
        e0 e0Var5 = this.f30395q;
        TextView textView3 = e0Var5 != null ? e0Var5.f33313c : null;
        if (textView3 != null) {
            textView3.setText(getString(c.h.mp_ad_eco_mode_standby_tip));
        }
        e0 e0Var6 = this.f30396r;
        if (e0Var6 != null) {
            textView = e0Var6.f33313c;
        }
        if (textView != null) {
            textView.setText(getString(c.h.mp_ad_eco_mode_custom_tips));
        }
        e0 e0Var7 = this.f30394p;
        if (!(e0Var7 == null || (tPConstraintCardView3 = e0Var7.f33312b) == null)) {
            tPConstraintCardView3.setOnClickListener(new d2(this));
        }
        e0 e0Var8 = this.f30395q;
        if (!(e0Var8 == null || (tPConstraintCardView2 = e0Var8.f33312b) == null)) {
            tPConstraintCardView2.setOnClickListener(new e2(this));
        }
        e0 e0Var9 = this.f30396r;
        if (!(e0Var9 == null || (tPConstraintCardView = e0Var9.f33312b) == null)) {
            tPConstraintCardView.setOnClickListener(new f2(this));
        }
        A1();
    }

    /* access modifiers changed from: private */
    public static final void C1(EcoGuideSelectFragment ecoGuideSelectFragment, View view) {
        if (f30392u == null) {
            f30392u = new sb.c();
        }
        if (!f30392u.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ecoGuideSelectFragment, "this$0");
            ecoGuideSelectFragment.z1().N3("auto");
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(EcoGuideSelectFragment ecoGuideSelectFragment, View view) {
        if (f30392u == null) {
            f30392u = new sb.c();
        }
        if (!f30392u.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(ecoGuideSelectFragment, "this$0");
            ecoGuideSelectFragment.z1().N3("standby");
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(EcoGuideSelectFragment ecoGuideSelectFragment, View view) {
        if (f30392u == null) {
            f30392u = new sb.c();
        }
        if (!f30392u.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuideSelectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoGuideSelectFragment, "this$0");
            ecoGuideSelectFragment.z1().N3("custom");
        }
    }

    private final EcoModeViewModel z1() {
        return (EcoModeViewModel) this.f30393o.getValue();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        B1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m c10 = m.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
