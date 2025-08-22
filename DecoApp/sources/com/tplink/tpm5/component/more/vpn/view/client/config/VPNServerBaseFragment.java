package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel;
import gk.st;
import gm.l;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u001a\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u001c\u001a\u00020\u0003H\u0014J\b\u0010\u001d\u001a\u00020\u0003H\u0014J\b\u0010\u001e\u001a\u00020\u0003H\u0014J\b\u0010\u001f\u001a\u00020\u0003H\u0004J\b\u0010 \u001a\u00020\u0010H\u0004J\b\u0010!\u001a\u00020\u0010H\u0004J\b\u0010\"\u001a\u00020\u0010H\u0004J\b\u0010#\u001a\u00020\u0010H\u0004J\b\u0010$\u001a\u00020\u0003H$J\b\u0010%\u001a\u00020\u0010H$J\b\u0010&\u001a\u00020\u0003H$J\b\u0010'\u001a\u00020\u0003H$J\b\u0010(\u001a\u00020\u0003H\u0004R\u001b\u0010.\u001a\u00020)8DX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010=\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006F"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/st;", "Lkotlin/d1;", "i4", "u4", "C4", "z4", "E4", "M4", "G4", "J4", "", "errorCode", "h4", "(Ljava/lang/Integer;)V", "", "clickable", "y4", "Landroid/os/Bundle;", "savedInstanceState", "L2", "onCreate", "onDestroyView", "Landroid/view/View;", "container", "S3", "q3", "j4", "w4", "P4", "T3", "m4", "p4", "n4", "q4", "o4", "l4", "R3", "r4", "s4", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "V1", "Lkotlin/p;", "g4", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "b2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "Z3", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "B4", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V", "serverSetting", "i2", "Z", "k4", "()Z", "t4", "(Z)V", "isAddServer", "", "v2", "Ljava/lang/String;", "currentId", "<init>", "()V", "w2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class VPNServerBaseFragment extends BaseMvvmModalSheet<st> {
    /* access modifiers changed from: private */
    public static final int E3 = 1;
    /* access modifiers changed from: private */
    @NotNull
    public static final String E4 = "^[a-zA-Z0-9`%\\-~!#$^()_'{} @&]{1,64}$";
    private static final int G5 = 6;
    /* access modifiers changed from: private */
    @NotNull
    public static final String M3 = "^[0-9.]+$";
    /* access modifiers changed from: private */
    @NotNull
    public static final String M4 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:? @&\"]{1,64}$";
    private static sb.c M5;
    /* access modifiers changed from: private */
    public static final int O2 = 64;
    /* access modifiers changed from: private */
    @NotNull
    public static final String S4 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:?@&\"]{1,64}$";
    /* access modifiers changed from: private */
    public static final int V2 = 64;
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public static final a f69520w2 = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public static final int f69521w3 = 64;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    public static final String f69522x2 = "VPN_SERVER_DATA";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final String f69523y2 = "CURRENT_VPN_SERVER_ID";
    @NotNull
    private final p V1 = r.a(new VPNServerBaseFragment$viewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    protected ServerSettingBean f69524b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f69525i2 = true;
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private String f69526v2 = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001d\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b(\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\r\u001a\u00020\f8\u0004XD¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\f8\u0004XD¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0015\u001a\u00020\f8\u0004XD¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u0012\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0010R \u0010\u0018\u001a\u00020\f8\u0004XD¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0019\u0010\u0010R \u0010\u001b\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u0012\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0006R \u0010\u001e\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u0012\u0004\b \u0010\b\u001a\u0004\b\u001f\u0010\u0006R \u0010!\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b!\u0010\u0004\u0012\u0004\b#\u0010\b\u001a\u0004\b\"\u0010\u0006R \u0010$\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b$\u0010\u0004\u0012\u0004\b&\u0010\b\u001a\u0004\b%\u0010\u0006R\u0014\u0010'\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b'\u0010\u000e¨\u0006)"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment$a;", "", "", "VPN_SERVER_DATA", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "getVPN_SERVER_DATA$annotations", "()V", "CURRENT_VPN_SERVER_ID", "a", "getCURRENT_VPN_SERVER_ID$annotations", "", "VALID_VPN_NAME_LENGTH", "I", "o", "()I", "getVALID_VPN_NAME_LENGTH$annotations", "VALID_USERNAME_LENGTH", "m", "getVALID_USERNAME_LENGTH$annotations", "VALID_PASSWORD_LENGTH", "k", "getVALID_PASSWORD_LENGTH$annotations", "MIN_LENGTH", "e", "getMIN_LENGTH$annotations", "IP_REGEX", "c", "getIP_REGEX$annotations", "VPN_NAME_REGEX", "q", "getVPN_NAME_REGEX$annotations", "USERNAME_REGEX", "i", "getUSERNAME_REGEX$annotations", "PASSWORD_REGEX", "g", "getPASSWORD_REGEX$annotations", "DEFAULT_MAX_SERVER", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        protected static /* synthetic */ void b() {
        }

        @JvmStatic
        protected static /* synthetic */ void d() {
        }

        @JvmStatic
        protected static /* synthetic */ void f() {
        }

        @JvmStatic
        protected static /* synthetic */ void h() {
        }

        @JvmStatic
        protected static /* synthetic */ void j() {
        }

        @JvmStatic
        protected static /* synthetic */ void l() {
        }

        @JvmStatic
        protected static /* synthetic */ void n() {
        }

        @JvmStatic
        protected static /* synthetic */ void p() {
        }

        @JvmStatic
        protected static /* synthetic */ void r() {
        }

        @JvmStatic
        protected static /* synthetic */ void t() {
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String a() {
            return VPNServerBaseFragment.f69523y2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String c() {
            return VPNServerBaseFragment.M3;
        }

        /* access modifiers changed from: protected */
        public final int e() {
            return VPNServerBaseFragment.E3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String g() {
            return VPNServerBaseFragment.S4;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String i() {
            return VPNServerBaseFragment.M4;
        }

        /* access modifiers changed from: protected */
        public final int k() {
            return VPNServerBaseFragment.f69521w3;
        }

        /* access modifiers changed from: protected */
        public final int m() {
            return VPNServerBaseFragment.V2;
        }

        /* access modifiers changed from: protected */
        public final int o() {
            return VPNServerBaseFragment.O2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String q() {
            return VPNServerBaseFragment.E4;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String s() {
            return VPNServerBaseFragment.f69522x2;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNServerBaseFragment f69527a;

        b(VPNServerBaseFragment vPNServerBaseFragment) {
            this.f69527a = vPNServerBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                a aVar = VPNServerBaseFragment.f69520w2;
                if (length > VPNServerBaseFragment.d4()) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69527a).f85360k;
                    str = this.f69527a.getString(R.string.common_invalid_params_exceed_limit, Integer.valueOf(VPNServerBaseFragment.d4()));
                } else if (!Pattern.compile(VPNServerBaseFragment.e4()).matcher(valueOf).matches()) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69527a).f85360k;
                    str = this.f69527a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69527a.o4();
            }
            VPNServerBaseFragment.P3(this.f69527a).f85360k.setError((CharSequence) null);
            this.f69527a.o4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNServerBaseFragment f69528a;

        c(VPNServerBaseFragment vPNServerBaseFragment) {
            this.f69528a = vPNServerBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                a aVar = VPNServerBaseFragment.f69520w2;
                int X3 = VPNServerBaseFragment.X3();
                int b42 = VPNServerBaseFragment.b4();
                int length = valueOf.length();
                if (!(X3 <= length && length <= b42)) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69528a).f85363n;
                    str = this.f69528a.getString(R.string.common_input_length_limit, Integer.valueOf(VPNServerBaseFragment.X3()), Integer.valueOf(VPNServerBaseFragment.b4()));
                } else if (!Pattern.compile(VPNServerBaseFragment.Y3()).matcher(valueOf).matches()) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69528a).f85363n;
                    str = this.f69528a.getString(R.string.wireless_psw_invalid);
                }
                tPTextField.setError((CharSequence) str);
                this.f69528a.o4();
            }
            VPNServerBaseFragment.P3(this.f69528a).f85363n.setError((CharSequence) null);
            this.f69528a.o4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNServerBaseFragment f69529a;

        d(VPNServerBaseFragment vPNServerBaseFragment) {
            this.f69529a = vPNServerBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                a aVar = VPNServerBaseFragment.f69520w2;
                if (length > VPNServerBaseFragment.c4()) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69529a).f85365p;
                    str = this.f69529a.getString(R.string.common_invalid_params_exceed_limit, Integer.valueOf(VPNServerBaseFragment.c4()));
                } else if (!Pattern.compile(VPNServerBaseFragment.a4()).matcher(valueOf).matches()) {
                    tPTextField = VPNServerBaseFragment.P3(this.f69529a).f85365p;
                    str = this.f69529a.getString(R.string.quicksetup_ip_setting_username_invalid);
                }
                tPTextField.setError((CharSequence) str);
                this.f69529a.o4();
            }
            VPNServerBaseFragment.P3(this.f69529a).f85365p.setError((CharSequence) null);
            this.f69529a.o4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNServerBaseFragment f69530a;

        e(VPNServerBaseFragment vPNServerBaseFragment) {
            this.f69530a = vPNServerBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            VPNServerBaseFragment.P3(this.f69530a).f85366q.setError((CharSequence) null);
            this.f69530a.o4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public static final void A4(EditText editText, VPNServerBaseFragment vPNServerBaseFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(vPNServerBaseFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
            ((st) vPNServerBaseFragment.Y2()).f85363n.setError((CharSequence) null);
        }
        vPNServerBaseFragment.o4();
    }

    private final void C4() {
        ((st) Y2()).f85365p.addTextChangedListener(new d(this));
        EditText editText = ((st) Y2()).f85365p.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new m(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D4(EditText editText, VPNServerBaseFragment vPNServerBaseFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(vPNServerBaseFragment, "this$0");
        if (z10) {
            editText.setSelection(((st) vPNServerBaseFragment.Y2()).f85365p.getText().length());
            ((st) vPNServerBaseFragment.Y2()).f85365p.setError((CharSequence) null);
        }
        vPNServerBaseFragment.o4();
    }

    private final void E4() {
        ((st) Y2()).f85366q.addTextChangedListener(new e(this));
        EditText editText = ((st) Y2()).f85366q.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new r(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void F4(EditText editText, VPNServerBaseFragment vPNServerBaseFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(vPNServerBaseFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(((st) vPNServerBaseFragment.Y2()).f85366q.getText().length());
            tPTextField = ((st) vPNServerBaseFragment.Y2()).f85366q;
        } else {
            tPTextField = ((st) vPNServerBaseFragment.Y2()).f85366q;
            if (!vPNServerBaseFragment.q4()) {
                str = vPNServerBaseFragment.getString(R.string.common_invalid_format);
            }
        }
        tPTextField.setError((CharSequence) str);
        vPNServerBaseFragment.o4();
    }

    private final void G4() {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.n(getString(R.string.vpn_server_delete_title, Z3().getName()));
        bVar.B(R.string.common_delete, new s(this));
        bVar.s(getString(R.string.common_cancel), new t());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void H4(VPNServerBaseFragment vPNServerBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerBaseFragment, "this$0");
        dialogInterface.dismiss();
        vPNServerBaseFragment.s4();
        vPNServerBaseFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void I4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void J4() {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.K(getString(R.string.vpn_server_delete_title, Z3().getName()));
        bVar.n(getString(R.string.vpn_server_disconnect_delete_message, Z3().getName()));
        bVar.B(R.string.vpn_server_disconnect_delete, new w(this));
        bVar.s(getString(R.string.common_cancel), new x());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void K4(VPNServerBaseFragment vPNServerBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerBaseFragment, "this$0");
        dialogInterface.dismiss();
        vPNServerBaseFragment.s4();
        vPNServerBaseFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void L4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void M4() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.J(R.string.vpn_server_update_title);
        bVar.m(R.string.vpn_server_update_message);
        bVar.B(R.string.update, new l(this));
        bVar.s(getString(R.string.common_cancel), new p());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void N4(VPNServerBaseFragment vPNServerBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNServerBaseFragment, "this$0");
        dialogInterface.dismiss();
        vPNServerBaseFragment.r4();
        vPNServerBaseFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void O4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public static final /* synthetic */ st P3(VPNServerBaseFragment vPNServerBaseFragment) {
        return (st) vPNServerBaseFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void Q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U3(VPNServerBaseFragment vPNServerBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(vPNServerBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        if (vPNServerBaseFragment.f69525i2) {
            vPNServerBaseFragment.R3();
        } else if (f0.g(vPNServerBaseFragment.Z3().getId(), vPNServerBaseFragment.f69526v2)) {
            vPNServerBaseFragment.M4();
        } else {
            vPNServerBaseFragment.r4();
            vPNServerBaseFragment.dismiss();
        }
    }

    @NotNull
    protected static final String V3() {
        return f69520w2.a();
    }

    @NotNull
    protected static final String W3() {
        return f69520w2.c();
    }

    protected static final int X3() {
        return f69520w2.e();
    }

    @NotNull
    protected static final String Y3() {
        return f69520w2.g();
    }

    @NotNull
    protected static final String a4() {
        return f69520w2.i();
    }

    protected static final int b4() {
        return f69520w2.k();
    }

    protected static final int c4() {
        return f69520w2.m();
    }

    protected static final int d4() {
        return f69520w2.o();
    }

    @NotNull
    protected static final String e4() {
        return f69520w2.q();
    }

    @NotNull
    protected static final String f4() {
        return f69520w2.s();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0047, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a5, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h4(java.lang.Integer r5) {
        /*
            r4 = this;
            com.tplink.design.topbar.TPTopBar r0 = r4.W0()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0010
            if (r5 != 0) goto L_0x000c
            r3 = r1
            goto L_0x000d
        L_0x000c:
            r3 = r2
        L_0x000d:
            r0.setEndOptionLoadingIndicatorVisible(r3)
        L_0x0010:
            if (r5 == 0) goto L_0x0014
            r0 = r1
            goto L_0x0015
        L_0x0014:
            r0 = r2
        L_0x0015:
            r4.y4(r0)
            if (r5 != 0) goto L_0x0025
            com.tplink.design.topbar.TPTopBar r5 = r4.W0()
            if (r5 == 0) goto L_0x00a8
            r5.setEndOptionLoadingIndicatorVisible(r1)
            goto L_0x00a8
        L_0x0025:
            int r0 = r5.intValue()
            if (r0 != 0) goto L_0x0030
            r4.dismiss()
            goto L_0x00a8
        L_0x0030:
            r0 = -5502(0xffffffffffffea82, float:NaN)
            int r3 = r5.intValue()
            if (r3 != r0) goto L_0x0051
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960892(0x7f13243c, float:1.9558466E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
        L_0x0049:
            int r2 = r1.getMeasuredHeight()
        L_0x004d:
            nk.b.B(r5, r0, r2)
            goto L_0x00a8
        L_0x0051:
            r0 = -5501(0xffffffffffffea83, float:NaN)
            int r5 = r5.intValue()
            if (r5 != r0) goto L_0x0096
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNClientViewModel r5 = r4.g4()
            androidx.lifecycle.LiveData r5 = r5.i0()
            java.lang.Object r5 = r5.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r5 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r5
            if (r5 == 0) goto L_0x0074
            java.lang.Integer r5 = r5.getMaxCount()
            if (r5 == 0) goto L_0x0074
            int r5 = r5.intValue()
            goto L_0x0075
        L_0x0074:
            r5 = 6
        L_0x0075:
            android.app.Dialog r0 = r4.getDialog()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1[r2] = r5
            r5 = 2131960750(0x7f1323ae, float:1.9558177E38)
            java.lang.String r5 = r4.getString(r5, r1)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x0092
            int r2 = r1.getMeasuredHeight()
        L_0x0092:
            nk.b.B(r0, r5, r2)
            goto L_0x00a8
        L_0x0096:
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.VPNServerBaseFragment.h4(java.lang.Integer):void");
    }

    private final void i4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ServerSettingBean serverSettingBean = (ServerSettingBean) arguments.getParcelable(f69522x2);
            if (serverSettingBean == null) {
                serverSettingBean = new ServerSettingBean((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null);
            }
            B4(serverSettingBean);
            this.f69525i2 = Z3().getId() == null;
            String string = arguments.getString(f69523y2, "");
            f0.o(string, "bundle.getString(CURRENT_VPN_SERVER_ID, \"\")");
            this.f69526v2 = string;
        }
    }

    private final void u4() {
        ((st) Y2()).f85360k.addTextChangedListener(new b(this));
        EditText editText = ((st) Y2()).f85360k.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new u(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void v4(EditText editText, VPNServerBaseFragment vPNServerBaseFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(vPNServerBaseFragment, "this$0");
        if (z10) {
            editText.setSelection(((st) vPNServerBaseFragment.Y2()).f85360k.getText().length());
            ((st) vPNServerBaseFragment.Y2()).f85360k.setError((CharSequence) null);
        }
        vPNServerBaseFragment.o4();
    }

    /* access modifiers changed from: private */
    public static final void x4(VPNServerBaseFragment vPNServerBaseFragment, View view) {
        if (M5 == null) {
            M5 = new sb.c();
        }
        if (!M5.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/config/VPNServerBaseFragment", "setListeners$lambda$1", new Object[]{view}))) {
            f0.p(vPNServerBaseFragment, "this$0");
            if (f0.g(vPNServerBaseFragment.Z3().getId(), vPNServerBaseFragment.f69526v2)) {
                vPNServerBaseFragment.J4();
            } else {
                vPNServerBaseFragment.G4();
            }
        }
    }

    private final void y4(boolean z10) {
        ((st) Y2()).f85360k.setEnabled(z10);
        ((st) Y2()).f85366q.setEnabled(z10);
        ((st) Y2()).f85365p.setEnabled(z10);
        ((st) Y2()).f85363n.setEnabled(z10);
        ((st) Y2()).f85356g.setEnabled(z10);
        ((st) Y2()).f85352c.getEndIcon().setEnabled(z10);
        ((st) Y2()).f85364o.setEnabled(z10);
        ((st) Y2()).f85361l.setEnabled(z10);
    }

    private final void z4() {
        ((st) Y2()).f85363n.addTextChangedListener(new c(this));
        EditText editText = ((st) Y2()).f85363n.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new o(editText, this));
        }
    }

    /* access modifiers changed from: protected */
    public final void B4(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "<set-?>");
        this.f69524b2 = serverSettingBean;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_vpn_server));
        V1(new n(this));
    }

    /* access modifiers changed from: protected */
    public void P4() {
        g4().W().j(getViewLifecycleOwner(), new q(new VPNServerBaseFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    public abstract void R3();

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: S3 */
    public st G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        st a10 = st.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public final void T3() {
        View currentFocus;
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (currentFocus = dialog3.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ServerSettingBean Z3() {
        ServerSettingBean serverSettingBean = this.f69524b2;
        if (serverSettingBean != null) {
            return serverSettingBean;
        }
        f0.S("serverSetting");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final VPNClientViewModel g4() {
        return (VPNClientViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: protected */
    public void j4() {
        if (this.f69525i2) {
            ((st) Y2()).f85360k.requestFocus();
            com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            ((st) Y2()).f85354e.setVisibility(0);
        }
        TPTextField tPTextField = ((st) Y2()).f85360k;
        String name = Z3().getName();
        String str = "";
        if (name == null) {
            name = str;
        }
        tPTextField.setText(name);
        TPTextField tPTextField2 = ((st) Y2()).f85365p;
        String username = Z3().getUsername();
        if (username == null) {
            username = str;
        }
        tPTextField2.setText(username);
        TPTextField tPTextField3 = ((st) Y2()).f85363n;
        String password = Z3().getPassword();
        if (password == null) {
            password = str;
        }
        tPTextField3.setText(password);
        TPTextField tPTextField4 = ((st) Y2()).f85366q;
        String vpnServer = Z3().getVpnServer();
        if (vpnServer != null) {
            str = vpnServer;
        }
        tPTextField4.setText(str);
        w4();
    }

    /* access modifiers changed from: protected */
    public final boolean k4() {
        return this.f69525i2;
    }

    /* access modifiers changed from: protected */
    public abstract boolean l4();

    /* access modifiers changed from: protected */
    public final boolean m4() {
        String text = ((st) Y2()).f85360k.getText();
        boolean z10 = true;
        if (f0.g(text, "")) {
            return true;
        }
        int i10 = E3;
        int i11 = O2;
        int length = text.length();
        if (i10 > length || length > i11) {
            z10 = false;
        }
        if (z10) {
            return Pattern.compile(E4).matcher(text).matches();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean n4() {
        String text = ((st) Y2()).f85363n.getText();
        boolean z10 = true;
        if (f0.g(text, "")) {
            return true;
        }
        int i10 = E3;
        int i11 = f69521w3;
        int length = text.length();
        if (i10 > length || length > i11) {
            z10 = false;
        }
        if (z10) {
            return Pattern.compile(S4).matcher(text).matches();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract void o4();

    public void onCreate(@Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        requireActivity().getWindow().clearFlags(8192);
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public final boolean p4() {
        String text = ((st) Y2()).f85365p.getText();
        boolean z10 = true;
        if (f0.g(text, "")) {
            return true;
        }
        int i10 = E3;
        int i11 = V2;
        int length = text.length();
        if (i10 > length || length > i11) {
            z10 = false;
        }
        if (z10) {
            return Pattern.compile(M4).matcher(text).matches();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        i4();
        j4();
        P4();
    }

    /* access modifiers changed from: protected */
    public final boolean q4() {
        String text = ((st) Y2()).f85366q.getText();
        if (f0.g(text, "")) {
            return true;
        }
        return Pattern.compile(M3).matcher(text).matches() ? vd.b.j(text) : vd.b.g(text);
    }

    /* access modifiers changed from: protected */
    public abstract void r4();

    /* access modifiers changed from: protected */
    public final void s4() {
        g4().K0(Z3());
    }

    /* access modifiers changed from: protected */
    public final void t4(boolean z10) {
        this.f69525i2 = z10;
    }

    /* access modifiers changed from: protected */
    public void w4() {
        u4();
        C4();
        z4();
        E4();
        ((st) Y2()).f85354e.setOnClickListener(new v(this));
    }
}
