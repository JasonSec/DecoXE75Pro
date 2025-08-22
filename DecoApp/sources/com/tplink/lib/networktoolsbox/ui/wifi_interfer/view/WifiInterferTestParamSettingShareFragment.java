package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.lifecycle.y;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import ic.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/x1;", "Lkotlin/d1;", "f1", "W0", "g1", "Landroid/widget/EditText;", "editText", "", "text", "j1", "c1", "k1", "V0", "h1", "T0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "S0", "G0", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "f", "Lkotlin/p;", "U0", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "mViewModel", "<init>", "()V", "g", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferTestParamSettingShareFragment extends BaseFragment<x1> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f54852g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static sb.c f54853h;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54854f = r.a(new WifiInterferTestParamSettingShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WifiInterferTestParamSettingShareFragment a() {
            return new WifiInterferTestParamSettingShareFragment();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferTestParamSettingShareFragment f54855a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f54856b;

        b(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
            this.f54855a = wifiInterferTestParamSettingShareFragment;
            this.f54856b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54855a.U0().setSignalTimes(this.f54856b.getText());
            String a10 = this.f54855a.U0().getSignalTimesChecker().a(this.f54856b.getText());
            this.f54856b.setError((CharSequence) a10);
            this.f54855a.U0().setSignalValid(a10 == null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferTestParamSettingShareFragment f54857a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f54858b;

        c(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
            this.f54857a = wifiInterferTestParamSettingShareFragment;
            this.f54858b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54857a.U0().setCoSignalMin(this.f54858b.getText());
            String a10 = this.f54857a.U0().getCoSignalChecker().a(this.f54858b.getText());
            this.f54858b.setError((CharSequence) a10);
            this.f54857a.U0().setCoSignalValid(a10 == null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferTestParamSettingShareFragment f54859a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f54860b;

        d(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
            this.f54859a = wifiInterferTestParamSettingShareFragment;
            this.f54860b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54859a.U0().setCoChannelNum(this.f54860b.getText());
            String a10 = this.f54859a.U0().getCoChannelChecker().a(this.f54860b.getText());
            this.f54860b.setError((CharSequence) a10);
            this.f54859a.U0().setCoChannelValid(a10 == null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferTestParamSettingShareFragment f54861a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f54862b;

        e(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
            this.f54861a = wifiInterferTestParamSettingShareFragment;
            this.f54862b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54861a.U0().setAdjSignalMin(this.f54862b.getText());
            String a10 = this.f54861a.U0().getAdjSignalChecker().a(this.f54862b.getText());
            this.f54862b.setError((CharSequence) a10);
            this.f54861a.U0().setAdjSignalValid(a10 == null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiInterferTestParamSettingShareFragment f54863a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPTextField f54864b;

        f(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField) {
            this.f54863a = wifiInterferTestParamSettingShareFragment;
            this.f54864b = tPTextField;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54863a.U0().setAdjChannelNum(this.f54864b.getText());
            String a10 = this.f54863a.U0().getAdjChannelChecker().a(this.f54864b.getText());
            this.f54864b.setError((CharSequence) a10);
            this.f54863a.U0().setAdjChannelValid(a10 == null);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ x1 Q0(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment) {
        return (x1) wifiInterferTestParamSettingShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final void T0() {
        ((x1) u0()).f66908j.clearFocus();
        ((x1) u0()).f66907i.clearFocus();
        ((x1) u0()).f66906h.clearFocus();
        ((x1) u0()).f66905g.clearFocus();
        ((x1) u0()).f66904f.clearFocus();
    }

    /* access modifiers changed from: private */
    public final WifiInterferViewModel U0() {
        return (WifiInterferViewModel) this.f54854f.getValue();
    }

    private final void V0() {
        U0().getApInterferSettingParam();
        g1();
        k1();
    }

    private final void W0() {
        TPTextField tPTextField = ((x1) u0()).f66908j;
        tPTextField.addTextChangedListener(new b(this, tPTextField));
        tPTextField.setOnFocusChangeListener(new r(this, tPTextField));
        TPTextField tPTextField2 = ((x1) u0()).f66907i;
        tPTextField2.addTextChangedListener(new c(this, tPTextField2));
        tPTextField2.setOnFocusChangeListener(new s(this, tPTextField2));
        TPTextField tPTextField3 = ((x1) u0()).f66906h;
        tPTextField3.addTextChangedListener(new d(this, tPTextField3));
        tPTextField3.setOnFocusChangeListener(new t(this, tPTextField3));
        TPTextField tPTextField4 = ((x1) u0()).f66905g;
        tPTextField4.addTextChangedListener(new e(this, tPTextField4));
        tPTextField4.setOnFocusChangeListener(new u(this, tPTextField4));
        TPTextField tPTextField5 = ((x1) u0()).f66904f;
        tPTextField5.addTextChangedListener(new f(this, tPTextField5));
        tPTextField5.setOnFocusChangeListener(new v(this, tPTextField5));
    }

    /* access modifiers changed from: private */
    public static final void X0(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        f0.p(tPTextField, "$it");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            wifiInterferTestParamSettingShareFragment.j1(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        f0.p(tPTextField, "$it");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            wifiInterferTestParamSettingShareFragment.j1(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
    }

    /* access modifiers changed from: private */
    public static final void Z0(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        f0.p(tPTextField, "$it");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            wifiInterferTestParamSettingShareFragment.j1(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
    }

    /* access modifiers changed from: private */
    public static final void a1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        f0.p(tPTextField, "$it");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            wifiInterferTestParamSettingShareFragment.j1(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        f0.p(tPTextField, "$it");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            wifiInterferTestParamSettingShareFragment.j1(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
    }

    private final void c1() {
        ((x1) u0()).f66902d.setOnCheckedChangeListener(new o(this));
        ((x1) u0()).f66900b.setOnCheckedChangeListener(new p(this));
    }

    /* access modifiers changed from: private */
    public static final void d1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, CompoundButton compoundButton, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        wifiInterferTestParamSettingShareFragment.U0().setCoChannelInterfer(z10);
    }

    /* access modifiers changed from: private */
    public static final void e1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, CompoundButton compoundButton, boolean z10) {
        f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
        wifiInterferTestParamSettingShareFragment.U0().setAdjChannelInterfer(z10);
    }

    private final void f1() {
        Editable editable = null;
        y.a(this).d(new WifiInterferTestParamSettingShareFragment$initView$1(this, (kotlin.coroutines.c<? super WifiInterferTestParamSettingShareFragment$initView$1>) null));
        W0();
        c1();
        h1();
        ((x1) u0()).f66911m.setStartContentDescription(c.r.talkback_back);
        TPSwitch tPSwitch = ((x1) u0()).f66902d;
        f0.o(tPSwitch, "mViewBinding.coChannelInterferSwitch");
        g.g(tPSwitch).t();
        TPSwitch tPSwitch2 = ((x1) u0()).f66900b;
        f0.o(tPSwitch2, "mViewBinding.adjChannelInterferSwitch");
        g.g(tPSwitch2).t();
        EditText editText = ((x1) u0()).f66907i.getEditText();
        if (editText != null) {
            EditText editText2 = ((x1) u0()).f66907i.getEditText();
            String valueOf = String.valueOf(editText2 != null ? editText2.getText() : null);
            editText.setContentDescription(u.k2(valueOf, "-", getString(c.r.tools_wifi_interfer_ada_minus) + ' ', false, 4, (Object) null));
        }
        EditText editText3 = ((x1) u0()).f66905g.getEditText();
        if (editText3 != null) {
            EditText editText4 = ((x1) u0()).f66905g.getEditText();
            if (editText4 != null) {
                editable = editText4.getText();
            }
            String valueOf2 = String.valueOf(editable);
            editText3.setContentDescription(u.k2(valueOf2, "-", getString(c.r.tools_wifi_interfer_ada_minus) + ' ', false, 4, (Object) null));
        }
    }

    private final void g1() {
        ((x1) u0()).f66908j.setText(U0().getSignalTimes());
        ((x1) u0()).f66907i.setText(U0().getCoSignalMin());
        ((x1) u0()).f66906h.setText(U0().getCoChannelNum());
        ((x1) u0()).f66905g.setText(U0().getAdjSignalMin());
        ((x1) u0()).f66904f.setText(U0().getAdjChannelNum());
    }

    private final void h1() {
        ((x1) u0()).f66911m.setActionListener(new WifiInterferTestParamSettingShareFragment$setOnClick$1(this));
        ((x1) u0()).f66909k.setOnClickListener(new q(this));
    }

    /* access modifiers changed from: private */
    public static final void i1(WifiInterferTestParamSettingShareFragment wifiInterferTestParamSettingShareFragment, View view) {
        if (f54853h == null) {
            f54853h = new sb.c();
        }
        if (!f54853h.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/wifi_interfer/view/WifiInterferTestParamSettingShareFragment", "setOnClick$lambda$12", new Object[]{view}))) {
            f0.p(wifiInterferTestParamSettingShareFragment, "this$0");
            TPTextField tPTextField = ((x1) wifiInterferTestParamSettingShareFragment.u0()).f66908j;
            f0.o(tPTextField, "mViewBinding.etSignalTimes");
            ExtensionKt.H(tPTextField);
            wifiInterferTestParamSettingShareFragment.T0();
        }
    }

    private final void j1(EditText editText, String str) {
        if (editText != null && str != null) {
            editText.setSelection(str.length());
        }
    }

    private final void k1() {
        ((x1) u0()).f66902d.setChecked(U0().getCoChannelInterfer());
        ((x1) u0()).f66900b.setChecked(U0().getAdjChannelInterfer());
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        f1();
        V0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: S0 */
    public x1 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        x1 d10 = x1.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
