package com.tplink.apps.feature.nat.portforwarding.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.v;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002'(B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/v;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "H3", "J3", "M3", "", "error", "N3", "I3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "G3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$b;", "listener", "O3", "x2", "Ljava/lang/String;", "externalIp", "y2", "externalIpSubnet", "O2", "orgExternalIp", "V2", "orgExternalIpSubnet", "w3", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$b;", "<init>", "()V", "E3", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingExternalIpSheet extends Hilt_PortForwardingExternalIpSheet<v> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "item_subnet";
    @NotNull
    private static final String M3 = "item_externalIp";
    /* access modifiers changed from: private */
    @Nullable
    public String O2 = "";
    /* access modifiers changed from: private */
    @Nullable
    public String V2 = "";
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private b f32777w3;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    public String f32778x2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    public String f32779y2;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$a;", "", "", "externalIp", "subnet", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet;", "a", "ITEM_EXTERNAL_IP", "Ljava/lang/String;", "ITEM_SUBNET", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PortForwardingExternalIpSheet a(@Nullable String str, @Nullable String str2) {
            Bundle bundle = new Bundle();
            bundle.putString(PortForwardingExternalIpSheet.M3, str);
            bundle.putString(PortForwardingExternalIpSheet.E4, str2);
            PortForwardingExternalIpSheet portForwardingExternalIpSheet = new PortForwardingExternalIpSheet();
            portForwardingExternalIpSheet.setArguments(bundle);
            return portForwardingExternalIpSheet;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$b;", "", "", "externalIp", "subnet", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable String str, @Nullable String str2);
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$c", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingExternalIpSheet f32780a;

        c(PortForwardingExternalIpSheet portForwardingExternalIpSheet) {
            this.f32780a = portForwardingExternalIpSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            PortForwardingExternalIpSheet portForwardingExternalIpSheet = this.f32780a;
            portForwardingExternalIpSheet.f32778x2 = StringsKt__StringsKt.E5(PortForwardingExternalIpSheet.C3(portForwardingExternalIpSheet).f35473d.getText()).toString();
            PortForwardingExternalIpSheet portForwardingExternalIpSheet2 = this.f32780a;
            portForwardingExternalIpSheet2.f32779y2 = StringsKt__StringsKt.E5(PortForwardingExternalIpSheet.C3(portForwardingExternalIpSheet2).f35474e.getText()).toString();
            PortForwardingExternalIpSheet portForwardingExternalIpSheet3 = this.f32780a;
            portForwardingExternalIpSheet3.h2(Boolean.valueOf(!f0.g(portForwardingExternalIpSheet3.O2, this.f32780a.f32778x2) || !f0.g(this.f32780a.V2, this.f32780a.f32779y2)));
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$d", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingExternalIpSheet f32781a;

        d(PortForwardingExternalIpSheet portForwardingExternalIpSheet) {
            this.f32781a = portForwardingExternalIpSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            PortForwardingExternalIpSheet portForwardingExternalIpSheet = this.f32781a;
            portForwardingExternalIpSheet.f32778x2 = StringsKt__StringsKt.E5(PortForwardingExternalIpSheet.C3(portForwardingExternalIpSheet).f35473d.getText()).toString();
            PortForwardingExternalIpSheet portForwardingExternalIpSheet2 = this.f32781a;
            portForwardingExternalIpSheet2.f32779y2 = StringsKt__StringsKt.E5(PortForwardingExternalIpSheet.C3(portForwardingExternalIpSheet2).f35474e.getText()).toString();
            PortForwardingExternalIpSheet portForwardingExternalIpSheet3 = this.f32781a;
            portForwardingExternalIpSheet3.h2(Boolean.valueOf(!f0.g(portForwardingExternalIpSheet3.O2, this.f32781a.f32778x2) || !f0.g(this.f32781a.V2, this.f32781a.f32779y2)));
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    public static final /* synthetic */ v C3(PortForwardingExternalIpSheet portForwardingExternalIpSheet) {
        return (v) portForwardingExternalIpSheet.Y2();
    }

    private final void H3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(M3);
            this.f32778x2 = string;
            this.O2 = string;
            String string2 = arguments.getString(E4);
            this.f32779y2 = string2;
            this.V2 = string2;
        }
    }

    private final void I3() {
        String str = this.f32778x2;
        if (str != null) {
            ((v) Y2()).f35473d.setText(str);
        }
    }

    private final void J3() {
        EditText editText;
        EditText editText2;
        ((v) Y2()).f35477h.setText(com.tplink.tpm5.component.more.wan.b.K);
        ((v) Y2()).f35477h.setVisibility(8);
        ((v) Y2()).f35472c.setVisibility(8);
        ((v) Y2()).f35474e.setHelperText("");
        if (!(this.f32778x2 == null || this.f32779y2 == null)) {
            I3();
        }
        ((v) Y2()).f35473d.addTextChangedListener(new c(this));
        ((v) Y2()).f35474e.addTextChangedListener(new d(this));
        if (!(((v) Y2()).f35473d.getEditText() == null || (editText2 = ((v) Y2()).f35473d.getEditText()) == null)) {
            editText2.setOnFocusChangeListener(new z0(this));
        }
        if (((v) Y2()).f35474e.getEditText() != null && (editText = ((v) Y2()).f35474e.getEditText()) != null) {
            editText.setOnFocusChangeListener(new a1(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void K3(PortForwardingExternalIpSheet portForwardingExternalIpSheet, View view, boolean z10) {
        f0.p(portForwardingExternalIpSheet, "this$0");
        if (!z10) {
            portForwardingExternalIpSheet.M3();
        }
    }

    /* access modifiers changed from: private */
    public static final void L3(PortForwardingExternalIpSheet portForwardingExternalIpSheet, View view, boolean z10) {
        f0.p(portForwardingExternalIpSheet, "this$0");
        if (!z10) {
            portForwardingExternalIpSheet.M3();
        }
    }

    private final void M3() {
        N3(this.f32778x2 == null ? getString(c.k.common_invalid_format) : null);
    }

    private final void N3(String str) {
        if (str == null || str.length() == 0) {
            ((v) Y2()).f35475f.setVisibility(8);
            return;
        }
        ((v) Y2()).f35475f.setVisibility(0);
        ((v) Y2()).f35475f.setText(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G3 */
    public v G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        v a10 = v.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.e.mp_wl_port_forwarding_back));
        o2(Integer.valueOf(c.k.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(c.C0303c.mp_wl_port_forwarding_external_ip));
        V1(this);
        super.L2(bundle);
    }

    public final void O3(@Nullable b bVar) {
        this.f32777w3 = bVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        b bVar = this.f32777w3;
        if (bVar != null) {
            bVar.a(this.f32778x2, this.f32779y2);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        H3();
        J3();
    }
}
