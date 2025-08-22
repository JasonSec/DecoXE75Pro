package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.s;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import j7.o0;
import j7.x;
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

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/x;", "Lkotlin/d1;", "B1", "F1", "E1", "Landroid/text/SpannableStringBuilder;", "C1", "H1", "", "type", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "A1", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "l1", "o", "Ljava/lang/String;", "curPowerMode", "", "p", "Z", "isRtl", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "q", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "<init>", "()V", "r", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuidePowerModeIntroduceFragment extends Hilt_EcoGuidePowerModeIntroduceFragment<x> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f30352r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f30353s = "power_mode";

    /* renamed from: t  reason: collision with root package name */
    private static c f30354t;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public String f30355o = "normal_power";
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f30356p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f30357q = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuidePowerModeIntroduceFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuidePowerModeIntroduceFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuidePowerModeIntroduceFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment$a;", "", "", "powerMode", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment;", "a", "POWER_MODE", "Ljava/lang/String;", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuidePowerModeIntroduceFragment a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putString(EcoGuidePowerModeIntroduceFragment.f30353s, str);
            EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment = new EcoGuidePowerModeIntroduceFragment();
            ecoGuidePowerModeIntroduceFragment.setArguments(bundle);
            return ecoGuidePowerModeIntroduceFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment$b", "Lcom/google/android/material/shape/s;", "", "length", "center", "interpolation", "Lcom/google/android/material/shape/p;", "shapePath", "Lkotlin/d1;", "b", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends s {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f30358c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ EcoGuidePowerModeIntroduceFragment f30359d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment, float f10) {
            super(f10, false);
            this.f30358c = str;
            this.f30359d = ecoGuidePowerModeIntroduceFragment;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0017, code lost:
            if (com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment.y1(r4.f30359d) != false) goto L_0x0019;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
            r6 = r5 / ((float) 6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
            if (com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment.y1(r4.f30359d) != false) goto L_0x001e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(float r5, float r6, float r7, @org.jetbrains.annotations.NotNull com.google.android.material.shape.p r8) {
            /*
                r4 = this;
                java.lang.String r0 = "shapePath"
                kotlin.jvm.internal.f0.p(r8, r0)
                java.lang.String r0 = "normal_power"
                java.lang.String r1 = r4.f30358c
                boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
                r1 = 5
                r2 = 6
                if (r0 == 0) goto L_0x0022
                com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment r6 = r4.f30359d
                boolean r6 = r6.f30356p
                if (r6 == 0) goto L_0x001e
            L_0x0019:
                float r6 = (float) r1
                float r6 = r6 * r5
                float r0 = (float) r2
                float r6 = r6 / r0
                goto L_0x0036
            L_0x001e:
                float r6 = (float) r2
                float r6 = r5 / r6
                goto L_0x0036
            L_0x0022:
                java.lang.String r0 = "low_power"
                java.lang.String r3 = r4.f30358c
                boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
                if (r0 == 0) goto L_0x002d
                goto L_0x0036
            L_0x002d:
                com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment r6 = r4.f30359d
                boolean r6 = r6.f30356p
                if (r6 == 0) goto L_0x0019
                goto L_0x001e
            L_0x0036:
                super.b(r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment.b.b(float, float, float, com.google.android.material.shape.p):void");
        }
    }

    private final MaterialShapeDrawable A1(String str) {
        n.b a10 = n.a();
        Resources resources = getResources();
        int i10 = b.f.tpds_all_dp_10;
        n m10 = a10.o(resources.getDimension(i10)).G(new b(str, this, getResources().getDimension(i10))).m();
        f0.o(m10, "private fun createArrowD…eturn shapeDrawable\n    }");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(m10);
        materialShapeDrawable.r0(Paint.Style.FILL);
        materialShapeDrawable.setTint(ContextCompat.getColor(requireContext(), b.e.tpds_color_bottom_sheet_card_background));
        return materialShapeDrawable;
    }

    private final void B1() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            boolean z10 = false;
            if (arguments != null && arguments.containsKey(f30353s)) {
                z10 = true;
            }
            if (z10) {
                this.f30355o = requireArguments().getString(f30353s);
            }
        }
    }

    private final SpannableStringBuilder C1() {
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String string = getString(c.h.mp_ad_eco_mode_v2_power_save_estimate);
        f0.o(string, "getString(R.string.mp_ad…e_v2_power_save_estimate)");
        return H.A(requireContext, string, c.d.mp_ad_svg_help_highlight_clickable, false, 16, 16, (a.c) null);
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel D1() {
        return (EcoModeViewModel) this.f30357q.getValue();
    }

    private final void E1() {
        TextView textView = ((x) N0()).f33608l;
        f0.o(textView, "viewBinding.powerModeTitle");
        g.g(textView).t();
        TPTwoLineItemView tPTwoLineItemView = ((x) N0()).f33609m;
        f0.o(tPTwoLineItemView, "viewBinding.powerSaveEstimate");
        g.g(tPTwoLineItemView).h(new EcoGuidePowerModeIntroduceFragment$initTalkBack$1(this)).r(new EcoGuidePowerModeIntroduceFragment$initTalkBack$2(this));
        Layer layer = ((x) N0()).f33615s;
        f0.o(layer, "viewBinding.wifiBandLl");
        g.g(layer).r(new EcoGuidePowerModeIntroduceFragment$initTalkBack$3(this));
        Layer layer2 = ((x) N0()).f33605i;
        f0.o(layer2, "viewBinding.lyLan");
        g.g(layer2).r(new EcoGuidePowerModeIntroduceFragment$initTalkBack$4(this));
        TextView textView2 = ((x) N0()).f33607k;
        f0.o(textView2, "viewBinding.powerModeDescription");
        g.g(textView2).r(new EcoGuidePowerModeIntroduceFragment$initTalkBack$5(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x01fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F1() {
        /*
            r7 = this;
            android.content.Context r0 = r7.requireContext()
            boolean r0 = com.tplink.libtputility.platform.a.o(r0)
            r7.f30356p = r0
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            android.text.SpannableStringBuilder r1 = r7.C1()
            r0.setTitleText((java.lang.CharSequence) r1)
            java.lang.String r0 = r7.f30355o
            java.lang.String r1 = "normal_power"
            boolean r1 = kotlin.jvm.internal.f0.g(r0, r1)
            r2 = 1
            r3 = 8
            r4 = 0
            if (r1 == 0) goto L_0x00b1
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33608l
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_mode_balanced
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33607k
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_balance_description
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_estimate_10_percentage
            java.lang.String r6 = r7.getString(r5)
            r2[r4] = r6
            java.lang.String r1 = r7.getString(r1, r2)
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            r0.setContentText((int) r5)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_wifi_moderate
            r0.setContentText((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l1_power
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l1_wifi
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33611o
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_switch_on
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33612p
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33613q
        L_0x00a1:
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33610n
            r0.setVisibility(r3)
            goto L_0x01f2
        L_0x00b1:
            java.lang.String r1 = "low_power"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0152
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33608l
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_mode_efficient
            r0.setText(r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.D1()
            boolean r0 = r0.b3()
            if (r0 == 0) goto L_0x00e9
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33607k
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_efficient_description
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_estimate_60_percentage
            java.lang.String r5 = r7.getString(r5)
            r2[r4] = r5
            java.lang.String r1 = r7.getString(r1, r2)
            goto L_0x00f7
        L_0x00e9:
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33607k
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_efficient_not_support_6g_description
            java.lang.String r1 = r7.getString(r1)
        L_0x00f7:
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_estimate_25_percentage
            r0.setContentText((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_wifi_reduced
            r0.setContentText((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l2_power
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l2_wifi
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33611o
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_switch_on
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33612p
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33613q
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_switch_off
            goto L_0x00a1
        L_0x0152:
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33608l
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_mode_standby
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33607k
            kotlin.jvm.internal.s0 r1 = kotlin.jvm.internal.s0.f92571a
            r1 = 2
            java.lang.Object[] r5 = new java.lang.Object[r1]
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_standby_descriptions
            java.lang.String r6 = r7.getString(r6)
            r5[r4] = r6
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_standby_description2
            java.lang.String r6 = r7.getString(r6)
            r5[r2] = r6
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r2 = "%s%s"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.String r2 = "format(format, *args)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r0.setText(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_estimate_35_percentage
            r0.setContentText((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_v2_wifi_minimal
            r0.setContentText((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l3_power
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33616t
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_l3_wifi
            r0.setEndIcon((int) r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33611o
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_switch_on
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33612p
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_switch_off
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33613q
            r0.setImageResource(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33610n
            r0.setVisibility(r4)
        L_0x01f2:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r7.D1()
            boolean r0 = r0.b3()
            if (r0 != 0) goto L_0x0212
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.TextView r0 = r0.f33600d
            r0.setVisibility(r3)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            android.widget.ImageView r0 = r0.f33613q
            r0.setVisibility(r3)
        L_0x0212:
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f33606j
            java.lang.String r1 = r7.f30355o
            com.google.android.material.shape.MaterialShapeDrawable r1 = r7.A1(r1)
            r0.setBackground(r1)
            t1.c r0 = r7.N0()
            j7.x r0 = (j7.x) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33609m
            com.tplink.apps.feature.ecomode.advanced.view.w0 r1 = new com.tplink.apps.feature.ecomode.advanced.view.w0
            r1.<init>(r7)
            r0.setOnClickListener(r1)
            r7.E1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment.F1():void");
    }

    /* access modifiers changed from: private */
    public static final void G1(EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment, View view) {
        if (f30354t == null) {
            f30354t = new sb.c();
        }
        if (!f30354t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(ecoGuidePowerModeIntroduceFragment, "this$0");
            ecoGuidePowerModeIntroduceFragment.H1();
        }
    }

    private final void H1() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(c.f.mp_svg_nav_help).z(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.f.mp_ad_sheet_power_save_estimate_help).g(new v0());
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, "TPModalBottomSheet");
    }

    /* access modifiers changed from: private */
    public static final void I1(TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(tPModalBottomSheet, "sheet");
        f0.p(view, "view");
        o0 a10 = o0.a(view);
        f0.o(a10, "bind(view)");
        a10.f33477b.setOnClickListener(new u0(tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public static final void J1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f30354t == null) {
            f30354t = new sb.c();
        }
        if (!f30354t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeIntroduceFragment", "showPowerSaveEstimateBottomSheet$lambda$2$lambda$1", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$sheet");
            tPModalBottomSheet.dismiss();
        }
    }

    public static final /* synthetic */ x w1(EcoGuidePowerModeIntroduceFragment ecoGuidePowerModeIntroduceFragment) {
        return (x) ecoGuidePowerModeIntroduceFragment.N0();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        B1();
        F1();
    }

    public void onStart() {
        super.onStart();
        super.onStart();
        ViewParent parent = ((x) N0()).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public x q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        x d10 = x.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
