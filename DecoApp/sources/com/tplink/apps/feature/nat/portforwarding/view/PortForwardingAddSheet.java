package com.tplink.apps.feature.nat.portforwarding.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.nat.portforwarding.model.AddressType;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import com.tplink.apps.feature.nat.portforwarding.adapter.e;
import com.tplink.apps.feature.nat.portforwarding.adapter.g;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingExternalIpSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingSelectInternalIpSheet;
import com.tplink.apps.feature.nat.portforwarding.view.PortForwardingServiceSheet;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import y7.a0;
import y7.c0;
import y7.d0;
import y7.e0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020\u0004H\u0002J\u001a\u0010(\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u0012\u0010)\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u0012\u0010*\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0016R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/a0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "f4", "", "targetStr", "p4", "Y3", "i4", "d4", "n4", "J4", "K4", "L4", "I4", "u4", "G4", "res", "y4", "W3", "", "errCode", "F4", "(Ljava/lang/Integer;)V", "C4", "x4", "U3", "r4", "c4", "z4", "h4", "", "g4", "v4", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "V3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "x2", "Lkotlin/p;", "a4", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "editViewModel", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingViewModel;", "y2", "b4", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingViewModel;", "viewModel", "<init>", "()V", "O2", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingAddSheet extends Hilt_PortForwardingAddSheet<a0> implements TPModalBottomSheet.b {
    @NotNull
    private static final String E3 = "FragmentPortForwardingMultiplePortHelp";
    private static final int E4 = 32;
    @NotNull
    private static final String M3 = "FragmentPortForwardingExternalIp";
    private static sb.c M4 = null;
    @NotNull
    public static final a O2 = new a((u) null);
    @NotNull
    public static final String V2 = "PortForwardingAddSheet";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final String f32741w3 = "FragmenttlProtocol";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32742x2 = FragmentViewModelLazyKt.h(this, n0.d(PortForwardingEditViewModel.class), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$1(this), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f32743y2 = FragmentViewModelLazyKt.h(this, n0.d(PortForwardingViewModel.class), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$4(this), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$5((gm.a) null, this), new PortForwardingAddSheet$special$$inlined$activityViewModels$default$6(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$a;", "", "", "FRAGMENT_PORT_FORWARDING_EXTERNAL_IP", "Ljava/lang/String;", "FRAGMENT_PORT_FORWARDING_MULTIPLE_PORTS_HELP", "FRAGMENT_PORT_FORWARDING_PROTOCOL", "", "SERVICE_NAME_MAX_LENGTH", "I", "TAG", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32744a;

        b(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32744a = portForwardingAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            TPTextField tPTextField;
            String str;
            f0.p(editable, "s");
            byte[] bytes = editable.toString().getBytes(kotlin.text.d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 32) {
                tPTextField = PortForwardingAddSheet.P3(this.f32744a).f35262h;
                str = this.f32744a.getString(c.e.mp_wl_port_forwarding_valid_service_name);
            } else {
                tPTextField = PortForwardingAddSheet.P3(this.f32744a).f35262h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32745a;

        c(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32745a = portForwardingAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            TPTextField tPTextField;
            String str;
            f0.p(editable, "s");
            if (this.f32745a.a4().g0(PortForwardingAddSheet.P3(this.f32745a).f35260f.getText())) {
                tPTextField = PortForwardingAddSheet.P3(this.f32745a).f35260f;
                s0 s0Var = s0.f92571a;
                str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
                f0.o(str, "format(locale, format, *args)");
            } else {
                tPTextField = PortForwardingAddSheet.P3(this.f32745a).f35260f;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32746a;

        d(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32746a = portForwardingAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f32746a.h4();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32747a;

        e(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32747a = portForwardingAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            String text = PortForwardingAddSheet.P3(this.f32747a).f35262h.getText();
            String text2 = PortForwardingAddSheet.P3(this.f32747a).f35260f.getText();
            String obj = PortForwardingAddSheet.P3(this.f32747a).f35265k.getContent().getText().toString();
            boolean z10 = true;
            if (!(text.length() == 0)) {
                byte[] bytes = text.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes, "this as java.lang.String).getBytes(charset)");
                if (bytes.length <= 32) {
                    if (text2.length() != 0) {
                        z10 = false;
                    }
                    if (!z10 && this.f32747a.a4().t(obj)) {
                        this.f32747a.W3();
                        return;
                    }
                }
            }
            this.f32747a.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$f", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "", "position", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32748a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.tplink.apps.feature.nat.portforwarding.adapter.e f32749b;

        f(PortForwardingAddSheet portForwardingAddSheet, com.tplink.apps.feature.nat.portforwarding.adapter.e eVar) {
            this.f32748a = portForwardingAddSheet;
            this.f32749b = eVar;
        }

        public void a(int i10) {
            this.f32748a.a4().m0(this.f32749b.i());
            this.f32748a.J4();
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$g", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$b;", "", "isClient", "isChanged", "", "ip", "mac", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements PortForwardingSelectInternalIpSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32750a;

        g(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32750a = portForwardingAddSheet;
        }

        public void a(boolean z10, boolean z11, @Nullable String str, @Nullable String str2) {
            if (z11) {
                this.f32750a.a4().n0(z10);
                PortForwardingAddSheet.P3(this.f32750a).f35265k.setContentText(str);
                this.f32750a.a4().q0(str2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$h", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$b;", "", "externalIp", "subnet", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements PortForwardingExternalIpSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32751a;

        h(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32751a = portForwardingAddSheet;
        }

        public void a(@Nullable String str, @Nullable String str2) {
            this.f32751a.a4().p0(str);
            this.f32751a.a4().w0(str2);
            String H = this.f32751a.a4().H();
            boolean z10 = false;
            if (H == null || H.length() == 0) {
                String Y = this.f32751a.a4().Y();
                if (Y == null || Y.length() == 0) {
                    z10 = true;
                }
                if (z10) {
                    PortForwardingAddSheet.P3(this.f32751a).f35264j.setContentText(c.k.common_optional);
                    return;
                }
            }
            PortForwardingAddSheet.P3(this.f32751a).f35264j.setContentText(this.f32751a.a4().H());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$i", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/g$a;", "Lc8/c;", "bean", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements g.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32752a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<c8.c> f32753b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.tplink.apps.feature.nat.portforwarding.adapter.g f32754c;

        i(PortForwardingAddSheet portForwardingAddSheet, ArrayList<c8.c> arrayList, com.tplink.apps.feature.nat.portforwarding.adapter.g gVar) {
            this.f32752a = portForwardingAddSheet;
            this.f32753b = arrayList;
            this.f32754c = gVar;
        }

        public void a(@NotNull c8.c cVar) {
            String str;
            EnumPortForwardingProtocol enumPortForwardingProtocol;
            boolean z10;
            f0.p(cVar, "bean");
            PortForwardingAddSheet.P3(this.f32752a).f35266l.setContentText(cVar.g());
            ArrayList<c8.c> arrayList = this.f32753b;
            int i10 = 0;
            for (T next : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                c8.c cVar2 = (c8.c) next;
                if (f0.g(cVar, cVar2)) {
                    str = null;
                    enumPortForwardingProtocol = null;
                    z10 = true;
                } else if (cVar2.h()) {
                    str = null;
                    enumPortForwardingProtocol = null;
                    z10 = false;
                } else {
                    i10 = i11;
                }
                arrayList.set(i10, c8.c.e(cVar2, str, enumPortForwardingProtocol, z10, 3, (Object) null));
                i10 = i11;
            }
            this.f32754c.h(CollectionsKt___CollectionsKt.Q5(this.f32753b));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet$j", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$b;", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "serviceType", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class j implements PortForwardingServiceSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingAddSheet f32755a;

        j(PortForwardingAddSheet portForwardingAddSheet) {
            this.f32755a = portForwardingAddSheet;
        }

        public void a(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType) {
            f0.p(enumPortForwardingServiceType, "serviceType");
            this.f32755a.a4().u0(enumPortForwardingServiceType);
            if (this.f32755a.a4().T() != EnumPortForwardingServiceType.CUSTOM) {
                TPTextField tPTextField = PortForwardingAddSheet.P3(this.f32755a).f35262h;
                String str = this.f32755a.a4().W().get(this.f32755a.a4().T());
                if (str == null) {
                    str = "";
                }
                tPTextField.setText(str);
                EditText editText = PortForwardingAddSheet.P3(this.f32755a).f35262h.getEditText();
                if (editText != null) {
                    editText.setSelection(PortForwardingAddSheet.P3(this.f32755a).f35262h.getText().length());
                }
                PortForwardingAddSheet.P3(this.f32755a).f35260f.setText(String.valueOf(this.f32755a.a4().U().get(this.f32755a.a4().T())));
                EditText editText2 = PortForwardingAddSheet.P3(this.f32755a).f35260f.getEditText();
                if (editText2 != null) {
                    editText2.setSelection(PortForwardingAddSheet.P3(this.f32755a).f35260f.getText().length());
                }
                PortForwardingAddSheet.P3(this.f32755a).f35261g.setText(String.valueOf(this.f32755a.a4().U().get(this.f32755a.a4().T())));
                EditText editText3 = PortForwardingAddSheet.P3(this.f32755a).f35261g.getEditText();
                if (editText3 != null) {
                    editText3.setSelection(PortForwardingAddSheet.P3(this.f32755a).f35261g.getText().length());
                }
                PortForwardingAddSheet.P3(this.f32755a).f35266l.setContentText(this.f32755a.a4().V().get(this.f32755a.a4().T()));
            }
            PortForwardingAddSheet.P3(this.f32755a).f35267m.setContentText(this.f32755a.a4().W().get(this.f32755a.a4().T()));
        }
    }

    /* access modifiers changed from: private */
    public static final void A4(PortForwardingDeviceAdapter portForwardingDeviceAdapter, List list, PortForwardingAddSheet portForwardingAddSheet, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingDeviceAdapter, "$adapter");
        f0.p(list, "$deviceList");
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        d0 a10 = d0.a(view);
        f0.o(a10, "bind(view)");
        portForwardingDeviceAdapter.m(new v(list, portForwardingAddSheet, portForwardingDeviceAdapter));
        a10.f35315b.setAdapter(portForwardingDeviceAdapter);
        portForwardingDeviceAdapter.h(CollectionsKt___CollectionsKt.Q5(list));
    }

    /* access modifiers changed from: private */
    public static final void B4(List list, PortForwardingAddSheet portForwardingAddSheet, PortForwardingDeviceAdapter portForwardingDeviceAdapter, View view) {
        com.tplink.apps.data.nat.portforwarding.model.a e10;
        String i10;
        c8.a d10;
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "showMacFragment$lambda$17$lambda$16", new Object[]{view}))) {
            f0.p(list, "$deviceList");
            f0.p(portForwardingAddSheet, "this$0");
            f0.p(portForwardingDeviceAdapter, "$adapter");
            Object tag = view.getTag();
            String str = null;
            c8.a aVar = tag instanceof c8.a ? (c8.a) tag : null;
            Iterable iterable = list;
            int i11 = 0;
            for (Object next : iterable) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                c8.a aVar2 = (c8.a) next;
                if (aVar2.f()) {
                    d10 = c8.a.d(aVar2, (com.tplink.apps.data.nat.portforwarding.model.a) null, false, 1, (Object) null);
                } else {
                    if (f0.g(aVar2.e(), aVar != null ? aVar.e() : null)) {
                        d10 = c8.a.d(aVar2, (com.tplink.apps.data.nat.portforwarding.model.a) null, true, 1, (Object) null);
                    } else {
                        i11 = i12;
                    }
                }
                list.set(i11, d10);
                i11 = i12;
            }
            if (aVar != null) {
                aVar.h(true);
            }
            TextView content = ((a0) portForwardingAddSheet.Y2()).f35265k.getContent();
            if (!(aVar == null || (e10 = aVar.e()) == null || (i10 = e10.i()) == null)) {
                str = u.k2(i10, ":", "-", false, 4, (Object) null);
            }
            content.setText(str);
            portForwardingDeviceAdapter.h(CollectionsKt___CollectionsKt.Q5(iterable));
        }
    }

    private final void C4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().F(b.p.ThemeOverlay_TPDesign_BottomSheetDialog).u(TPModalBottomSheet.ScreenType.HALF_SCREEN).h(false).A(c.f.mp_svg_nav_help).m(c.f.mp_svg_cross_circle).j(c.k.common_close).z(false).f(c.C0303c.mp_wl_sheet_port_forwarding_multiple_ports_help).g(new r(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, E3);
    }

    /* access modifiers changed from: private */
    public static final void D4(PortForwardingAddSheet portForwardingAddSheet, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        c0 a10 = c0.a(view);
        f0.o(a10, "bind(view)");
        a10.f35305b.setOnClickListener(new b0(portForwardingAddSheet));
    }

    /* access modifiers changed from: private */
    public static final void E4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "showMultiplePortsFragment$lambda$12$lambda$11", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            Fragment s02 = portForwardingAddSheet.getChildFragmentManager().s0(E3);
            if (s02 != null) {
                portForwardingAddSheet.getChildFragmentManager().u().B(s02).q();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void F4(Integer num) {
        String string;
        String str;
        if (num == null) {
            TPTopBar W0 = W0();
            if (W0 != null) {
                W0.setEndOptionLoadingIndicatorVisible(true);
                return;
            }
            return;
        }
        TPTopBar W02 = W0();
        if (W02 != null) {
            W02.setEndOptionLoadingIndicatorVisible(false);
        }
        int intValue = num.intValue();
        if (intValue == PortForwardingEditViewModel.ResultCode.SUCCESS.getErrorCode()) {
            dismiss();
            return;
        }
        if (intValue == PortForwardingEditViewModel.ResultCode.DUPLICATE_PORT.getErrorCode()) {
            string = getString(c.e.mp_wl_port_forwarding_address_detail_ip_address_occupied_tip);
            str = "getString(R.string.mp_wl…_ip_address_occupied_tip)";
        } else if (intValue == PortForwardingEditViewModel.ResultCode.MAX_PORT_LIMIT.getErrorCode()) {
            string = getString(c.e.mp_wl_port_forwarding_list_max_count_tip, Integer.valueOf(b4().B()));
            str = "getString(\n             …t()\n                    )";
        } else {
            string = getString(c.k.common_save_failed);
            str = "getString(com.tplink.app…tring.common_save_failed)";
        }
        f0.o(string, str);
        y4(string);
    }

    private final void G4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).G(c.e.mp_wl_port_forwarding_protocol).h(false).f(c.C0303c.mp_wl_sheet_port_forwarding_select_protocol).g(new m(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, f32741w3);
    }

    /* access modifiers changed from: private */
    public static final void H4(PortForwardingAddSheet portForwardingAddSheet, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        e0 a10 = e0.a(view);
        f0.o(a10, "bind(\n                    view\n                )");
        ArrayList arrayList = new ArrayList();
        String string = portForwardingAddSheet.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
        f0.o(string, "getString(R.string.mp_wl…ing_protocol_tcp_and_udp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol = EnumPortForwardingProtocol.ALL;
        boolean z10 = true;
        arrayList.add(new c8.c(string, enumPortForwardingProtocol, portForwardingAddSheet.a4().S().get(((a0) portForwardingAddSheet.Y2()).f35266l.getContent().getText().toString()) == enumPortForwardingProtocol));
        String string2 = portForwardingAddSheet.getString(c.e.mp_wl_port_forwarding_protocol_tcp);
        f0.o(string2, "getString(R.string.mp_wl…_forwarding_protocol_tcp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol2 = EnumPortForwardingProtocol.TCP;
        arrayList.add(new c8.c(string2, enumPortForwardingProtocol2, portForwardingAddSheet.a4().S().get(((a0) portForwardingAddSheet.Y2()).f35266l.getContent().getText().toString()) == enumPortForwardingProtocol2));
        String string3 = portForwardingAddSheet.getString(c.e.mp_wl_port_forwarding_protocol_udp);
        f0.o(string3, "getString(R.string.mp_wl…_forwarding_protocol_udp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol3 = EnumPortForwardingProtocol.UDP;
        if (portForwardingAddSheet.a4().S().get(((a0) portForwardingAddSheet.Y2()).f35266l.getContent().getText().toString()) != enumPortForwardingProtocol3) {
            z10 = false;
        }
        arrayList.add(new c8.c(string3, enumPortForwardingProtocol3, z10));
        com.tplink.apps.feature.nat.portforwarding.adapter.g gVar = new com.tplink.apps.feature.nat.portforwarding.adapter.g();
        gVar.h(CollectionsKt___CollectionsKt.Q5(arrayList));
        gVar.n(new i(portForwardingAddSheet, arrayList, gVar));
        a10.f35320b.setAdapter(gVar);
    }

    private final void I4() {
        PortForwardingServiceSheet a10 = PortForwardingServiceSheet.f32789w3.a(a4().T());
        a10.D3(new j(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, PortForwardingServiceSheet.class.getName());
    }

    /* access modifiers changed from: private */
    public final void J4() {
        if (f0.g(a4().z(), AddressType.IP_ADDRESS.getAddressType())) {
            K4();
        } else if (f0.g(a4().z(), AddressType.MAC_ADDRESS.getAddressType())) {
            L4();
        }
    }

    private final void K4() {
        if (a4().M() == null) {
            PortForwardingEditViewModel a42 = a4();
            int i10 = c.k.advanced_mac_clone_client_please_select;
            a42.s0(getString(i10));
            a4().r0(getString(i10));
        }
        if (a4().M() == null) {
            a4().s0(getString(c.k.advanced_mac_clone_client_please_select));
        }
        String obj = ((a0) Y2()).f35263i.getContent().getText().toString();
        int i11 = c.e.mp_wl_port_forwarding_ip_address;
        if (!f0.g(obj, getString(i11))) {
            ((a0) Y2()).f35263i.setContentText(i11);
            ((a0) Y2()).f35265k.setTitleText(c.e.mp_wl_port_forwarding_internal_ip);
            boolean z10 = true;
            if ((((a0) Y2()).f35265k.getContent().getText().toString().length() > 0) && vd.b.o(((a0) Y2()).f35265k.getContent().getText().toString()) && vd.b.n(((a0) Y2()).f35265k.getContent().getText().toString())) {
                a4().s0(((a0) Y2()).f35265k.getContent().getText().toString());
            }
            String L = a4().L();
            if (!(L == null || L.length() == 0)) {
                z10 = false;
            }
            if (!z10) {
                ((a0) Y2()).f35265k.getContent().setText(a4().L());
            }
        }
    }

    private final void L4() {
        String obj = ((a0) Y2()).f35263i.getContent().getText().toString();
        int i10 = c.e.mp_wl_port_forwarding_mac_address;
        if (!f0.g(obj, getString(i10))) {
            ((a0) Y2()).f35263i.setContentText(i10);
            ((a0) Y2()).f35265k.setTitleText(c.e.mp_wl_port_forwarding_internal_mac);
            boolean z10 = true;
            if ((((a0) Y2()).f35265k.getContent().getText().toString().length() > 0) && a4().v(((a0) Y2()).f35265k.getContent().getText().toString())) {
                a4().r0(((a0) Y2()).f35265k.getContent().getText().toString());
            }
            String M = a4().M();
            if (!(M == null || M.length() == 0)) {
                z10 = false;
            }
            if (!z10) {
                ((a0) Y2()).f35265k.getContent().setText(a4().M());
            }
        }
    }

    public static final /* synthetic */ a0 P3(PortForwardingAddSheet portForwardingAddSheet) {
        return (a0) portForwardingAddSheet.Y2();
    }

    private final void U3() {
        a4().p(PortForwardingEditViewModel.E(a4(), ((a0) Y2()).f35262h.getText(), ((a0) Y2()).f35260f.getText(), ((a0) Y2()).f35265k.getContent().getText().toString(), ((a0) Y2()).f35261g.getText(), ((a0) Y2()).f35266l.getContent().getText().toString(), (String) null, (Boolean) null, 96, (Object) null));
    }

    /* access modifiers changed from: private */
    public final void W3() {
        Boolean bool;
        if (!TextUtils.isEmpty(((a0) Y2()).f35262h.getText())) {
            byte[] bytes = ((a0) Y2()).f35262h.getText().getBytes(kotlin.text.d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length <= 32 && !TextUtils.isEmpty(((a0) Y2()).f35265k.getContent().getText()) && !TextUtils.isEmpty(((a0) Y2()).f35260f.getText())) {
                boolean z10 = true;
                if (!(((a0) Y2()).f35260f.getText().length() > 0) || !a4().g0(((a0) Y2()).f35260f.getText())) {
                    if (((a0) Y2()).f35261g.getText().length() <= 0) {
                        z10 = false;
                    }
                    if ((!z10 || !a4().d0(((a0) Y2()).f35261g.getText())) && ((!f0.g(a4().z(), AddressType.IP_ADDRESS.getAddressType()) || a4().v(((a0) Y2()).f35265k.getContent().getText().toString())) && (!f0.g(a4().z(), AddressType.MAC_ADDRESS.getAddressType()) || (vd.b.o(((a0) Y2()).f35265k.getContent().getText().toString()) && vd.b.n(((a0) Y2()).f35265k.getContent().getText().toString()))))) {
                        bool = Boolean.TRUE;
                        h2(bool);
                    }
                }
            }
        }
        bool = Boolean.FALSE;
        h2(bool);
    }

    /* access modifiers changed from: private */
    public static final void X3(PortForwardingAddSheet portForwardingAddSheet, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(tPModalBottomSheet, "it");
        if (portForwardingAddSheet.g4()) {
            portForwardingAddSheet.v4();
        } else {
            portForwardingAddSheet.dismiss();
        }
    }

    private final void Y3() {
        a4().Q().j(this, new s(new PortForwardingAddSheet$doSubscribeViewMode$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void Z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final PortForwardingEditViewModel a4() {
        return (PortForwardingEditViewModel) this.f32742x2.getValue();
    }

    private final PortForwardingViewModel b4() {
        return (PortForwardingViewModel) this.f32743y2.getValue();
    }

    private final void c4() {
        if (f0.g(((a0) Y2()).f35265k.getTitle().getText(), getString(c.e.mp_wl_port_forwarding_internal_mac))) {
            z4();
        } else {
            u4();
        }
    }

    private final void d4() {
        TPTwoLineItemView tPTwoLineItemView = ((a0) Y2()).f35263i;
        f0.o(tPTwoLineItemView, "viewBinding.tlAddressType");
        ArrayList<String> r10 = b4().r();
        int i10 = 0;
        boolean z10 = true;
        if ((r10 != null ? r10.size() : 0) <= 1) {
            z10 = false;
        }
        if (!z10) {
            i10 = 8;
        }
        tPTwoLineItemView.setVisibility(i10);
        ((a0) Y2()).f35263i.setOnClickListener(new t(this));
        J4();
    }

    /* access modifiers changed from: private */
    public static final void e4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "initAddressTypeView$lambda$8", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.r4();
        }
    }

    private final void f4() {
        PortForwardingEditViewModel a42 = a4();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        a42.b0(requireContext);
        d4();
        i4();
        n4();
        p4(getString(c.e.mp_wl_port_forwarding_multiple_ports_tips) + "  ");
    }

    private final boolean g4() {
        return !TextUtils.isEmpty(((a0) Y2()).f35262h.getText()) || (f0.g(a4().z(), AddressType.IP_ADDRESS.getAddressType()) && a4().v(((a0) Y2()).f35265k.getContent().getText().toString())) || ((f0.g(a4().z(), AddressType.MAC_ADDRESS.getAddressType()) && vd.b.o(((a0) Y2()).f35265k.getContent().getText().toString())) || !TextUtils.isEmpty(((a0) Y2()).f35260f.getText()) || !TextUtils.isEmpty(((a0) Y2()).f35261g.getText()) || a4().S().get(((a0) Y2()).f35266l.getContent().getText().toString()) != EnumPortForwardingProtocol.TCP || !f0.g(((a0) Y2()).f35267m.getContent().getText(), getString(c.e.mp_wl_port_forwarding_custom)));
    }

    /* access modifiers changed from: private */
    public final void h4() {
        String str;
        TPTextField tPTextField;
        String text = ((a0) Y2()).f35261g.getText();
        if (!(text.length() > 0) || !a4().d0(text)) {
            tPTextField = ((a0) Y2()).f35261g;
            str = null;
        } else {
            tPTextField = ((a0) Y2()).f35261g;
            s0 s0Var = s0.f92571a;
            str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
            f0.o(str, "format(locale, format, *args)");
        }
        tPTextField.setError((CharSequence) str);
    }

    private final void i4() {
        ((a0) Y2()).f35267m.setOnClickListener(new x(this));
        ((a0) Y2()).f35265k.setOnClickListener(new y(this));
        ((a0) Y2()).f35266l.setOnClickListener(new z(this));
        ((a0) Y2()).f35264j.setOnClickListener(new a0(this));
    }

    /* access modifiers changed from: private */
    public static final void j4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "setItemClickListener$lambda$4", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.I4();
        }
    }

    /* access modifiers changed from: private */
    public static final void k4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "setItemClickListener$lambda$5", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.c4();
        }
    }

    /* access modifiers changed from: private */
    public static final void l4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "setItemClickListener$lambda$6", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.G4();
        }
    }

    /* access modifiers changed from: private */
    public static final void m4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "setItemClickListener$lambda$7", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.x4();
        }
    }

    private final void n4() {
        e eVar = new e(this);
        ((a0) Y2()).f35262h.addTextChangedListener(eVar);
        ((a0) Y2()).f35260f.addTextChangedListener(eVar);
        ((a0) Y2()).f35265k.getContent().addTextChangedListener(eVar);
        ((a0) Y2()).f35261g.addTextChangedListener(eVar);
        ((a0) Y2()).f35262h.addTextChangedListener(new b(this));
        ((a0) Y2()).f35260f.addTextChangedListener(new c(this));
        if (((a0) Y2()).f35260f.getEditText() != null) {
            EditText editText = ((a0) Y2()).f35260f.getEditText();
            if (editText != null) {
                editText.setImeOptions(6);
            }
            EditText editText2 = ((a0) Y2()).f35260f.getEditText();
            if (editText2 != null) {
                editText2.setImeActionLabel(getString(c.k.common_save), 6);
            }
            EditText editText3 = ((a0) Y2()).f35260f.getEditText();
            if (editText3 != null) {
                editText3.setOnEditorActionListener(new u(this));
            }
        }
        ((a0) Y2()).f35261g.addTextChangedListener(new d(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r1.isEnabled() == true) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean o4(com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet r0, android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
        /*
            java.lang.String r1 = "this$0"
            kotlin.jvm.internal.f0.p(r0, r1)
            r1 = 6
            r3 = 0
            if (r1 != r2) goto L_0x0029
            com.tplink.design.topbar.TPTopBar r1 = r0.W0()
            if (r1 == 0) goto L_0x0029
            com.tplink.design.topbar.TPTopBar r1 = r0.W0()
            if (r1 == 0) goto L_0x0023
            com.google.android.material.button.MaterialButton r1 = r1.getEndOptionView()
            if (r1 == 0) goto L_0x0023
            boolean r1 = r1.isEnabled()
            r2 = 1
            if (r1 != r2) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            if (r2 == 0) goto L_0x0029
            r0.U3()
        L_0x0029:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet.o4(com.tplink.apps.feature.nat.portforwarding.view.PortForwardingAddSheet, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    private final void p4(String str) {
        String string = getString(c.k.common_help);
        f0.o(string, "getString(com.tplink.app…ign.R.string.common_help)");
        String str2 = str + ' ' + string;
        SpannableString spannableString = new SpannableString(str2);
        Drawable b10 = e.a.b(requireContext(), c.f.mp_svg_nav_help);
        if (b10 != null) {
            Context requireContext = requireContext();
            Resources resources = getResources();
            int i10 = b.f.tpds_all_dp_16;
            spannableString.setSpan(new a.e(requireContext, androidx.core.graphics.drawable.e.b(b10, (int) resources.getDimension(i10), (int) getResources().getDimension(i10), (Bitmap.Config) null, 4, (Object) null)), str.length() - 1, str2.length(), 33);
        }
        ((a0) Y2()).f35268n.setText(spannableString);
        ((a0) Y2()).f35268n.setOnClickListener(new n(this));
        TextView textView = ((a0) Y2()).f35268n;
        f0.o(textView, "viewBinding.tvMultiplePortsTip");
        com.tplink.design.util.accessibility.g.g(textView).r(new PortForwardingAddSheet$setTitleSpannableString$3(this)).g();
    }

    /* access modifiers changed from: private */
    public static final void q4(PortForwardingAddSheet portForwardingAddSheet, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingAddSheet", "setTitleSpannableString$lambda$2", new Object[]{view}))) {
            f0.p(portForwardingAddSheet, "this$0");
            portForwardingAddSheet.C4();
        }
    }

    private final void r4() {
        ArrayList<String> r10 = b4().r();
        if (r10 == null) {
            r10 = new ArrayList<>();
        }
        com.tplink.apps.feature.nat.portforwarding.adapter.e eVar = new com.tplink.apps.feature.nat.portforwarding.adapter.e(r10, a4().z());
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(c.e.mp_wl_port_forwarding_address_type).h(false).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).t(new o(this, eVar)).f(c.C0303c.mp_wl_sheet_port_forwarding_recycler_view).e(false).g(new p(eVar, this));
        FragmentManager B0 = requireActivity().B0();
        f0.o(B0, "requireActivity().supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void s4(PortForwardingAddSheet portForwardingAddSheet, com.tplink.apps.feature.nat.portforwarding.adapter.e eVar, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(eVar, "$adapter");
        f0.p(tPModalBottomSheet, "sheet");
        portForwardingAddSheet.a4().m0(eVar.i());
        portForwardingAddSheet.J4();
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void t4(com.tplink.apps.feature.nat.portforwarding.adapter.e eVar, PortForwardingAddSheet portForwardingAddSheet, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(eVar, "$adapter");
        f0.p(portForwardingAddSheet, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        d0 a10 = d0.a(view);
        f0.o(a10, "bind(view)");
        eVar.m(new f(portForwardingAddSheet, eVar));
        a10.f35315b.setAdapter(eVar);
    }

    private final void u4() {
        PortForwardingSelectInternalIpSheet a10 = PortForwardingSelectInternalIpSheet.E4.a(a4().c0(), true, f0.g(((a0) Y2()).f35265k.getContent().getText().toString(), getString(c.e.mp_wl_port_forwarding_select_from_device)) ? getString(c.e.mp_wl_port_forwarding_select_from_clients) : ((a0) Y2()).f35265k.getContent().getText().toString(), a4().I());
        a10.T3(new g(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, PortForwardingSelectInternalIpSheet.class.getName());
    }

    private final void v4() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.e.mp_wl_dmz_keep_editing, (DialogInterface.OnClickListener) null).r(c.e.mp_wl_dmz_discard, new q(this)).m(c.e.mp_wl_dmz_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void w4(PortForwardingAddSheet portForwardingAddSheet, DialogInterface dialogInterface, int i10) {
        f0.p(portForwardingAddSheet, "this$0");
        portForwardingAddSheet.dismiss();
    }

    private final void x4() {
        PortForwardingExternalIpSheet a10 = PortForwardingExternalIpSheet.E3.a(a4().H(), a4().Y());
        a10.O3(new h(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, M3);
    }

    private final void y4(String str) {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        f0.m(window);
        View decorView = window.getDecorView();
        f0.o(decorView, "dialog?.window!!.decorView");
        companion.b(decorView, str, PortForwardingAddSheet$showFailedToast$1.f32756a);
    }

    private final void z4() {
        List T5 = CollectionsKt___CollectionsKt.T5(a4().N(((a0) Y2()).f35265k.getContent().getText().toString()));
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(c.e.mp_wl_port_forwarding_select_device).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).f(c.C0303c.mp_wl_sheet_port_forwarding_recycler_view).h(false).e(false).g(new c0(new PortForwardingDeviceAdapter(Boolean.TRUE), T5, this));
        FragmentManager B0 = requireActivity().B0();
        f0.o(B0, "requireActivity().supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.e.mp_wl_port_forwarding_add_rule_title));
        o2(Integer.valueOf(c.k.common_save));
        h2(Boolean.FALSE);
        b2(new w(this));
        V1(this);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_port_forwarding_add));
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V3 */
    public a0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        a0 a10 = a0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        U3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        f4();
        Y3();
    }
}
