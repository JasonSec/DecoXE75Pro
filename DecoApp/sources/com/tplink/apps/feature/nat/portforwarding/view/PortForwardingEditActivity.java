package com.tplink.apps.feature.nat.portforwarding.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.data.nat.portforwarding.model.AddressType;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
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
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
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
import y7.c0;
import y7.d0;
import y7.e0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\u0019\u0010\u001d\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0003H\u0002J\b\u0010 \u001a\u00020\u0003H\u0002J\b\u0010!\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\b\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\"H\u0002J\u0012\u0010+\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010)H\u0014J\u0012\u0010,\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010)H\u0014J\u0012\u0010/\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016J\b\u00103\u001a\u00020\u000eH\u0014R\u0018\u00106\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/g;", "Lkotlin/d1;", "U2", "X2", "O2", "W2", "V2", "g3", "I2", "J2", "S2", "a3", "", "N2", "M2", "Y2", "k3", "R2", "s3", "n3", "z3", "q3", "B3", "v3", "o3", "", "errCode", "y3", "(Ljava/lang/Integer;)V", "C3", "D3", "E3", "", "res", "r3", "Z2", "L2", "targetStr", "i3", "Landroid/os/Bundle;", "savedInstanceState", "K2", "e2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "O1", "S", "Landroid/view/MenuItem;", "menuDoneItem", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "W", "Lkotlin/p;", "Q2", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "editViewModel", "<init>", "()V", "X", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingEditActivity extends Hilt_PortForwardingEditActivity<y7.g> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    private static final String Y = "FragmentPortForwardingMultiplePortHelp";
    @NotNull
    private static final String Z = "FragmentPortForwardingExternalIp";
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private static final String f32760b1 = "FragmentPortForwardingService";
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private static final String f32761i1 = "FragmentPortForwardingProtocol";

    /* renamed from: v1  reason: collision with root package name */
    private static sb.c f32762v1;
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(PortForwardingEditViewModel.class), new PortForwardingEditActivity$special$$inlined$viewModels$default$2(this), new PortForwardingEditActivity$special$$inlined$viewModels$default$1(this), new PortForwardingEditActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$a;", "", "", "FRAGMENT_PORT_FORWARDING_EXTERNAL_IP", "Ljava/lang/String;", "FRAGMENT_PORT_FORWARDING_MULTIPLE_PORTS_HELP", "FRAGMENT_PORT_FORWARDING_PROTOCOL", "FRAGMENT_PORT_FORWARDING_SERVICE", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32763a;

        b(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32763a = portForwardingEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            String text = PortForwardingEditActivity.E2(this.f32763a).f35354o.getText();
            String text2 = PortForwardingEditActivity.E2(this.f32763a).f35352m.getText();
            String obj = PortForwardingEditActivity.E2(this.f32763a).f35357r.getContent().getText().toString();
            boolean z10 = true;
            if (!(text.length() == 0)) {
                byte[] bytes = text.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes, "this as java.lang.String).getBytes(charset)");
                if (bytes.length <= 32) {
                    if (text2.length() != 0) {
                        z10 = false;
                    }
                    if (!z10 && this.f32763a.Q2().t(obj)) {
                        this.f32763a.L2();
                        return;
                    }
                }
            }
            MenuItem D2 = this.f32763a.S;
            if (D2 != null) {
                D2.setEnabled(false);
            }
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32764a;

        c(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32764a = portForwardingEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            PortForwardingEditViewModel C2 = this.f32764a.Q2();
            String text = PortForwardingEditActivity.E2(this.f32764a).f35352m.getText();
            if (text == null) {
                text = "";
            }
            if (C2.g0(text)) {
                TPTextField tPTextField = PortForwardingEditActivity.E2(this.f32764a).f35352m;
                s0 s0Var = s0.f92571a;
                String format = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
                f0.o(format, "format(locale, format, *args)");
                tPTextField.setError((CharSequence) format);
                this.f32764a.Z2();
                return;
            }
            this.f32764a.Z2();
            PortForwardingEditActivity.E2(this.f32764a).f35352m.setError((CharSequence) null);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32765a;

        d(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32765a = portForwardingEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f32765a.Z2();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32766a;

        e(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32766a = portForwardingEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            TPTextField tPTextField;
            String str;
            f0.p(editable, "s");
            byte[] bytes = editable.toString().getBytes(kotlin.text.d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 32) {
                tPTextField = PortForwardingEditActivity.E2(this.f32766a).f35354o;
                str = this.f32766a.getString(c.e.mp_wl_port_forwarding_valid_service_name);
            } else {
                tPTextField = PortForwardingEditActivity.E2(this.f32766a).f35354o;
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

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$f", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32767a;

        f(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32767a = portForwardingEditActivity;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                PortForwardingEditActivity.E2(this.f32767a).f35350k.getActionSwitch().setChecked(z10);
                this.f32767a.L2();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$g", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "", "position", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32768a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.tplink.apps.feature.nat.portforwarding.adapter.e f32769b;

        g(PortForwardingEditActivity portForwardingEditActivity, com.tplink.apps.feature.nat.portforwarding.adapter.e eVar) {
            this.f32768a = portForwardingEditActivity;
            this.f32769b = eVar;
        }

        public void a(int i10) {
            this.f32768a.Q2().m0(this.f32769b.i());
            this.f32768a.C3();
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$h", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingSelectInternalIpSheet$b;", "", "isClient", "isChanged", "", "ip", "mac", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements PortForwardingSelectInternalIpSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32770a;

        h(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32770a = portForwardingEditActivity;
        }

        public void a(boolean z10, boolean z11, @Nullable String str, @Nullable String str2) {
            if (z11) {
                this.f32770a.Q2().n0(z10);
                PortForwardingEditActivity.E2(this.f32770a).f35357r.setContentText(str);
                this.f32770a.Q2().q0(str2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$i", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingExternalIpSheet$b;", "", "externalIp", "subnet", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements PortForwardingExternalIpSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32771a;

        i(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32771a = portForwardingEditActivity;
        }

        public void a(@Nullable String str, @Nullable String str2) {
            this.f32771a.Q2().p0(str);
            this.f32771a.Q2().w0(str2);
            String H = this.f32771a.Q2().H();
            boolean z10 = false;
            if (H == null || H.length() == 0) {
                String Y = this.f32771a.Q2().Y();
                if (Y == null || Y.length() == 0) {
                    z10 = true;
                }
                if (z10) {
                    PortForwardingEditActivity.E2(this.f32771a).f35356q.setContentText(c.k.common_optional);
                    return;
                }
            }
            PortForwardingEditActivity.E2(this.f32771a).f35356q.setContentText(this.f32771a.Q2().H());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$j", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/g$a;", "Lc8/c;", "bean", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class j implements g.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32772a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<c8.c> f32773b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.tplink.apps.feature.nat.portforwarding.adapter.g f32774c;

        j(PortForwardingEditActivity portForwardingEditActivity, ArrayList<c8.c> arrayList, com.tplink.apps.feature.nat.portforwarding.adapter.g gVar) {
            this.f32772a = portForwardingEditActivity;
            this.f32773b = arrayList;
            this.f32774c = gVar;
        }

        public void a(@NotNull c8.c cVar) {
            String str;
            EnumPortForwardingProtocol enumPortForwardingProtocol;
            boolean z10;
            f0.p(cVar, "bean");
            PortForwardingEditActivity.E2(this.f32772a).f35358s.setContentText(cVar.g());
            ArrayList<c8.c> arrayList = this.f32773b;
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
            this.f32774c.h(CollectionsKt___CollectionsKt.Q5(this.f32773b));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity$k", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$b;", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "serviceType", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class k implements PortForwardingServiceSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortForwardingEditActivity f32775a;

        k(PortForwardingEditActivity portForwardingEditActivity) {
            this.f32775a = portForwardingEditActivity;
        }

        public void a(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType) {
            f0.p(enumPortForwardingServiceType, "serviceType");
            this.f32775a.Q2().u0(enumPortForwardingServiceType);
            if (this.f32775a.Q2().T() != EnumPortForwardingServiceType.CUSTOM) {
                TPTextField tPTextField = PortForwardingEditActivity.E2(this.f32775a).f35354o;
                String str = this.f32775a.Q2().W().get(this.f32775a.Q2().T());
                if (str == null) {
                    str = "";
                }
                tPTextField.setText(str);
                EditText editText = PortForwardingEditActivity.E2(this.f32775a).f35354o.getEditText();
                if (editText != null) {
                    editText.setSelection(PortForwardingEditActivity.E2(this.f32775a).f35354o.getText().length());
                }
                PortForwardingEditActivity.E2(this.f32775a).f35352m.setText(String.valueOf(this.f32775a.Q2().U().get(this.f32775a.Q2().T())));
                EditText editText2 = PortForwardingEditActivity.E2(this.f32775a).f35352m.getEditText();
                if (editText2 != null) {
                    editText2.setSelection(PortForwardingEditActivity.E2(this.f32775a).f35352m.getText().length());
                }
                PortForwardingEditActivity.E2(this.f32775a).f35353n.setText(String.valueOf(this.f32775a.Q2().U().get(this.f32775a.Q2().T())));
                EditText editText3 = PortForwardingEditActivity.E2(this.f32775a).f35353n.getEditText();
                if (editText3 != null) {
                    editText3.setSelection(PortForwardingEditActivity.E2(this.f32775a).f35353n.getText().length());
                }
                PortForwardingEditActivity.E2(this.f32775a).f35358s.setContentText(this.f32775a.Q2().V().get(this.f32775a.Q2().T()));
            }
            PortForwardingEditActivity.E2(this.f32775a).f35359t.setContentText(this.f32775a.Q2().W().get(this.f32775a.Q2().T()));
        }
    }

    /* access modifiers changed from: private */
    public static final void A3(PortForwardingEditActivity portForwardingEditActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingEditActivity, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        e0 a10 = e0.a(view);
        f0.o(a10, "bind(\n                    view\n                )");
        ArrayList arrayList = new ArrayList();
        String string = portForwardingEditActivity.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
        f0.o(string, "getString(R.string.mp_wl…ing_protocol_tcp_and_udp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol = EnumPortForwardingProtocol.ALL;
        boolean z10 = true;
        arrayList.add(new c8.c(string, enumPortForwardingProtocol, portForwardingEditActivity.Q2().S().get(((y7.g) portForwardingEditActivity.J1()).f35358s.getContent().getText().toString()) == enumPortForwardingProtocol));
        String string2 = portForwardingEditActivity.getString(c.e.mp_wl_port_forwarding_protocol_tcp);
        f0.o(string2, "getString(R.string.mp_wl…_forwarding_protocol_tcp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol2 = EnumPortForwardingProtocol.TCP;
        arrayList.add(new c8.c(string2, enumPortForwardingProtocol2, portForwardingEditActivity.Q2().S().get(((y7.g) portForwardingEditActivity.J1()).f35358s.getContent().getText().toString()) == enumPortForwardingProtocol2));
        String string3 = portForwardingEditActivity.getString(c.e.mp_wl_port_forwarding_protocol_udp);
        f0.o(string3, "getString(R.string.mp_wl…_forwarding_protocol_udp)");
        EnumPortForwardingProtocol enumPortForwardingProtocol3 = EnumPortForwardingProtocol.UDP;
        if (portForwardingEditActivity.Q2().S().get(((y7.g) portForwardingEditActivity.J1()).f35358s.getContent().getText().toString()) != enumPortForwardingProtocol3) {
            z10 = false;
        }
        arrayList.add(new c8.c(string3, enumPortForwardingProtocol3, z10));
        com.tplink.apps.feature.nat.portforwarding.adapter.g gVar = new com.tplink.apps.feature.nat.portforwarding.adapter.g();
        gVar.h(CollectionsKt___CollectionsKt.Q5(arrayList));
        gVar.n(new j(portForwardingEditActivity, arrayList, gVar));
        a10.f35320b.setAdapter(gVar);
    }

    private final void B3() {
        PortForwardingServiceSheet a10 = PortForwardingServiceSheet.f32789w3.a(Q2().T());
        a10.D3(new k(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, PortForwardingServiceSheet.class.getName());
    }

    /* access modifiers changed from: private */
    public final void C3() {
        if (f0.g(Q2().z(), AddressType.IP_ADDRESS.getAddressType())) {
            D3();
        } else if (f0.g(Q2().z(), AddressType.MAC_ADDRESS.getAddressType())) {
            E3();
        }
    }

    private final void D3() {
        if (Q2().M() == null) {
            PortForwardingEditViewModel Q2 = Q2();
            int i10 = c.k.advanced_mac_clone_client_please_select;
            Q2.s0(getString(i10));
            Q2().r0(getString(i10));
        }
        String obj = ((y7.g) J1()).f35355p.getContent().getText().toString();
        int i11 = c.e.mp_wl_port_forwarding_ip_address;
        if (!f0.g(obj, getString(i11))) {
            ((y7.g) J1()).f35355p.setContentText(i11);
            ((y7.g) J1()).f35357r.setTitleText(c.e.mp_wl_port_forwarding_internal_ip);
            boolean z10 = true;
            if ((((y7.g) J1()).f35357r.getContent().getText().toString().length() > 0) && vd.b.o(((y7.g) J1()).f35357r.getContent().getText().toString()) && vd.b.n(((y7.g) J1()).f35357r.getContent().getText().toString())) {
                Q2().s0(((y7.g) J1()).f35357r.getContent().getText().toString());
            }
            String L = Q2().L();
            if (!(L == null || L.length() == 0)) {
                z10 = false;
            }
            if (!z10) {
                ((y7.g) J1()).f35357r.getContent().setText(Q2().L());
            }
        }
    }

    public static final /* synthetic */ y7.g E2(PortForwardingEditActivity portForwardingEditActivity) {
        return (y7.g) portForwardingEditActivity.J1();
    }

    private final void E3() {
        String obj = ((y7.g) J1()).f35355p.getContent().getText().toString();
        int i10 = c.e.mp_wl_port_forwarding_mac_address;
        if (!f0.g(obj, getString(i10))) {
            ((y7.g) J1()).f35355p.setContentText(i10);
            ((y7.g) J1()).f35357r.setTitleText(c.e.mp_wl_port_forwarding_internal_mac);
            boolean z10 = true;
            if ((((y7.g) J1()).f35357r.getContent().getText().toString().length() > 0) && Q2().v(((y7.g) J1()).f35357r.getContent().getText().toString())) {
                Q2().r0(((y7.g) J1()).f35357r.getContent().getText().toString());
            }
            String M = Q2().M();
            if (!(M == null || M.length() == 0)) {
                z10 = false;
            }
            if (!z10) {
                ((y7.g) J1()).f35357r.getContent().setText(Q2().M());
            }
        }
    }

    private final void I2() {
        b bVar = new b(this);
        ((y7.g) J1()).f35352m.addTextChangedListener(bVar);
        ((y7.g) J1()).f35357r.getContent().addTextChangedListener(bVar);
        ((y7.g) J1()).f35353n.addTextChangedListener(bVar);
        ((y7.g) J1()).f35358s.getContent().addTextChangedListener(bVar);
        ((y7.g) J1()).f35356q.getContent().addTextChangedListener(bVar);
    }

    private final void J2() {
        ((y7.g) J1()).f35352m.addTextChangedListener(new c(this));
        ((y7.g) J1()).f35353n.addTextChangedListener(new d(this));
    }

    /* access modifiers changed from: private */
    public final void L2() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(N2() && M2());
        }
    }

    private final boolean M2() {
        PortForwardingEditViewModel Q2 = Q2();
        String text = ((y7.g) J1()).f35354o.getText();
        String text2 = ((y7.g) J1()).f35352m.getText();
        String obj = ((y7.g) J1()).f35357r.getContent().getText().toString();
        String text3 = ((y7.g) J1()).f35353n.getText();
        String obj2 = ((y7.g) J1()).f35358s.getContent().getText().toString();
        PortForwardingInfo O = Q2().O();
        return Q2.w(text, text2, obj, text3, obj2, O != null ? O.getPortForwardingId() : null, Boolean.valueOf(((y7.g) J1()).f35350k.getActionSwitch().isChecked()));
    }

    private final boolean N2() {
        return Q2().y(((y7.g) J1()).f35354o.getText(), ((y7.g) J1()).f35352m.getText(), ((y7.g) J1()).f35353n.getText(), ((y7.g) J1()).f35357r.getContent().getText().toString());
    }

    private final void O2() {
        Q2().Q().j(this, new s0(new PortForwardingEditActivity$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void P2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final PortForwardingEditViewModel Q2() {
        return (PortForwardingEditViewModel) this.W.getValue();
    }

    private final void R2() {
        if (f0.g(((y7.g) J1()).f35357r.getTitle().getText(), getString(c.e.mp_wl_port_forwarding_internal_mac))) {
            s3();
        } else {
            n3();
        }
    }

    private final void S2() {
        TPTwoLineItemView tPTwoLineItemView = ((y7.g) J1()).f35355p;
        f0.o(tPTwoLineItemView, "viewBinding.tlAddressType");
        ArrayList<String> A = Q2().A();
        int i10 = 0;
        boolean z10 = true;
        if ((A != null ? A.size() : 0) <= 1) {
            z10 = false;
        }
        if (!z10) {
            i10 = 8;
        }
        tPTwoLineItemView.setVisibility(i10);
        if (!Q2().h0()) {
            ((y7.g) J1()).f35355p.setOnClickListener(new q0(this));
        }
        C3();
    }

    /* access modifiers changed from: private */
    public static final void T2(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "initAddressTypeView$lambda$6", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.k3();
        }
    }

    private final void U2() {
        PortForwardingEditViewModel Q2 = Q2();
        Serializable serializableExtra = getIntent().getSerializableExtra("port_item");
        Q2.t0(serializableExtra instanceof PortForwardingInfo ? (PortForwardingInfo) serializableExtra : null);
        Q2().b0(this);
    }

    private final void V2() {
        EnumPortForwardingServiceType enumPortForwardingServiceType;
        EnumPortForwardingProtocol protocol;
        String internalPort;
        String externalPort;
        String serviceName;
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        PortForwardingEditViewModel Q2 = Q2();
        PortForwardingInfo O = Q2().O();
        if (O == null || (enumPortForwardingServiceType = O.getServiceType()) == null) {
            enumPortForwardingServiceType = EnumPortForwardingServiceType.CUSTOM;
        }
        Q2.u0(enumPortForwardingServiceType);
        TPTwoLineItemView tPTwoLineItemView2 = ((y7.g) J1()).f35359t;
        LinkedHashMap<EnumPortForwardingServiceType, String> W2 = Q2().W();
        PortForwardingInfo O2 = Q2().O();
        String str = null;
        String str2 = W2.get(O2 != null ? O2.getServiceType() : null);
        if (str2 == null) {
            str2 = getString(c.e.mp_wl_port_forwarding_custom);
            f0.o(str2, "getString(R.string.mp_wl_port_forwarding_custom)");
        }
        tPTwoLineItemView2.setContentText(str2);
        boolean z10 = false;
        if (Q2().h0()) {
            ((y7.g) J1()).f35359t.getEndIcon().setVisibility(8);
            TPTextField tPTextField = ((y7.g) J1()).f35354o;
            f0.o(tPTextField, "viewBinding.tfServiceName");
            tPTextField.setVisibility(8);
            TPTwoLineItemView tPTwoLineItemView3 = ((y7.g) J1()).f35349j;
            f0.o(tPTwoLineItemView3, "viewBinding.serviceNameReadonlyItem");
            tPTwoLineItemView3.setVisibility(0);
            ((y7.g) J1()).f35355p.getEndIcon().setVisibility(8);
            ((y7.g) J1()).f35357r.getEndIcon().setVisibility(8);
            TPTextField tPTextField2 = ((y7.g) J1()).f35353n;
            f0.o(tPTextField2, "viewBinding.tfInternalPort");
            tPTextField2.setVisibility(8);
            TPTextField tPTextField3 = ((y7.g) J1()).f35352m;
            f0.o(tPTextField3, "viewBinding.tfExternalPort");
            tPTextField3.setVisibility(8);
            TPTwoLineItemView tPTwoLineItemView4 = ((y7.g) J1()).f35348i;
            f0.o(tPTwoLineItemView4, "viewBinding.internalPortReadonlyItem");
            tPTwoLineItemView4.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView5 = ((y7.g) J1()).f35347h;
            f0.o(tPTwoLineItemView5, "viewBinding.externalPortReadonlyItem");
            tPTwoLineItemView5.setVisibility(0);
            ((y7.g) J1()).f35358s.getEndIcon().setVisibility(8);
            Button button = ((y7.g) J1()).f35341b;
            f0.o(button, "viewBinding.btnDelete");
            button.setVisibility(8);
            ((y7.g) J1()).f35350k.getActionSwitch().setVisibility(8);
            PortForwardingInfo O3 = Q2().O();
            if (O3 != null ? f0.g(O3.getEnable(), Boolean.TRUE) : false) {
                tPTwoLineItemView = ((y7.g) J1()).f35350k;
                i10 = c.k.common_enabled;
            } else {
                tPTwoLineItemView = ((y7.g) J1()).f35350k;
                i10 = c.k.common_disabled;
            }
            tPTwoLineItemView.setContentText(i10);
        }
        PortForwardingInfo O4 = Q2().O();
        if (!(O4 == null || (serviceName = O4.getServiceName()) == null)) {
            ((y7.g) J1()).f35354o.setText(serviceName);
            ((y7.g) J1()).f35349j.setContentText(serviceName);
        }
        EditText editText = ((y7.g) J1()).f35354o.getEditText();
        if (editText != null) {
            editText.setSelection(((y7.g) J1()).f35354o.getText().length());
        }
        PortForwardingInfo O5 = Q2().O();
        if (!(O5 == null || (externalPort = O5.getExternalPort()) == null)) {
            ((y7.g) J1()).f35352m.setText(externalPort);
            ((y7.g) J1()).f35347h.setContentText(externalPort);
        }
        TPTwoLineItemView tPTwoLineItemView6 = ((y7.g) J1()).f35357r;
        PortForwardingInfo O6 = Q2().O();
        tPTwoLineItemView6.setContentText(O6 != null ? O6.getAddressIp() : null);
        PortForwardingInfo O7 = Q2().O();
        if (!(O7 == null || (internalPort = O7.getInternalPort()) == null)) {
            ((y7.g) J1()).f35353n.setText(internalPort);
            ((y7.g) J1()).f35348i.setContentText(internalPort);
        }
        TPTwoLineItemView tPTwoLineItemView7 = ((y7.g) J1()).f35358s;
        PortForwardingInfo O8 = Q2().O();
        if (!(O8 == null || (protocol = O8.getProtocol()) == null)) {
            str = Q2().R(protocol);
        }
        tPTwoLineItemView7.setContentText(str);
        TPSwitch actionSwitch = ((y7.g) J1()).f35350k.getActionSwitch();
        PortForwardingInfo O9 = Q2().O();
        if (O9 != null) {
            z10 = f0.g(O9.getEnable(), Boolean.TRUE);
        }
        actionSwitch.setChecked(z10);
    }

    private final void W2() {
        PortForwardingInfo O = Q2().O();
        String str = null;
        String serviceName = O != null ? O.getServiceName() : null;
        if (!(serviceName == null || serviceName.length() == 0)) {
            PortForwardingInfo O2 = Q2().O();
            if (O2 != null) {
                str = O2.getServiceName();
            }
            setTitle(str);
            return;
        }
        setTitle(c.e.mp_wl_port_forwarding_edit_rule);
    }

    private final void X2() {
        W2();
        S2();
        V2();
        a3();
        g3();
    }

    private final void Y2() {
        PortForwardingEditViewModel Q2 = Q2();
        String text = ((y7.g) J1()).f35354o.getText();
        String text2 = ((y7.g) J1()).f35352m.getText();
        String obj = ((y7.g) J1()).f35357r.getContent().getText().toString();
        String text3 = ((y7.g) J1()).f35353n.getText();
        String obj2 = ((y7.g) J1()).f35358s.getContent().getText().toString();
        PortForwardingInfo O = Q2().O();
        Q2().i0(Q2.D(text, text2, obj, text3, obj2, O != null ? O.getPortForwardingId() : null, Boolean.valueOf(((y7.g) J1()).f35350k.getActionSwitch().isChecked())));
    }

    /* access modifiers changed from: private */
    public final void Z2() {
        String text = ((y7.g) J1()).f35353n.getText();
        if (!(text.length() > 0) || !Q2().d0(text)) {
            ((y7.g) J1()).f35353n.setError((CharSequence) null);
            return;
        }
        TPTextField tPTextField = ((y7.g) J1()).f35353n;
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
        f0.o(format, "format(locale, format, *args)");
        tPTextField.setError((CharSequence) format);
        ((y7.g) J1()).f35353n.requestAccessibilityFocus();
    }

    private final void a3() {
        if (!Q2().h0()) {
            ((y7.g) J1()).f35341b.setOnClickListener(new x0(this));
            ((y7.g) J1()).f35359t.setOnClickListener(new i0(this));
            ((y7.g) J1()).f35357r.setOnClickListener(new j0(this));
            ((y7.g) J1()).f35358s.setOnClickListener(new k0(this));
            ((y7.g) J1()).f35356q.setOnClickListener(new l0(this));
        }
        String string = getString(c.e.mp_wl_port_forwarding_ports_tips);
        f0.o(string, "getString(R.string.mp_wl…rt_forwarding_ports_tips)");
        i3(string);
    }

    /* access modifiers changed from: private */
    public static final void b3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setItemClickListener$lambda$10", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.z3();
        }
    }

    /* access modifiers changed from: private */
    public static final void c3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setItemClickListener$lambda$11", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.q3();
        }
    }

    /* access modifiers changed from: private */
    public static final void d3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setItemClickListener$lambda$7", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.o3();
        }
    }

    /* access modifiers changed from: private */
    public static final void e3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setItemClickListener$lambda$8", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.B3();
        }
    }

    /* access modifiers changed from: private */
    public static final void f3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setItemClickListener$lambda$9", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.R2();
        }
    }

    private final void g3() {
        I2();
        J2();
        if (((y7.g) J1()).f35352m.getEditText() != null) {
            EditText editText = ((y7.g) J1()).f35352m.getEditText();
            if (editText != null) {
                editText.setImeOptions(6);
            }
            EditText editText2 = ((y7.g) J1()).f35352m.getEditText();
            if (editText2 != null) {
                editText2.setImeActionLabel(getString(c.k.common_done), 6);
            }
            EditText editText3 = ((y7.g) J1()).f35352m.getEditText();
            if (editText3 != null) {
                editText3.setOnEditorActionListener(new v0(this));
            }
        }
        ((y7.g) J1()).f35354o.addTextChangedListener(new e(this));
        ((y7.g) J1()).f35350k.getActionSwitch().setOnUserCheckedChangeListener(new f(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
        if (r1.isEnabled() == true) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean h3(com.tplink.apps.feature.nat.portforwarding.view.PortForwardingEditActivity r0, android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
        /*
            java.lang.String r1 = "this$0"
            kotlin.jvm.internal.f0.p(r0, r1)
            r1 = 6
            r3 = 0
            if (r1 != r2) goto L_0x001d
            android.view.MenuItem r1 = r0.S
            if (r1 == 0) goto L_0x001d
            if (r1 == 0) goto L_0x0017
            boolean r1 = r1.isEnabled()
            r2 = 1
            if (r1 != r2) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r2 = r3
        L_0x0018:
            if (r2 == 0) goto L_0x001d
            r0.Y2()
        L_0x001d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.view.PortForwardingEditActivity.h3(com.tplink.apps.feature.nat.portforwarding.view.PortForwardingEditActivity, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    private final void i3(String str) {
        String str2 = str + "  ";
        SpannableString spannableString = new SpannableString(str2);
        Drawable b10 = e.a.b(this, c.f.mp_svg_nav_help);
        if (b10 != null) {
            Resources resources = getResources();
            int i10 = b.f.tpds_all_dp_16;
            spannableString.setSpan(new a.e(this, androidx.core.graphics.drawable.e.b(b10, (int) resources.getDimension(i10), (int) getResources().getDimension(i10), (Bitmap.Config) null, 4, (Object) null)), str2.length() - 1, str2.length(), 33);
        }
        ((y7.g) J1()).f35360u.setText(spannableString);
        ((y7.g) J1()).f35360u.setOnClickListener(new p0(this));
        TextView textView = ((y7.g) J1()).f35360u;
        f0.o(textView, "viewBinding.tvMultiplePortsTip");
        com.tplink.design.util.accessibility.g.g(textView).r(new PortForwardingEditActivity$setTitleSpannableString$3(this)).g();
    }

    /* access modifiers changed from: private */
    public static final void j3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "setTitleSpannableString$lambda$22", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            portForwardingEditActivity.v3();
        }
    }

    private final void k3() {
        ArrayList<String> A = Q2().A();
        if (A == null) {
            A = new ArrayList<>();
        }
        com.tplink.apps.feature.nat.portforwarding.adapter.e eVar = new com.tplink.apps.feature.nat.portforwarding.adapter.e(A, Q2().z());
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(c.e.mp_wl_port_forwarding_address_type).h(false).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).t(new t0(this, eVar)).f(c.C0303c.mp_wl_sheet_port_forwarding_recycler_view).e(false).g(new u0(eVar, this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void l3(PortForwardingEditActivity portForwardingEditActivity, com.tplink.apps.feature.nat.portforwarding.adapter.e eVar, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(portForwardingEditActivity, "this$0");
        f0.p(eVar, "$adapter");
        f0.p(tPModalBottomSheet, "sheet");
        portForwardingEditActivity.Q2().m0(eVar.i());
        portForwardingEditActivity.C3();
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void m3(com.tplink.apps.feature.nat.portforwarding.adapter.e eVar, PortForwardingEditActivity portForwardingEditActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(eVar, "$adapter");
        f0.p(portForwardingEditActivity, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        d0 a10 = d0.a(view);
        f0.o(a10, "bind(view)");
        eVar.m(new g(portForwardingEditActivity, eVar));
        a10.f35315b.setAdapter(eVar);
    }

    private final void n3() {
        PortForwardingSelectInternalIpSheet a10 = PortForwardingSelectInternalIpSheet.E4.a(Q2().c0(), true, f0.g(((y7.g) J1()).f35357r.getContent().getText().toString(), getString(c.e.mp_wl_port_forwarding_select_from_device)) ? getString(c.e.mp_wl_port_forwarding_select_from_clients) : ((y7.g) J1()).f35357r.getContent().getText().toString(), Q2().I());
        a10.T3(new h(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, PortForwardingSelectInternalIpSheet.class.getName());
    }

    private final void o3() {
        new x2.b(this).m(c.e.mp_wl_port_forwarding_port_rule_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new w0(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void p3(PortForwardingEditActivity portForwardingEditActivity, DialogInterface dialogInterface, int i10) {
        f0.p(portForwardingEditActivity, "this$0");
        Intent intent = new Intent();
        intent.putExtra("delete_item", portForwardingEditActivity.Q2().O());
        portForwardingEditActivity.setResult(-3, intent);
        portForwardingEditActivity.finish();
    }

    private final void q3() {
        PortForwardingExternalIpSheet a10 = PortForwardingExternalIpSheet.E3.a(Q2().H(), Q2().Y());
        a10.O3(new i(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, Z);
    }

    private final void r3(String str) {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((y7.g) J1()).getRoot();
        f0.o(b10, "viewBinding.root");
        companion.b(b10, str, PortForwardingEditActivity$showFailedToast$1.f32776a);
    }

    private final void s3() {
        List T5 = CollectionsKt___CollectionsKt.T5(Q2().N(((y7.g) J1()).f35357r.getContent().getText().toString()));
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(c.e.mp_wl_port_forwarding_select_device).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).f(c.C0303c.mp_wl_sheet_port_forwarding_recycler_view).h(false).e(false).g(new n0(new PortForwardingDeviceAdapter(Boolean.TRUE), T5, this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "TPBottomSheetDialogFragment");
    }

    /* access modifiers changed from: private */
    public static final void t3(PortForwardingDeviceAdapter portForwardingDeviceAdapter, List list, PortForwardingEditActivity portForwardingEditActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingDeviceAdapter, "$adapter");
        f0.p(list, "$deviceList");
        f0.p(portForwardingEditActivity, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        d0 a10 = d0.a(view);
        f0.o(a10, "bind(view)");
        portForwardingDeviceAdapter.m(new m0(list, portForwardingEditActivity, portForwardingDeviceAdapter));
        a10.f35315b.setAdapter(portForwardingDeviceAdapter);
        portForwardingDeviceAdapter.h(CollectionsKt___CollectionsKt.Q5(list));
    }

    /* access modifiers changed from: private */
    public static final void u3(List list, PortForwardingEditActivity portForwardingEditActivity, PortForwardingDeviceAdapter portForwardingDeviceAdapter, View view) {
        com.tplink.apps.data.nat.portforwarding.model.a e10;
        String i10;
        c8.a d10;
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "showMacFragment$lambda$16$lambda$15", new Object[]{view}))) {
            f0.p(list, "$deviceList");
            f0.p(portForwardingEditActivity, "this$0");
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
            TextView content = ((y7.g) portForwardingEditActivity.J1()).f35357r.getContent();
            if (!(aVar == null || (e10 = aVar.e()) == null || (i10 = e10.i()) == null)) {
                str = u.k2(i10, ":", "-", false, 4, (Object) null);
            }
            content.setText(str);
            portForwardingDeviceAdapter.h(CollectionsKt___CollectionsKt.Q5(iterable));
        }
    }

    private final void v3() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().F(b.p.ThemeOverlay_TPDesign_BottomSheetDialog).u(TPModalBottomSheet.ScreenType.HALF_SCREEN).h(false).A(c.f.mp_svg_nav_help).m(c.f.mp_svg_cross_circle).j(c.k.common_close).z(false).f(c.C0303c.mp_wl_sheet_port_forwarding_multiple_ports_help).g(new r0(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, Y);
    }

    /* access modifiers changed from: private */
    public static final void w3(PortForwardingEditActivity portForwardingEditActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(portForwardingEditActivity, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        c0 a10 = c0.a(view);
        f0.o(a10, "bind(view)");
        a10.f35305b.setOnClickListener(new h0(portForwardingEditActivity));
    }

    /* access modifiers changed from: private */
    public static final void x3(PortForwardingEditActivity portForwardingEditActivity, View view) {
        if (f32762v1 == null) {
            f32762v1 = new sb.c();
        }
        if (!f32762v1.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingEditActivity", "showMultiplePortsFragment$lambda$19$lambda$18", new Object[]{view}))) {
            f0.p(portForwardingEditActivity, "this$0");
            Fragment s02 = portForwardingEditActivity.B0().s0(Y);
            if (s02 != null) {
                portForwardingEditActivity.B0().u().B(s02).q();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void y3(Integer num) {
        String string;
        String str;
        if (num == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.S;
        if (menuItem2 != null) {
            menuItem2.setActionView((View) null);
        }
        int intValue = num.intValue();
        if (intValue == PortForwardingEditViewModel.ResultCode.SUCCESS.getErrorCode()) {
            finish();
            return;
        }
        if (intValue == PortForwardingEditViewModel.ResultCode.DUPLICATE_PORT.getErrorCode()) {
            string = getString(c.e.mp_wl_port_forwarding_address_detail_ip_address_occupied_tip);
            str = "getString(R.string.mp_wl…_ip_address_occupied_tip)";
        } else if (intValue == PortForwardingEditViewModel.ResultCode.MAX_PORT_LIMIT.getErrorCode()) {
            string = getString(c.e.mp_wl_port_forwarding_list_max_count_tip, new Object[]{Integer.valueOf(Q2().P())});
            str = "getString(\n             …t()\n                    )";
        } else {
            string = getString(c.k.common_save_failed);
            str = "getString(com.tplink.app…tring.common_save_failed)";
        }
        f0.o(string, str);
        r3(string);
    }

    private final void z3() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(c.f.mp_svg_nav_arrow_start).x(c.e.mp_wl_port_forwarding_back).G(c.e.mp_wl_port_forwarding_protocol).h(false).f(c.C0303c.mp_wl_sheet_port_forwarding_select_protocol).g(new o0(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "FragmentPortForwardingProtocol");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K2 */
    public y7.g t1(@Nullable Bundle bundle) {
        y7.g c10 = y7.g.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return M2() && !Q2().h0();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        U2();
        X2();
        O2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_done, menu);
        MenuItem findItem = menu != null ? menu.findItem(c.g.common_done) : null;
        this.S = findItem;
        if (findItem != null) {
            findItem.setTitle(c.k.common_save);
        }
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(N2() && M2());
        }
        MenuItem menuItem2 = this.S;
        if (menuItem2 != null) {
            menuItem2.setVisible(!Q2().h0());
        }
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        Y2();
        return true;
    }
}
