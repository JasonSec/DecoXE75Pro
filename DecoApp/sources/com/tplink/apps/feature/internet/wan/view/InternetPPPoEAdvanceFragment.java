package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o7.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002'(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u001a\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0019¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/l;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "B3", "C3", "", "E3", "A3", "G3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$b;", "listener", "F3", "x2", "Z", "isPPPoEAdvancedEnable", "", "y2", "Ljava/lang/String;", "serviceName", "O2", "serverName", "V2", "Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$b;", "w3", "isReadOnly", "<init>", "()V", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetPPPoEAdvanceFragment extends Hilt_InternetPPPoEAdvanceFragment<l> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "pppoe_service_name";
    @NotNull
    private static final String M3 = "pppoe_advanced_enable";
    @NotNull
    private static final String M4 = "pppoe_server_name";
    @NotNull
    private static final String S4 = "isReadOnly";
    @NotNull
    private String O2 = "";
    @Nullable
    private b V2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f31485w3 = true;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f31486x2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private String f31487y2 = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0002R\u0014\u0010\n\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$a;", "", "", "enable", "", "serviceName", "serverName", "isReadOnly", "Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment;", "a", "IS_READ_ONLY", "Ljava/lang/String;", "PPPOE_ADVANCED_ENABLE", "PPPOE_SERVER_NAME", "PPPOE_SERVICE_NAME", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetPPPoEAdvanceFragment a(boolean z10, @Nullable String str, @Nullable String str2, boolean z11) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("pppoe_advanced_enable", z10);
            bundle.putString("pppoe_service_name", str);
            bundle.putString("pppoe_server_name", str2);
            bundle.putBoolean("isReadOnly", z11);
            InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment = new InternetPPPoEAdvanceFragment();
            internetPPPoEAdvanceFragment.setArguments(bundle);
            return internetPPPoEAdvanceFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$b;", "", "", "enable", "", "serviceName", "serverName", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10, @Nullable String str, @Nullable String str2);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetPPPoEAdvanceFragment f31488a;

        c(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
            this.f31488a = internetPPPoEAdvanceFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            this.f31488a.A3();
            InternetPPPoEAdvanceFragment.y3(this.f31488a).f33951f.setVisibility(z10 ? 0 : 8);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$d", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetPPPoEAdvanceFragment f31489a;

        d(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
            this.f31489a = internetPPPoEAdvanceFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            this.f31489a.A3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetPPPoEAdvanceFragment$e", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetPPPoEAdvanceFragment f31490a;

        e(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
            this.f31490a = internetPPPoEAdvanceFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            this.f31490a.A3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    /* access modifiers changed from: private */
    public final void A3() {
        h2(Boolean.valueOf(G3() && E3()));
    }

    private final void B3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31486x2 = arguments.getBoolean("pppoe_advanced_enable", false);
            String string = arguments.getString("pppoe_service_name", "");
            f0.o(string, "getString(PPPOE_SERVICE_NAME, \"\")");
            this.f31487y2 = string;
            String string2 = arguments.getString("pppoe_server_name", "");
            f0.o(string2, "getString(PPPOE_SERVER_NAME, \"\")");
            this.O2 = string2;
            this.f31485w3 = arguments.getBoolean("isReadOnly");
        }
    }

    private final void C3() {
        ((l) Y2()).f33948c.setActionCheckedChangeListener(new c(this));
        ((l) Y2()).f33948c.setActionChecked(this.f31486x2);
        ((l) Y2()).f33948c.getActionSwitch().setEnabled(!this.f31485w3);
        ((l) Y2()).f33951f.setVisibility(this.f31486x2 ? 0 : 8);
        ((l) Y2()).f33952g.setText(this.f31487y2);
        ((l) Y2()).f33952g.addTextChangedListener(new d(this));
        ((l) Y2()).f33952g.setEnabled(!this.f31485w3);
        ((l) Y2()).f33950e.setText(this.O2);
        ((l) Y2()).f33950e.addTextChangedListener(new e(this));
        EditText editText = ((l) Y2()).f33950e.getEditText();
        if (editText != null) {
            editText.setImeOptions(6);
        }
        EditText editText2 = ((l) Y2()).f33950e.getEditText();
        if (editText2 != null) {
            editText2.setImeActionLabel(getString(c.k.common_save), 6);
        }
        EditText editText3 = ((l) Y2()).f33950e.getEditText();
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new n1(this));
        }
        ((l) Y2()).f33950e.setEnabled(!this.f31485w3);
    }

    /* access modifiers changed from: private */
    public static final boolean D3(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(internetPPPoEAdvanceFragment, "this$0");
        if (6 != i10) {
            return false;
        }
        ((l) internetPPPoEAdvanceFragment.Y2()).f33950e.clearFocus();
        return false;
    }

    private final boolean E3() {
        boolean I = ((l) Y2()).f33948c.I();
        boolean z10 = this.f31486x2;
        if (I != z10) {
            return true;
        }
        return z10 && (!f0.g(((l) Y2()).f33952g.getText(), this.f31487y2) || !f0.g(((l) Y2()).f33950e.getText(), this.O2));
    }

    private final boolean G3() {
        if (!((l) Y2()).f33948c.I()) {
            return true;
        }
        if (!(((l) Y2()).f33952g.getText().length() == 0)) {
            return true;
        }
        return !(((l) Y2()).f33950e.getText().length() == 0);
    }

    public static final /* synthetic */ l y3(InternetPPPoEAdvanceFragment internetPPPoEAdvanceFragment) {
        return (l) internetPPPoEAdvanceFragment.Y2();
    }

    public final void F3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.d.mp_wl_common_advanced));
        o2(Integer.valueOf(c.k.common_save));
        V1(this);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_pppoe_advance));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        b bVar = this.V2;
        if (bVar != null) {
            bVar.a(((l) Y2()).f33948c.I(), ((l) Y2()).f33952g.getText(), ((l) Y2()).f33950e.getText());
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        B3();
        C3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z3 */
    public l G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        l a10 = l.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
