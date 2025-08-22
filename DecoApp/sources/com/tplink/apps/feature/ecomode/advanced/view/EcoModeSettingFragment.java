package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.ecomode.advanced.model.DurationBean;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter;
import com.tplink.apps.feature.ecomode.advanced.adapter.EcoDeviceStatusAdapter;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoAutoGuideSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoDeviceStatusFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.t;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\bT\u0010UJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J\u0019\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002J\u001c\u0010\u001c\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\u0012\u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010\"\u001a\u00020\u0003H\u0002J\u001c\u0010#\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\b\u0010&\u001a\u00020\u0003H\u0002J\u001b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u000bH\u0002J$\u00104\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0014J\u0018\u00108\u001a\u00020\u00032\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u000207H\u0016J\u0012\u00109\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u000102H\u0014J\b\u0010:\u001a\u00020\u0003H\u0016J\b\u0010;\u001a\u00020\u0003H\u0014J\u0006\u0010<\u001a\u00020\u0003J&\u0010C\u001a\u00020B2\u0006\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020'2\u0006\u0010A\u001a\u00020@J\b\u0010D\u001a\u00020\u000bH\u0016J\u0010\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH\u0016R\u001b\u0010M\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006X"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/t;", "Lkotlin/d1;", "c2", "b2", "m2", "", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "list", "M2", "", "isSuccess", "Z1", "(Ljava/lang/Boolean;)V", "a2", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "settingInfo", "F2", "n2", "D2", "E2", "mEcoModeBean", "O2", "K2", "", "type", "mode", "G2", "H2", "J2", "Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "progress", "L2", "V1", "I2", "X1", "r2", "o2", "", "minuteTime", "Landroid/text/SpannableStringBuilder;", "l2", "(Ljava/lang/Integer;)Landroid/text/SpannableStringBuilder;", "status", "N2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "U1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "l1", "onResume", "h1", "d2", "resourceId", "time", "color", "Landroid/content/Context;", "context", "Landroid/text/SpannableString;", "W1", "m", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "Y1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "helpMenu", "q", "I", "mScaleFontSize28", "<init>", "()V", "r", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeSettingFragment extends Hilt_EcoModeSettingFragment<t> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f30443r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final long f30444s = 1000;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f30445t = "";

    /* renamed from: u  reason: collision with root package name */
    public static final float f30446u = 0.4f;

    /* renamed from: v  reason: collision with root package name */
    public static final float f30447v = 1.0f;

    /* renamed from: w  reason: collision with root package name */
    public static final int f30448w = 28;

    /* renamed from: x  reason: collision with root package name */
    private static sb.c f30449x;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30450o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeSettingFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeSettingFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoModeSettingFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private MenuItem f30451p;

    /* renamed from: q  reason: collision with root package name */
    private int f30452q = 28;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment$a;", "", "", "DELAY_MILLIS", "J", "", "DEVICE_NULL", "Ljava/lang/String;", "", "FONT_SIZE_28", "I", "", "TEXT_ALPHA_100", "F", "TEXT_ALPHA_40", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment$b", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter$a;", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements DevicePowerModeConfigureAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoModeSettingFragment f30453a;

        b(EcoModeSettingFragment ecoModeSettingFragment) {
            this.f30453a = ecoModeSettingFragment;
        }

        public void a(@Nullable String str) {
            f.a(this.f30453a).V(c.e.action_ecoModeSettingsFragment_to_ecoSmartSettingsFragment);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment$c", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements EcoDeviceStatusAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoModeSettingFragment f30454a;

        c(EcoModeSettingFragment ecoModeSettingFragment) {
            this.f30454a = ecoModeSettingFragment;
        }

        public void a(@Nullable String str) {
            if (str != null) {
                EcoModeSettingFragment ecoModeSettingFragment = this.f30454a;
                if (ecoModeSettingFragment.isAdded()) {
                    EcoDeviceStatusFragment a10 = EcoDeviceStatusFragment.V2.a(str);
                    FragmentManager childFragmentManager = ecoModeSettingFragment.getChildFragmentManager();
                    f0.o(childFragmentManager, "childFragmentManager");
                    a10.show(childFragmentManager, EcoDeviceStatusFragment.class.getName());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment$d", "Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoScheduleStatusView$b;", "", "expanded", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements EcoScheduleStatusView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoModeSettingFragment f30455a;

        d(EcoModeSettingFragment ecoModeSettingFragment) {
            this.f30455a = ecoModeSettingFragment;
        }

        public void a(boolean z10) {
            this.f30455a.Y1().E3(z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void A2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void D2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        if (ecoModeAdvancedSettingsInfo.getDuration() != null) {
            DurationBean duration = ecoModeAdvancedSettingsInfo.getDuration();
            f0.m(duration);
            if (duration.getEcoModeDuration() != null) {
                TextView textView = ((t) N0()).f33554z;
                DurationBean duration2 = ecoModeAdvancedSettingsInfo.getDuration();
                f0.m(duration2);
                textView.setText(l2(duration2.getEcoModeDuration()));
            }
        }
    }

    private final void E2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        O2(ecoModeAdvancedSettingsInfo);
        K2(ecoModeAdvancedSettingsInfo);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0134, code lost:
        if (Y1().K2() != false) goto L_0x0163;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0161, code lost:
        if (Y1().A2(r7) == false) goto L_0x0166;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r7) {
        /*
            r6 = this;
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.indicator.TPLoadingIndicator r0 = r0.f33549u
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = r0.f33540l
            r0.w()
            if (r7 != 0) goto L_0x001b
            return
        L_0x001b:
            java.lang.Boolean r0 = r7.getHasSetEcoMode()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r6.Y1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r6.Y1()
            boolean r4 = r4.L2()
            if (r4 == 0) goto L_0x0038
            boolean r4 = r7.isEcoModeEnable()
            goto L_0x0040
        L_0x0038:
            java.lang.Boolean r4 = r7.getEnable()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r2)
        L_0x0040:
            r3.I3(r4)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r6.Y1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r4 = r6.Y1()
            boolean r4 = r4.L2()
            if (r4 == 0) goto L_0x0056
            boolean r2 = r7.isEcoAutoActive()
            goto L_0x005e
        L_0x0056:
            java.lang.Boolean r4 = r7.isActive()
            boolean r2 = kotlin.jvm.internal.f0.g(r4, r2)
        L_0x005e:
            r3.C3(r2)
            t1.c r2 = r6.N0()
            j7.t r2 = (j7.t) r2
            com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = r2.f33540l
            r2.p0(r0)
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x0091
            androidx.navigation.NavController r4 = androidx.navigation.fragment.f.a(r6)
            androidx.navigation.NavDestination r4 = r4.I()
            if (r4 == 0) goto L_0x0084
            int r4 = r4.w()
            int r5 = com.tplink.apps.feature.advanced.ecomode.c.e.ecoModeSettingFragment
            if (r4 != r5) goto L_0x0084
            r4 = r2
            goto L_0x0085
        L_0x0084:
            r4 = r3
        L_0x0085:
            if (r4 == 0) goto L_0x0091
            androidx.navigation.NavController r7 = androidx.navigation.fragment.f.a(r6)
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.action_ecoModeSettingFragment_to_ecoModeIntroduceGuideFragment
            r7.V(r0)
            return
        L_0x0091:
            if (r0 == 0) goto L_0x00b8
            java.lang.Boolean r0 = r7.getHasSetEcoModeAuto()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x00b8
            androidx.navigation.NavController r0 = androidx.navigation.fragment.f.a(r6)
            androidx.navigation.NavDestination r0 = r0.I()
            if (r0 == 0) goto L_0x00b2
            int r0 = r0.w()
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.e.ecoModeSettingFragment
            if (r0 != r4) goto L_0x00b2
            goto L_0x00b3
        L_0x00b2:
            r2 = r3
        L_0x00b3:
            if (r2 == 0) goto L_0x00b8
            r6.n2()
        L_0x00b8:
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33542n
            r0.setVisibility(r3)
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            androidx.constraintlayout.widget.Group r0 = r0.f33541m
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r6.Y1()
            boolean r2 = r2.M2()
            if (r2 == 0) goto L_0x00d7
            r2 = r3
            goto L_0x00d8
        L_0x00d7:
            r2 = r1
        L_0x00d8:
            r0.setVisibility(r2)
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            a7.g r0 = r0.E
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_title
            java.lang.String r2 = r6.getString(r2)
            r0.setTitle(r2)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r7.getPowerMode()
            r2 = 0
            if (r0 == 0) goto L_0x00fa
            java.lang.String r0 = r0.getType()
            goto L_0x00fb
        L_0x00fa:
            r0 = r2
        L_0x00fb:
            java.lang.String r4 = "auto"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x010f
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33547s
            r0.setVisibility(r1)
            goto L_0x011a
        L_0x010f:
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33547s
            r0.setVisibility(r3)
        L_0x011a:
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r6.Y1()
            boolean r0 = r0.N2()
            if (r0 == 0) goto L_0x0137
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.B
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r6.Y1()
            boolean r2 = r2.K2()
            if (r2 == 0) goto L_0x0166
            goto L_0x0163
        L_0x0137:
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.B
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r5 = r6.Y1()
            boolean r5 = r5.K2()
            if (r5 == 0) goto L_0x0166
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r5 = r7.getPowerMode()
            if (r5 == 0) goto L_0x0153
            java.lang.String r2 = r5.getBeyondScheduleMode()
        L_0x0153:
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r2 == 0) goto L_0x0163
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r6.Y1()
            boolean r2 = r2.A2(r7)
            if (r2 == 0) goto L_0x0166
        L_0x0163:
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_skip_current
            goto L_0x0168
        L_0x0166:
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_skip_next
        L_0x0168:
            r0.setText(r2)
            r6.D2(r7)
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.D
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r6.Y1()
            boolean r2 = r2.M2()
            if (r2 == 0) goto L_0x0183
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_turn_off
            goto L_0x0185
        L_0x0183:
            int r2 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_turn_on
        L_0x0185:
            r0.setTitleText((int) r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r6.Y1()
            boolean r0 = r0.M2()
            if (r0 != 0) goto L_0x01e2
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            android.widget.TextView r7 = r7.f33535g
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_is_off
            r7.setText(r0)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            android.widget.TextView r7 = r7.f33534f
            r7.setVisibility(r1)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r7 = r7.f33536h
            r7.setVisibility(r1)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            com.tplink.design.button.TPUnderlineButton r7 = r7.B
            r7.setVisibility(r1)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView r7 = r7.f33543o
            r7.setVisibility(r1)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            com.tplink.design.card.TPConstraintCardView r7 = r7.f33538j
            r7.setVisibility(r1)
            t1.c r7 = r6.N0()
            j7.t r7 = (j7.t) r7
            com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView r7 = r7.f33551w
            r7.setVisibility(r1)
            return
        L_0x01e2:
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            android.widget.TextView r0 = r0.f33534f
            r0.setVisibility(r3)
            t1.c r0 = r6.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.B
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r6.Y1()
            boolean r2 = r2.W2()
            if (r2 == 0) goto L_0x0200
            r1 = r3
        L_0x0200:
            r0.setVisibility(r1)
            r6.E2(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeSettingFragment.F2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):void");
    }

    private final void G2(String str, String str2) {
        if (3 == Y1().h1()) {
            ((t) N0()).f33530b.setContentText(getString(Y1().k1().isEcoModeListSingle() ? c.h.mp_ad_eco_mode_smart_mode : c.h.mp_ad_eco_mode_smart_for_all_v2));
            ((t) N0()).f33530b.K(false);
            ((t) N0()).f33533e.setVisibility(8);
            ((t) N0()).f33532d.setVisibility(8);
            ((t) N0()).f33531c.setVisibility(8);
        } else if (1 == Y1().h1() || 2 == Y1().h1()) {
            ((t) N0()).f33530b.setContentText(getString(Y1().k1().isEcoModeListSingle() ? c.h.mp_ad_eco_mode_manually_set_mode : c.h.mp_ad_eco_mode_manually_for_all_v2));
            ((t) N0()).f33530b.K(true);
            ((t) N0()).f33533e.setVisibility(0);
            ((t) N0()).f33532d.setVisibility(0);
            ((t) N0()).f33531c.setVisibility(8);
            ((t) N0()).f33533e.setContentText(Y1().Q0(str));
            ((t) N0()).f33532d.setContentText(Y1().n1(str2));
        } else if (4 == Y1().h1()) {
            TPTwoLineItemView tPTwoLineItemView = ((t) N0()).f33530b;
            int i10 = c.h.mp_ad_eco_mode_individual_for_each;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            tPTwoLineItemView.setContentText(getString(i10, e7.c.b(requireContext)));
            ((t) N0()).f33530b.K(true);
            ((t) N0()).f33533e.setVisibility(8);
            ((t) N0()).f33532d.setVisibility(8);
            ((t) N0()).f33531c.setVisibility(0);
            List ecoModeList = Y1().k1().getEcoModeList();
            if (ecoModeList == null) {
                ecoModeList = new ArrayList();
            }
            y.k0(ecoModeList);
            DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter = new DevicePowerModeConfigureAdapter(ecoModeList, requireContext(), true);
            devicePowerModeConfigureAdapter.l(new b(this));
            ((t) N0()).f33531c.setAdapter(devicePowerModeConfigureAdapter);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001c, code lost:
        r4 = r9.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void H2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r9) {
        /*
            r8 = this;
            t1.c r0 = r8.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView r0 = r0.f33543o
            r1 = 8
            r0.setVisibility(r1)
            t1.c r0 = r8.N0()
            j7.t r0 = (j7.t) r0
            android.widget.TextView r0 = r0.f33534f
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r8.Y1()
            r3 = 0
            if (r9 == 0) goto L_0x0027
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r9.getPowerMode()
            if (r4 == 0) goto L_0x0027
            java.lang.String r4 = r4.getType()
            goto L_0x0028
        L_0x0027:
            r4 = r3
        L_0x0028:
            int r2 = r2.Q1(r4)
            java.lang.String r2 = r8.getString(r2)
            r0.setText(r2)
            if (r9 == 0) goto L_0x0040
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r9.getPowerMode()
            if (r0 == 0) goto L_0x0040
            java.lang.String r0 = r0.getScheduleMode()
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            java.lang.String r2 = "always"
            boolean r0 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r0 != 0) goto L_0x0120
            if (r9 == 0) goto L_0x0056
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r9.getPowerMode()
            if (r0 == 0) goto L_0x0056
            java.lang.String r0 = r0.getType()
            goto L_0x0057
        L_0x0056:
            r0 = r3
        L_0x0057:
            java.lang.String r2 = "auto"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0061
            goto L_0x0120
        L_0x0061:
            t1.c r0 = r8.N0()
            j7.t r0 = (j7.t) r0
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r0 = r0.f33536h
            r1 = 0
            r0.setVisibility(r1)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r8.Y1()
            boolean r0 = r0.K2()
            java.lang.String r2 = "requireContext()"
            r4 = 1
            r5 = 2
            if (r0 == 0) goto L_0x00d1
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r0 = r8.Y1()
            boolean r0 = r0.Y2(r9)
            if (r0 != 0) goto L_0x00d1
            t1.c r0 = r8.N0()
            j7.t r0 = (j7.t) r0
            android.widget.TextView r0 = r0.f33534f
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_saving_active_state_tip
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r7 = r8.Y1()
            if (r9 == 0) goto L_0x00a1
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r9 = r9.getPowerMode()
            if (r9 == 0) goto L_0x00a1
            java.lang.String r3 = r9.getType()
        L_0x00a1:
            int r9 = r7.g2(r3)
            java.lang.String r9 = r8.getString(r9)
            r5[r1] = r9
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r9 = r8.Y1()
            android.content.Context r1 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r8.Y1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = r2.k1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r8.Y1()
            java.lang.Integer r3 = r3.n2()
            java.lang.String r9 = r9.K1(r1, r2, r3)
            r5[r4] = r9
            java.lang.String r9 = r8.getString(r6, r5)
            goto L_0x011c
        L_0x00d1:
            t1.c r0 = r8.N0()
            j7.t r0 = (j7.t) r0
            android.widget.TextView r0 = r0.f33534f
            int r6 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_saving_inactive_state_tip
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r7 = r8.Y1()
            if (r9 == 0) goto L_0x00ed
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r9 = r9.getPowerMode()
            if (r9 == 0) goto L_0x00ed
            java.lang.String r3 = r9.getType()
        L_0x00ed:
            int r9 = r7.g2(r3)
            java.lang.String r9 = r8.getString(r9)
            r5[r1] = r9
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r9 = r8.Y1()
            android.content.Context r1 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r1, r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r2 = r8.Y1()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = r2.k1()
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel r3 = r8.Y1()
            java.lang.Integer r3 = r3.n2()
            java.lang.String r9 = r9.K1(r1, r2, r3)
            r5[r4] = r9
            java.lang.String r9 = r8.getString(r6, r5)
        L_0x011c:
            r0.setText(r9)
            goto L_0x012b
        L_0x0120:
            t1.c r9 = r8.N0()
            j7.t r9 = (j7.t) r9
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r9 = r9.f33536h
            r9.setVisibility(r1)
        L_0x012b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.view.EcoModeSettingFragment.H2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):void");
    }

    private final void I2(String str, String str2) {
        String str3;
        TextView textView;
        if (str != null && str2 != null) {
            ((t) N0()).f33543o.setVisibility(8);
            if (f0.g("always", str2)) {
                ((t) N0()).f33536h.setVisibility(8);
                textView = ((t) N0()).f33534f;
                str3 = getString(c.h.mp_ad_eco_mode_v2_saving_percentage, getString(Y1().R1()));
            } else {
                ((t) N0()).f33536h.setVisibility(0);
                textView = ((t) N0()).f33534f;
                str3 = X1();
            }
            textView.setText(str3);
        }
    }

    private final void J2() {
        View view;
        ((t) N0()).f33536h.setVisibility(8);
        if (1 == Y1().h1()) {
            ((t) N0()).f33534f.setVisibility(0);
            ((t) N0()).f33534f.setText(getString(c.h.mp_ad_eco_mode_v2_saving_percentage, getString(Y1().R1())));
            ((t) N0()).f33551w.setVisibility(8);
            ((t) N0()).f33543o.setVisibility(8);
            view = ((t) N0()).B;
        } else {
            if (2 == Y1().h1()) {
                ((t) N0()).f33534f.setVisibility(0);
                ((t) N0()).f33534f.setText(X1());
                ((t) N0()).f33543o.setVisibility(0);
                ((t) N0()).f33543o.Z(2, (List<EcoModeDeviceItem>) null, 0, true, Y1().w1());
                if (Y1().K2()) {
                    ((t) N0()).f33551w.setVisibility(0);
                    V1();
                } else {
                    view = ((t) N0()).f33551w;
                }
            } else {
                ((t) N0()).B.setVisibility(8);
                ((t) N0()).f33534f.setVisibility(8);
                ((t) N0()).f33536h.setVisibility(8);
                ((t) N0()).f33543o.setVisibility(0);
                ((t) N0()).f33543o.Z(Y1().h1(), Y1().k1().getEcoModeList(), Y1().k1().getEcoActiveDeviceCount(), true, Y1().w1());
                ((t) N0()).f33543o.setOnDeviceClickListener(new c(this));
            }
            ((t) N0()).f33543o.setOnExpandStatusChangeListener(new d(this));
        }
        view.setVisibility(8);
        ((t) N0()).f33543o.setOnExpandStatusChangeListener(new d(this));
    }

    private final void K2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        String str;
        TextView textView;
        String str2 = null;
        if ((ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getPowerMode() : null) != null) {
            PowerModeBean powerMode = Y1().z1() == null ? ecoModeAdvancedSettingsInfo.getPowerMode() : Y1().P1();
            if (powerMode != null) {
                if (!Y1().L2() || 4 != Y1().h1()) {
                    if (!Y1().K2()) {
                        textView = ((t) N0()).f33535g;
                        str = getString(c.h.mp_ad_eco_mode_inactive);
                    } else if (f0.g(powerMode.getType(), "auto") || Y1().Y2(ecoModeAdvancedSettingsInfo)) {
                        textView = ((t) N0()).f33535g;
                        str = getString(c.h.mp_ad_eco_mode_current_in, getString(c.h.mp_ad_eco_mode_smart));
                    } else {
                        textView = ((t) N0()).f33535g;
                        int i10 = c.h.mp_ad_eco_mode_current_in;
                        Object[] objArr = new Object[1];
                        objArr[0] = getString(Y1().N2() ? Y1().R0() : Y1().g2(powerMode.getType()));
                        str = getString(i10, objArr);
                    }
                    textView.setText(str);
                } else {
                    ((t) N0()).f33535g.setText(c.h.mp_ad_eco_mode_active_dashboard_title);
                }
            }
            if (Y1().L2()) {
                J2();
            } else if (Y1().N2()) {
                I2(powerMode != null ? powerMode.getType() : null, powerMode != null ? powerMode.getScheduleMode() : null);
            } else {
                H2(ecoModeAdvancedSettingsInfo);
            }
            b2();
            if (Y1().L2()) {
                String type = powerMode != null ? powerMode.getType() : null;
                if (powerMode != null) {
                    str2 = powerMode.getScheduleMode();
                }
                G2(type, str2);
                return;
            }
            if ((powerMode != null ? powerMode.getType() : null) != null) {
                ((t) N0()).f33553y.setContentText(getString(Y1().N2() ? Y1().Q0(powerMode.getType()) : Y1().h2(powerMode.getType())));
            }
            if (powerMode != null) {
                str2 = powerMode.getScheduleMode();
            }
            if (str2 != null) {
                ((t) N0()).f33547s.setContentText(getString(Y1().n1(powerMode.getScheduleMode())));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void L2(com.tplink.apps.feature.ecomode.advanced.bean.a aVar) {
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
            ((t) N0()).f33551w.c(aVar.g(), aVar.i(), f10);
        }
    }

    /* access modifiers changed from: private */
    public final void M2(List<com.tplink.apps.data.ecomode.advanced.model.d> list) {
        ((t) N0()).f33536h.n(list, Y1().N2());
    }

    public static final /* synthetic */ t N1(EcoModeSettingFragment ecoModeSettingFragment) {
        return (t) ecoModeSettingFragment.N0();
    }

    private final void N2(boolean z10) {
        ((t) N0()).D.setEnabled(z10);
        ((t) N0()).D.getActionLoading().setVisibility(z10 ? 8 : 0);
        ((t) N0()).D.setAlpha(z10 ? 1.0f : 0.4f);
    }

    private final void O2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        float f10;
        int i10;
        EcoScheduleStatusView ecoScheduleStatusView;
        if ((ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getSystemTime() : null) != null && ecoModeAdvancedSettingsInfo.getTimezone() != null) {
            Y1().Z4(ecoModeAdvancedSettingsInfo);
            Calendar deviceCalendar = ecoModeAdvancedSettingsInfo.getDeviceCalendar();
            int b12 = Y1().b1(deviceCalendar);
            if (Y1().L2()) {
                ((t) N0()).f33543o.X(b12);
                if (deviceCalendar.get(12) % 60 < 15) {
                    ecoScheduleStatusView = ((t) N0()).f33543o;
                    i10 = deviceCalendar.get(11);
                    f10 = 0.0f;
                } else {
                    ecoScheduleStatusView = ((t) N0()).f33543o;
                    i10 = deviceCalendar.get(11) + 1;
                    f10 = 4.0f;
                }
                ecoScheduleStatusView.f0(i10, f10);
                ((t) N0()).f33543o.g0(deviceCalendar.get(11), deviceCalendar.get(12));
                return;
            }
            ((t) N0()).f33536h.m(b12);
        }
    }

    private final void V1() {
        EcoModeViewModel Y1 = Y1();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        Y1.P0("", requireContext);
    }

    private final String X1() {
        String str;
        if (Y1().z1() == null) {
            if (Y1().K2()) {
                int i10 = c.h.mp_ad_eco_mode_saving_active_state_tip;
                EcoModeViewModel Y1 = Y1();
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                str = getString(i10, getString(Y1().R0()), Y1.K1(requireContext, Y1().k1(), Y1().n2()));
            } else {
                int i11 = c.h.mp_ad_eco_mode_v2_saving_inactive_state_tip;
                EcoModeViewModel Y12 = Y1();
                Context requireContext2 = requireContext();
                f0.o(requireContext2, "requireContext()");
                str = getString(i11, getString(Y1().R0()), Y12.K1(requireContext2, Y1().k1(), Y1().n2()));
            }
            f0.o(str, "{\n                getStr…          )\n            }");
            return str;
        }
        EcoModeViewModel Y13 = Y1();
        String z12 = Y1().z1();
        f0.m(z12);
        EcoModeDeviceItem j12 = Y13.j1(z12);
        if (j12 != null) {
            Context requireContext3 = requireContext();
            f0.o(requireContext3, "requireContext()");
            String x10 = com.tplink.apps.feature.ecomode.advanced.widget.a.x(j12, requireContext3, Y1().k1(), Y1().n2());
            return x10 == null ? "" : x10;
        }
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel Y1() {
        return (EcoModeViewModel) this.f30450o.getValue();
    }

    /* access modifiers changed from: private */
    public final void Z1(Boolean bool) {
        if (bool != null) {
            N2(true);
            if (!bool.booleanValue()) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((t) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.h.mp_ad_first_set_eco_failed);
                f0.o(string, "getString(R.string.mp_ad_first_set_eco_failed)");
                companion.b(b10, string, EcoModeSettingFragment$handleEcoAdvancedSwitchEvent$1.f30456a);
            }
            Y1().l2().n(null);
        }
    }

    /* access modifiers changed from: private */
    public final void a2(Boolean bool) {
        TPSnackBar.Companion companion;
        l lVar;
        ConstraintLayout constraintLayout;
        String str;
        if (bool != null) {
            N2(true);
            if (bool.booleanValue()) {
                companion = TPSnackBar.f46707y;
                constraintLayout = ((t) N0()).getRoot();
                f0.o(constraintLayout, "viewBinding.root");
                str = getString(c.h.mp_ad_eco_mode_off_tips);
                f0.o(str, "getString(R.string.mp_ad_eco_mode_off_tips)");
                lVar = EcoModeSettingFragment$handleTurnOffEvent$1.f30457a;
            } else {
                companion = TPSnackBar.f46707y;
                constraintLayout = ((t) N0()).getRoot();
                f0.o(constraintLayout, "viewBinding.root");
                str = getString(c.h.mp_ad_first_set_eco_failed);
                f0.o(str, "getString(R.string.mp_ad_first_set_eco_failed)");
                lVar = EcoModeSettingFragment$handleTurnOffEvent$2.f30458a;
            }
            companion.b(constraintLayout, str, lVar);
        }
    }

    private final void b2() {
        if (Y1().L2()) {
            ((t) N0()).f33538j.setVisibility(0);
            ((t) N0()).f33541m.setVisibility(8);
            return;
        }
        ((t) N0()).f33538j.setVisibility(8);
        ((t) N0()).f33541m.setVisibility(0);
    }

    private final void c2() {
        TextView textView = ((t) N0()).f33535g;
        f0.o(textView, "viewBinding.currentModeTv");
        g.g(textView).t();
        TextView textView2 = ((t) N0()).f33539k;
        f0.o(textView2, "viewBinding.ecoAutoSettings");
        g.g(textView2).g();
        TPConstraintCardView tPConstraintCardView = ((t) N0()).f33545q;
        f0.o(tPConstraintCardView, "viewBinding.ecoV2SavedPowerCv");
        g.g(tPConstraintCardView).r(new EcoModeSettingFragment$initTalkBack$1(this));
        ScheduleProgressView scheduleProgressView = ((t) N0()).f33551w;
        f0.o(scheduleProgressView, "viewBinding.nowProgress");
        com.tplink.design.util.accessibility.d g10 = g.g(scheduleProgressView);
        String name = ImageView.class.getName();
        f0.o(name, "ImageView::class.java.name");
        g10.n(name);
    }

    /* access modifiers changed from: private */
    public static final void e2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$10", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            if (ecoModeSettingFragment.Y1().O2()) {
                ConstraintLayout b10 = ((t) ecoModeSettingFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeSettingFragment.e1(b10);
                return;
            }
            f.a(ecoModeSettingFragment).V(ecoModeSettingFragment.Y1().N2() ? c.e.action_ecoModeSettingFragment_to_ecoModeAdvancedChooseFragment : c.e.action_ecoModeSettingFragment_to_ecoModeSelectFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void f2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$11", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            if (ecoModeSettingFragment.Y1().O2()) {
                ConstraintLayout b10 = ((t) ecoModeSettingFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeSettingFragment.e1(b10);
                return;
            }
            f.a(ecoModeSettingFragment).V(c.e.action_ecoModeSettingFragment_to_ecoModeEffectiveTimeSelectFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void g2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$12", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            if (ecoModeSettingFragment.Y1().O2()) {
                ConstraintLayout b10 = ((t) ecoModeSettingFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeSettingFragment.e1(b10);
                return;
            }
            ecoModeSettingFragment.r2();
        }
    }

    /* access modifiers changed from: private */
    public static final void h2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$13", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            if (ecoModeSettingFragment.Y1().O2()) {
                ConstraintLayout b10 = ((t) ecoModeSettingFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeSettingFragment.e1(b10);
            } else if (ecoModeSettingFragment.Y1().M2()) {
                ecoModeSettingFragment.o2();
            } else {
                ecoModeSettingFragment.N2(false);
                boolean N2 = ecoModeSettingFragment.Y1().N2();
                EcoModeViewModel Y1 = ecoModeSettingFragment.Y1();
                if (N2) {
                    Y1.J4();
                } else {
                    Y1.Q4();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(EcoModeSettingFragment ecoModeSettingFragment, z3.f fVar) {
        f0.p(ecoModeSettingFragment, "this$0");
        f0.p(fVar, "it");
        ecoModeSettingFragment.m2();
    }

    /* access modifiers changed from: private */
    public static final void j2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$15", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            if (ecoModeSettingFragment.Y1().O2()) {
                ConstraintLayout b10 = ((t) ecoModeSettingFragment.N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                ecoModeSettingFragment.e1(b10);
                return;
            }
            f.a(ecoModeSettingFragment).V(c.e.action_ecoModeSettingsFragment_to_ecoSmartSettingsFragment);
        }
    }

    /* access modifiers changed from: private */
    public static final void k2(EcoModeSettingFragment ecoModeSettingFragment, View view) {
        if (f30449x == null) {
            f30449x = new sb.c();
        }
        if (!f30449x.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSettingFragment", "initView$lambda$9", new Object[]{view}))) {
            f0.p(ecoModeSettingFragment, "this$0");
            ecoModeSettingFragment.requireActivity().finish();
        }
    }

    private final SpannableStringBuilder l2(Integer num) {
        String str;
        SpannableString W1;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (num == null) {
            return spannableStringBuilder;
        }
        if (!Y1().K2() || num.intValue() >= 6) {
            int intValue = num.intValue() / 1440;
            float intValue2 = ((float) (num.intValue() % 1440)) / 60.0f;
            if (intValue != 0 || intValue2 > 1.0f) {
                if (d.L0(intValue2) == 24) {
                    intValue++;
                    intValue2 = 0.0f;
                }
                str = String.valueOf(d.L0(intValue2));
            } else {
                str = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(Float.valueOf(intValue2));
            }
            boolean z10 = true;
            if (intValue > 0) {
                int i10 = intValue == 1 ? c.h.mp_ad_home_care_day_unit : c.h.mp_ad_home_care_days_unit;
                String valueOf = String.valueOf(intValue);
                int B0 = B0(16842806);
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                spannableStringBuilder.append(W1(i10, valueOf, B0, requireContext)).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            if (intValue2 != 1.0f) {
                z10 = false;
            }
            int i11 = z10 ? c.h.mp_ad_parent_control_hour_single : c.k.family_care_hour_plural;
            f0.o(str, "hourString");
            int B02 = B0(16842806);
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            W1 = W1(i11, str, B02, requireContext2);
        } else {
            int i12 = c.k.family_care_hour_plural;
            int B03 = B0(16842806);
            Context requireContext3 = requireContext();
            f0.o(requireContext3, "requireContext()");
            W1 = W1(i12, "0.1", B03, requireContext3);
        }
        spannableStringBuilder.append(W1);
        return spannableStringBuilder;
    }

    private final void m2() {
        Y1().q3(Y1().L2() ? "" : null);
    }

    private final void n2() {
        if (isAdded()) {
            String name = EcoAutoGuideSheetFragment.class.getName();
            if (getChildFragmentManager().s0(name) == null) {
                EcoAutoGuideSheetFragment ecoAutoGuideSheetFragment = new EcoAutoGuideSheetFragment();
                FragmentManager childFragmentManager = getChildFragmentManager();
                f0.o(childFragmentManager, "childFragmentManager");
                ecoAutoGuideSheetFragment.show(childFragmentManager, name);
            }
        }
    }

    private final void o2() {
        x2.b bVar = new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error);
        EcoModeViewModel Y1 = Y1();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        x2.b E0 = bVar.K(Y1.p2(requireContext));
        EcoModeViewModel Y12 = Y1();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        E0.n(Y12.o2(requireContext2)).B(c.k.common_turn_off, new j6(this)).r(c.k.common_cancel, new k6());
        androidx.appcompat.app.c a10 = bVar.a();
        f0.o(a10, "builder.create()");
        a10.show();
        TextView textView = (TextView) a10.findViewById(b.h.alertTitle);
        if (textView != null) {
            textView.setSingleLine(false);
            textView.setMaxLines(10);
        }
    }

    /* access modifiers changed from: private */
    public static final void p2(EcoModeSettingFragment ecoModeSettingFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeSettingFragment, "this$0");
        ecoModeSettingFragment.N2(false);
        ecoModeSettingFragment.Y1().E4(ecoModeSettingFragment.Y1().q1());
    }

    /* access modifiers changed from: private */
    public static final void q2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void r2() {
        String str;
        x2.b D0 = new x2.b(requireContext()).J(Y1().a2());
        if (!Y1().K2() || Y1().Y2(Y1().k1())) {
            EcoModeViewModel Y1 = Y1();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            str = Y1.b2(requireContext);
        } else {
            EcoModeViewModel Y12 = Y1();
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            str = Y12.X1(requireContext2);
        }
        D0.n(str).B(c.k.common_skip, new h6(this)).r(c.k.common_cancel, new i6()).O();
    }

    /* access modifiers changed from: private */
    public static final void s2(EcoModeSettingFragment ecoModeSettingFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeSettingFragment, "this$0");
        ecoModeSettingFragment.Y1().k4();
        if (ecoModeSettingFragment.Y1().N2()) {
            ecoModeSettingFragment.Y0("CategoryEcoMode", "ActionSkip", "config");
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void u2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U1 */
    public t q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        t c10 = t.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    @NotNull
    public final SpannableString W1(int i10, @NotNull String str, int i11, @NotNull Context context) {
        f0.p(str, "time");
        f0.p(context, "context");
        return com.tplink.apps.extensions.spannable.a.H().n(context, i10, str, "sans-serif-medium", this.f30452q, i11);
    }

    public final void d2() {
        this.f30452q = (int) (((float) 28) * requireContext().getResources().getConfiguration().fontScale);
        setHasOptionsMenu(Y1().N2());
        MenuItem menuItem = this.f30451p;
        if (menuItem != null) {
            menuItem.setVisible(Y1().N2());
        }
        ((t) N0()).E.f22378b.setNavigationOnClickListener(new t6(this));
        j1(((t) N0()).E.f22378b);
        ((t) N0()).f33542n.setVisibility(8);
        ((t) N0()).f33541m.setVisibility(8);
        ((t) N0()).f33553y.setOnClickListener(new b6(this));
        ((t) N0()).f33547s.setOnClickListener(new c6(this));
        ((t) N0()).B.setOnClickListener(new d6(this));
        ((t) N0()).D.setOnClickListener(new e6(this));
        ((t) N0()).f33540l.P(new f6(this));
        if (Y1().N2()) {
            ((t) N0()).f33545q.setVisibility(0);
        }
        b2();
        ((t) N0()).f33539k.setOnClickListener(new g6(this));
        if (Y1().O2()) {
            ((t) N0()).f33550v.setVisibility(0);
        }
        m2();
        c2();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        Y1().m3(Y1().L2() ? "" : null);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        d2();
        Y1().l1().j(getViewLifecycleOwner(), new a6(new EcoModeSettingFragment$subscribeViewModel$1(this)));
        Y1().y1().j(getViewLifecycleOwner(), new l6(new EcoModeSettingFragment$subscribeViewModel$2(this)));
        Y1().W1().j(getViewLifecycleOwner(), new m6(new EcoModeSettingFragment$subscribeViewModel$3(this)));
        SingleLiveEvent2<Boolean> l22 = Y1().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new n6(new EcoModeSettingFragment$subscribeViewModel$4(this)));
        SingleLiveEvent2<Boolean> q22 = Y1().q2();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        q22.j(viewLifecycleOwner2, new o6(new EcoModeSettingFragment$subscribeViewModel$5(this)));
        androidx.lifecycle.f0 f0Var = Y1().d1().get("");
        if (f0Var != null) {
            f0Var.j(getViewLifecycleOwner(), new p6(new EcoModeSettingFragment$subscribeViewModel$6(this)));
        }
        if (Y1().L2()) {
            Y1().c1().j(getViewLifecycleOwner(), new q6(EcoModeSettingFragment$subscribeViewModel$7.f30459a));
            Y1().j2().j(getViewLifecycleOwner(), new r6(EcoModeSettingFragment$subscribeViewModel$8.f30460a));
            Y1().k2();
            SingleLiveEvent2<com.tplink.apps.feature.ecomode.advanced.bean.a> T1 = Y1().T1();
            x viewLifecycleOwner3 = getViewLifecycleOwner();
            f0.o(viewLifecycleOwner3, "viewLifecycleOwner");
            T1.j(viewLifecycleOwner3, new s6(new EcoModeSettingFragment$subscribeViewModel$9(this)));
        }
    }

    public boolean m() {
        requireActivity().finish();
        return true;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_help, menu);
        MenuItem findItem = menu.findItem(c.g.menu_item_help);
        this.f30451p = findItem;
        if (findItem != null) {
            f0.m(findItem);
            findItem.setTitle((CharSequence) null);
            MenuItem menuItem = this.f30451p;
            f0.m(menuItem);
            p0.p(menuItem, getString(c.h.mp_ad_eco_mode_accessibility_what_eco_mode));
            MenuItem menuItem2 = this.f30451p;
            if (menuItem2 != null) {
                menuItem2.setVisible(Y1().N2());
            }
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        TPModalBottomSheet tPModalBottomSheet;
        FragmentManager fragmentManager;
        Class cls;
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == b.h.home) {
            requireActivity().finish();
            return true;
        } else if (menuItem.getItemId() != c.g.menu_item_help) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            if (Y1().L2()) {
                tPModalBottomSheet = new EcoModeAdvancedHelpSmartFragment();
                fragmentManager = getChildFragmentManager();
                f0.o(fragmentManager, "childFragmentManager");
                cls = EcoModeAdvancedHelpSmartFragment.class;
            } else {
                tPModalBottomSheet = new EcoModeAdvancedHelpFragment();
                fragmentManager = getChildFragmentManager();
                f0.o(fragmentManager, "childFragmentManager");
                cls = EcoModeAdvancedHelpFragment.class;
            }
            tPModalBottomSheet.show(fragmentManager, cls.getName());
            return true;
        }
    }

    public void onResume() {
        super.onResume();
        if (Y1().N2()) {
            F2(Y1().k1());
        }
    }
}
