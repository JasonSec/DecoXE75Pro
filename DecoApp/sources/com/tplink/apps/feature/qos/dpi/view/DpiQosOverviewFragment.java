package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import b.b;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.ClientInfoAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiSceneIconAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.dialog.b;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import k8.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\bD\u0010EJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002J \u0010 \u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u001a\u0010$\u001a\u00020#2\b\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\"\u001a\u00020\u001eH\u0002J\u0012\u0010'\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J$\u0010,\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0018\u00100\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020/H\u0016J\u0012\u00101\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0010\u00104\u001a\u00020\u001c2\u0006\u00103\u001a\u000202H\u0016J\b\u00105\u001a\u00020\u0003H\u0016R\u001b\u0010;\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006H"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/j;", "Lkotlin/d1;", "x2", "f2", "C2", "g2", "r2", "p2", "t2", "j2", "e2", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "Y1", "W1", "h2", "D2", "y2", "A2", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager;", "d2", "", "mode", "a2", "Landroid/widget/TextView;", "omitView", "", "visible", "", "paddingStart", "E2", "num", "unitStringId", "", "b2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "V1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "l1", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onDestroyView", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "o", "Lkotlin/p;", "c2", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "p", "Landroidx/activity/result/g;", "mQosBandwidthLauncher", "q", "mPrioritySetLauncher", "r", "Z", "isAppBarExpanded", "<init>", "()V", "s", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosOverviewFragment extends DpiQosBaseFragment<j> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f38482s = new a((u) null);

    /* renamed from: t  reason: collision with root package name */
    private static final float f38483t = 1024.0f;

    /* renamed from: u  reason: collision with root package name */
    private static sb.c f38484u;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38485o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosOverviewFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosOverviewFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosOverviewFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f38486p = Y1();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f38487q = W1();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f38488r = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$a;", "", "", "NUM_1024", "F", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$b", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosOverviewFragment f38489a;

        b(DpiQosOverviewFragment dpiQosOverviewFragment) {
            this.f38489a = dpiQosOverviewFragment;
        }

        public void a(int i10, int i11) {
            DpiQosOverviewFragment dpiQosOverviewFragment = this.f38489a;
            TextView textView = DpiQosOverviewFragment.P1(dpiQosOverviewFragment).f48501p;
            f0.o(textView, "viewBinding.clientCardOmitTv");
            boolean z10 = true;
            if (i10 <= 1) {
                z10 = false;
            }
            dpiQosOverviewFragment.E2(textView, z10, i11);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$c", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosOverviewFragment f38490a;

        c(DpiQosOverviewFragment dpiQosOverviewFragment) {
            this.f38490a = dpiQosOverviewFragment;
        }

        public void a(int i10, int i11) {
            DpiQosOverviewFragment dpiQosOverviewFragment = this.f38490a;
            TextView textView = DpiQosOverviewFragment.P1(dpiQosOverviewFragment).M;
            f0.o(textView, "viewBinding.omitTv");
            boolean z10 = true;
            if (i10 <= 1) {
                z10 = false;
            }
            dpiQosOverviewFragment.E2(textView, z10, i11);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$d", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosOverviewFragment f38491a;

        d(DpiQosOverviewFragment dpiQosOverviewFragment) {
            this.f38491a = dpiQosOverviewFragment;
        }

        public void a(int i10, int i11) {
            DpiQosOverviewFragment dpiQosOverviewFragment = this.f38491a;
            TextView textView = DpiQosOverviewFragment.P1(dpiQosOverviewFragment).M;
            f0.o(textView, "viewBinding.omitTv");
            boolean z10 = true;
            if (i10 <= 1) {
                z10 = false;
            }
            dpiQosOverviewFragment.E2(textView, z10, i11);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class e<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((com.tplink.apps.data.qos.dpi.model.c) t10).x(), ((com.tplink.apps.data.qos.dpi.model.c) t11).x());
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$f", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosOverviewFragment f38492a;

        f(DpiQosOverviewFragment dpiQosOverviewFragment) {
            this.f38492a = dpiQosOverviewFragment;
        }

        public void a(int i10, int i11) {
            DpiQosOverviewFragment dpiQosOverviewFragment = this.f38492a;
            TextView textView = DpiQosOverviewFragment.P1(dpiQosOverviewFragment).f48484b1;
            f0.o(textView, "viewBinding.sceneCardOmitTv");
            boolean z10 = true;
            if (i10 <= 1) {
                z10 = false;
            }
            dpiQosOverviewFragment.E2(textView, z10, i11);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$g", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f38493a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f38494b;

        g(TextView textView, int i10) {
            this.f38493a = textView;
            this.f38494b = i10;
        }

        public void onGlobalLayout() {
            TextView textView = this.f38493a;
            textView.setPaddingRelative(this.f38494b, textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
            this.f38493a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    private final void A2() {
        View inflate = getLayoutInflater().inflate(c.d.dialog_alert_custom_title, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(c.C0337c.title);
        if (textView != null) {
            textView.setText(c.g.qos_turn_off_tip);
        }
        new x2.b(requireContext()).f(inflate).r(c.k.common_turn_off, new c1(this)).B(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void B2(DpiQosOverviewFragment dpiQosOverviewFragment, DialogInterface dialogInterface, int i10) {
        f0.p(dpiQosOverviewFragment, "this$0");
        dpiQosOverviewFragment.t1().J(false);
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = dpiQosOverviewFragment.requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
        dialogInterface.dismiss();
    }

    private final void C2() {
        if (com.tplink.design.util.accessibility.g.G(requireContext(), 0.0f, 1, (Object) null)) {
            ((j) N0()).f48513y.setColumnCount(1);
        } else {
            ((j) N0()).f48513y.setColumnCount(2);
        }
    }

    /* access modifiers changed from: private */
    public final void D2() {
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setIcon(ContextCompat.getDrawable(requireContext(), this.f38488r ? c.f.mp_svg_nav_help_surface : c.f.mp_svg_nav_help));
        }
    }

    /* access modifiers changed from: private */
    public final void E2(TextView textView, boolean z10, int i10) {
        textView.setVisibility(z10 ? 0 : 4);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new g(textView, i10));
    }

    public static final /* synthetic */ j P1(DpiQosOverviewFragment dpiQosOverviewFragment) {
        return (j) dpiQosOverviewFragment.N0();
    }

    private final androidx.activity.result.g<Intent> W1() {
        androidx.activity.result.g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new k1(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void X1(DpiQosOverviewFragment dpiQosOverviewFragment, ActivityResult activityResult) {
        f0.p(dpiQosOverviewFragment, "this$0");
        if (activityResult.c() == -1 && activityResult.b() != null) {
            dpiQosOverviewFragment.j2();
        }
    }

    private final androidx.activity.result.g<Intent> Y1() {
        androidx.activity.result.g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new j1(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void Z1(DpiQosOverviewFragment dpiQosOverviewFragment, ActivityResult activityResult) {
        f0.p(dpiQosOverviewFragment, "this$0");
        if (activityResult.c() == -1 && activityResult.b() != null) {
            dpiQosOverviewFragment.h2();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String a2(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x0064
            int r0 = r2.hashCode()
            switch(r0) {
                case -1287364786: goto L_0x0052;
                case -953378361: goto L_0x0040;
                case -897050771: goto L_0x002e;
                case 3165170: goto L_0x001c;
                case 1685963400: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x0064
        L_0x000a:
            java.lang.String r0 = "online_conference"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0013
            goto L_0x0064
        L_0x0013:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_conferenced
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_a…rating_scene_conferenced)"
            goto L_0x006c
        L_0x001c:
            java.lang.String r0 = "game"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0025
            goto L_0x0064
        L_0x0025:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_games
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_accelerating_scene_games)"
            goto L_0x006c
        L_0x002e:
            java.lang.String r0 = "social"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0037
            goto L_0x0064
        L_0x0037:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_social
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_accelerating_scene_social)"
            goto L_0x006c
        L_0x0040:
            java.lang.String r0 = "streaming_media"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0049
            goto L_0x0064
        L_0x0049:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_video
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_accelerating_scene_video)"
            goto L_0x006c
        L_0x0052:
            java.lang.String r0 = "file_transfer"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005b
            goto L_0x0064
        L_0x005b:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_file_transfer
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_a…ting_scene_file_transfer)"
            goto L_0x006c
        L_0x0064:
            int r2 = com.tplink.apps.feature.qos.dpi.c.g.qos_accelerating_scene_custom
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r0 = "getString(R.string.qos_accelerating_scene_custom)"
        L_0x006c:
            kotlin.jvm.internal.f0.o(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosOverviewFragment.a2(java.lang.String):java.lang.String");
    }

    private final CharSequence b2(String str, int i10) {
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        if (str == null) {
            str = requireContext().getString(c.k.common_no_info);
            f0.o(str, "requireContext().getStri….R.string.common_no_info)");
        }
        return H.h(requireContext, i10, str, "sans-serif-medium", (int) (requireContext().getResources().getConfiguration().fontScale * ((float) 22)), b.e.tpds_color_text_color_primary);
    }

    private final DpiQosAppViewModel c2() {
        return (DpiQosAppViewModel) this.f38485o.getValue();
    }

    private final LinesFlexBoxLayoutManager d2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(requireContext, 0, 0, 6, (u) null);
        linesFlexBoxLayoutManager.setFlexDirection(0);
        linesFlexBoxLayoutManager.d0(1);
        return linesFlexBoxLayoutManager;
    }

    private final void e2() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_FROM_DPI_QOS", true);
        this.f38487q.b(BaseMvvmFragment.s0(this, "tplink://modular.platform/feature/client/qos", bundle, (Integer) null, 4, (Object) null));
    }

    private final void f2() {
        TextView textView = ((j) N0()).f48488e;
        f0.o(textView, "viewBinding.accelerateSceneTv");
        com.tplink.design.util.accessibility.g.g(textView).t();
        TPConstraintCardView tPConstraintCardView = ((j) N0()).f48493i1;
        f0.o(tPConstraintCardView, "viewBinding.sceneEnableCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g().r(new DpiQosOverviewFragment$initADA$1(this));
        ((j) N0()).f48496k.setClickable(false);
        TPConstraintCardView tPConstraintCardView2 = ((j) N0()).f48502q;
        f0.o(tPConstraintCardView2, "viewBinding.clientEnableCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).g().r(new DpiQosOverviewFragment$initADA$2(this));
        ((j) N0()).f48495j.setClickable(false);
        TPConstraintCardView tPConstraintCardView3 = ((j) N0()).Z;
        f0.o(tPConstraintCardView3, "viewBinding.sceneCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView3).g().h(new DpiQosOverviewFragment$initADA$3(this));
        TPConstraintCardView tPConstraintCardView4 = ((j) N0()).f48500o;
        f0.o(tPConstraintCardView4, "viewBinding.clientCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView4).g().h(new DpiQosOverviewFragment$initADA$4(this));
        ((j) N0()).P.setBackgroundResource(c.f.mp_shape_rect_enable_bg);
    }

    private final void g2() {
        ((j) N0()).f48489f.e(new DpiQosOverviewFragment$initAppBar$listener$1(this));
    }

    private final void h2() {
        Integer e10;
        int i10;
        String str;
        Integer c10;
        int i11;
        String str2;
        ((j) N0()).f48490g.setOnClickListener(new b1(this));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        com.tplink.apps.data.qos.dpi.model.b j10 = t1().j();
        if (!(j10 == null || (c10 = j10.c()) == null)) {
            int intValue = c10.intValue();
            TextView textView = ((j) N0()).f48511x;
            float f10 = (float) intValue;
            if (f10 < 1024.0f) {
                T string = getString(c.k.common_complete_unit_kbps, t1().V(f10));
                f0.o(string, "getString(com.tplink.app…ndwidthStr(it.toFloat()))");
                objectRef.element = string;
                str2 = t1().V(f10);
                i11 = c.k.common_unit_kbps;
            } else {
                float f11 = f10 / 1024.0f;
                T string2 = getString(c.k.common_complete_unit_mbps, t1().V(f11));
                f0.o(string2, "getString(com.tplink.app…dwidthStr(it / NUM_1024))");
                objectRef.element = string2;
                str2 = t1().V(f11);
                i11 = c.k.common_unit_mbps;
            }
            textView.setText(b2(str2, i11));
        }
        com.tplink.apps.data.qos.dpi.model.b j11 = t1().j();
        if (!(j11 == null || (e10 = j11.e()) == null)) {
            int intValue2 = e10.intValue();
            TextView textView2 = ((j) N0()).f48509v2;
            float f12 = (float) intValue2;
            if (f12 < 1024.0f) {
                T string3 = getString(c.k.common_complete_unit_kbps, t1().V(f12));
                f0.o(string3, "getString(com.tplink.app…ndwidthStr(it.toFloat()))");
                objectRef2.element = string3;
                str = t1().V(f12);
                i10 = c.k.common_unit_kbps;
            } else {
                float f13 = f12 / 1024.0f;
                T string4 = getString(c.k.common_complete_unit_mbps, t1().V(f13));
                f0.o(string4, "getString(com.tplink.app…dwidthStr(it / NUM_1024))");
                objectRef2.element = string4;
                str = t1().V(f13);
                i10 = c.k.common_unit_mbps;
            }
            textView2.setText(b2(str, i10));
        }
        TPConstraintCardView tPConstraintCardView = ((j) N0()).f48490g;
        f0.o(tPConstraintCardView, "viewBinding.bandwidthCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g().r(new DpiQosOverviewFragment$initBandwidthCard$4(this, objectRef, objectRef2));
    }

    /* access modifiers changed from: private */
    public static final void i2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initBandwidthCard$lambda$15", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
            } else if (dpiQosOverviewFragment.t1().j0()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("IS_GOTO_MODIFY_TOTAL_BANDWIDTH_PAGE", true);
                bundle.putBoolean("IS_FROM_DPI_QOS", true);
                dpiQosOverviewFragment.f38486p.b(BaseMvvmFragment.s0(dpiQosOverviewFragment, "tplink://modular.platform/feature/client/qos", bundle, (Integer) null, 4, (Object) null));
            } else {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(DpiQosBandwidthSetFragment.f38411t, true);
                androidx.navigation.fragment.f.a(dpiQosOverviewFragment).W(c.C0337c.action_fragmentOverview_to_fragmentBandwidth, bundle2);
            }
        }
    }

    private final void j2() {
        View.OnClickListener onClickListener;
        View view;
        if (t1().l0()) {
            ((j) N0()).f48500o.setVisibility(8);
            if (t1().Z("high") == 0 && t1().Z("low") == 0) {
                ((j) N0()).f48505t.setVisibility(8);
                ((j) N0()).f48502q.setVisibility(0);
            } else {
                ((j) N0()).f48505t.setVisibility(0);
                ((j) N0()).f48502q.setVisibility(8);
            }
            ((j) N0()).B.setText(String.valueOf(t1().Z("high")));
            ((j) N0()).J.setText(String.valueOf(t1().Z("low")));
            ((j) N0()).f48502q.setOnClickListener(new w0(this));
            view = ((j) N0()).f48495j;
            onClickListener = new x0(this);
        } else {
            if (t1().X().isEmpty()) {
                ((j) N0()).f48500o.setVisibility(8);
                ((j) N0()).f48502q.setVisibility(0);
            } else {
                ((j) N0()).f48500o.setVisibility(0);
                ((j) N0()).f48502q.setVisibility(8);
            }
            view = ((j) N0()).f48502q;
            onClickListener = new y0(this);
        }
        view.setOnClickListener(onClickListener);
        ((j) N0()).f48505t.setOnClickListener(new z0(this));
        ((j) N0()).f48500o.setOnClickListener(new a1(this));
        List<ClientSampleModel> X = t1().X();
        int size = t1().X().size();
        TextView textView = ((j) N0()).f48504s;
        if (size == 1) {
            textView.setText(getString(c.g.qos_client_count));
            TPConstraintCardView tPConstraintCardView = ((j) N0()).f48500o;
            f0.o(tPConstraintCardView, "viewBinding.clientCard");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new DpiQosOverviewFragment$initClientCard$6(this, size, X));
        } else {
            textView.setText(getString(c.g.qos_clients_count, Integer.valueOf(size)));
            StringBuilder sb2 = new StringBuilder();
            int size2 = X.size();
            for (int i10 = 0; i10 < size2; i10++) {
                sb2.append(X.get(i10).V());
                if (i10 < X.size() - 1) {
                    sb2.append(", ");
                }
            }
            TPConstraintCardView tPConstraintCardView2 = ((j) N0()).f48500o;
            f0.o(tPConstraintCardView2, "viewBinding.clientCard");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).r(new DpiQosOverviewFragment$initClientCard$7(this, size, sb2));
        }
        LinesFlexBoxLayoutManager d22 = d2();
        ((j) N0()).f48503r.setLayoutManager(d22);
        ((j) N0()).f48503r.setAdapter(new ClientInfoAdapter(t1().X(), false));
        d22.c0(new b(this));
        ((j) N0()).f48503r.suppressLayout(true);
    }

    /* access modifiers changed from: private */
    public static final void k2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initClientCard$lambda$10", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            androidx.navigation.fragment.f.a(dpiQosOverviewFragment).V(c.C0337c.action_fragmentOverview_to_fragmentClientAcceleration);
        }
    }

    /* access modifiers changed from: private */
    public static final void l2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initClientCard$lambda$11", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FROM_DPI_QOS", true);
            dpiQosOverviewFragment.f38487q.b(BaseMvvmFragment.s0(dpiQosOverviewFragment, "tplink://modular.platform/feature/client/qos", bundle, (Integer) null, 4, (Object) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void m2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initClientCard$lambda$12", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            androidx.navigation.fragment.f.a(dpiQosOverviewFragment).V(c.C0337c.action_fragmentOverview_to_fragmentClientAcceleration);
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initClientCard$lambda$8", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            dpiQosOverviewFragment.e2();
        }
    }

    /* access modifiers changed from: private */
    public static final void o2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initClientCard$lambda$9", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            dpiQosOverviewFragment.e2();
        }
    }

    private final void p2() {
        com.tplink.design.util.accessibility.d g10;
        gm.a dpiQosOverviewFragment$initOverviewInfo$5;
        String b10;
        com.tplink.design.util.accessibility.d g11;
        gm.a dpiQosOverviewFragment$initOverviewInfo$2;
        com.tplink.apps.data.qos.dpi.model.e B;
        com.tplink.apps.data.qos.dpi.model.e B2;
        com.tplink.apps.data.qos.dpi.model.e B3;
        com.tplink.apps.data.qos.dpi.model.e B4;
        String R = t1().R();
        if (f0.g(R, DpiQosViewModel.f38718k)) {
            com.tplink.apps.data.qos.dpi.model.c K = t1().K();
            ((j) N0()).f48512x1.setVisibility(0);
            ImageView imageView = ((j) N0()).f48512x1;
            if (f0.g(K != null ? K.y() : null, "custom")) {
                b10 = K.w();
            } else {
                b10 = com.tplink.apps.feature.qos.dpi.bean.a.b(K != null ? K.y() : null);
            }
            imageView.setImageResource(com.tplink.apps.feature.qos.dpi.bean.a.f(b10));
            ((j) N0()).f48488e.setText(a2(K != null ? K.y() : null));
            ((j) N0()).E.setImageResource(c.b.svg_qos_rocket);
            ((j) N0()).f48483b.setVisibility(0);
            int D = c2().D((K == null || (B4 = K.B()) == null) ? null : B4.f(), (K == null || (B3 = K.B()) == null) ? null : B3.e());
            List<SceneAppMetadata> H = c2().H((K == null || (B2 = K.B()) == null) ? null : B2.f(), (K == null || (B = K.B()) == null) ? null : B.e());
            if (D == 1) {
                ((j) N0()).f48487d.setText(getString(c.g.qos_accelerated_app));
                TPConstraintCardView tPConstraintCardView = ((j) N0()).f48483b;
                f0.o(tPConstraintCardView, "viewBinding.accelerateCard");
                g11 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView);
                dpiQosOverviewFragment$initOverviewInfo$2 = new DpiQosOverviewFragment$initOverviewInfo$1(this, D, H);
            } else {
                ((j) N0()).f48487d.setText(getString(c.g.qos_accelerated_apps, Integer.valueOf(D)));
                StringBuilder sb2 = new StringBuilder();
                int size = H.size();
                for (int i10 = 0; i10 < size; i10++) {
                    sb2.append(H.get(i10).getAppName());
                    if (i10 < H.size() - 1) {
                        sb2.append(", ");
                    }
                }
                TPConstraintCardView tPConstraintCardView2 = ((j) N0()).f48483b;
                f0.o(tPConstraintCardView2, "viewBinding.accelerateCard");
                g11 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView2);
                dpiQosOverviewFragment$initOverviewInfo$2 = new DpiQosOverviewFragment$initOverviewInfo$2(this, D, sb2);
            }
            g11.r(dpiQosOverviewFragment$initOverviewInfo$2);
            com.tplink.apps.feature.qos.dpi.adapter.a aVar = new com.tplink.apps.feature.qos.dpi.adapter.a(H, false, 2, (u) null);
            LinesFlexBoxLayoutManager d22 = d2();
            ((j) N0()).f48486c.setLayoutManager(d22);
            ((j) N0()).f48486c.setAdapter(aVar);
            d22.c0(new c(this));
        } else if (f0.g(R, DpiQosViewModel.f38719l)) {
            ((j) N0()).f48512x1.setVisibility(8);
            List<ClientSampleModel> a02 = t1().a0();
            ((j) N0()).E.setImageResource(c.b.svg_qos_rocket);
            ((j) N0()).f48483b.setVisibility(0);
            int size2 = a02.size();
            if (size2 == 1) {
                ((j) N0()).f48488e.setText(getString(c.g.qos_accelerating_scene_client));
                ((j) N0()).f48487d.setText(getString(c.g.qos_accelerated_client));
                TPConstraintCardView tPConstraintCardView3 = ((j) N0()).f48483b;
                f0.o(tPConstraintCardView3, "viewBinding.accelerateCard");
                g10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView3);
                dpiQosOverviewFragment$initOverviewInfo$5 = new DpiQosOverviewFragment$initOverviewInfo$4(this, size2, a02);
            } else {
                ((j) N0()).f48488e.setText(getString(c.g.qos_accelerating_scene_clients, Integer.valueOf(size2)));
                ((j) N0()).f48487d.setText(getString(c.g.qos_accelerated_clients, Integer.valueOf(size2)));
                StringBuilder sb3 = new StringBuilder();
                int size3 = a02.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    sb3.append(a02.get(i11).V());
                    if (i11 < a02.size() - 1) {
                        sb3.append(", ");
                    }
                }
                TPConstraintCardView tPConstraintCardView4 = ((j) N0()).f48483b;
                f0.o(tPConstraintCardView4, "viewBinding.accelerateCard");
                g10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView4);
                dpiQosOverviewFragment$initOverviewInfo$5 = new DpiQosOverviewFragment$initOverviewInfo$5(this, size2, sb3);
            }
            g10.r(dpiQosOverviewFragment$initOverviewInfo$5);
            LinesFlexBoxLayoutManager d23 = d2();
            ((j) N0()).f48486c.setLayoutManager(d23);
            ((j) N0()).f48486c.setAdapter(new ClientInfoAdapter(a02, true));
            d23.c0(new d(this));
        } else {
            ((j) N0()).f48512x1.setVisibility(8);
            ((j) N0()).f48488e.setText(c.g.qos_no_scene_client_content);
            ((j) N0()).f48483b.setVisibility(8);
            ((j) N0()).E.setImageResource(c.b.svg_qos_evening);
        }
        ((j) N0()).f48497l.setOnClickListener(new e1(this));
    }

    /* access modifiers changed from: private */
    public static final void q2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initOverviewInfo$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            dpiQosOverviewFragment.A2();
        }
    }

    private final void r2() {
        ((j) N0()).S.P(new i1(this));
    }

    /* access modifiers changed from: private */
    public static final void s2(DpiQosOverviewFragment dpiQosOverviewFragment, z3.f fVar) {
        f0.p(dpiQosOverviewFragment, "this$0");
        f0.p(fVar, "it");
        dpiQosOverviewFragment.t1().O();
    }

    private final void t2() {
        int i10;
        TextView textView;
        if (t1().l0()) {
            textView = ((j) N0()).X;
            i10 = c.g.qos_scene_acceleration_content_aginet;
        } else {
            textView = ((j) N0()).X;
            i10 = c.g.qos_scene_acceleration_content;
        }
        textView.setText(i10);
        if (t1().d0().isEmpty()) {
            ((j) N0()).Z.setVisibility(8);
            ((j) N0()).f48493i1.setVisibility(0);
        } else {
            ((j) N0()).Z.setVisibility(0);
            ((j) N0()).f48493i1.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : t1().e0()) {
            if (f0.g(((com.tplink.apps.data.qos.dpi.model.c) next).A(), Boolean.TRUE)) {
                arrayList.add(next);
            }
        }
        List p52 = CollectionsKt___CollectionsKt.p5(arrayList, new f1(DpiQosOverviewFragment$initSceneCard$sceneList$2.f38496a));
        int size = p52.size();
        TextView textView2 = ((j) N0()).f48514y1;
        if (size == 1) {
            textView2.setText(getString(c.g.qos_scene_count));
            String name = ((com.tplink.apps.data.qos.dpi.model.c) p52.get(0)).getName();
            com.tplink.apps.data.qos.dpi.model.c cVar = (com.tplink.apps.data.qos.dpi.model.c) p52.get(0);
            String y10 = name == null ? cVar.y() : cVar.getName();
            TPConstraintCardView tPConstraintCardView = ((j) N0()).Z;
            f0.o(tPConstraintCardView, "viewBinding.sceneCard");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new DpiQosOverviewFragment$initSceneCard$1(this, size, y10));
        } else {
            textView2.setText(getString(c.g.qos_scenes_count, String.valueOf(size)));
            StringBuilder sb2 = new StringBuilder();
            List p53 = CollectionsKt___CollectionsKt.p5(p52, new e());
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append(((com.tplink.apps.data.qos.dpi.model.c) p53.get(i11)).getName() == null ? ((com.tplink.apps.data.qos.dpi.model.c) p53.get(i11)).y() : ((com.tplink.apps.data.qos.dpi.model.c) p53.get(i11)).getName());
                if (i11 < size - 1) {
                    sb2.append(", ");
                }
            }
            TPConstraintCardView tPConstraintCardView2 = ((j) N0()).Z;
            f0.o(tPConstraintCardView2, "viewBinding.sceneCard");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).r(new DpiQosOverviewFragment$initSceneCard$2(this, size, sb2));
        }
        DpiSceneIconAdapter dpiSceneIconAdapter = new DpiSceneIconAdapter((String) null, false, 1, (u) null);
        LinesFlexBoxLayoutManager d22 = d2();
        ((j) N0()).f48508v1.setLayoutManager(d22);
        ((j) N0()).f48508v1.setAdapter(dpiSceneIconAdapter);
        dpiSceneIconAdapter.k(t1().d0());
        d22.c0(new f(this));
        ((j) N0()).Z.setOnClickListener(new g1(this));
        ((j) N0()).f48493i1.setOnClickListener(new h1(this));
        ((j) N0()).f48508v1.suppressLayout(true);
    }

    /* access modifiers changed from: private */
    public static final int u2(gm.p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* access modifiers changed from: private */
    public static final void v2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initSceneCard$lambda$6", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            androidx.navigation.fragment.f.a(dpiQosOverviewFragment).V(c.C0337c.action_fragmentOverview_to_fragmentSceneAcceleration);
        }
    }

    /* access modifiers changed from: private */
    public static final void w2(DpiQosOverviewFragment dpiQosOverviewFragment, View view) {
        if (f38484u == null) {
            f38484u = new sb.c();
        }
        if (!f38484u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment", "initSceneCard$lambda$7", new Object[]{view}))) {
            f0.p(dpiQosOverviewFragment, "this$0");
            if (dpiQosOverviewFragment.t1().q()) {
                CoordinatorLayout coordinatorLayout = ((j) dpiQosOverviewFragment.N0()).W;
                f0.o(coordinatorLayout, "viewBinding.root");
                dpiQosOverviewFragment.e1(coordinatorLayout);
                return;
            }
            androidx.navigation.fragment.f.a(dpiQosOverviewFragment).V(c.C0337c.action_fragmentOverview_to_fragmentSceneAcceleration);
        }
    }

    /* access modifiers changed from: private */
    public final void x2() {
        if (t1().q()) {
            ((j) N0()).L.setVisibility(0);
        }
        g2();
        r2();
        p2();
        t2();
        j2();
        h2();
        f2();
        C2();
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void y2() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().j(c.k.common_close).m(c.f.mp_svg_nav_cross).f(c.d.sheet_qos_help).g(new v0());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, "");
    }

    /* access modifiers changed from: private */
    public static final void z2(TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        k8.n0 a10 = k8.n0.a(view);
        f0.o(a10, "bind(view)");
        TextView textView = a10.f48570c;
        f0.o(textView, "binding.titleTv");
        com.tplink.design.util.accessibility.g.g(textView).t();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j d10 = j.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        j1(d10.f48485b2);
        d10.f48485b2.setTitle(c.g.qos_title);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        t1().m().j(getViewLifecycleOwner(), new d1(new DpiQosOverviewFragment$subscribeViewModel$1(this)));
    }

    public void onCreate(@Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        super.onCreate(bundle);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_help, menu);
        v1(menu.findItem(c.g.menu_item_help));
        D2();
    }

    public void onDestroyView() {
        super.onDestroyView();
        com.tplink.design.dialog.b.f46261a.d();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        y2();
        return super.onOptionsItemSelected(menuItem);
    }
}
