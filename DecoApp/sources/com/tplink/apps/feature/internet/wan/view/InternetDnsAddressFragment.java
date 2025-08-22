package com.tplink.apps.feature.internet.wan.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002HIB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u001c\u0010\u001c\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u001a\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010\"\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0016J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010<\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00102R\"\u0010D\u001a\u00020=8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006J"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/o;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "M3", "S3", "", "Y3", "Z3", "X3", "enable", "K3", "", "inputInvalid", "b4", "Landroid/text/SpannableString;", "P3", "Lcom/tplink/design/text/TPTextField;", "tpTextField", "spannableString", "L3", "clickText", "a4", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "currentFocus", "R3", "container", "Landroid/os/Bundle;", "savedInstanceState", "J3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$b;", "listener", "c4", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "x2", "Lkotlin/p;", "N3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "y2", "Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$b;", "O2", "Z", "isIPv4", "V2", "autoDns", "", "w3", "Ljava/lang/String;", "primaryDns", "E3", "secondDns", "isReadOnly", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "E4", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "O3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "d4", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "M4", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetDnsAddressFragment extends Hilt_InternetDnsAddressFragment<o> implements TPModalBottomSheet.b {
    @NotNull
    private static final String G5 = "dns_address_auto_obtain";
    @NotNull
    private static final String G6 = "dns_address_second";
    @NotNull
    public static final a M4 = new a((u) null);
    @NotNull
    private static final String M5 = "dns_address_primaty";
    @NotNull
    private static final String P7 = "is_read_only";
    @NotNull
    private static final String S4 = "is_ipv4_dns_address";
    private static sb.c S7;
    @NotNull
    private String E3 = "";
    @Inject
    public z E4;
    private boolean M3;
    private boolean O2 = true;
    private boolean V2 = true;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private String f31402w3 = "";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31403x2 = r.a(new InternetDnsAddressFragment$mViewModel$2(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private b f31404y2;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0002R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$a;", "", "", "isIPv4", "auto", "", "priDns", "secDns", "isReadOnly", "Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment;", "a", "DNS_ADDRESS_AUTO_OBTAIN", "Ljava/lang/String;", "DNS_ADDRESS_PRIMARY", "DNS_ADDRESS_SECOND", "IS_IP_DNS_ADDRESS", "IS_READ_ONLY", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetDnsAddressFragment a(boolean z10, boolean z11, @Nullable String str, @Nullable String str2, boolean z12) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_ipv4_dns_address", z10);
            bundle.putBoolean("dns_address_auto_obtain", z11);
            bundle.putString("dns_address_primaty", str);
            bundle.putString("dns_address_second", str2);
            bundle.putBoolean(InternetDnsAddressFragment.P7, z12);
            InternetDnsAddressFragment internetDnsAddressFragment = new InternetDnsAddressFragment();
            internetDnsAddressFragment.setArguments(bundle);
            return internetDnsAddressFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$b;", "", "", "auto", "", "priDns", "secDns", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10, @Nullable String str, @Nullable String str2);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetDnsAddressFragment f31405a;

        c(InternetDnsAddressFragment internetDnsAddressFragment) {
            this.f31405a = internetDnsAddressFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            InternetDnsAddressFragment.E3(this.f31405a).f33972d.setActionChecked(!z10);
            InternetDnsAddressFragment internetDnsAddressFragment = this.f31405a;
            internetDnsAddressFragment.K3(internetDnsAddressFragment.Y3() && this.f31405a.Z3());
            if (z11 && z10) {
                InternetDnsAddressFragment.E3(this.f31405a).f33970b.requestFocus();
                InternetDnsAddressFragment internetDnsAddressFragment2 = this.f31405a;
                internetDnsAddressFragment2.R3(internetDnsAddressFragment2.requireActivity(), InternetDnsAddressFragment.E3(this.f31405a).f33970b);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetDnsAddressFragment f31406a;

        d(InternetDnsAddressFragment internetDnsAddressFragment) {
            this.f31406a = internetDnsAddressFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            InternetDnsAddressFragment.E3(this.f31406a).f33970b.setActionChecked(!z10);
            boolean z12 = false;
            InternetDnsAddressFragment.E3(this.f31406a).f33971c.setVisibility(z10 ? 0 : 8);
            InternetDnsAddressFragment internetDnsAddressFragment = this.f31406a;
            if (internetDnsAddressFragment.Y3() && this.f31406a.Z3()) {
                z12 = true;
            }
            internetDnsAddressFragment.K3(z12);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$e", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetDnsAddressFragment f31407a;

        e(InternetDnsAddressFragment internetDnsAddressFragment) {
            this.f31407a = internetDnsAddressFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            InternetDnsAddressFragment.E3(this.f31407a).f33974f.setError((CharSequence) null);
            if (InternetDnsAddressFragment.E3(this.f31407a).f33975g.getError() == this.f31407a.getString(c.d.mp_wl_ipv4_pri_dns_conflict_with_sec_dns)) {
                InternetDnsAddressFragment.E3(this.f31407a).f33975g.setError((CharSequence) null);
            }
            InternetDnsAddressFragment internetDnsAddressFragment = this.f31407a;
            internetDnsAddressFragment.K3(internetDnsAddressFragment.Y3() && this.f31407a.Z3());
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment$f", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetDnsAddressFragment f31408a;

        f(InternetDnsAddressFragment internetDnsAddressFragment) {
            this.f31408a = internetDnsAddressFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            InternetDnsAddressFragment.E3(this.f31408a).f33975g.setError((CharSequence) null);
            InternetDnsAddressFragment internetDnsAddressFragment = this.f31408a;
            internetDnsAddressFragment.K3(internetDnsAddressFragment.Y3() && this.f31408a.Z3());
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    public static final /* synthetic */ o E3(InternetDnsAddressFragment internetDnsAddressFragment) {
        return (o) internetDnsAddressFragment.Y2();
    }

    /* access modifiers changed from: private */
    public final void K3(boolean z10) {
        h2(Boolean.valueOf(z10));
    }

    private final void L3(TPTextField tPTextField, SpannableString spannableString) {
        if (N3().r0()) {
            a4(tPTextField, spannableString);
            return;
        }
        tPTextField.setError((CharSequence) getString(c.d.mp_wl_invaild_notice, getString(c.d.mp_wl_common_ip_address)));
    }

    private final void M3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O2 = arguments.getBoolean("is_ipv4_dns_address", true);
            this.V2 = arguments.getBoolean("dns_address_auto_obtain", true);
            String string = arguments.getString("dns_address_primaty", "");
            f0.o(string, "it.getString(DNS_ADDRESS_PRIMARY, \"\")");
            this.f31402w3 = string;
            String string2 = arguments.getString("dns_address_second", "");
            f0.o(string2, "it.getString(DNS_ADDRESS_SECOND, \"\")");
            this.E3 = string2;
            this.M3 = arguments.getBoolean(P7);
        }
    }

    private final InternetProfileSettingViewModel N3() {
        return (InternetProfileSettingViewModel) this.f31403x2.getValue();
    }

    private final SpannableString P3() {
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.d.mp_wl_ipv4_wan_dns_conflict_with_lan_dns;
        String string = getString(c.d.mp_wl_dhcp_server);
        f0.o(string, "getString(R.string.mp_wl_dhcp_server)");
        return H.q(requireContext, i10, string, "sans-serif-medium", true, b.e.tpds_color_error, c.d.mp_color_error_alpha_70, new j(this));
    }

    /* access modifiers changed from: private */
    public static final void Q3(InternetDnsAddressFragment internetDnsAddressFragment, View view) {
        f0.p(internetDnsAddressFragment, "this$0");
        BaseMvvmModalSheet.e3(internetDnsAddressFragment, "tplink://modular.platform/feature/lan/ip/dhcp", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void R3(Activity activity, View view) {
        InputMethodManager inputMethodManager;
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private final void S3() {
        ((o) Y2()).f33970b.setActionCheckedChangeListener(new c(this));
        ((o) Y2()).f33970b.setOnClickListener(new f(this));
        int i10 = 0;
        ((o) Y2()).f33970b.getActionRadio().setClickable(false);
        ((o) Y2()).f33970b.setEnabled(!this.M3);
        ((o) Y2()).f33972d.setActionCheckedChangeListener(new d(this));
        ((o) Y2()).f33972d.setOnClickListener(new g(this));
        ((o) Y2()).f33972d.getActionRadio().setClickable(false);
        ((o) Y2()).f33972d.setEnabled(!this.M3);
        ((o) Y2()).f33974f.addTextChangedListener(new e(this));
        ((o) Y2()).f33974f.setEnabled(!this.M3);
        ((o) Y2()).f33975g.addTextChangedListener(new f(this));
        ((o) Y2()).f33975g.setEnabled(!this.M3);
        EditText editText = ((o) Y2()).f33974f.getEditText();
        if (editText != null) {
            editText.setImeOptions(5);
            editText.setOnFocusChangeListener(new h(editText, this));
        }
        EditText editText2 = ((o) Y2()).f33975g.getEditText();
        if (editText2 != null) {
            editText2.setImeOptions(6);
            editText2.setImeActionLabel(getString(c.k.common_save), 6);
            editText2.setOnFocusChangeListener(new i(editText2, this));
        }
        ((o) Y2()).f33970b.setActionChecked(this.V2);
        ((o) Y2()).f33972d.setActionChecked(!this.V2);
        TPConstraintCardView tPConstraintCardView = ((o) Y2()).f33971c;
        if (this.V2) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        ((o) Y2()).f33974f.setText(this.f31402w3);
        ((o) Y2()).f33975g.setText(this.E3);
    }

    /* access modifiers changed from: private */
    public static final void T3(InternetDnsAddressFragment internetDnsAddressFragment, View view) {
        if (S7 == null) {
            S7 = new sb.c();
        }
        if (!S7.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(internetDnsAddressFragment, "this$0");
            ((o) internetDnsAddressFragment.Y2()).f33970b.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void U3(InternetDnsAddressFragment internetDnsAddressFragment, View view) {
        if (S7 == null) {
            S7 = new sb.c();
        }
        if (!S7.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetDnsAddressFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(internetDnsAddressFragment, "this$0");
            ((o) internetDnsAddressFragment.Y2()).f33972d.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void V3(EditText editText, InternetDnsAddressFragment internetDnsAddressFragment, View view, boolean z10) {
        f0.p(editText, "$this_apply");
        f0.p(internetDnsAddressFragment, "this$0");
        if (z10) {
            editText.setSelection(((o) internetDnsAddressFragment.Y2()).f33974f.getText().length());
        } else if (((o) internetDnsAddressFragment.Y2()).f33972d.I() && !TextUtils.isEmpty(((o) internetDnsAddressFragment.Y2()).f33974f.getText())) {
            internetDnsAddressFragment.K3(internetDnsAddressFragment.Y3() && internetDnsAddressFragment.X3());
        }
    }

    /* access modifiers changed from: private */
    public static final void W3(EditText editText, InternetDnsAddressFragment internetDnsAddressFragment, View view, boolean z10) {
        f0.p(editText, "$this_apply");
        f0.p(internetDnsAddressFragment, "this$0");
        if (z10) {
            editText.setSelection(((o) internetDnsAddressFragment.Y2()).f33975g.getText().length());
        } else if (((o) internetDnsAddressFragment.Y2()).f33972d.I() && !TextUtils.isEmpty(((o) internetDnsAddressFragment.Y2()).f33974f.getText())) {
            internetDnsAddressFragment.K3(internetDnsAddressFragment.Y3() && internetDnsAddressFragment.X3());
        }
    }

    private final boolean X3() {
        return this.O2 ? N3().C(((o) Y2()).f33974f.getText(), ((o) Y2()).f33975g.getText()) : N3().D(((o) Y2()).f33974f.getText(), ((o) Y2()).f33975g.getText());
    }

    /* access modifiers changed from: private */
    public final boolean Y3() {
        boolean I = ((o) Y2()).f33970b.I();
        boolean z10 = this.V2;
        if (I != z10) {
            return true;
        }
        return !z10 && (!f0.g(((o) Y2()).f33974f.getText(), this.f31402w3) || !f0.g(((o) Y2()).f33975g.getText(), this.E3));
    }

    /* access modifiers changed from: private */
    public final boolean Z3() {
        if (((o) Y2()).f33970b.I()) {
            return true;
        }
        return TextUtils.isEmpty(((o) Y2()).f33974f.getError()) && TextUtils.isEmpty(((o) Y2()).f33975g.getError()) && !TextUtils.isEmpty(((o) Y2()).f33974f.getText());
    }

    private final void a4(TPTextField tPTextField, SpannableString spannableString) {
        TextView textView = (TextView) tPTextField.findViewById(b.h.textinput_error);
        if (textView != null) {
            tPTextField.setError((CharSequence) spannableString);
            textView.setClickable(true);
            textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    /* access modifiers changed from: private */
    public final void b4(int i10) {
        TPTextField tPTextField;
        String str;
        TPTextField tPTextField2;
        String str2;
        K3(false);
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 10) {
                    if (i10 != 11) {
                        if (i10 == 27) {
                            tPTextField2 = ((o) Y2()).f33974f;
                            str2 = "viewBinding.primaryDnsInput";
                        } else if (i10 == 28) {
                            tPTextField2 = ((o) Y2()).f33975g;
                            str2 = "viewBinding.secondDnsInput";
                        } else if (i10 == 32) {
                            tPTextField = ((o) Y2()).f33975g;
                            str = getString(c.d.mp_wl_delete_profile_warning);
                            tPTextField.setError((CharSequence) str);
                        } else {
                            return;
                        }
                        f0.o(tPTextField2, str2);
                        L3(tPTextField2, P3());
                        return;
                    }
                }
            }
            tPTextField = ((o) Y2()).f33975g;
            str = getString(c.d.mp_wl_invaild_notice, getString(c.d.mp_wl_common_ip_address));
            tPTextField.setError((CharSequence) str);
        }
        tPTextField = ((o) Y2()).f33974f;
        str = getString(c.d.mp_wl_invaild_notice, getString(c.d.mp_wl_common_ip_address));
        tPTextField.setError((CharSequence) str);
    }

    /* access modifiers changed from: private */
    public static final void e4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J3 */
    public o G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        o a10 = o.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.d.mp_wl_common_dns));
        o2(Integer.valueOf(c.k.common_save));
        V1(this);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_wan_dns_address));
        h2(Boolean.FALSE);
    }

    @NotNull
    public final z O3() {
        z zVar = this.E4;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void c4(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31404y2 = bVar;
    }

    public final void d4(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.E4 = zVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        com.tplink.libtputility.platform.a.m(requireActivity());
        if (((o) Y2()).f33970b.I() || X3()) {
            b bVar = this.f31404y2;
            if (bVar != null) {
                bVar.a(((o) Y2()).f33970b.I(), ((o) Y2()).f33974f.getText(), ((o) Y2()).f33975g.getText());
            }
            dismiss();
            return;
        }
        K3(false);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        M3();
        S3();
        N3().T().j(getViewLifecycleOwner(), new d(new InternetDnsAddressFragment$subscribeViewModel$1(this)));
        N3().X().j(getViewLifecycleOwner(), new e(new InternetDnsAddressFragment$subscribeViewModel$2(this)));
    }
}
