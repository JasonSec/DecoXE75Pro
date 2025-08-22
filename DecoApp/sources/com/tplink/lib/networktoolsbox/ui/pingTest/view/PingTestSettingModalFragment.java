package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.d0;
import com.google.gson.Gson;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAPingTestSetting;
import com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel;
import ec.a;
import ic.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u001c\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0012\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006&"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "R2", "S2", "X2", "U2", "Landroid/widget/EditText;", "editText", "", "text", "a3", "T2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "onCreate", "Lic/j0;", "X", "Lic/j0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "Y", "Lkotlin/p;", "Q2", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "mViewModel", "Z", "Ljava/lang/String;", "mInvalidSendIntervalWarning", "b1", "mInvalidPacketSizeWarning", "<init>", "()V", "i1", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestSettingModalFragment extends TPModalBottomSheet {
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final a f54503i1 = new a((u) null);

    /* renamed from: v1  reason: collision with root package name */
    private static sb.c f54504v1;
    /* access modifiers changed from: private */
    public j0 X;
    @NotNull
    private final p Y = r.a(new PingTestSettingModalFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull
    public String Z = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public String f54505b1 = "";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PingTestSettingModalFragment a() {
            return new PingTestSettingModalFragment();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment$b", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PingTestSettingModalFragment f54506a;

        b(PingTestSettingModalFragment pingTestSettingModalFragment) {
            this.f54506a = pingTestSettingModalFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54506a.Q2().setSendInterval(String.valueOf(editable));
            boolean z10 = this.f54506a.Q2().checkSendIntervalValid() && this.f54506a.Q2().checkPacketSizeValid();
            this.f54506a.h2(Boolean.valueOf(z10));
            j0 K2 = this.f54506a.X;
            String str = null;
            if (K2 == null) {
                f0.S("mBinding");
                K2 = null;
            }
            TPTextField tPTextField = K2.f66471c;
            if (!z10) {
                str = this.f54506a.Z;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment$c", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PingTestSettingModalFragment f54507a;

        c(PingTestSettingModalFragment pingTestSettingModalFragment) {
            this.f54507a = pingTestSettingModalFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f54507a.Q2().setPacketSize(String.valueOf(editable));
            boolean z10 = this.f54507a.Q2().checkSendIntervalValid() && this.f54507a.Q2().checkPacketSizeValid();
            this.f54507a.h2(Boolean.valueOf(z10));
            j0 K2 = this.f54507a.X;
            String str = null;
            if (K2 == null) {
                f0.S("mBinding");
                K2 = null;
            }
            TPTextField tPTextField = K2.f66470b;
            if (!z10) {
                str = this.f54507a.f54505b1;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment$d", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f54508a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PingTestSettingModalFragment f54509b;

        d(TPTextField tPTextField, PingTestSettingModalFragment pingTestSettingModalFragment) {
            this.f54508a = tPTextField;
            this.f54509b = pingTestSettingModalFragment;
        }

        public void a() {
            ExtensionKt.H(this.f54508a);
            this.f54509b.T2();
            this.f54509b.dismiss();
        }

        public void b() {
            this.f54509b.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final PingTestViewModel Q2() {
        return (PingTestViewModel) this.Y.getValue();
    }

    private final void R2() {
        X1(false);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_ping_setting));
    }

    private final void S2() {
        j0 j0Var = this.X;
        j0 j0Var2 = null;
        if (j0Var == null) {
            f0.S("mBinding");
            j0Var = null;
        }
        j0Var.f66471c.setText(Q2().getSendInterval());
        j0 j0Var3 = this.X;
        if (j0Var3 == null) {
            f0.S("mBinding");
        } else {
            j0Var2 = j0Var3;
        }
        j0Var2.f66470b.setText(Q2().getPacketSize());
        this.Z = Q2().getInvalidSendInterval();
        this.f54505b1 = Q2().getInvalidPacketSize();
        X2();
        U2();
    }

    /* access modifiers changed from: private */
    public final void T2() {
        if (Q2().saveCurrentPingTestSetting()) {
            try {
                sk.c.k().v(a.b.f66006l, a.C0487a.P, new Gson().z(new GAPingTestSetting(Integer.parseInt(Q2().getSendInterval()), Integer.parseInt(Q2().getPacketSize()))));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    private final void U2() {
        j0 j0Var = this.X;
        j0 j0Var2 = null;
        if (j0Var == null) {
            f0.S("mBinding");
            j0Var = null;
        }
        TPTextField tPTextField = j0Var.f66471c;
        f0.o(tPTextField, "mBinding.etSendInterval");
        j0 j0Var3 = this.X;
        if (j0Var3 == null) {
            f0.S("mBinding");
        } else {
            j0Var2 = j0Var3;
        }
        TPTextField tPTextField2 = j0Var2.f66470b;
        f0.o(tPTextField2, "mBinding.etPacketSize");
        tPTextField.addTextChangedListener(new b(this));
        tPTextField2.addTextChangedListener(new c(this));
        EditText editText = tPTextField.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new j(this, tPTextField));
        }
        EditText editText2 = tPTextField2.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new k(this, tPTextField2));
        }
    }

    /* access modifiers changed from: private */
    public static final void V2(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(pingTestSettingModalFragment, "this$0");
        f0.p(tPTextField, "$etSendInterval");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            pingTestSettingModalFragment.a3(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
        EditText editText3 = tPTextField.getEditText();
        if (editText3 != null) {
            editText3.setGravity(!z10 ? d0.f9815c : 17);
        }
    }

    /* access modifiers changed from: private */
    public static final void W2(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField, View view, boolean z10) {
        f0.p(pingTestSettingModalFragment, "this$0");
        f0.p(tPTextField, "$etPacketSize");
        if (z10) {
            EditText editText = tPTextField.getEditText();
            EditText editText2 = tPTextField.getEditText();
            pingTestSettingModalFragment.a3(editText, String.valueOf(editText2 != null ? editText2.getText() : null));
        }
        EditText editText3 = tPTextField.getEditText();
        if (editText3 != null) {
            editText3.setGravity(!z10 ? d0.f9815c : 17);
        }
    }

    private final void X2() {
        j0 j0Var = this.X;
        j0 j0Var2 = null;
        if (j0Var == null) {
            f0.S("mBinding");
            j0Var = null;
        }
        TPTextField tPTextField = j0Var.f66471c;
        f0.o(tPTextField, "mBinding.etSendInterval");
        j0 j0Var3 = this.X;
        if (j0Var3 == null) {
            f0.S("mBinding");
            j0Var3 = null;
        }
        TPTextField tPTextField2 = j0Var3.f66470b;
        f0.o(tPTextField2, "mBinding.etPacketSize");
        j0 j0Var4 = this.X;
        if (j0Var4 == null) {
            f0.S("mBinding");
            j0Var4 = null;
        }
        j0Var4.f66474f.setActionListener(new d(tPTextField, this));
        j0 j0Var5 = this.X;
        if (j0Var5 == null) {
            f0.S("mBinding");
            j0Var5 = null;
        }
        j0Var5.f66475g.setOnClickListener(new l(this, tPTextField, tPTextField2));
        j0 j0Var6 = this.X;
        if (j0Var6 == null) {
            f0.S("mBinding");
            j0Var6 = null;
        }
        j0Var6.f66472d.setOnClickListener(new m(tPTextField, tPTextField2));
        j0 j0Var7 = this.X;
        if (j0Var7 == null) {
            f0.S("mBinding");
        } else {
            j0Var2 = j0Var7;
        }
        j0Var2.f66474f.setStartContentDescription(c.r.common_close);
    }

    /* access modifiers changed from: private */
    public static final void Y2(PingTestSettingModalFragment pingTestSettingModalFragment, TPTextField tPTextField, TPTextField tPTextField2, View view) {
        if (f54504v1 == null) {
            f54504v1 = new sb.c();
        }
        if (!f54504v1.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment", "setEventListener$lambda$0", new Object[]{view}))) {
            f0.p(pingTestSettingModalFragment, "this$0");
            f0.p(tPTextField, "$etSendInterval");
            f0.p(tPTextField2, "$etPacketSize");
            pingTestSettingModalFragment.Q2().resetToDefaultPingTestSetting();
            tPTextField.setText(pingTestSettingModalFragment.Q2().getSendInterval());
            tPTextField2.setText(pingTestSettingModalFragment.Q2().getPacketSize());
            tPTextField.clearFocus();
            tPTextField2.clearFocus();
            ExtensionKt.H(tPTextField);
        }
    }

    /* access modifiers changed from: private */
    public static final void Z2(TPTextField tPTextField, TPTextField tPTextField2, View view) {
        if (f54504v1 == null) {
            f54504v1 = new sb.c();
        }
        if (!f54504v1.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSettingModalFragment", "setEventListener$lambda$1", new Object[]{view}))) {
            f0.p(tPTextField, "$etSendInterval");
            f0.p(tPTextField2, "$etPacketSize");
            tPTextField.clearFocus();
            tPTextField2.clearFocus();
            ExtensionKt.H(tPTextField);
        }
    }

    private final void a3(EditText editText, String str) {
        if (editText != null && str != null) {
            editText.setSelection(str.length());
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        j0 a10 = j0.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        Q2().getPingTestSettings();
        S2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        R2();
        super.onCreate(bundle);
    }
}
