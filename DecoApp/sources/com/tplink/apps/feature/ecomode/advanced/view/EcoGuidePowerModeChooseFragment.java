package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeIntroduceFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b5\u00106J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0002J$\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010!\u001a\u00020 H\u0016R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010)\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00104\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/v;", "", "type", "Lkotlin/d1;", "P1", "L1", "S1", "N1", "X1", "Y1", "", "position", "size", "Q1", "Z1", "O1", "a2", "I1", "f2", "R1", "c2", "K1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "J1", "l1", "", "m", "o", "I", "viewPagerIndex", "p", "curIndex", "q", "Z", "isBottomSheet", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "r", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "mViewModel", "s", "isClickEnterButton", "t", "Ljava/lang/String;", "deviceId", "<init>", "()V", "u", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoGuidePowerModeChooseFragment extends Hilt_EcoGuidePowerModeChooseFragment<v> {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f30341u = new a((u) null);

    /* renamed from: v  reason: collision with root package name */
    private static sb.c f30342v;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f30343o;

    /* renamed from: p  reason: collision with root package name */
    private int f30344p = -1;

    /* renamed from: q  reason: collision with root package name */
    private boolean f30345q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f30346r = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoGuidePowerModeChooseFragment$special$$inlined$activityViewModels$default$1(this), new EcoGuidePowerModeChooseFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoGuidePowerModeChooseFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f30347s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private String f30348t = "";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment$a;", "", "Lcom/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment;", "a", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final EcoGuidePowerModeChooseFragment a() {
            return new EcoGuidePowerModeChooseFragment();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoGuidePowerModeChooseFragment f30349a;

        b(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
            this.f30349a = ecoGuidePowerModeChooseFragment;
        }

        public void onPageSelected(int i10) {
            EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment;
            int i11;
            int C1 = this.f30349a.f30343o;
            if (C1 == 1) {
                ecoGuidePowerModeChooseFragment = this.f30349a;
                i11 = c.h.mp_ad_eco_mode_v2_efficient;
            } else if (C1 != 2) {
                ecoGuidePowerModeChooseFragment = this.f30349a;
                i11 = c.h.mp_ad_eco_mode_v2_balanced;
            } else {
                ecoGuidePowerModeChooseFragment = this.f30349a;
                i11 = c.h.mp_ad_eco_mode_v2_standby;
            }
            String string = ecoGuidePowerModeChooseFragment.getString(i11);
            f0.o(string, "when (viewPagerIndex) {\n…lanced)\n                }");
            EcoGuidePowerModeChooseFragment.B1(this.f30349a).f33576h.announceForAccessibility(this.f30349a.getString(c.h.mp_ad_eco_mode_accessibility_switch_to_mode, string));
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment$c", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "g", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends FragmentStateAdapter {
        c(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
            super((Fragment) ecoGuidePowerModeChooseFragment);
        }

        @NotNull
        public Fragment g(int i10) {
            EcoGuidePowerModeIntroduceFragment.a aVar;
            String str;
            if (i10 == 1) {
                aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
                str = "low_power";
            } else if (i10 != 2) {
                aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
                str = "normal_power";
            } else {
                aVar = EcoGuidePowerModeIntroduceFragment.f30352r;
                str = "super_low_power";
            }
            return aVar.a(str);
        }

        public int getItemCount() {
            return 3;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment$d", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoGuidePowerModeChooseFragment f30350a;

        d(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
            this.f30350a = ecoGuidePowerModeChooseFragment;
        }

        /* access modifiers changed from: private */
        public static final void b(View view, EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
            f0.p(view, "$view");
            f0.p(ecoGuidePowerModeChooseFragment, "this$0");
            view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (EcoGuidePowerModeChooseFragment.B1(ecoGuidePowerModeChooseFragment).f33576h.getHeight() != view.getMeasuredHeight()) {
                ViewGroup.LayoutParams layoutParams = EcoGuidePowerModeChooseFragment.B1(ecoGuidePowerModeChooseFragment).f33576h.getLayoutParams();
                f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = view.getMeasuredHeight();
                EcoGuidePowerModeChooseFragment.B1(ecoGuidePowerModeChooseFragment).f33576h.setLayoutParams(bVar);
            }
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            this.f30350a.f30343o = i10;
            this.f30350a.Z1();
            List<Fragment> I0 = this.f30350a.getChildFragmentManager().I0();
            f0.o(I0, "childFragmentManager.fragments");
            if (i10 < I0.size() && I0.get(i10) != null) {
                View view = this.f30350a.getChildFragmentManager().I0().get(this.f30350a.Q1(i10, I0.size())).getView();
                if (view != null) {
                    view.post(new s0(view, this.f30350a));
                }
            }
        }
    }

    public static final /* synthetic */ v B1(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment) {
        return (v) ecoGuidePowerModeChooseFragment.N0();
    }

    /* access modifiers changed from: private */
    public final void I1() {
        f.a(this).s0();
    }

    private final void K1() {
        EcoModeDeviceItem i12 = M1().i1();
        PowerModeBean powerMode = i12 != null ? i12.getPowerMode() : null;
        if (powerMode != null) {
            powerMode.setType(N1());
        }
        I1();
    }

    private final void L1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("device_id", "");
            f0.o(string, "it.getString(DEVICE_ID, \"\")");
            this.f30348t = string;
        }
    }

    private final EcoModeViewModel M1() {
        return (EcoModeViewModel) this.f30346r.getValue();
    }

    private final String N1() {
        int i10 = this.f30343o;
        return i10 != 1 ? i10 != 2 ? "normal_power" : "super_low_power" : "low_power";
    }

    private final String O1() {
        String str;
        String str2;
        int i10 = this.f30343o;
        if (i10 == 1) {
            str2 = getString(c.h.mp_ad_eco_mode_v2_mode_efficient);
            str = "getString(R.string.mp_ad…o_mode_v2_mode_efficient)";
        } else if (i10 != 2) {
            str2 = getString(c.h.mp_ad_eco_mode_v2_mode_balanced);
            str = "getString(R.string.mp_ad…co_mode_v2_mode_balanced)";
        } else {
            str2 = getString(c.h.mp_ad_eco_mode_v2_mode_standby);
            str = "getString(R.string.mp_ad_eco_mode_v2_mode_standby)";
        }
        f0.o(str2, str);
        return str2;
    }

    private final void P1(String str) {
        this.f30343o = f0.g(str, "super_low_power") ? 2 : f0.g(str, "low_power") ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public final int Q1(int i10, int i11) {
        int i12 = this.f30344p;
        return i12 != 1 ? i12 != 2 ? i10 : (i11 - 1) - i10 : (i10 + 2) % 3;
    }

    private final void R1() {
        if (this.f30343o == 0) {
            K1();
        } else {
            c2();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b4, code lost:
        if (r0 != null) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void S1() {
        /*
            r4 = this;
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            com.tplink.design.text.TPTextView r0 = r0.f33575g
            boolean r1 = r4.f30345q
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L_0x0011
            r1 = r3
            goto L_0x0012
        L_0x0011:
            r1 = r2
        L_0x0012:
            r0.setVisibility(r1)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            a7.g r0 = r0.f33578j
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            boolean r1 = r4.f30345q
            if (r1 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r2 = r3
        L_0x0025:
            r0.setVisibility(r2)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            a7.g r0 = r0.f33578j
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_power_saving_mode
            java.lang.String r1 = r4.getString(r1)
            r0.setTitle(r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            java.lang.String r0 = r0.z1()
            if (r0 == 0) goto L_0x0060
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r1 = r4.M1()
            java.lang.String r1 = r1.z1()
            kotlin.jvm.internal.f0.m(r1)
        L_0x0054:
            java.lang.String r0 = r0.d2(r1)
        L_0x0058:
            r4.P1(r0)
            int r0 = r4.f30343o
            r4.f30344p = r0
            goto L_0x00b7
        L_0x0060:
            java.lang.String r0 = r4.f30348t
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x006a
            r0 = 1
            goto L_0x006b
        L_0x006a:
            r0 = r3
        L_0x006b:
            if (r0 == 0) goto L_0x008a
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r0.i1()
            if (r0 == 0) goto L_0x0083
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 == 0) goto L_0x0083
            java.lang.String r0 = r0.getType()
            if (r0 != 0) goto L_0x0058
        L_0x0083:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            java.lang.String r1 = r4.f30348t
            goto L_0x0054
        L_0x008a:
            boolean r0 = r4.f30345q
            if (r0 == 0) goto L_0x00ac
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getType()
            if (r0 == 0) goto L_0x00b7
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.P1()
            java.lang.String r0 = r0.getType()
            r4.P1(r0)
            goto L_0x00b7
        L_0x00ac:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r4.M1()
            java.lang.String r0 = r0.O1()
            if (r0 == 0) goto L_0x00b7
            goto L_0x0058
        L_0x00b7:
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f33576h
            int r1 = r4.f30343o
            r0.setCurrentItem(r1, r3)
            r4.Z1()
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            com.google.android.material.chip.Chip r0 = r0.f33571c
            com.tplink.apps.feature.ecomode.advanced.view.m0 r1 = new com.tplink.apps.feature.ecomode.advanced.view.m0
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            com.google.android.material.chip.Chip r0 = r0.f33572d
            com.tplink.apps.feature.ecomode.advanced.view.n0 r1 = new com.tplink.apps.feature.ecomode.advanced.view.n0
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            com.google.android.material.chip.Chip r0 = r0.f33577i
            com.tplink.apps.feature.ecomode.advanced.view.o0 r1 = new com.tplink.apps.feature.ecomode.advanced.view.o0
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f33570b
            com.tplink.apps.feature.ecomode.advanced.view.p0 r1 = new com.tplink.apps.feature.ecomode.advanced.view.p0
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            t1.c r0 = r4.N0()
            j7.v r0 = (j7.v) r0
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f33576h
            com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeChooseFragment$b r1 = new com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeChooseFragment$b
            r1.<init>(r4)
            r0.registerOnPageChangeCallback(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoGuidePowerModeChooseFragment.S1():void");
    }

    /* access modifiers changed from: private */
    public static final void T1(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, View view) {
        if (f30342v == null) {
            f30342v = new sb.c();
        }
        if (!f30342v.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoGuidePowerModeChooseFragment, "this$0");
            ecoGuidePowerModeChooseFragment.f30343o = 0;
            ((v) ecoGuidePowerModeChooseFragment.N0()).f33576h.setCurrentItem(ecoGuidePowerModeChooseFragment.f30343o, false);
            ecoGuidePowerModeChooseFragment.Z1();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, View view) {
        if (f30342v == null) {
            f30342v = new sb.c();
        }
        if (!f30342v.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoGuidePowerModeChooseFragment, "this$0");
            ecoGuidePowerModeChooseFragment.f30343o = 1;
            ((v) ecoGuidePowerModeChooseFragment.N0()).f33576h.setCurrentItem(ecoGuidePowerModeChooseFragment.f30343o, false);
            ecoGuidePowerModeChooseFragment.Z1();
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, View view) {
        if (f30342v == null) {
            f30342v = new sb.c();
        }
        if (!f30342v.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoGuidePowerModeChooseFragment, "this$0");
            ecoGuidePowerModeChooseFragment.f30343o = 2;
            ((v) ecoGuidePowerModeChooseFragment.N0()).f33576h.setCurrentItem(ecoGuidePowerModeChooseFragment.f30343o, false);
            ecoGuidePowerModeChooseFragment.Z1();
        }
    }

    /* access modifiers changed from: private */
    public static final void W1(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, View view) {
        if (f30342v == null) {
            f30342v = new sb.c();
        }
        boolean z10 = false;
        if (!f30342v.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoGuidePowerModeChooseFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoGuidePowerModeChooseFragment, "this$0");
            ((v) ecoGuidePowerModeChooseFragment.N0()).f33570b.setInProgress(false);
            if (ecoGuidePowerModeChooseFragment.f30348t.length() == 0) {
                z10 = true;
            }
            if (z10) {
                ecoGuidePowerModeChooseFragment.f30347s = true;
                if (ecoGuidePowerModeChooseFragment.f30343o != ecoGuidePowerModeChooseFragment.f30344p || ecoGuidePowerModeChooseFragment.f30345q) {
                    String N1 = ecoGuidePowerModeChooseFragment.N1();
                    if (ecoGuidePowerModeChooseFragment.f30345q) {
                        ecoGuidePowerModeChooseFragment.M1().v3(N1);
                        return;
                    } else if (ecoGuidePowerModeChooseFragment.M1().z1() == null) {
                        ecoGuidePowerModeChooseFragment.M1().O3(N1);
                        return;
                    } else {
                        ecoGuidePowerModeChooseFragment.K1();
                        EcoModeViewModel M1 = ecoGuidePowerModeChooseFragment.M1();
                        String z12 = ecoGuidePowerModeChooseFragment.M1().z1();
                        f0.m(z12);
                        M1.x0(z12);
                        return;
                    }
                }
            } else if (ecoGuidePowerModeChooseFragment.M1().L2() && ecoGuidePowerModeChooseFragment.f30343o != ecoGuidePowerModeChooseFragment.f30344p) {
                ecoGuidePowerModeChooseFragment.R1();
                return;
            }
            ecoGuidePowerModeChooseFragment.I1();
        }
    }

    private final void X1() {
        ((v) N0()).f33576h.setAdapter(new c(this));
        ((v) N0()).f33576h.setCurrentItem(this.f30343o, false);
        ((v) N0()).f33576h.setSaveEnabled(false);
        ((v) N0()).f33576h.setOffscreenPageLimit(3);
        ((v) N0()).f33573e.setViewPager(((v) N0()).f33576h);
        Y1();
    }

    private final void Y1() {
        ((v) N0()).f33576h.registerOnPageChangeCallback(new d(this));
    }

    /* access modifiers changed from: private */
    public final void Z1() {
        ((v) N0()).f33571c.setChecked(this.f30343o == 0);
        ((v) N0()).f33571c.setCheckedIconVisible(this.f30343o == 0);
        ((v) N0()).f33571c.setChipIconVisible(this.f30343o != 0);
        ((v) N0()).f33572d.setChecked(this.f30343o == 1);
        ((v) N0()).f33572d.setCheckedIconVisible(this.f30343o == 1);
        ((v) N0()).f33572d.setChipIconVisible(this.f30343o != 1);
        ((v) N0()).f33577i.setChecked(this.f30343o == 2);
        ((v) N0()).f33577i.setCheckedIconVisible(this.f30343o == 2);
        ((v) N0()).f33577i.setChipIconVisible(this.f30343o != 2);
        ((v) N0()).f33570b.setDefaultText((CharSequence) getString(c.h.mp_ad_eco_mode_v2_active_mode, O1()));
    }

    private final void a2() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.h.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).r(c.h.mp_ad_discard, new q0(this)).m(c.h.mp_ad_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void b2(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuidePowerModeChooseFragment, "this$0");
        ecoGuidePowerModeChooseFragment.I1();
    }

    private final void c2() {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(getString(c.h.mp_ad_eco_mode_setting_l2l3_tip, M1().c2(this.f30348t), O1(), O1())).B(c.h.mp_ad_set_anyway, new k0(this)).r(c.k.common_cancel, new l0(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void d2(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuidePowerModeChooseFragment, "this$0");
        ecoGuidePowerModeChooseFragment.K1();
    }

    /* access modifiers changed from: private */
    public static final void e2(EcoGuidePowerModeChooseFragment ecoGuidePowerModeChooseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoGuidePowerModeChooseFragment, "this$0");
        ecoGuidePowerModeChooseFragment.I1();
    }

    /* access modifiers changed from: private */
    public final void f2() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((v) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.advanced_setting_failed);
        f0.o(string, "getString(com.tplink.app….advanced_setting_failed)");
        companion.b(b10, string, EcoGuidePowerModeChooseFragment$showSwitchEcoTypeFailedSnackBar$1.f30351a);
    }

    /* access modifiers changed from: private */
    public static final void g2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J1 */
    public v q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        v d10 = v.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f30345q = getParentFragment() instanceof EcoGuideSheetFragment;
        L1();
        X1();
        setHasOptionsMenu(true);
        j1(((v) N0()).f33578j.f22378b);
        S1();
        if (!this.f30345q) {
            SingleLiveEvent2<Boolean> l22 = M1().l2();
            x viewLifecycleOwner = getViewLifecycleOwner();
            f0.o(viewLifecycleOwner, "viewLifecycleOwner");
            l22.j(viewLifecycleOwner, new r0(new EcoGuidePowerModeChooseFragment$subscribeViewModel$1(this)));
        }
        LinearLayout linearLayout = ((v) N0()).f33574f;
        f0.o(linearLayout, "viewBinding.modeCl");
        com.tplink.apps.feature.ecomode.advanced.widget.a.b(linearLayout, g.G(getContext(), 0.0f, 1, (Object) null), 0, 2, (Object) null);
        if (g.G(getContext(), 0.0f, 1, (Object) null)) {
            ViewGroup.LayoutParams layoutParams = ((v) N0()).f33572d.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).setMarginStart(0);
            ViewGroup.LayoutParams layoutParams2 = ((v) N0()).f33577i.getLayoutParams();
            f0.n(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).setMarginStart(0);
            return;
        }
        int dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_16);
        ViewGroup.LayoutParams layoutParams3 = ((v) N0()).f33572d.getLayoutParams();
        f0.n(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).setMarginStart(dimensionPixelSize);
        ViewGroup.LayoutParams layoutParams4 = ((v) N0()).f33577i.getLayoutParams();
        f0.n(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).setMarginStart(dimensionPixelSize);
    }

    public boolean m() {
        if (!(this.f30348t.length() > 0) || !M1().L2() || this.f30343o == this.f30344p) {
            return super.m();
        }
        a2();
        return true;
    }
}
