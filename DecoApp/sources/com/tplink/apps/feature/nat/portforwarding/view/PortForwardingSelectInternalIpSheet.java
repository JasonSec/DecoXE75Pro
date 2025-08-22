package com.tplink.apps.feature.nat.portforwarding.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingDeviceSheet;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.k0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u000256B\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u001a\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101¨\u00067"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/k0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "Lkotlin/d1;", "K3", "L3", "N3", "O3", "S3", "H3", "", "G3", "F3", "M3", "J3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "x", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$b;", "listener", "T3", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "x2", "Lkotlin/p;", "I3", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "editViewModel", "", "y2", "Ljava/lang/String;", "internalIp", "O2", "internalMac", "V2", "oriInternalIp", "w3", "Z", "isClient", "isChanged", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$b;", "<init>", "()V", "E4", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingSelectInternalIpSheet extends Hilt_PortForwardingSelectInternalIpSheet<k0> implements TPModalBottomSheet.b, TPModalBottomSheet.c {
    @NotNull
    public static final a E4 = new a((u) null);
    @NotNull
    public static final String G5 = "extra_internal_ip";
    private static sb.c G6 = null;
    @NotNull
    public static final String M4 = "extra_is_client";
    @NotNull
    public static final String M5 = "extra_custom_mac";
    @NotNull
    public static final String S4 = "extra_is_changed";
    private boolean E3;
    @Nullable
    private b M3;
    /* access modifiers changed from: private */
    @Nullable
    public String O2;
    @Nullable
    private String V2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f32782w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32783x2 = FragmentViewModelLazyKt.h(this, n0.d(PortForwardingEditViewModel.class), new PortForwardingSelectInternalIpSheet$special$$inlined$activityViewModels$default$1(this), new PortForwardingSelectInternalIpSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortForwardingSelectInternalIpSheet$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    public String f32784y2;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$a;", "", "", "isClient", "isChanged", "", "internalIp", "internalMac", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet;", "a", "EXTRA_CUSTOM_MAC", "Ljava/lang/String;", "EXTRA_INTERNAL_IP", "EXTRA_IS_CHANGED", "EXTRA_IS_CLIENT", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PortForwardingSelectInternalIpSheet a(boolean z10, boolean z11, @Nullable String str, @Nullable String str2) {
            PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet = new PortForwardingSelectInternalIpSheet();
            Bundle bundle = new Bundle();
            bundle.putBoolean("extra_is_client", z10);
            bundle.putBoolean("extra_is_changed", z11);
            bundle.putString("extra_internal_ip", str);
            bundle.putString("extra_custom_mac", str2);
            portForwardingSelectInternalIpSheet.setArguments(bundle);
            return portForwardingSelectInternalIpSheet;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$b;", "", "", "isClient", "isChanged", "", "ip", "mac", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10, boolean z11, @Nullable String str, @Nullable String str2);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingSelectInternalIpSheet f32785a;

        c(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
            this.f32785a = portForwardingSelectInternalIpSheet;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            PortForwardingSelectInternalIpSheet.B3(this.f32785a).f35413g.setActionChecked(!z10);
            int i10 = 0;
            PortForwardingSelectInternalIpSheet.B3(this.f32785a).f35408b.setVisibility(z10 ? 0 : 8);
            TPTextField tPTextField = PortForwardingSelectInternalIpSheet.B3(this.f32785a).f35409c;
            if (z10) {
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            this.f32785a.H3();
            if (z10) {
                PortForwardingSelectInternalIpSheet.B3(this.f32785a).f35412f.requestFocus();
                com.tplink.libtputility.platform.a.m(this.f32785a.requireActivity());
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingSelectInternalIpSheet f32786a;

        d(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
            this.f32786a = portForwardingSelectInternalIpSheet;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            PortForwardingSelectInternalIpSheet.B3(this.f32786a).f35412f.setActionChecked(!z10);
            int i10 = 0;
            PortForwardingSelectInternalIpSheet.B3(this.f32786a).f35408b.setVisibility(!z10 ? 0 : 8);
            TPTextField tPTextField = PortForwardingSelectInternalIpSheet.B3(this.f32786a).f35409c;
            if (!z10) {
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            this.f32786a.H3();
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$e", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet$b;", "", "ip", "mac", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements PortForwardingDeviceSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingSelectInternalIpSheet f32787a;

        e(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
            this.f32787a = portForwardingSelectInternalIpSheet;
        }

        public void a(@Nullable String str, @Nullable String str2) {
            PortForwardingSelectInternalIpSheet.B3(this.f32787a).f35408b.setContentText(str);
            this.f32787a.f32784y2 = str;
            this.f32787a.O2 = str2;
            this.f32787a.H3();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingSelectInternalIpSheet f32788a;

        f(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
            this.f32788a = portForwardingSelectInternalIpSheet;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            PortForwardingSelectInternalIpSheet.B3(this.f32788a).f35409c.setError((CharSequence) "");
            TPTextField tPTextField = PortForwardingSelectInternalIpSheet.B3(this.f32788a).f35409c;
            PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet = this.f32788a;
            tPTextField.setHelperText(portForwardingSelectInternalIpSheet.getString(c.e.mp_wl_port_forwarding_ip_address_range_notice, portForwardingSelectInternalIpSheet.I3().X(), this.f32788a.I3().F()));
            this.f32788a.H3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ k0 B3(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet) {
        return (k0) portForwardingSelectInternalIpSheet.Y2();
    }

    private final boolean F3() {
        if (this.f32782w3 != ((k0) Y2()).f35412f.I()) {
            return true;
        }
        if (((k0) Y2()).f35412f.I()) {
            if (f0.g(((k0) Y2()).f35408b.getContent().getText(), getString(c.e.mp_wl_port_forwarding_select_from_clients))) {
                String str = this.V2;
                if (!(str == null || str.length() == 0)) {
                    return true;
                }
            } else if (!f0.g(this.V2, ((k0) Y2()).f35408b.getContent().getText())) {
                return true;
            }
        } else if (!f0.g(this.V2, ((k0) Y2()).f35409c.getText())) {
            return true;
        }
        return false;
    }

    private final boolean G3() {
        if (((k0) Y2()).f35412f.I()) {
            if (!f0.g(getString(c.e.mp_wl_port_forwarding_select_from_clients), ((k0) Y2()).f35408b.getContent().getText().toString())) {
                return true;
            }
        } else if (!TextUtils.isEmpty(((k0) Y2()).f35409c.getText()) && TextUtils.isEmpty(((k0) Y2()).f35409c.getError())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void H3() {
        h2(Boolean.valueOf(G3() && F3()));
    }

    /* access modifiers changed from: private */
    public final PortForwardingEditViewModel I3() {
        return (PortForwardingEditViewModel) this.f32783x2.getValue();
    }

    private final void J3() {
        boolean z10;
        if (((k0) Y2()).f35413g.I()) {
            this.f32784y2 = ((k0) Y2()).f35409c.getText();
            z10 = I3().v(this.f32784y2);
        } else {
            String obj = ((k0) Y2()).f35408b.getContent().getText().toString();
            this.f32784y2 = obj;
            z10 = !f0.g(obj, getString(c.e.mp_wl_port_forwarding_select_from_clients));
        }
        this.E3 = z10;
    }

    private final void K3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32782w3 = arguments.getBoolean("extra_is_client", false);
            this.E3 = arguments.getBoolean("extra_is_changed", false);
            String string = arguments.getString("extra_internal_ip", "");
            this.f32784y2 = string;
            this.V2 = string;
        }
    }

    private final void L3() {
        String str;
        N3();
        O3();
        S3();
        ((k0) Y2()).f35409c.setHelperText(getString(c.e.mp_wl_port_forwarding_ip_address_range_notice, I3().X(), I3().F()));
        if (this.f32782w3) {
            ((k0) Y2()).f35412f.setActionChecked(true);
            if (this.E3 && !TextUtils.isEmpty(this.f32784y2)) {
                ((k0) Y2()).f35408b.setContentText(this.f32784y2);
                return;
            }
            return;
        }
        ((k0) Y2()).f35413g.setActionChecked(true);
        if (I3().v(this.f32784y2) && (str = this.f32784y2) != null) {
            ((k0) Y2()).f35409c.setText(str);
        }
    }

    private final void M3() {
        boolean z10;
        if (((k0) Y2()).f35413g.I()) {
            String text = ((k0) Y2()).f35409c.getText();
            boolean z11 = true;
            if (!I3().v(text)) {
                ((k0) Y2()).f35409c.setHelperText("");
                ((k0) Y2()).f35409c.setError((CharSequence) getString(c.e.mp_wl_port_forwarding_invalid_ip_address));
                ((k0) Y2()).f35409c.requestAccessibilityFocus();
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || I3().e0(text)) {
                z11 = z10;
            } else {
                ((k0) Y2()).f35409c.setHelperText("");
                ((k0) Y2()).f35409c.setError((CharSequence) getString(c.e.mp_wl_port_forwarding_ip_address_range_notice, I3().X(), I3().F()));
                ((k0) Y2()).f35409c.requestAccessibilityFocus();
            }
            if (z11) {
                h2(Boolean.FALSE);
                return;
            }
        }
        if (this.M3 != null) {
            J3();
            b bVar = this.M3;
            if (bVar != null) {
                bVar.a(((k0) Y2()).f35412f.I(), this.E3, f0.g(this.f32784y2, getString(c.e.mp_wl_port_forwarding_select_from_clients)) ? getString(c.e.mp_wl_port_forwarding_select_device) : this.f32784y2, this.O2);
            }
            dismiss();
        }
    }

    private final void N3() {
        ((k0) Y2()).f35412f.setActionCheckedChangeListener(new c(this));
        ((k0) Y2()).f35413g.setActionCheckedChangeListener(new d(this));
    }

    private final void O3() {
        ((k0) Y2()).f35413g.setOnClickListener(new c1(this));
        ((k0) Y2()).f35412f.setOnClickListener(new d1(this));
        ((k0) Y2()).f35408b.setOnClickListener(new e1(this));
    }

    /* access modifiers changed from: private */
    public static final void P3(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet, View view) {
        if (G6 == null) {
            G6 = new sb.c();
        }
        if (!G6.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet", "setItemClickListener$lambda$2", new Object[]{view}))) {
            f0.p(portForwardingSelectInternalIpSheet, "this$0");
            ((k0) portForwardingSelectInternalIpSheet.Y2()).f35413g.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q3(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet, View view) {
        if (G6 == null) {
            G6 = new sb.c();
        }
        if (!G6.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet", "setItemClickListener$lambda$3", new Object[]{view}))) {
            f0.p(portForwardingSelectInternalIpSheet, "this$0");
            ((k0) portForwardingSelectInternalIpSheet.Y2()).f35412f.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void R3(PortForwardingSelectInternalIpSheet portForwardingSelectInternalIpSheet, View view) {
        if (G6 == null) {
            G6 = new sb.c();
        }
        if (!G6.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet", "setItemClickListener$lambda$4", new Object[]{view}))) {
            f0.p(portForwardingSelectInternalIpSheet, "this$0");
            PortForwardingDeviceSheet a10 = PortForwardingDeviceSheet.M3.a(((k0) portForwardingSelectInternalIpSheet.Y2()).f35408b.getContent().getText().toString());
            a10.H3(new e(portForwardingSelectInternalIpSheet));
            FragmentManager childFragmentManager = portForwardingSelectInternalIpSheet.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, PortForwardingSelectInternalIpSheet.class.getName());
        }
    }

    private final void S3() {
        ((k0) Y2()).f35409c.addTextChangedListener(new f(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E3 */
    public k0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k0 a10 = k0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.e.mp_wl_port_forwarding_back));
        C2(Integer.valueOf(c.e.mp_wl_port_forwarding_internal_ip));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        b2(this);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_select_internal_ip));
        super.L2(bundle);
    }

    public final void T3(@Nullable b bVar) {
        this.M3 = bVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        M3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        K3();
        L3();
    }

    public void x(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        dismiss();
    }
}
