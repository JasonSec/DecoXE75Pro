package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.NavController;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.text.TPTextField;
import k8.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetSupportChangeUnitFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/l0;", "Lkotlin/d1;", "I1", "H1", "", "download", "upload", "M1", "L1", "", "isKbps", "O1", "E1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "D1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "o", "Lkotlin/p;", "G1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "viewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "p", "F1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "createViewModel", "q", "I", "uploadMax", "r", "downloadMax", "<init>", "()V", "s", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosBandwidthSetSupportChangeUnitFragment extends DpiQosBaseFragment<l0> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f38420s = new a((u) null);

    /* renamed from: t  reason: collision with root package name */
    public static final int f38421t = 1000;

    /* renamed from: u  reason: collision with root package name */
    public static final int f38422u = 1024;

    /* renamed from: v  reason: collision with root package name */
    private static sb.c f38423v;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38424o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosViewModel.class), new DpiQosBandwidthSetSupportChangeUnitFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosBandwidthSetSupportChangeUnitFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosBandwidthSetSupportChangeUnitFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38425p = r.a(new DpiQosBandwidthSetSupportChangeUnitFragment$createViewModel$2(this));

    /* renamed from: q  reason: collision with root package name */
    private int f38426q = 1000;

    /* renamed from: r  reason: collision with root package name */
    private int f38427r = 1000;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetSupportChangeUnitFragment$a;", "", "", "NUM_1000", "I", "NUM_1024", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f¸\u0006\u0000"}, d2 = {"androidx/core/widget/TextViewKt$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosBandwidthSetSupportChangeUnitFragment f38428a;

        public b(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment) {
            this.f38428a = dpiQosBandwidthSetSupportChangeUnitFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f38428a.E1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\u000f¸\u0006\u0000"}, d2 = {"androidx/core/widget/TextViewKt$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lkotlin/d1;", "afterTextChanged", "", "text", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosBandwidthSetSupportChangeUnitFragment f38429a;

        public c(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment) {
            this.f38429a = dpiQosBandwidthSetSupportChangeUnitFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f38429a.E1();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public final void E1() {
        int T = G1().T();
        int i10 = 1000;
        if (((l0) N0()).f48537c.isChecked()) {
            T = 1000;
        }
        this.f38426q = T;
        TPTextField tPTextField = ((l0) N0()).f48541g;
        int i11 = c.g.mp_qos_dpi_client_bandwidth_range;
        boolean z10 = false;
        tPTextField.setPlaceholderText(getString(i11, Integer.valueOf(G1().U()), Integer.valueOf(this.f38426q)));
        int M = G1().M();
        if (!((l0) N0()).f48537c.isChecked()) {
            i10 = M;
        }
        this.f38427r = i10;
        ((l0) N0()).f48540f.setPlaceholderText(getString(i11, Integer.valueOf(G1().N()), Integer.valueOf(this.f38427r)));
        Integer X0 = t.X0(((l0) N0()).f48540f.getText());
        Integer X02 = t.X0(((l0) N0()).f48541g.getText());
        boolean z11 = X0 != null && new l(G1().N(), this.f38427r).t(X0.intValue());
        boolean z12 = X02 != null && new l(G1().U(), this.f38426q).t(X02.intValue());
        if (X0 != null) {
            ((l0) N0()).f48540f.setError((CharSequence) getString(c.g.mp_qos_dpi_client_invalid_bandwidth, Integer.valueOf(G1().N()), Integer.valueOf(this.f38427r)));
            ((l0) N0()).f48540f.setErrorEnabled(!z11);
        } else {
            ((l0) N0()).f48540f.setErrorEnabled(false);
        }
        TPTextField tPTextField2 = ((l0) N0()).f48541g;
        if (X02 != null) {
            tPTextField2.setError((CharSequence) getString(c.g.mp_qos_dpi_client_invalid_bandwidth, Integer.valueOf(G1().U()), Integer.valueOf(this.f38426q)));
            ((l0) N0()).f48541g.setErrorEnabled(!z12);
        } else {
            tPTextField2.setErrorEnabled(false);
        }
        Button button = ((l0) N0()).f48536b;
        if (z12 && z11) {
            z10 = true;
        }
        button.setEnabled(z10);
    }

    private final DpiQosCreateViewModel F1() {
        return (DpiQosCreateViewModel) this.f38425p.getValue();
    }

    private final DpiQosViewModel G1() {
        return (DpiQosViewModel) this.f38424o.getValue();
    }

    private final void H1() {
        Integer X0 = t.X0(((l0) N0()).f48540f.getText());
        int i10 = 0;
        int intValue = X0 != null ? X0.intValue() : 0;
        Integer X02 = t.X0(((l0) N0()).f48541g.getText());
        if (X02 != null) {
            i10 = X02.intValue();
        }
        if (intValue < t1().N() || i10 < t1().U()) {
            EditText editText = ((l0) N0()).f48540f.getEditText();
            if (editText != null) {
                editText.clearFocus();
            }
            EditText editText2 = ((l0) N0()).f48541g.getEditText();
            if (editText2 != null) {
                editText2.clearFocus();
            }
        } else if (intValue <= t1().L() || i10 <= t1().i0()) {
            M1(intValue, i10);
        } else {
            L1(intValue, i10);
        }
    }

    private final void I1() {
        F1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        ((l0) N0()).f48539e.setOnCheckedChangeListener(new j(this));
        EditText editText = ((l0) N0()).f48540f.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new b(this));
        }
        EditText editText2 = ((l0) N0()).f48541g.getEditText();
        if (editText2 != null) {
            editText2.addTextChangedListener(new c(this));
        }
        ((l0) N0()).f48536b.setEnabled(false);
        ((l0) N0()).f48536b.setOnClickListener(new k(this));
        O1(false);
    }

    /* access modifiers changed from: private */
    public static final void J1(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment, RadioGroup radioGroup, int i10) {
        boolean z10;
        f0.p(dpiQosBandwidthSetSupportChangeUnitFragment, "this$0");
        if (i10 == c.C0337c.rb_mbps) {
            z10 = false;
        } else if (i10 == c.C0337c.rb_kbps) {
            z10 = true;
        } else {
            return;
        }
        dpiQosBandwidthSetSupportChangeUnitFragment.O1(z10);
    }

    /* access modifiers changed from: private */
    public static final void K1(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment, View view) {
        if (f38423v == null) {
            f38423v = new sb.c();
        }
        if (!f38423v.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosBandwidthSetSupportChangeUnitFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dpiQosBandwidthSetSupportChangeUnitFragment, "this$0");
            dpiQosBandwidthSetSupportChangeUnitFragment.H1();
        }
    }

    private final void L1(int i10, int i11) {
        NavController a10;
        int i12;
        if (f.a(this).y(c.C0337c.fragment_qos_scene_select) != null) {
            com.tplink.apps.data.qos.dpi.model.d X = F1().X();
            if (((l0) N0()).f48538d.isChecked()) {
                i10 *= 1024;
            }
            X.f(Integer.valueOf(i10));
            com.tplink.apps.data.qos.dpi.model.d X2 = F1().X();
            if (((l0) N0()).f48538d.isChecked()) {
                i11 *= 1024;
            }
            X2.h(Integer.valueOf(i11));
            F1().g0().clear();
            if (F1().Y()) {
                a10 = f.a(this);
                i12 = c.C0337c.action_fragmentBandwidthSupportUnit_to_fragmentSceneSelect;
            } else if (G1().l0()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(DpiQosClientInitFragment.f38447s, true);
                f.a(this).W(c.C0337c.action_fragment_bandwidth_support_unit_to_fragment_qos_client_init_high, bundle);
                return;
            } else {
                a10 = f.a(this);
                i12 = c.C0337c.action_fragmentBandwidthSupportUnit_to_fragmentClientInit;
            }
            a10.V(i12);
            return;
        }
        t1().r0((int) (((float) i10) * 1024.0f), (int) (((float) i11) * 1024.0f));
    }

    private final void M1(int i10, int i11) {
        x2.b w02 = new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.g.qos_bandwidth_inaccurate_tip).r(c.k.common_continue_anyway, new l(this, i10, i11)).B(c.k.common_cancel, (DialogInterface.OnClickListener) null);
        f0.o(w02, "MaterialAlertDialogBuild…ring.common_cancel, null)");
        w02.O();
    }

    /* access modifiers changed from: private */
    public static final void N1(DpiQosBandwidthSetSupportChangeUnitFragment dpiQosBandwidthSetSupportChangeUnitFragment, int i10, int i11, DialogInterface dialogInterface, int i12) {
        f0.p(dpiQosBandwidthSetSupportChangeUnitFragment, "this$0");
        dpiQosBandwidthSetSupportChangeUnitFragment.L1(i10, i11);
    }

    private final void O1(boolean z10) {
        ((l0) N0()).f48538d.setChecked(!z10);
        ((l0) N0()).f48537c.setChecked(z10);
        ((l0) N0()).f48541g.setSuffixText(getString(z10 ? c.k.common_unit_kbps_title : c.k.common_unit_mbps_title));
        ((l0) N0()).f48540f.setSuffixText(getString(z10 ? c.k.common_unit_kbps_title : c.k.common_unit_mbps_title));
        E1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D1 */
    public l0 q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l0 d10 = l0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        I1();
    }
}
