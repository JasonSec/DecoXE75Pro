package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;
import androidx.navigation.fragment.f;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J$\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u0012\u0010$\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010%\u001a\u00020\u0003H\u0016J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020(H\u0016J\u0010\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020\fH\u0014R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00103¨\u0006<"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/c;", "Lkotlin/d1;", "S1", "a2", "R1", "Lcom/tplink/design/text/TPTextField;", "textField", "Z1", "L1", "M1", "", "X1", "", "s", "download", "O1", "Q1", "", "upload", "b2", "Y1", "P1", "N1", "Lcom/tplink/apps/data/qos/dpi/model/f;", "dpiSpeedTestBean", "d2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "K1", "l1", "onResume", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Q0", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "o", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "p", "Z", "mIsSceneModify", "q", "mFirstHasFocus", "r", "mIsSpeedTest", "<init>", "()V", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosBandwidthSetFragment extends DpiQosBaseFragment<k8.c> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f38410s = new a((u) null);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f38411t = "tag_is_scene_modify";

    /* renamed from: u  reason: collision with root package name */
    public static final float f38412u = 1024.0f;

    /* renamed from: v  reason: collision with root package name */
    private static sb.c f38413v;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private DpiQosCreateViewModel f38414o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f38415p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f38416q = true;

    /* renamed from: r  reason: collision with root package name */
    private boolean f38417r;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment$a;", "", "", "FLOW_UNIT_CONVERSION_BASE", "F", "", "TAG_IS_SCENE_MODIFY", "Ljava/lang/String;", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosBandwidthSetFragment f38418a;

        b(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment) {
            this.f38418a = dpiQosBandwidthSetFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            DpiQosBandwidthSetFragment.H1(this.f38418a).f48401c.setError((CharSequence) null);
            DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment = this.f38418a;
            TPTextField tPTextField = DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment).f48401c;
            f0.o(tPTextField, "viewBinding.downloadInput");
            dpiQosBandwidthSetFragment.Z1(tPTextField);
            this.f38418a.L1();
            this.f38418a.M1();
            DpiQosBandwidthSetFragment.H1(this.f38418a).f48403e.setVisibility(8);
            Double H0 = s.H0(StringsKt__StringsKt.E5(DpiQosBandwidthSetFragment.H1(this.f38418a).f48401c.getText()).toString());
            if (H0 != null) {
                DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment2 = this.f38418a;
                if (H0.doubleValue() <= ((double) dpiQosBandwidthSetFragment2.t1().L())) {
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48403e.setVisibility(0);
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48403e.setText(c.g.network_qos_min_bandwidth);
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).getRoot().announceForAccessibility(DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48403e.getText().toString());
                } else if (H0.doubleValue() > ((double) dpiQosBandwidthSetFragment2.t1().M())) {
                    TPTextField tPTextField2 = DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48401c;
                    int i10 = c.g.qos_bandwidth_max_tips_with_placeholder;
                    tPTextField2.setError((CharSequence) dpiQosBandwidthSetFragment2.getString(i10, dpiQosBandwidthSetFragment2.t1().M() + dpiQosBandwidthSetFragment2.getString(c.k.common_unit_mbps_title)));
                } else {
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48403e.setVisibility(8);
                }
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosBandwidthSetFragment f38419a;

        c(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment) {
            this.f38419a = dpiQosBandwidthSetFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            DpiQosBandwidthSetFragment.H1(this.f38419a).f48411m.setError((CharSequence) null);
            DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment = this.f38419a;
            TPTextField tPTextField = DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment).f48411m;
            f0.o(tPTextField, "viewBinding.uploadInput");
            dpiQosBandwidthSetFragment.Z1(tPTextField);
            this.f38419a.L1();
            this.f38419a.M1();
            DpiQosBandwidthSetFragment.H1(this.f38419a).f48413o.setVisibility(8);
            Double H0 = s.H0(StringsKt__StringsKt.E5(DpiQosBandwidthSetFragment.H1(this.f38419a).f48411m.getText()).toString());
            if (H0 != null) {
                DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment2 = this.f38419a;
                if (H0.doubleValue() <= ((double) dpiQosBandwidthSetFragment2.t1().i0())) {
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48413o.setVisibility(0);
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48413o.setText(c.g.network_qos_min_bandwidth);
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).getRoot().announceForAccessibility(DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48413o.getText().toString());
                } else if (H0.doubleValue() > ((double) dpiQosBandwidthSetFragment2.t1().T())) {
                    TPTextField tPTextField2 = DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48411m;
                    int i10 = c.g.qos_bandwidth_max_tips_with_placeholder;
                    tPTextField2.setError((CharSequence) dpiQosBandwidthSetFragment2.getString(i10, dpiQosBandwidthSetFragment2.t1().T() + dpiQosBandwidthSetFragment2.getString(c.k.common_unit_mbps_title)));
                } else {
                    DpiQosBandwidthSetFragment.H1(dpiQosBandwidthSetFragment2).f48413o.setVisibility(8);
                }
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ k8.c H1(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment) {
        return (k8.c) dpiQosBandwidthSetFragment.N0();
    }

    /* access modifiers changed from: private */
    public final void L1() {
        ((k8.c) N0()).f48400b.setEnabled(X1());
    }

    /* access modifiers changed from: private */
    public final void M1() {
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(Q0() && X1());
        }
    }

    private final String N1(boolean z10) {
        int i10;
        int i11;
        if (z10) {
            i10 = t1().N();
            i11 = t1().M();
        } else {
            i10 = t1().U();
            i11 = t1().T();
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, 2));
        f0.o(format, "format(format, *args)");
        return format;
    }

    private final String O1(String str, boolean z10) {
        int i10;
        int i11;
        if (str == null || str.length() == 0) {
            return getString(c.k.common_required);
        }
        if (z10) {
            i10 = t1().N();
            i11 = t1().M();
        } else {
            i10 = t1().U();
            i11 = t1().T();
        }
        Double H0 = s.H0(str.toString());
        if (H0 != null && H0.doubleValue() < ((double) i10)) {
            return getString(c.g.network_qos_bandwidth_at_least, Integer.valueOf(i10));
        } else if (H0 == null || H0.doubleValue() <= ((double) i11)) {
            return null;
        } else {
            int i12 = c.g.qos_bandwidth_max_tips_with_placeholder;
            return getString(i12, i11 + getString(c.k.common_unit_mbps_title));
        }
    }

    private final void P1() {
        BaseMvvmFragment.W0(this, "tplink://modular.platform/feature/qos/dpi/speed_test", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    private final void Q1() {
        Double H0 = s.H0(StringsKt__StringsKt.E5(((k8.c) N0()).f48401c.getText()).toString());
        Double H02 = s.H0(StringsKt__StringsKt.E5(((k8.c) N0()).f48411m.getText()).toString());
        if (H0 == null || H02 == null || H0.doubleValue() < ((double) t1().N()) || H02.doubleValue() < ((double) t1().U())) {
            EditText editText = ((k8.c) N0()).f48401c.getEditText();
            if (editText != null) {
                editText.clearFocus();
            }
            EditText editText2 = ((k8.c) N0()).f48411m.getEditText();
            if (editText2 != null) {
                editText2.clearFocus();
            }
        } else if (H0.doubleValue() <= ((double) t1().L()) || H02.doubleValue() <= ((double) t1().i0())) {
            b2(H0.doubleValue(), H02.doubleValue());
        } else {
            Y1(H0.doubleValue(), H02.doubleValue());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007e, code lost:
        if (r4.f38417r == false) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x010c, code lost:
        if (r4.f38417r == false) goto L_0x0080;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void R1() {
        /*
            r4 = this;
            boolean r0 = r4.f38415p
            r1 = 0
            r2 = 8
            r3 = 1149239296(0x44800000, float:1024.0)
            if (r0 == 0) goto L_0x0097
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            a7.g r0 = r0.f48408j
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.getRoot()
            r0.setVisibility(r1)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            android.widget.Button r0 = r0.f48400b
            r0.setVisibility(r2)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            com.tplink.design.text.TPTextView r0 = r0.f48410l
            r0.setVisibility(r2)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            android.widget.TextView r0 = r0.f48409k
            int r1 = com.tplink.apps.feature.qos.dpi.c.g.qos_bandwidth_set_tip
            r0.setText(r1)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r0 = r4.t1()
            com.tplink.apps.data.qos.dpi.model.b r0 = r0.j()
            if (r0 == 0) goto L_0x0068
            java.lang.Integer r0 = r0.c()
            if (r0 == 0) goto L_0x0068
            int r0 = r0.intValue()
            boolean r1 = r4.f38417r
            if (r1 != 0) goto L_0x0068
            t1.c r1 = r4.N0()
            k8.c r1 = (k8.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f48401c
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r2 = r4.t1()
            float r0 = (float) r0
            float r0 = r0 / r3
            java.lang.String r0 = r2.V(r0)
            r1.setText(r0)
        L_0x0068:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r0 = r4.t1()
            com.tplink.apps.data.qos.dpi.model.b r0 = r0.j()
            if (r0 == 0) goto L_0x0110
            java.lang.Integer r0 = r0.e()
            if (r0 == 0) goto L_0x0110
            int r0 = r0.intValue()
            boolean r1 = r4.f38417r
            if (r1 != 0) goto L_0x0110
        L_0x0080:
            t1.c r1 = r4.N0()
            k8.c r1 = (k8.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f48411m
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r2 = r4.t1()
            float r0 = (float) r0
            float r0 = r0 / r3
            java.lang.String r0 = r2.V(r0)
            r1.setText(r0)
            goto L_0x0110
        L_0x0097:
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            a7.g r0 = r0.f48408j
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.getRoot()
            r0.setVisibility(r2)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            android.widget.Button r0 = r0.f48400b
            r0.setVisibility(r1)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            com.tplink.design.text.TPTextView r0 = r0.f48410l
            r0.setVisibility(r1)
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            android.widget.TextView r0 = r0.f48409k
            int r1 = com.tplink.apps.feature.qos.dpi.c.g.qos_bandwidth_set_total_content
            r0.setText(r1)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r0 = r4.f38414o
            if (r0 == 0) goto L_0x00f6
            com.tplink.apps.data.qos.dpi.model.d r0 = r0.X()
            if (r0 == 0) goto L_0x00f6
            java.lang.Integer r0 = r0.c()
            if (r0 == 0) goto L_0x00f6
            int r0 = r0.intValue()
            boolean r1 = r4.f38417r
            if (r1 != 0) goto L_0x00f6
            t1.c r1 = r4.N0()
            k8.c r1 = (k8.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f48401c
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r2 = r4.t1()
            float r0 = (float) r0
            float r0 = r0 / r3
            java.lang.String r0 = r2.V(r0)
            r1.setText(r0)
        L_0x00f6:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r0 = r4.f38414o
            if (r0 == 0) goto L_0x0110
            com.tplink.apps.data.qos.dpi.model.d r0 = r0.X()
            if (r0 == 0) goto L_0x0110
            java.lang.Integer r0 = r0.e()
            if (r0 == 0) goto L_0x0110
            int r0 = r0.intValue()
            boolean r1 = r4.f38417r
            if (r1 != 0) goto L_0x0110
            goto L_0x0080
        L_0x0110:
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f48401c
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0131
            t1.c r1 = r4.N0()
            k8.c r1 = (k8.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f48401c
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            r0.setSelection(r1)
        L_0x0131:
            t1.c r0 = r4.N0()
            k8.c r0 = (k8.c) r0
            com.tplink.design.text.TPTextField r0 = r0.f48411m
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0152
            t1.c r1 = r4.N0()
            k8.c r1 = (k8.c) r1
            com.tplink.design.text.TPTextField r1 = r1.f48411m
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            r0.setSelection(r1)
        L_0x0152:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosBandwidthSetFragment.R1():void");
    }

    private final void S1() {
        int i10;
        TextView textView;
        DpiQosCreateViewModel dpiQosCreateViewModel = this.f38414o;
        if (dpiQosCreateViewModel != null) {
            dpiQosCreateViewModel.z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        }
        L1();
        if (t1().n0()) {
            ((k8.c) N0()).f48406h.setText(t1().k0() ? c.g.qos_connectivity_check_tips : c.g.speed_test_empty_tip);
            ((k8.c) N0()).f48409k.setText(t1().k0() ? c.g.qos_bandwidth_connectivity_check_total_tip : c.g.qos_bandwidth_speed_test_total_tip);
            textView = ((k8.c) N0()).f48407i;
            i10 = t1().k0() ? c.g.connectivity_check_title : c.g.setting_speedtest;
        } else {
            textView = ((k8.c) N0()).f48409k;
            i10 = c.g.qos_bandwidth_set_total_content;
        }
        textView.setText(i10);
        ((k8.c) N0()).f48405g.setOnClickListener(new e(this));
        if (t1().n0()) {
            ((k8.c) N0()).f48405g.setVisibility(0);
            ((k8.c) N0()).f48406h.setVisibility(0);
        } else {
            ((k8.c) N0()).f48405g.setVisibility(8);
            ((k8.c) N0()).f48406h.setVisibility(8);
        }
        ((k8.c) N0()).f48400b.setOnClickListener(new f(this));
        ((k8.c) N0()).f48401c.addTextChangedListener(new b(this));
        ((k8.c) N0()).f48411m.addTextChangedListener(new c(this));
        EditText editText = ((k8.c) N0()).f48401c.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new g(this));
        }
        EditText editText2 = ((k8.c) N0()).f48411m.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new h(this));
        }
        ((k8.c) N0()).f48401c.setHintEnabled(false);
        ((k8.c) N0()).f48411m.setHintEnabled(false);
        EditText editText3 = ((k8.c) N0()).f48401c.getEditText();
        if (editText3 != null) {
            editText3.setImeOptions(5);
        }
        EditText editText4 = ((k8.c) N0()).f48411m.getEditText();
        if (editText4 != null) {
            editText4.setImeOptions(6);
        }
        a2();
    }

    /* access modifiers changed from: private */
    public static final void T1(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, View view) {
        if (f38413v == null) {
            f38413v = new sb.c();
        }
        if (!f38413v.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosBandwidthSetFragment, "this$0");
            dpiQosBandwidthSetFragment.P1();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, View view) {
        if (f38413v == null) {
            f38413v = new sb.c();
        }
        if (!f38413v.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosBandwidthSetFragment, "this$0");
            dpiQosBandwidthSetFragment.Q1();
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, View view, boolean z10) {
        f0.p(dpiQosBandwidthSetFragment, "this$0");
        if (z10) {
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48401c.setHintEnabled(true);
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48401c.setPlaceholderText(dpiQosBandwidthSetFragment.N1(true));
            return;
        }
        String O1 = dpiQosBandwidthSetFragment.O1(StringsKt__StringsKt.E5(((k8.c) dpiQosBandwidthSetFragment.N0()).f48401c.getText()).toString(), true);
        ((k8.c) dpiQosBandwidthSetFragment.N0()).f48401c.setExpandedHintEnabled(false);
        if (dpiQosBandwidthSetFragment.f38416q) {
            dpiQosBandwidthSetFragment.f38416q = false;
        } else {
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48401c.setError((CharSequence) O1);
        }
        if (O1 != null) {
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48403e.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void W1(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, View view, boolean z10) {
        f0.p(dpiQosBandwidthSetFragment, "this$0");
        if (z10) {
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48411m.setHintEnabled(true);
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48411m.setPlaceholderText(dpiQosBandwidthSetFragment.N1(false));
            return;
        }
        String O1 = dpiQosBandwidthSetFragment.O1(StringsKt__StringsKt.E5(((k8.c) dpiQosBandwidthSetFragment.N0()).f48411m.getText()).toString(), false);
        ((k8.c) dpiQosBandwidthSetFragment.N0()).f48411m.setError((CharSequence) O1);
        ((k8.c) dpiQosBandwidthSetFragment.N0()).f48411m.setExpandedHintEnabled(false);
        if (O1 != null) {
            ((k8.c) dpiQosBandwidthSetFragment.N0()).f48413o.setVisibility(8);
        }
    }

    private final boolean X1() {
        Double H0 = s.H0(StringsKt__StringsKt.E5(((k8.c) N0()).f48411m.getText()).toString());
        Double H02 = s.H0(StringsKt__StringsKt.E5(((k8.c) N0()).f48401c.getText()).toString());
        return H0 != null && H02 != null && t.d((double) t1().N(), (double) t1().M()).b(H02) && t.d((double) t1().U(), (double) t1().T()).b(H0);
    }

    private final void Y1(double d10, double d11) {
        ArrayList<SceneModeAdapterInfo> g02;
        if (f.a(this).y(c.C0337c.fragment_qos_scene_select) != null) {
            DpiQosCreateViewModel dpiQosCreateViewModel = this.f38414o;
            if (dpiQosCreateViewModel != null) {
                dpiQosCreateViewModel.D0(d10, d11);
            }
            DpiQosCreateViewModel dpiQosCreateViewModel2 = this.f38414o;
            if (!(dpiQosCreateViewModel2 == null || (g02 = dpiQosCreateViewModel2.g0()) == null)) {
                g02.clear();
            }
            DpiQosCreateViewModel dpiQosCreateViewModel3 = this.f38414o;
            boolean z10 = false;
            if (dpiQosCreateViewModel3 != null && dpiQosCreateViewModel3.Y()) {
                z10 = true;
            }
            f.a(this).V(z10 ? c.C0337c.action_fragmentBandwidth_to_fragmentSceneSelect : c.C0337c.action_fragmentBandwidth_to_fragmentClientInit);
            return;
        }
        double d12 = (double) 1024.0f;
        t1().r0((int) (d10 * d12), (int) (d11 * d12));
    }

    /* access modifiers changed from: private */
    public final void Z1(TPTextField tPTextField) {
        String obj = StringsKt__StringsKt.E5(tPTextField.getText()).toString();
        if (StringsKt__StringsKt.V2(obj, com.alibaba.android.arouter.utils.b.f17338h, false, 2, (Object) null)) {
            int r32 = StringsKt__StringsKt.r3(obj, com.alibaba.android.arouter.utils.b.f17338h, 0, false, 6, (Object) null);
            if ((obj.length() - 1) - r32 > 2) {
                CharSequence subSequence = obj.subSequence(0, r32 + 2 + 1);
                tPTextField.setText(subSequence.toString());
                EditText editText = tPTextField.getEditText();
                if (editText != null) {
                    editText.setSelection(subSequence.length());
                }
            }
        }
    }

    private final void a2() {
        try {
            if (!this.f38415p) {
                ((k8.c) N0()).f48401c.requestFocus();
                FragmentActivity requireActivity = requireActivity();
                Fragment requireParentFragment = requireParentFragment().requireParentFragment();
                f0.n(requireParentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                com.tplink.apps.extensions.inputmethod.a.g(requireActivity, ((DialogFragment) requireParentFragment).requireDialog(), ((k8.c) N0()).f48401c.getEditText());
            }
        } catch (Exception e10) {
            td.a.B(DpiQosBandwidthSetFragment.class.getSimpleName(), e10.getMessage());
        }
    }

    private final void b2(double d10, double d11) {
        x2.b w02 = new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.g.qos_bandwidth_inaccurate_tip).r(c.k.common_continue_anyway, new d(this, d10, d11)).B(c.k.common_cancel, (DialogInterface.OnClickListener) null);
        f0.o(w02, "MaterialAlertDialogBuild…ring.common_cancel, null)");
        w02.O();
    }

    /* access modifiers changed from: private */
    public static final void c2(DpiQosBandwidthSetFragment dpiQosBandwidthSetFragment, double d10, double d11, DialogInterface dialogInterface, int i10) {
        f0.p(dpiQosBandwidthSetFragment, "this$0");
        dpiQosBandwidthSetFragment.Y1(d10, d11);
    }

    /* access modifiers changed from: private */
    public final void d2(com.tplink.apps.data.qos.dpi.model.f fVar) {
        if (t1().m0(fVar)) {
            this.f38417r = true;
            ((k8.c) N0()).f48401c.setText(t1().V(((float) fVar.h()) / 1024.0f));
            ((k8.c) N0()).f48411m.setText(t1().V(((float) fVar.k()) / 1024.0f));
            ((k8.c) N0()).f48401c.setHintEnabled(true);
            ((k8.c) N0()).f48411m.setHintEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K1 */
    public k8.c q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k8.c d10 = k8.c.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        d10.f48408j.f22378b.setTitle(c.g.qos_bandwidth_total_bandwidth_title);
        j1(d10.f48408j.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        Integer e10;
        Integer c10;
        String obj = StringsKt__StringsKt.E5(((k8.c) N0()).f48401c.getText()).toString();
        String obj2 = StringsKt__StringsKt.E5(((k8.c) N0()).f48411m.getText()).toString();
        if (obj.length() > 0) {
            if (obj2.length() > 0) {
                DpiQosViewModel t12 = t1();
                com.tplink.apps.data.qos.dpi.model.b j10 = t1().j();
                if (f0.g(obj, t12.V(((float) ((j10 == null || (c10 = j10.c()) == null) ? 0 : c10.intValue())) / 1024.0f))) {
                    DpiQosViewModel t13 = t1();
                    com.tplink.apps.data.qos.dpi.model.b j11 = t1().j();
                    if (!f0.g(obj2, t13.V(((float) ((j11 == null || (e10 = j11.e()) == null) ? 0 : e10.intValue())) / 1024.0f))) {
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        if (!this.f38415p) {
            Fragment requireParentFragment = requireParentFragment().requireParentFragment();
            f0.o(requireParentFragment, "requireParentFragment().requireParentFragment()");
            this.f38414o = (DpiQosCreateViewModel) new w0(requireParentFragment).a(DpiQosCreateViewModel.class);
        }
        S1();
        if (t1().n0()) {
            t1().f0().j(getViewLifecycleOwner(), new i(new DpiQosBandwidthSetFragment$subscribeViewModel$1(this)));
        }
        TPConstraintCardView tPConstraintCardView = ((k8.c) N0()).f48405g;
        f0.o(tPConstraintCardView, "viewBinding.speedTestCcv");
        g.g(tPConstraintCardView).g().r(new DpiQosBandwidthSetFragment$subscribeViewModel$2(this));
    }

    public void onCreate(@Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        this.f38415p = arguments != null ? arguments.getBoolean(f38411t) : false;
        super.onCreate(bundle);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_save, menu);
        v1(menu.findItem(c.g.common_save));
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(false);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            Q1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void onResume() {
        super.onResume();
        R1();
    }
}
