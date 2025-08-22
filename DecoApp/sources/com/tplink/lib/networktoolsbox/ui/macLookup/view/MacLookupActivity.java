package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.ReplacementTransformationMethod;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.ui.TPPasteDisableEditText;
import com.tplink.lib.networktoolsbox.ui.macLookup.viewModel.MacLookupViewModel;
import ic.h;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.Regex;
import org.apache.commons.codec.language.l;
import org.bouncycastle.pqc.math.linearalgebra.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/macLookup/Main")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u001a\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0016R\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/h;", "Lkotlin/d1;", "b3", "a3", "Z2", "Y2", "Lcom/tplink/lib/networktoolsbox/common/utils/ui/TPPasteDisableEditText;", "view", "k3", "d3", "h3", "W2", "c3", "g3", "", "str", "", "V2", "Landroid/os/Bundle;", "savedInstanceState", "U2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupViewModel;", "W", "Lkotlin/p;", "X2", "()Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupViewModel;", "mViewModel", "<init>", "()V", "a", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupActivity extends BaseActivity<h> {
    private static sb.c X;
    @NotNull
    private final p W = r.a(new MacLookupActivity$mViewModel$2(this));

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J*\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity$a;", "Landroid/text/TextWatcher;", "", "str", "Lkotlin/d1;", "a", "Landroid/text/Editable;", "s", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "editText", "b", "nextEditText", "et", "nextEt", "<init>", "(Landroid/widget/EditText;Landroid/widget/EditText;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements TextWatcher {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final EditText f54379a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final EditText f54380b;

        public a(@NotNull EditText editText, @Nullable EditText editText2) {
            f0.p(editText, "et");
            this.f54379a = editText;
            this.f54380b = editText2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(EditText editText, EditText editText2, int i10, u uVar) {
            this(editText, (i10 & 2) != 0 ? null : editText2);
        }

        private final void a(String str) {
            String str2;
            String str3 = "";
            int i10 = 0;
            while (true) {
                if (i10 >= str.length() || str2.length() >= 2) {
                    break;
                } else if (f0.g("-", String.valueOf(str.charAt(i10)))) {
                    if (str2.length() == 0) {
                        str2 = "00";
                    } else {
                        s0 s0Var = s0.f92571a;
                        str2 = String.format("0%s", Arrays.copyOf(new Object[]{str}, 1));
                        f0.o(str2, "format(format, *args)");
                    }
                    i10++;
                } else {
                    str3 = str2 + str.charAt(i10);
                    i10++;
                }
            }
            ExtensionKt.A(this.f54379a, str2);
            EditText editText = this.f54380b;
            if (editText != null && i10 < str.length()) {
                editText.requestFocus();
                String substring = str.substring(i10);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                ExtensionKt.A(editText, substring);
            }
        }

        public void afterTextChanged(@Nullable Editable editable) {
            String valueOf = String.valueOf(editable);
            if (StringsKt__StringsKt.V2(valueOf, "-", false, 2, (Object) null) || valueOf.length() > 2) {
                a(valueOf);
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0014¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity$b;", "Landroid/text/method/ReplacementTransformationMethod;", "", "getOriginal", "getReplacement", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class b extends ReplacementTransformationMethod {
        /* access modifiers changed from: protected */
        @NotNull
        public char[] getOriginal() {
            return new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        }

        /* access modifiers changed from: protected */
        @NotNull
        public char[] getReplacement() {
            return new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', w.f102268e, 'M', 'N', 'O', 'P', 'Q', w.f102270g, 'S', 'T', w.f102269f, 'V', 'W', 'X', 'Y', w.f102266c};
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity$c", "Landroid/view/View$OnFocusChangeListener;", "Landroid/view/View;", "v", "", "hasFocus", "Lkotlin/d1;", "onFocusChange", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements View.OnFocusChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MacLookupActivity f54381a;

        c(MacLookupActivity macLookupActivity) {
            this.f54381a = macLookupActivity;
        }

        public void onFocusChange(@Nullable View view, boolean z10) {
            if (z10) {
                MacLookupActivity.S2(this.f54381a).f66421f.setSelection(MacLookupActivity.S2(this.f54381a).f66421f.length());
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MacLookupActivity f54382a;

        d(MacLookupActivity macLookupActivity) {
            this.f54382a = macLookupActivity;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (editable != null) {
                MacLookupActivity macLookupActivity = this.f54382a;
                MacLookupActivity.S2(macLookupActivity).f66418c.setText("");
                MacLookupActivity.S2(macLookupActivity).f66419d.setText("");
                MacLookupActivity.S2(macLookupActivity).f66420e.setText("");
                List t62 = StringsKt___StringsKt.t6(editable.toString(), 2);
                if (!t62.isEmpty()) {
                    MacLookupActivity.S2(macLookupActivity).f66418c.setText((CharSequence) t62.get(0));
                }
                if (t62.size() >= 2) {
                    MacLookupActivity.S2(macLookupActivity).f66419d.setText((CharSequence) t62.get(1));
                }
                if (t62.size() >= 3) {
                    MacLookupActivity.S2(macLookupActivity).f66420e.setText((CharSequence) t62.get(2));
                }
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ h S2(MacLookupActivity macLookupActivity) {
        return (h) macLookupActivity.J1();
    }

    private final boolean V2(String str) {
        if (str == null) {
            return false;
        }
        return new Regex("[A-Fa-f0-9]{2}").matches(str);
    }

    /* access modifiers changed from: private */
    public final void W2() {
        ((h) J1()).f66421f.clearFocus();
        ((h) J1()).f66418c.clearFocus();
        ((h) J1()).f66419d.clearFocus();
        ((h) J1()).f66420e.clearFocus();
    }

    private final MacLookupViewModel X2() {
        return (MacLookupViewModel) this.W.getValue();
    }

    private final void Y2() {
        int i10;
        EditText editText;
        if (g.q(this)) {
            editText = ((h) J1()).f66421f;
            i10 = 0;
        } else {
            editText = ((h) J1()).f66421f;
            i10 = 8;
        }
        editText.setVisibility(i10);
        TPPasteDisableEditText tPPasteDisableEditText = ((h) J1()).f66418c;
        f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
        k3(tPPasteDisableEditText);
        TPPasteDisableEditText tPPasteDisableEditText2 = ((h) J1()).f66419d;
        f0.o(tPPasteDisableEditText2, "viewBinding.etMacAddress2");
        k3(tPPasteDisableEditText2);
        TPPasteDisableEditText tPPasteDisableEditText3 = ((h) J1()).f66420e;
        f0.o(tPPasteDisableEditText3, "viewBinding.etMacAddress3");
        k3(tPPasteDisableEditText3);
        ((h) J1()).f66421f.setTransformationMethod(new b());
        ((h) J1()).f66421f.setOnFocusChangeListener(new c(this));
        ((h) J1()).f66421f.addTextChangedListener(new d(this));
        EditText editText2 = ((h) J1()).f66421f;
        f0.o(editText2, "viewBinding.inputLayer");
        g.g(editText2).r(new MacLookupActivity$initAccessibility$3(this));
        Layer layer = ((h) J1()).f66423h;
        f0.o(layer, "viewBinding.manufactureLayer");
        g.g(layer).r(new MacLookupActivity$initAccessibility$4(this));
        Layer layer2 = ((h) J1()).f66422g;
        f0.o(layer2, "viewBinding.locationLayer");
        g.g(layer2).r(new MacLookupActivity$initAccessibility$5(this));
    }

    private final void Z2() {
        TPPasteDisableEditText tPPasteDisableEditText = ((h) J1()).f66418c;
        f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
        TPPasteDisableEditText tPPasteDisableEditText2 = ((h) J1()).f66419d;
        f0.o(tPPasteDisableEditText2, "viewBinding.etMacAddress2");
        TPPasteDisableEditText tPPasteDisableEditText3 = ((h) J1()).f66420e;
        f0.o(tPPasteDisableEditText3, "viewBinding.etMacAddress3");
        b bVar = new b();
        tPPasteDisableEditText.setTransformationMethod(bVar);
        tPPasteDisableEditText2.setTransformationMethod(bVar);
        tPPasteDisableEditText3.setTransformationMethod(bVar);
        tPPasteDisableEditText.addTextChangedListener(new a(tPPasteDisableEditText, tPPasteDisableEditText2));
        tPPasteDisableEditText2.addTextChangedListener(new a(tPPasteDisableEditText2, tPPasteDisableEditText3));
        tPPasteDisableEditText3.addTextChangedListener(new a(tPPasteDisableEditText3, (EditText) null, 2, (u) null));
        tPPasteDisableEditText2.setOnKeyListener(new com.tplink.lib.networktoolsbox.common.base.wifi.b(tPPasteDisableEditText2, tPPasteDisableEditText));
        tPPasteDisableEditText3.setOnKeyListener(new com.tplink.lib.networktoolsbox.common.base.wifi.b(tPPasteDisableEditText3, tPPasteDisableEditText2));
    }

    private final void a3() {
        f1(((h) J1()).f66427l);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void b3() {
        a3();
        Z2();
        Y2();
    }

    /* access modifiers changed from: private */
    public final void c3() {
        String valueOf = String.valueOf(((h) J1()).f66418c.getText());
        String valueOf2 = String.valueOf(((h) J1()).f66419d.getText());
        String valueOf3 = String.valueOf(((h) J1()).f66420e.getText());
        if (!V2(valueOf) || !V2(valueOf2) || !V2(valueOf3)) {
            ((h) J1()).f66435t.setVisibility(0);
            ((h) J1()).f66435t.announceForAccessibility(((h) J1()).f66435t.getText());
            return;
        }
        ((h) J1()).f66435t.setVisibility(8);
        TPPasteDisableEditText tPPasteDisableEditText = ((h) J1()).f66418c;
        f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
        ExtensionKt.H(tPPasteDisableEditText);
        String upperCase = (valueOf + l.f94698d + valueOf2 + l.f94698d + valueOf3).toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        X2().lookupMacInfo(upperCase);
    }

    private final void d3() {
        ((h) J1()).f66425j.setOnClickListener(new c(this));
        ((h) J1()).f66417b.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void e3(MacLookupActivity macLookupActivity, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity", "setOnClick$lambda$2", new Object[]{view}))) {
            f0.p(macLookupActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                macLookupActivity.W2();
                TPPasteDisableEditText tPPasteDisableEditText = S2(macLookupActivity).f66418c;
                f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
                ExtensionKt.H(tPPasteDisableEditText);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f3(MacLookupActivity macLookupActivity, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupActivity", "setOnClick$lambda$4", new Object[]{view}))) {
            f0.p(macLookupActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                macLookupActivity.W2();
                TPPasteDisableEditText tPPasteDisableEditText = S2(macLookupActivity).f66418c;
                f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
                ExtensionKt.H(tPPasteDisableEditText);
                macLookupActivity.c3();
            }
        }
    }

    private final void g3() {
        MacLookupHistoryFragment a10 = MacLookupHistoryFragment.f54383v2.a();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, "history");
    }

    private final void h3() {
        X2().getShowResult().j(this, new a(new MacLookupActivity$subscribeToViewModel$1(this)));
        X2().getMacVendorData().j(this, new b(new MacLookupActivity$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void i3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void k3(TPPasteDisableEditText tPPasteDisableEditText) {
        int i10;
        if (g.q(this)) {
            tPPasteDisableEditText.setFocusable(false);
            tPPasteDisableEditText.setFocusableInTouchMode(false);
            i10 = 2;
        } else {
            i10 = 1;
            tPPasteDisableEditText.setFocusable(true);
            tPPasteDisableEditText.setFocusableInTouchMode(true);
        }
        tPPasteDisableEditText.setImportantForAccessibility(i10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U2 */
    public h t1(@Nullable Bundle bundle) {
        h c10 = h.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        b3();
        d3();
        h3();
        K2(X2());
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem findItem;
        getMenuInflater().inflate(c.m.tools_menu_history, menu);
        if (menu == null || (findItem = menu.findItem(c.i.menu_history)) == null) {
            return true;
        }
        p0.q(findItem, e.a.a(this, c.f.tools_textColorPrimary));
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        W2();
        TPPasteDisableEditText tPPasteDisableEditText = ((h) J1()).f66418c;
        f0.o(tPPasteDisableEditText, "viewBinding.etMacAddress1");
        ExtensionKt.H(tPPasteDisableEditText);
        if (menuItem.getItemId() == c.i.menu_history) {
            g3();
        } else {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
