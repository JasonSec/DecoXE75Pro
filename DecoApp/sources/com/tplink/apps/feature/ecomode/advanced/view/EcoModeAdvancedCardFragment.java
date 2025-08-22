package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\bD\u0010EJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J$\u0010(\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\b\u0010)\u001a\u00020\u0005H\u0014J\u0006\u0010*\u001a\u00020\u0005J\b\u0010+\u001a\u00020\u0005H\u0014J\u0012\u0010,\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0014R\u0016\u0010/\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00105\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010C\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006H"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/n;", "", "isSuccess", "Lkotlin/d1;", "O1", "V1", "P1", "N1", "J1", "Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "progress", "h2", "Z1", "K1", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "resource", "f2", "e2", "j2", "k2", "ecoMode", "g2", "", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "list", "i2", "W1", "", "count", "", "L1", "(Ljava/lang/Integer;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I1", "h1", "U1", "g1", "l1", "o", "Z", "isEcoModeAdvancedExpanded", "p", "isShowPowerPeriod", "q", "isCanSkip", "r", "isHideSkip", "s", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "t", "I", "btnState", "u", "Ljava/lang/Integer;", "timezone", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "v", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "w", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeAdvancedCardFragment extends Hilt_EcoModeAdvancedCardFragment<n> {
    public static final int A = 2;
    public static final int B = 60;
    private static final int C = 1000;
    private static c D = null;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final a f30400w = new a((u) null);

    /* renamed from: x  reason: collision with root package name */
    private static final String f30401x = EcoModeAdvancedCardFragment.class.getName();

    /* renamed from: y  reason: collision with root package name */
    public static final int f30402y = 0;

    /* renamed from: z  reason: collision with root package name */
    public static final int f30403z = 1;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f30404o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f30405p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f30406q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f30407r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private EcoModeAdvancedSettingsInfo f30408s;

    /* renamed from: t  reason: collision with root package name */
    private int f30409t = -1;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Integer f30410u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f30411v = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeAdvancedCardFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeAdvancedCardFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoModeAdvancedCardFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment$a;", "", "", "MILLISECONDS_TRANS", "I", "MIN_SECOND", "SKIP_CURRENT_BTN", "SKIP_NEXT_BTN", "", "kotlin.jvm.PlatformType", "TAG_FRAGMENT_ECO_MODE", "Ljava/lang/String;", "TURN_OFF_BTN", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public static final /* synthetic */ n C1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment) {
        return (n) ecoModeAdvancedCardFragment.N0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0066, code lost:
        if (r6.f30404o != false) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007b, code lost:
        if (r6.f30406q != false) goto L_0x007d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J1() {
        /*
            r6 = this;
            boolean r0 = r6.f30404o
            r1 = 1
            r0 = r0 ^ r1
            r6.f30404o = r0
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            android.widget.TextView r0 = r0.getTitle()
            boolean r2 = r6.f30404o
            if (r2 == 0) goto L_0x0019
            int r2 = com.tplink.apps.design.c.f.mp_svg_arrow_down
            goto L_0x001b
        L_0x0019:
            int r2 = com.tplink.apps.design.c.f.mp_svg_arrow_end
        L_0x001b:
            r3 = 0
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r3, r2, r3)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r6.M1()
            boolean r0 = r0.L2()
            if (r0 == 0) goto L_0x002d
            r6.Z1()
            return
        L_0x002d:
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            boolean r2 = r6.f30404o
            r4 = 8
            if (r2 == 0) goto L_0x0054
            t1.c r2 = r6.N0()
            j7.n r2 = (j7.n) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f33455e
            java.lang.String r5 = "viewBinding.ecoModeV2DashboardTipTv"
            kotlin.jvm.internal.f0.o(r2, r5)
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r1 = r3
        L_0x0050:
            if (r1 == 0) goto L_0x0054
            r1 = r3
            goto L_0x0055
        L_0x0054:
            r1 = r4
        L_0x0055:
            r0.setVisibility(r1)
            int r0 = r6.f30409t
            if (r0 != 0) goto L_0x0069
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f33454d
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x007f
            goto L_0x007d
        L_0x0069:
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f33454d
            boolean r1 = r6.f30407r
            if (r1 != 0) goto L_0x007f
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x007f
            boolean r1 = r6.f30406q
            if (r1 == 0) goto L_0x007f
        L_0x007d:
            r1 = r3
            goto L_0x0080
        L_0x007f:
            r1 = r4
        L_0x0080:
            r0.setVisibility(r1)
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r0 = r0.f33452b
            boolean r1 = r6.f30405p
            if (r1 == 0) goto L_0x0095
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x0095
            r1 = r3
            goto L_0x0096
        L_0x0095:
            r1 = r4
        L_0x0096:
            r0.setVisibility(r1)
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            android.widget.ImageView r0 = r0.f33456f
            boolean r1 = r6.f30405p
            if (r1 != 0) goto L_0x00aa
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x00aa
            goto L_0x00ab
        L_0x00aa:
            r3 = r4
        L_0x00ab:
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment.J1():void");
    }

    private final void K1() {
        ((n) N0()).f33453c.setVisibility(8);
        ((n) N0()).f33452b.setVisibility(8);
        ((n) N0()).f33457g.setVisibility(8);
        ((n) N0()).f33454d.setVisibility(8);
        ((n) N0()).f33456f.setVisibility(8);
    }

    private final String L1(Integer num) {
        String string;
        String str;
        if (num != null && num.intValue() == 0) {
            string = getString(c.h.mp_ad_eco_mode_no_device_active);
            str = "getString(R.string.mp_ad…co_mode_no_device_active)";
        } else if (num != null && num.intValue() == 1) {
            string = getString(c.h.mp_ad_eco_mode_one_device_active);
            str = "getString(R.string.mp_ad…o_mode_one_device_active)";
        } else {
            string = getString(c.h.mp_ad_eco_mode_multiple_device_active, num);
            str = "getString(R.string.mp_ad…ple_device_active, count)";
        }
        f0.o(string, str);
        return string;
    }

    private final EcoModeViewModel M1() {
        return (EcoModeViewModel) this.f30411v.getValue();
    }

    private final void N1() {
        Intent intent = new Intent(getActivity(), EcoModeActivity.class);
        intent.putExtra("entry", "dashboard");
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public final void O1(boolean z10) {
        if (z10) {
            V1();
        }
    }

    private final void P1() {
        View.OnClickListener onClickListener;
        TPUnderlineButton tPUnderlineButton;
        ((n) N0()).f33455e.getTitle().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, M1().N2() ? c.f.mp_svg_arrow_end : c.f.mp_svg_arrow_down, 0);
        ((n) N0()).f33455e.setOnClickListener(new m2(this));
        TPSingleLineItemView tPSingleLineItemView = ((n) N0()).f33455e;
        f0.o(tPSingleLineItemView, "viewBinding.ecoModeV2DashboardTipTv");
        g.g(tPSingleLineItemView).r(new EcoModeAdvancedCardFragment$initView$2(this)).h(new EcoModeAdvancedCardFragment$initView$3(this)).g();
        if (M1().L2()) {
            ((n) N0()).f33454d.setText(c.h.mp_ad_eco_go_to_settings);
            tPUnderlineButton = ((n) N0()).f33454d;
            onClickListener = new n2(this);
        } else {
            tPUnderlineButton = ((n) N0()).f33454d;
            onClickListener = new o2(this);
        }
        tPUnderlineButton.setOnClickListener(onClickListener);
        Context context = ((n) N0()).getRoot().getContext();
        f0.o(context, "viewBinding.root.context");
        if (g.q(context)) {
            ((n) N0()).getRoot().setClickable(false);
            TPUnderlineButton tPUnderlineButton2 = ((n) N0()).f33454d;
            f0.o(tPUnderlineButton2, "viewBinding.ecoModeTurnOffTv");
            g.g(tPUnderlineButton2).g();
        } else {
            ((n) N0()).getRoot().setOnClickListener(new p2(this));
        }
        ScheduleProgressView scheduleProgressView = ((n) N0()).f33457g;
        f0.o(scheduleProgressView, "viewBinding.nowProgress");
        d g10 = g.g(scheduleProgressView);
        String name = ImageView.class.getName();
        f0.o(name, "ImageView::class.java.name");
        g10.n(name);
    }

    /* access modifiers changed from: private */
    public static final void Q1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoModeAdvancedCardFragment, "this$0");
            ecoModeAdvancedCardFragment.J1();
        }
    }

    /* access modifiers changed from: private */
    public static final void R1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoModeAdvancedCardFragment, "this$0");
            ecoModeAdvancedCardFragment.N1();
        }
    }

    /* access modifiers changed from: private */
    public static final void S1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(ecoModeAdvancedCardFragment, "this$0");
            if (ecoModeAdvancedCardFragment.M1().O2()) {
                TPConstraintCardView b10 = ((n) ecoModeAdvancedCardFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeAdvancedCardFragment.e1(b10);
                return;
            }
            ecoModeAdvancedCardFragment.W1();
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeAdvancedCardFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(ecoModeAdvancedCardFragment, "this$0");
            ecoModeAdvancedCardFragment.N1();
        }
    }

    private final void V1() {
        androidx.fragment.app.f0 u10 = getParentFragmentManager().u();
        f0.o(u10, "parentFragmentManager.beginTransaction()");
        Fragment s02 = getParentFragmentManager().s0(f30401x);
        if (s02 != null) {
            u10.B(s02);
        }
        u10.r();
    }

    private final void W1() {
        b bVar = new b(requireContext());
        EcoModeViewModel M1 = M1();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b E0 = bVar.K(M1.g1(requireContext, this.f30409t));
        EcoModeViewModel M12 = M1();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        E0.n(M12.f1(requireContext2, this.f30409t, this.f30408s)).B(this.f30409t == 0 ? c.k.common_turn_off : c.k.common_skip, new q2(this)).r(c.k.common_cancel, new r2());
        androidx.appcompat.app.c a10 = bVar.a();
        f0.o(a10, "builder.create()");
        a10.show();
    }

    /* access modifiers changed from: private */
    public static final void X1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void Y1(EcoModeAdvancedCardFragment ecoModeAdvancedCardFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeAdvancedCardFragment, "this$0");
        ecoModeAdvancedCardFragment.M1().D0(ecoModeAdvancedCardFragment.f30409t);
    }

    private final void Z1() {
        if (this.f30404o) {
            k2();
        } else {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public static final void a2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:68:0x012d, code lost:
        if ((r0 != null ? kotlin.jvm.internal.f0.g(r0.getEnable(), java.lang.Boolean.TRUE) : false) != false) goto L_0x0131;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void e2() {
        /*
            r6 = this;
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            r1 = 0
            if (r0 == 0) goto L_0x000a
            java.lang.Long r0 = r0.getSystemTime()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0096
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x0018
            java.lang.Integer r0 = r0.getTimezone()
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            if (r0 == 0) goto L_0x0096
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r4 = r6.f30408s
            if (r4 == 0) goto L_0x002b
            boolean r4 = r4.isDevicePhoneTimeDifferent()
            if (r4 != r2) goto L_0x002b
            r4 = r2
            goto L_0x002c
        L_0x002b:
            r4 = r3
        L_0x002c:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r5 = r6.f30408s
            kotlin.jvm.internal.f0.m(r5)
            java.lang.Integer r5 = r5.getTimezone()
            kotlin.jvm.internal.f0.m(r5)
            int r5 = r5.intValue()
            int r5 = r5 * 60
            int r5 = r5 * 1000
            int r0 = r0.getRawOffset()
            if (r5 != r0) goto L_0x004b
            if (r4 == 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r0 = r1
            goto L_0x0057
        L_0x004b:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Integer r0 = r0.getTimezone()
            kotlin.jvm.internal.f0.m(r0)
        L_0x0057:
            r6.f30410u = r0
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x0062
            java.util.Calendar r0 = r0.getDeviceCalendar()
            goto L_0x0063
        L_0x0062:
            r0 = r1
        L_0x0063:
            if (r0 == 0) goto L_0x0096
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r0 = r0.f33452b
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r6.M1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r5 = r6.f30408s
            if (r5 == 0) goto L_0x007a
            java.util.Calendar r5 = r5.getDeviceCalendar()
            goto L_0x007b
        L_0x007a:
            r5 = r1
        L_0x007b:
            kotlin.jvm.internal.f0.m(r5)
            int r4 = r4.b1(r5)
            r0.m(r4)
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_active_dashboard_title
            java.lang.String r4 = r6.getString(r4)
            r0.setTitleText((java.lang.String) r4)
        L_0x0096:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r6.M1()
            boolean r0 = r0.N2()
            if (r0 == 0) goto L_0x00c2
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x00af
            java.lang.Boolean r0 = r0.isActive()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x00b0
        L_0x00af:
            r0 = r3
        L_0x00b0:
            if (r0 == 0) goto L_0x00b5
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_active_dashboard_title
            goto L_0x00b7
        L_0x00b5:
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_inactive
        L_0x00b7:
            t1.c r4 = r6.N0()
            j7.n r4 = (j7.n) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f33455e
            r4.setTitleText((int) r0)
        L_0x00c2:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r6.M1()
            boolean r0 = r0.N2()
            if (r0 == 0) goto L_0x00ee
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r4 = r6.f30408s
            if (r4 == 0) goto L_0x00e3
            java.lang.Boolean r4 = r4.isActive()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            goto L_0x00e4
        L_0x00e3:
            r4 = r3
        L_0x00e4:
            if (r4 == 0) goto L_0x00e9
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_on_leaf
            goto L_0x00eb
        L_0x00e9:
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_off_leaf
        L_0x00eb:
            r0.setStartIcon((int) r4)
        L_0x00ee:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x00f7
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            goto L_0x00f8
        L_0x00f7:
            r0 = r1
        L_0x00f8:
            if (r0 == 0) goto L_0x0161
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x0102
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
        L_0x0102:
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r0 = r1.getScheduleMode()
            java.lang.String r4 = "always"
            boolean r0 = kotlin.jvm.internal.f0.g(r4, r0)
            if (r0 != 0) goto L_0x0130
            java.lang.String r0 = "auto"
            java.lang.String r1 = r1.getType()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x0130
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            if (r0 == 0) goto L_0x012c
            java.lang.Boolean r0 = r0.getEnable()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            goto L_0x012d
        L_0x012c:
            r0 = r3
        L_0x012d:
            if (r0 == 0) goto L_0x0130
            goto L_0x0131
        L_0x0130:
            r2 = r3
        L_0x0131:
            r6.f30405p = r2
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            android.widget.ImageView r0 = r0.f33456f
            boolean r1 = r6.f30405p
            r2 = 8
            if (r1 != 0) goto L_0x0147
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x0147
            r1 = r3
            goto L_0x0148
        L_0x0147:
            r1 = r2
        L_0x0148:
            r0.setVisibility(r1)
            t1.c r0 = r6.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            boolean r1 = r6.f30404o
            if (r1 == 0) goto L_0x0158
            goto L_0x0159
        L_0x0158:
            r3 = r2
        L_0x0159:
            r0.setVisibility(r3)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30408s
            r6.g2(r0)
        L_0x0161:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment.e2():void");
    }

    /* access modifiers changed from: private */
    public final void f2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        if (ecoModeAdvancedSettingsInfo == null || !f0.g(ecoModeAdvancedSettingsInfo.getHasSetEcoMode(), Boolean.TRUE) || f0.g(ecoModeAdvancedSettingsInfo.getEnable(), Boolean.FALSE)) {
            ((n) N0()).f33453c.setVisibility(8);
            ((n) N0()).f33455e.setVisibility(8);
            ((n) N0()).f33452b.setVisibility(8);
            ((n) N0()).f33455e.getStartIcon().setVisibility(8);
            ((n) N0()).f33454d.setVisibility(8);
            ((n) N0()).f33456f.setVisibility(8);
            return;
        }
        this.f30408s = ecoModeAdvancedSettingsInfo;
        boolean z10 = true;
        if (!ecoModeAdvancedSettingsInfo.isHideSkip()) {
            z10 = false;
        }
        this.f30407r = z10;
        ((n) N0()).f33453c.setVisibility(0);
        ((n) N0()).f33455e.setVisibility(0);
        ((n) N0()).f33455e.getStartIcon().setVisibility(0);
        ((n) N0()).f33454d.setVisibility(0);
        if (M1().L2()) {
            j2();
            Z1();
            return;
        }
        e2();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r10.getPowerMode();
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0124  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void g2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L_0x000e
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.getPowerMode()
            if (r1 == 0) goto L_0x000e
            java.lang.String r1 = r1.getScheduleMode()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            java.lang.String r2 = "always"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            java.lang.String r2 = "requireContext()"
            r3 = 1
            r4 = 8
            r5 = 0
            if (r1 != 0) goto L_0x0152
            if (r10 == 0) goto L_0x002a
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.getPowerMode()
            if (r1 == 0) goto L_0x002a
            java.lang.String r1 = r1.getType()
            goto L_0x002b
        L_0x002a:
            r1 = r0
        L_0x002b:
            java.lang.String r6 = "auto"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r6)
            if (r1 == 0) goto L_0x0035
            goto L_0x0152
        L_0x0035:
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r1 = r1.f33452b
            boolean r7 = r9.f30404o
            if (r7 == 0) goto L_0x0043
            r7 = r5
            goto L_0x0044
        L_0x0043:
            r7 = r4
        L_0x0044:
            r1.setVisibility(r7)
            if (r10 == 0) goto L_0x0054
            java.lang.Boolean r1 = r10.getCanSkipSchedule()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r7)
            goto L_0x0055
        L_0x0054:
            r1 = r5
        L_0x0055:
            r9.f30406q = r1
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            com.tplink.design.button.TPUnderlineButton r1 = r1.f33454d
            boolean r7 = r9.f30407r
            if (r7 != 0) goto L_0x006c
            boolean r7 = r9.f30406q
            if (r7 == 0) goto L_0x006c
            boolean r7 = r9.f30404o
            if (r7 == 0) goto L_0x006c
            r4 = r5
        L_0x006c:
            r1.setVisibility(r4)
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            com.tplink.design.button.TPUnderlineButton r1 = r1.f33454d
            if (r10 == 0) goto L_0x0084
            java.lang.Boolean r4 = r10.isActive()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r7)
            goto L_0x0085
        L_0x0084:
            r4 = r5
        L_0x0085:
            if (r4 == 0) goto L_0x00a6
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r10.getPowerMode()
            if (r4 == 0) goto L_0x0092
            java.lang.String r4 = r4.getBeyondScheduleMode()
            goto L_0x0093
        L_0x0092:
            r4 = r0
        L_0x0093:
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r6)
            if (r4 == 0) goto L_0x00a3
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r9.M1()
            boolean r4 = r4.A2(r10)
            if (r4 == 0) goto L_0x00a6
        L_0x00a3:
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_skip_current
            goto L_0x00a8
        L_0x00a6:
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_skip_next
        L_0x00a8:
            r1.setText(r4)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r9.M1()
            if (r10 == 0) goto L_0x00bc
            java.lang.Boolean r4 = r10.isActive()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r6)
            goto L_0x00bd
        L_0x00bc:
            r4 = r5
        L_0x00bd:
            boolean r1 = r1.X2(r4, r10)
            r4 = 2
            if (r1 == 0) goto L_0x00c6
            r1 = r3
            goto L_0x00c7
        L_0x00c6:
            r1 = r4
        L_0x00c7:
            r9.f30409t = r1
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r9.M1()
            boolean r1 = r1.N2()
            if (r1 == 0) goto L_0x00e0
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r9.M1()
            int r0 = r0.R0()
            java.lang.String r0 = r9.getString(r0)
            goto L_0x00fb
        L_0x00e0:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r9.M1()
            android.content.Context r6 = r9.requireContext()
            kotlin.jvm.internal.f0.o(r6, r2)
            if (r10 == 0) goto L_0x00f7
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r7 = r10.getPowerMode()
            if (r7 == 0) goto L_0x00f7
            java.lang.String r0 = r7.getType()
        L_0x00f7:
            java.lang.String r0 = r1.X0(r6, r0)
        L_0x00fb:
            java.lang.String r1 = "if (viewModel.isEcoModeA…Mode?.type)\n            }"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r9.M1()
            boolean r1 = r1.N2()
            if (r1 == 0) goto L_0x010d
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_saving_inactive_state_tip
            goto L_0x010f
        L_0x010d:
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_saving_inactive_state_tip
        L_0x010f:
            t1.c r6 = r9.N0()
            j7.n r6 = (j7.n) r6
            android.widget.TextView r6 = r6.f33453c
            if (r10 == 0) goto L_0x0124
            java.lang.Boolean r7 = r10.isActive()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r8)
            goto L_0x0125
        L_0x0124:
            r7 = r5
        L_0x0125:
            if (r7 == 0) goto L_0x0133
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r7 = r9.M1()
            boolean r7 = r7.Y2(r10)
            if (r7 != 0) goto L_0x0133
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_saving_active_state_tip
        L_0x0133:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r5] = r0
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r9.M1()
            android.content.Context r5 = r9.requireContext()
            kotlin.jvm.internal.f0.o(r5, r2)
            java.lang.Integer r2 = r9.f30410u
            java.lang.String r10 = r0.K1(r5, r10, r2)
            r4[r3] = r10
            java.lang.String r10 = r9.getString(r1, r4)
            r6.setText(r10)
            goto L_0x01c1
        L_0x0152:
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r1 = r1.f33452b
            r1.setVisibility(r4)
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            com.tplink.design.button.TPUnderlineButton r1 = r1.f33454d
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_turn_off
            r1.setText(r6)
            t1.c r1 = r9.N0()
            j7.n r1 = (j7.n) r1
            android.widget.TextView r1 = r1.f33453c
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_dashboard_always_mode_tip
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r7 = r9.M1()
            boolean r7 = r7.N2()
            if (r7 == 0) goto L_0x018d
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r10 = r9.M1()
            int r10 = r10.R0()
            java.lang.String r10 = r9.getString(r10)
            goto L_0x01a6
        L_0x018d:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r7 = r9.M1()
            android.content.Context r8 = r9.requireContext()
            kotlin.jvm.internal.f0.o(r8, r2)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r10 = r10.getPowerMode()
            if (r10 == 0) goto L_0x01a2
            java.lang.String r0 = r10.getType()
        L_0x01a2:
            java.lang.String r10 = r7.X0(r8, r0)
        L_0x01a6:
            r3[r5] = r10
            java.lang.String r10 = r9.getString(r6, r3)
            r1.setText(r10)
            t1.c r10 = r9.N0()
            j7.n r10 = (j7.n) r10
            com.tplink.design.button.TPUnderlineButton r10 = r10.f33454d
            boolean r0 = r9.f30404o
            if (r0 == 0) goto L_0x01bc
            r4 = r5
        L_0x01bc:
            r10.setVisibility(r4)
            r9.f30409t = r5
        L_0x01c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment.g2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):void");
    }

    /* access modifiers changed from: private */
    public final void h2(com.tplink.apps.feature.ecomode.advanced.bean.a aVar) {
        Float f10;
        Integer h10;
        if (aVar != null) {
            if (aVar.h() == null || aVar.j() == null || ((h10 = aVar.h()) != null && h10.intValue() == 0)) {
                f10 = null;
            } else {
                Integer h11 = aVar.h();
                f0.m(h11);
                Integer h12 = aVar.h();
                f0.m(h12);
                Integer j10 = aVar.j();
                f0.m(j10);
                f10 = Float.valueOf(((float) h11.intValue()) / (((float) h12.intValue()) + ((float) j10.intValue())));
            }
            ((n) N0()).f33457g.c(aVar.g(), aVar.i(), f10);
        }
    }

    /* access modifiers changed from: private */
    public final void i2(List<com.tplink.apps.data.ecomode.advanced.model.d> list) {
        ((n) N0()).f33452b.n(list, M1().N2());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: java.lang.Integer} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.CharSequence] */
    /* JADX WARNING: type inference failed for: r2v19 */
    /* JADX WARNING: type inference failed for: r2v20 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j2() {
        /*
            r10 = this;
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r10.M1()
            int r0 = r0.h1()
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == r1) goto L_0x005f
            r1 = 3
            if (r0 == r1) goto L_0x0050
            r1 = 4
            if (r0 == r1) goto L_0x0037
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_dashboard_always_mode_tip
            java.lang.Object[] r2 = new java.lang.Object[r3]
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r10.M1()
            int r5 = r5.R0()
            java.lang.String r5 = r10.getString(r5)
            r2[r4] = r5
            java.lang.String r1 = r10.getString(r1, r2)
        L_0x0032:
            r0.setText(r1)
            goto L_0x0189
        L_0x0037:
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r1 = r10.f30408s
            if (r1 == 0) goto L_0x004b
            int r1 = r1.getEcoActiveDeviceCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L_0x004b:
            java.lang.String r1 = r10.L1(r2)
            goto L_0x0032
        L_0x0050:
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_smart_tip
            r0.setText(r1)
            goto L_0x0189
        L_0x005f:
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r5 = r10.f30408s
            if (r5 == 0) goto L_0x006f
            boolean r5 = r5.isDevicePhoneTimeDifferent()
            if (r5 != r3) goto L_0x006f
            r5 = r3
            goto L_0x0070
        L_0x006f:
            r5 = r4
        L_0x0070:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r6 = r10.f30408s
            if (r6 == 0) goto L_0x0079
            java.lang.Integer r6 = r6.getTimezone()
            goto L_0x007a
        L_0x0079:
            r6 = r2
        L_0x007a:
            if (r6 == 0) goto L_0x00a5
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r6 = r10.f30408s
            kotlin.jvm.internal.f0.m(r6)
            java.lang.Integer r6 = r6.getTimezone()
            kotlin.jvm.internal.f0.m(r6)
            int r6 = r6.intValue()
            int r6 = r6 * 60
            int r6 = r6 * 1000
            int r0 = r0.getRawOffset()
            if (r6 != r0) goto L_0x0098
            if (r5 == 0) goto L_0x00a5
        L_0x0098:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r10.f30408s
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Integer r0 = r0.getTimezone()
            kotlin.jvm.internal.f0.m(r0)
            goto L_0x00a6
        L_0x00a5:
            r0 = r2
        L_0x00a6:
            r10.f30410u = r0
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r10.M1()
            java.lang.String r0 = r0.z1()
            java.lang.String r5 = "requireContext()"
            if (r0 != 0) goto L_0x012e
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = r10.f30408s
            if (r2 == 0) goto L_0x00cb
            java.lang.Boolean r2 = r2.isActive()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r6)
            goto L_0x00cc
        L_0x00cb:
            r2 = r4
        L_0x00cc:
            if (r2 == 0) goto L_0x00dd
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r10.M1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r6 = r10.f30408s
            boolean r2 = r2.Y2(r6)
            if (r2 != 0) goto L_0x00dd
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_saving_active_state_tip
            goto L_0x00df
        L_0x00dd:
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_saving_inactive_state_tip
        L_0x00df:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r6 = r10.M1()
            int r6 = r6.R0()
            java.lang.String r6 = r10.getString(r6)
            r1[r4] = r6
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r6 = r10.M1()
            android.content.Context r7 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r7, r5)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r8 = r10.f30408s
            java.lang.Integer r9 = r10.f30410u
            java.lang.String r6 = r6.K1(r7, r8, r9)
            r1[r3] = r6
            java.lang.String r1 = r10.getString(r2, r1)
            r0.setText(r1)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r10.f30408s
            if (r0 == 0) goto L_0x011a
            java.lang.Boolean r0 = r0.isActive()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            goto L_0x011b
        L_0x011a:
            r0 = r4
        L_0x011b:
            if (r0 == 0) goto L_0x0189
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r10.M1()
            android.content.Context r1 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r1, r5)
            java.lang.String r2 = ""
            r0.P0(r2, r1)
            goto L_0x0189
        L_0x012e:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r10.M1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r10.M1()
            java.lang.String r1 = r1.z1()
            kotlin.jvm.internal.f0.m(r1)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r0.j1(r1)
            t1.c r1 = r10.N0()
            j7.n r1 = (j7.n) r1
            android.widget.TextView r1 = r1.f33453c
            if (r0 == 0) goto L_0x0160
            android.content.Context r2 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r2, r5)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r6 = r10.M1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r6 = r6.k1()
            java.lang.Integer r7 = r10.f30410u
            java.lang.String r2 = com.tplink.apps.feature.ecomode.advanced.widget.a.x(r0, r2, r6, r7)
        L_0x0160:
            r1.setText(r2)
            if (r0 == 0) goto L_0x0170
            java.lang.Boolean r0 = r0.isActive()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            goto L_0x0171
        L_0x0170:
            r0 = r4
        L_0x0171:
            if (r0 == 0) goto L_0x0189
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r10.M1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r10.M1()
            java.lang.String r1 = r1.z1()
            android.content.Context r2 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r2, r5)
            r0.P0(r1, r2)
        L_0x0189:
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r1 = r10.f30408s
            if (r1 == 0) goto L_0x019d
            boolean r1 = r1.isEcoAutoActive()
            if (r1 != r3) goto L_0x019d
            r1 = r3
            goto L_0x019e
        L_0x019d:
            r1 = r4
        L_0x019e:
            if (r1 == 0) goto L_0x01a3
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_active_dashboard_title
            goto L_0x01a5
        L_0x01a3:
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_inactive
        L_0x01a5:
            r0.setTitleText((int) r1)
            t1.c r0 = r10.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r1 = r10.f30408s
            if (r1 == 0) goto L_0x01bb
            boolean r1 = r1.isEcoAutoActive()
            if (r1 != r3) goto L_0x01bb
            goto L_0x01bc
        L_0x01bb:
            r3 = r4
        L_0x01bc:
            if (r3 == 0) goto L_0x01c1
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_on_leaf
            goto L_0x01c3
        L_0x01c1:
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_off_leaf
        L_0x01c3:
            r0.setStartIcon((int) r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment.j2():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x008b, code lost:
        if ((r2 != null ? kotlin.jvm.internal.f0.g(r2.isActive(), java.lang.Boolean.TRUE) : false) != false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0067, code lost:
        if ((r2 != null ? kotlin.jvm.internal.f0.g(r2.isActive(), java.lang.Boolean.TRUE) : false) != false) goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k2() {
        /*
            r5 = this;
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            android.widget.ImageView r0 = r0.f33456f
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r0 = r0.f33452b
            r0.setVisibility(r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r5.M1()
            int r0 = r0.h1()
            r2 = 2
            r3 = 0
            if (r0 != r2) goto L_0x008f
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f33454d
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView r0 = r0.f33457g
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r5.M1()
            java.lang.String r2 = r2.z1()
            if (r2 != 0) goto L_0x006a
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = r5.f30408s
            if (r2 == 0) goto L_0x0066
            java.lang.Boolean r2 = r2.isActive()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            goto L_0x0067
        L_0x0066:
            r2 = r3
        L_0x0067:
            if (r2 == 0) goto L_0x00b8
            goto L_0x008d
        L_0x006a:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r5.M1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r5.M1()
            java.lang.String r4 = r4.z1()
            kotlin.jvm.internal.f0.m(r4)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r2 = r2.j1(r4)
            if (r2 == 0) goto L_0x008a
            java.lang.Boolean r2 = r2.isActive()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            goto L_0x008b
        L_0x008a:
            r2 = r3
        L_0x008b:
            if (r2 == 0) goto L_0x00b8
        L_0x008d:
            r1 = r3
            goto L_0x00b8
        L_0x008f:
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33455e
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            android.widget.TextView r0 = r0.f33453c
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f33454d
            r0.setVisibility(r3)
            t1.c r0 = r5.N0()
            j7.n r0 = (j7.n) r0
            com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView r0 = r0.f33457g
        L_0x00b8:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeAdvancedCardFragment.k2():void");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public final void U1() {
        M1().o3();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = this.f30408s;
        if (ecoModeAdvancedSettingsInfo != null) {
            boolean z10 = false;
            if (ecoModeAdvancedSettingsInfo != null ? f0.g(ecoModeAdvancedSettingsInfo.getHasSetEcoMode(), Boolean.TRUE) : false) {
                EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo2 = this.f30408s;
                if (ecoModeAdvancedSettingsInfo2 != null) {
                    z10 = f0.g(ecoModeAdvancedSettingsInfo2.getEnable(), Boolean.TRUE);
                }
                if (!z10) {
                    return;
                }
                if (M1().L2()) {
                    Z1();
                } else {
                    e2();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        U1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        P1();
        this.f30404o = !M1().N2();
        M1().l1().j(getViewLifecycleOwner(), new s2(new EcoModeAdvancedCardFragment$subscribeViewModel$1(this)));
        if (M1().L2()) {
            M1().j3();
            SingleLiveEvent2<com.tplink.apps.feature.ecomode.advanced.bean.a> T1 = M1().T1();
            x viewLifecycleOwner = getViewLifecycleOwner();
            f0.o(viewLifecycleOwner, "viewLifecycleOwner");
            T1.j(viewLifecycleOwner, new t2(new EcoModeAdvancedCardFragment$subscribeViewModel$2(this)));
            return;
        }
        M1().W1().j(getViewLifecycleOwner(), new u2(new EcoModeAdvancedCardFragment$subscribeViewModel$3(this)));
        SingleLiveEvent2<Boolean> q22 = M1().q2();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        q22.j(viewLifecycleOwner2, new v2(new EcoModeAdvancedCardFragment$subscribeViewModel$4(this)));
        M1().o3();
    }
}
