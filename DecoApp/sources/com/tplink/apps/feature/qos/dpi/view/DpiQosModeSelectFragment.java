package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.design.util.accessibility.g;
import k8.i;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosModeSelectFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/i;", "Lkotlin/d1;", "G1", "Landroid/view/View;", "modeCard", "", "selected", "K1", "isSelected", "", "F1", "L1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "D1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "o", "Lkotlin/p;", "E1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosModeSelectFragment extends DpiQosBaseFragment<i> {

    /* renamed from: p  reason: collision with root package name */
    private static c f38480p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38481o = r.a(new DpiQosModeSelectFragment$mCreateViewModel$2(this));

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel E1() {
        return (DpiQosCreateViewModel) this.f38481o.getValue();
    }

    private final int F1(boolean z10) {
        return z10 ? c.b.shape_qos_scene : c.f.mp_shape_card_background_both_corner;
    }

    private final void G1() {
        int i10;
        TextView textView;
        E1().z0(Integer.valueOf(c.f.mp_svg_nav_cross));
        ConstraintLayout constraintLayout = ((i) N0()).f48471i;
        f0.o(constraintLayout, "viewBinding.itemSceneAcceleration");
        K1(constraintLayout, E1().Y());
        ConstraintLayout constraintLayout2 = ((i) N0()).f48470h;
        f0.o(constraintLayout2, "viewBinding.itemClientAcceleration");
        K1(constraintLayout2, E1().V());
        L1();
        ((i) N0()).f48464b.setOnClickListener(new s0(this));
        ((i) N0()).f48471i.setOnClickListener(new t0(this));
        ((i) N0()).f48470h.setOnClickListener(new u0(this));
        if (t1().l0()) {
            textView = ((i) N0()).f48472j;
            i10 = c.g.qos_scene_acceleration_content_aginet;
        } else {
            textView = ((i) N0()).f48472j;
            i10 = c.g.qos_scene_acceleration_content;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: private */
    public static final void H1(DpiQosModeSelectFragment dpiQosModeSelectFragment, View view) {
        if (f38480p == null) {
            f38480p = new sb.c();
        }
        if (!f38480p.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosModeSelectFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosModeSelectFragment, "this$0");
            dpiQosModeSelectFragment.E1().X().f((Integer) null);
            dpiQosModeSelectFragment.E1().X().h((Integer) null);
            f.a(dpiQosModeSelectFragment).V(dpiQosModeSelectFragment.t1().j0() ? c.C0337c.action_fragment_qos_mode_select_to_fragment_bandwidth_support_unit : c.C0337c.action_fragmentQosModeSelect_to_fragmentBandwidth);
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(DpiQosModeSelectFragment dpiQosModeSelectFragment, View view) {
        if (f38480p == null) {
            f38480p = new sb.c();
        }
        if (!f38480p.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosModeSelectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosModeSelectFragment, "this$0");
            dpiQosModeSelectFragment.E1().C0(true ^ dpiQosModeSelectFragment.E1().Y());
            f0.o(view, "it");
            dpiQosModeSelectFragment.K1(view, dpiQosModeSelectFragment.E1().Y());
            dpiQosModeSelectFragment.L1();
        }
    }

    /* access modifiers changed from: private */
    public static final void J1(DpiQosModeSelectFragment dpiQosModeSelectFragment, View view) {
        if (f38480p == null) {
            f38480p = new sb.c();
        }
        if (!f38480p.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosModeSelectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosModeSelectFragment, "this$0");
            dpiQosModeSelectFragment.E1().B0(true ^ dpiQosModeSelectFragment.E1().V());
            f0.o(view, "it");
            dpiQosModeSelectFragment.K1(view, dpiQosModeSelectFragment.E1().V());
            dpiQosModeSelectFragment.L1();
        }
    }

    private final void K1(View view, boolean z10) {
        view.setBackgroundResource(F1(z10));
    }

    private final void L1() {
        ((i) N0()).f48464b.setEnabled(E1().V() || E1().Y());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D1 */
    public i q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i d10 = i.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        G1();
        ConstraintLayout constraintLayout = ((i) N0()).f48471i;
        f0.o(constraintLayout, "viewBinding.itemSceneAcceleration");
        g.g(constraintLayout).g().r(new DpiQosModeSelectFragment$subscribeViewModel$1(this)).f(new DpiQosModeSelectFragment$subscribeViewModel$2(this));
        ConstraintLayout constraintLayout2 = ((i) N0()).f48470h;
        f0.o(constraintLayout2, "viewBinding.itemClientAcceleration");
        g.g(constraintLayout2).g().r(new DpiQosModeSelectFragment$subscribeViewModel$3(this)).f(new DpiQosModeSelectFragment$subscribeViewModel$4(this));
    }
}
