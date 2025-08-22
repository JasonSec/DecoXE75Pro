package com.tplink.apps.feature.trafficusage.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import u9.k;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/ParentControlGuideSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lu9/k;", "Lkotlin/d1;", "A3", "B3", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "y3", "q3", "L2", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "x2", "Lkotlin/p;", "z3", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "mViewModel", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "y2", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "mClient", "<init>", "()V", "O2", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class ParentControlGuideSheet extends Hilt_ParentControlGuideSheet<k> {
    @NotNull
    public static final a O2 = new a((u) null);
    @NotNull
    private static final String V2 = "trafficUsageClient";

    /* renamed from: w3  reason: collision with root package name */
    private static c f43242w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f43243x2;
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private TrafficUsageClientBean f43244y2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/ParentControlGuideSheet$a;", "", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "clientBean", "Lcom/tplink/apps/feature/trafficusage/view/ParentControlGuideSheet;", "a", "", "TRAFFIC_USAGE_CLIENT", "Ljava/lang/String;", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ParentControlGuideSheet a(@Nullable TrafficUsageClientBean trafficUsageClientBean) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("trafficUsageClient", trafficUsageClientBean);
            ParentControlGuideSheet parentControlGuideSheet = new ParentControlGuideSheet();
            parentControlGuideSheet.setArguments(bundle);
            return parentControlGuideSheet;
        }
    }

    public ParentControlGuideSheet() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new ParentControlGuideSheet$special$$inlined$viewModels$default$2(new ParentControlGuideSheet$special$$inlined$viewModels$default$1(this)));
        this.f43243x2 = FragmentViewModelLazyKt.h(this, n0.d(TrafficUsageClientViewModel.class), new ParentControlGuideSheet$special$$inlined$viewModels$default$3(c10), new ParentControlGuideSheet$special$$inlined$viewModels$default$4((gm.a) null, c10), new ParentControlGuideSheet$special$$inlined$viewModels$default$5(this, c10));
    }

    private final void A3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f43244y2 = (TrafficUsageClientBean) arguments.getSerializable("trafficUsageClient");
        }
    }

    private final void B3() {
        ((k) Y2()).f52080e.setOnClickListener(new a(this));
        ((k) Y2()).f52077b.setOnClickListener(new b(this));
        ((k) Y2()).f52077b.setVisibility(z3().j0() ? 0 : 8);
        TPTextView tPTextView = ((k) Y2()).f52079d;
        f0.o(tPTextView, "viewBinding.guideTitleTv");
        g.g(tPTextView).t();
        C0(((k) Y2()).f52079d);
    }

    /* access modifiers changed from: private */
    public static final void C3(ParentControlGuideSheet parentControlGuideSheet, View view) {
        if (f43242w3 == null) {
            f43242w3 = new c();
        }
        if (!f43242w3.b(d.b("com/tplink/apps/feature/trafficusage/view/ParentControlGuideSheet", "initView$lambda$1", new Object[]{view}))) {
            f0.p(parentControlGuideSheet, "this$0");
            BaseMvvmModalSheet.e3(parentControlGuideSheet, parentControlGuideSheet.z3().Z(), (Bundle) null, (Integer) null, 6, (Object) null);
            parentControlGuideSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void D3(ParentControlGuideSheet parentControlGuideSheet, View view) {
        if (f43242w3 == null) {
            f43242w3 = new c();
        }
        if (!f43242w3.b(d.b("com/tplink/apps/feature/trafficusage/view/ParentControlGuideSheet", "initView$lambda$2", new Object[]{view}))) {
            f0.p(parentControlGuideSheet, "this$0");
            if (parentControlGuideSheet.z3().m0()) {
                parentControlGuideSheet.E3();
                return;
            }
            BaseMvvmModalSheet.e3(parentControlGuideSheet, parentControlGuideSheet.z3().U(), (Bundle) null, (Integer) null, 6, (Object) null);
            parentControlGuideSheet.dismiss();
        }
    }

    private final void E3() {
        new b(requireContext()).m(c.f.mp_gc_parent_control_add_client_range_out).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private final TrafficUsageClientViewModel z3() {
        return (TrafficUsageClientViewModel) this.f43243x2.getValue();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Z1(Integer.valueOf(b.p.ThemeOverlay_TPDesign_BottomSheetDialog_CardDialog));
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        u2(Integer.valueOf(c.b.mp_gc_svg_parental_controls));
        v2(Integer.valueOf(b.e.tpds_color_on_surface_alpha_12));
        r2(Boolean.FALSE);
        g2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.f.mp_gc_traffic_usage_parent_control_guide_title));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        S1(Integer.valueOf(c.d.mp_gc_sheet_parent_control_guide));
        setCancelable(false);
        a2(false);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        A3();
        B3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y3 */
    public k G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k a10 = k.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
