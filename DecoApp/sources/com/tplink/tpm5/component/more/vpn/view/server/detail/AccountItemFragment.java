package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.VPNAccountRemoveParams;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.rt;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002KLB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0014H\u0002J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0014H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\b\u0010\u001f\u001a\u00020\u0003H\u0002J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000eH\u0002J\u0012\u0010$\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u001a\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(H\u0016J\u0012\u0010+\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u000e\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00148\u0002@\u0002X.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R&\u0010B\u001a\u0012\u0012\u0004\u0012\u00020:0>j\b\u0012\u0004\u0012\u00020:`?8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006M"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/rt;", "Lkotlin/d1;", "j4", "k4", "L4", "", "errorCode", "h4", "(Ljava/lang/Integer;)V", "w4", "", "username", "", "x4", "password", "v4", "u4", "t4", "", "c4", "i4", "Z3", "e4", "a4", "f4", "y4", "D4", "G4", "B4", "I4", "clickable", "A4", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "b4", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "q3", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$b;", "listener", "z4", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "V1", "Lkotlin/p;", "g4", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "mViewModel", "b2", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$b;", "i2", "Ljava/lang/String;", "vpnType", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "v2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "account", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "w2", "Ljava/util/ArrayList;", "accountList", "x2", "Z", "isAddServer", "y2", "isConfigChanged", "<init>", "()V", "O2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountItemFragment extends BaseMvvmModalSheet<rt> {
    @NotNull
    private static final String E3 = "ACCOUNT_LIST";
    private static final int E4 = 64;
    @NotNull
    private static final String G5 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:? @&\"]{1,64}$";
    @NotNull
    private static final String G6 = "0.0.0.0/0";
    @NotNull
    private static final String M3 = "IS_ADD_SERVER";
    private static final int M4 = 1;
    @NotNull
    private static final String M5 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:?@&\"]{1,64}$";
    @NotNull
    public static final a O2 = new a((u) null);
    private static sb.c P7 = null;
    private static final int S4 = 64;
    @NotNull
    private static final String V2 = "VPN_TYPE";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private static final String f69961w3 = "ACCOUNT_ITEM";
    @NotNull
    private final p V1 = r.a(new AccountItemFragment$mViewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    private b f69962b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f69963i2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: v2  reason: collision with root package name */
    public AccountBean f69964v2;

    /* renamed from: w2  reason: collision with root package name */
    private ArrayList<AccountBean> f69965w2;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public boolean f69966x2 = true;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f69967y2;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ8\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\tR\u0014\u0010\r\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "account", "", "vpnType", "", "isAddServer", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment;", "a", "ACCOUNT_ITEM", "Ljava/lang/String;", "ACCOUNT_LIST", "ALLOWED_IPS_CLIENT_DEFAULT", "IS_ADD_SERVER", "", "MAX_PASSWORD_LENGTH", "I", "MAX_USERNAME_LENGTH", "MIN_PASSWORD_LENGTH", "PASSWORD_REGEX", "USERNAME_REGEX", "VPN_TYPE", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final AccountItemFragment a(@Nullable AccountBean accountBean, @NotNull String str, boolean z10, @NotNull ArrayList<AccountBean> arrayList) {
            f0.p(str, "vpnType");
            f0.p(arrayList, "list");
            AccountItemFragment accountItemFragment = new AccountItemFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VPN_TYPE", str);
            bundle.putParcelable(AccountItemFragment.f69961w3, accountBean);
            bundle.putBoolean(AccountItemFragment.M3, z10);
            bundle.putParcelableArrayList(AccountItemFragment.E3, arrayList);
            accountItemFragment.setArguments(bundle);
            return accountItemFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$b;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "item", "Lkotlin/d1;", "a", "c", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull AccountBean accountBean);

        void b();

        void c(@NotNull AccountBean accountBean);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69968a;

        c(AccountItemFragment accountItemFragment) {
            this.f69968a = accountItemFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f69968a.w4();
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69969a;

        d(AccountItemFragment accountItemFragment) {
            this.f69969a = accountItemFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                if (valueOf.length() > 64) {
                    tPTextField = AccountItemFragment.Q3(this.f69969a).f85120m;
                    str = this.f69969a.getString(R.string.common_invalid_params_exceed_limit, 64);
                } else if (!this.f69969a.x4(valueOf)) {
                    tPTextField = AccountItemFragment.Q3(this.f69969a).f85120m;
                    str = this.f69969a.getString(R.string.quicksetup_ip_setting_username_invalid);
                }
                tPTextField.setError((CharSequence) str);
                this.f69969a.w4();
            }
            AccountItemFragment.Q3(this.f69969a).f85120m.setError((CharSequence) null);
            this.f69969a.w4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69970a;

        e(AccountItemFragment accountItemFragment) {
            this.f69970a = accountItemFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPIndicatorTextField tPIndicatorTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (editable == null || editable.length() == 0) {
                AccountItemFragment.Q3(this.f69970a).f85117j.setError((CharSequence) null);
            } else {
                int length = valueOf.length();
                if (!(1 <= length && length < 65)) {
                    tPIndicatorTextField = AccountItemFragment.Q3(this.f69970a).f85117j;
                    str = this.f69970a.getString(R.string.common_input_length_limit, 1, 64);
                } else if (this.f69970a.v4(valueOf)) {
                    AccountItemFragment.Q3(this.f69970a).f85117j.setError((CharSequence) null);
                    PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(valueOf);
                    TPIndicatorTextField tPIndicatorTextField2 = AccountItemFragment.Q3(this.f69970a).f85117j;
                    String string = this.f69970a.getString(PwdLUDSScoreUtil.s(r10));
                    f0.o(string, "getString(PwdLUDSScoreUt…tPwdStrengthResId(level))");
                    tPIndicatorTextField2.setIndicator(string, r10.getMinValue());
                    AccountItemFragment.Q3(this.f69970a).f85117j.g(true);
                    this.f69970a.w4();
                } else {
                    tPIndicatorTextField = AccountItemFragment.Q3(this.f69970a).f85117j;
                    str = this.f69970a.getString(R.string.wireless_psw_invalid);
                }
                tPIndicatorTextField.setError(str);
            }
            AccountItemFragment.Q3(this.f69970a).f85117j.g(false);
            this.f69970a.w4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69971a;

        f(AccountItemFragment accountItemFragment) {
            this.f69971a = accountItemFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            AccountItemFragment.Q3(this.f69971a).f85112e.setError((CharSequence) null);
            this.f69971a.w4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$g", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69972a;

        g(AccountItemFragment accountItemFragment) {
            this.f69972a = accountItemFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            AccountItemFragment.Q3(this.f69972a).f85114g.setError((CharSequence) null);
            this.f69972a.w4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$h", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountItemFragment f69973a;

        h(AccountItemFragment accountItemFragment) {
            this.f69973a = accountItemFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            AccountItemFragment.Q3(this.f69973a).f85113f.setError((CharSequence) null);
            this.f69973a.w4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public final void A4(boolean z10) {
        ((rt) Y2()).f85120m.setEnabled(z10);
        ((rt) Y2()).f85117j.setEnabled(z10);
        ((rt) Y2()).f85112e.setEnabled(z10);
        ((rt) Y2()).f85114g.setEnabled(z10);
        ((rt) Y2()).f85113f.setEnabled(z10);
        ((rt) Y2()).f85119l.getActionSwitch().setEnabled(z10);
    }

    private final void B4() {
        int i10;
        String str = this.f69963i2;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1847375948) {
            if (hashCode != -1391810702) {
                if (hashCode == -361755912 && str.equals("pptpvpn")) {
                    i10 = g4().P0();
                    x2.b bVar = new x2.b(requireContext());
                    bVar.d(false);
                    bVar.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(i10)));
                    bVar.B(R.string.common_ok, new l());
                    bVar.O();
                }
            } else if (str.equals("l2tpvpn")) {
                i10 = g4().M0();
                x2.b bVar2 = new x2.b(requireContext());
                bVar2.d(false);
                bVar2.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(i10)));
                bVar2.B(R.string.common_ok, new l());
                bVar2.O();
            }
        } else if (str.equals("wireguardvpn")) {
            i10 = g4().n1();
            x2.b bVar22 = new x2.b(requireContext());
            bVar22.d(false);
            bVar22.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(i10)));
            bVar22.B(R.string.common_ok, new l());
            bVar22.O();
        }
        i10 = 16;
        x2.b bVar222 = new x2.b(requireContext());
        bVar222.d(false);
        bVar222.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(i10)));
        bVar222.B(R.string.common_ok, new l());
        bVar222.O();
    }

    /* access modifiers changed from: private */
    public static final void C4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void D4() {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.m(R.string.vpn_server_delete_account);
        bVar.B(R.string.common_delete, new j(this));
        bVar.s(getString(R.string.common_cancel), new k());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void E4(AccountItemFragment accountItemFragment, DialogInterface dialogInterface, int i10) {
        f0.p(accountItemFragment, "this$0");
        dialogInterface.dismiss();
        accountItemFragment.y4();
    }

    /* access modifiers changed from: private */
    public static final void F4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void G4() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.m(R.string.vpn_server_account_exists);
        bVar.B(R.string.common_ok, new t());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void H4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void I4() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.J(f0.g(a1(), Boolean.TRUE) ? R.string.vpn_server_wire_guard_save_key_title : R.string.vpn_server_wire_guard_renew_ket_title);
        bVar.m(R.string.vpn_server_wire_guard_peer_renew_key);
        bVar.B(R.string.iot_lights_device_not_compatible_continue_text, new m(this));
        bVar.r(R.string.common_cancel, new n());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void J4(AccountItemFragment accountItemFragment, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(accountItemFragment, "this$0");
        VPNServerViewModel g42 = accountItemFragment.g4();
        AccountBean accountBean = accountItemFragment.f69964v2;
        if (accountBean == null || (str = accountBean.getId()) == null) {
            str = "";
        }
        g42.g2(str);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void K4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void L4() {
        g4().D0().j(getViewLifecycleOwner(), new o(new AccountItemFragment$subscribeToViewModel$1(this)));
        g4().v1().j(getViewLifecycleOwner(), new p(new AccountItemFragment$subscribeToViewModel$2(this)));
        g4().m1().j(getViewLifecycleOwner(), new q(new AccountItemFragment$subscribeToViewModel$3(this)));
        g4().o1().j(getViewLifecycleOwner(), new r(new AccountItemFragment$subscribeToViewModel$4(this)));
        g4().i1().j(getViewLifecycleOwner(), new s(new AccountItemFragment$subscribeToViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void M4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ rt Q3(AccountItemFragment accountItemFragment) {
        return (rt) accountItemFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void Q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Z3(String str) {
        AccountBean accountBean;
        if (c4(str)) {
            String str2 = this.f69963i2;
            b bVar = null;
            if (str2 == null) {
                f0.S("vpnType");
                str2 = null;
            }
            if (f0.g(str2, "wireguardvpn")) {
                accountBean = new AccountBean((String) null, str, (String) null, ((rt) Y2()).f85112e.getText(), ((rt) Y2()).f85114g.getText(), ((rt) Y2()).f85113f.getText(), Boolean.valueOf(((rt) Y2()).f85119l.I()), 5, (u) null);
            } else {
                accountBean = new AccountBean((String) null, str, ((rt) Y2()).f85117j.getText(), (String) null, (String) null, (String) null, (Boolean) null, 121, (u) null);
            }
            b bVar2 = this.f69962b2;
            if (bVar2 != null) {
                if (bVar2 == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                } else {
                    bVar = bVar2;
                }
                bVar.c(accountBean);
            }
            dismiss();
            return;
        }
        G4();
    }

    private final void a4(String str) {
        AccountBean accountBean;
        if (c4(str)) {
            String str2 = this.f69963i2;
            String str3 = null;
            if (str2 == null) {
                f0.S("vpnType");
                str2 = null;
            }
            if (f0.g(str2, "wireguardvpn")) {
                accountBean = new AccountBean((String) null, str, (String) null, ((rt) Y2()).f85112e.getText(), ((rt) Y2()).f85114g.getText(), ((rt) Y2()).f85113f.getText(), Boolean.valueOf(((rt) Y2()).f85119l.I()), 5, (u) null);
            } else {
                accountBean = new AccountBean((String) null, str, ((rt) Y2()).f85117j.getText(), (String) null, (String) null, (String) null, (Boolean) null, 121, (u) null);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(accountBean);
            VPNServerViewModel g42 = g4();
            String str4 = this.f69963i2;
            if (str4 == null) {
                f0.S("vpnType");
            } else {
                str3 = str4;
            }
            g42.m0(str3, arrayList);
            return;
        }
        G4();
    }

    private final boolean c4(String str) {
        ArrayList<AccountBean> arrayList = this.f69965w2;
        if (arrayList == null) {
            f0.S("accountList");
            arrayList = null;
        }
        Iterator<AccountBean> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AccountBean next = it2.next();
            if (f0.g(next.getUsername(), str) && !f0.g(next, this.f69964v2)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void d4(AccountItemFragment accountItemFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(accountItemFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        FragmentActivity requireActivity = accountItemFragment.requireActivity();
        Dialog dialog = accountItemFragment.getDialog();
        Dialog dialog2 = accountItemFragment.getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        accountItemFragment.i4();
    }

    private final void e4(String str) {
        if (c4(str)) {
            String str2 = this.f69963i2;
            b bVar = null;
            if (str2 == null) {
                f0.S("vpnType");
                str2 = null;
            }
            if (f0.g(str2, "wireguardvpn")) {
                AccountBean accountBean = this.f69964v2;
                if (accountBean != null) {
                    accountBean.setUsername(str);
                    accountBean.setClientAddress(((rt) Y2()).f85112e.getText());
                    accountBean.setAllowedServerIPs(((rt) Y2()).f85114g.getText());
                    accountBean.setAllowedClientIPs(((rt) Y2()).f85113f.getText());
                    accountBean.setPskEnabled(Boolean.valueOf(((rt) Y2()).f85119l.I()));
                }
            } else {
                AccountBean accountBean2 = this.f69964v2;
                if (accountBean2 != null) {
                    accountBean2.setUsername(str);
                    accountBean2.setPassword(((rt) Y2()).f85117j.getText());
                }
            }
            b bVar2 = this.f69962b2;
            if (bVar2 != null) {
                if (bVar2 == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                } else {
                    bVar = bVar2;
                }
                bVar.b();
            }
            dismiss();
            return;
        }
        G4();
    }

    private final void f4(String str) {
        AccountBean accountBean;
        if (c4(str)) {
            String str2 = this.f69963i2;
            String str3 = null;
            if (str2 == null) {
                f0.S("vpnType");
                str2 = null;
            }
            if (f0.g(str2, "wireguardvpn")) {
                AccountBean accountBean2 = this.f69964v2;
                accountBean = new AccountBean(accountBean2 != null ? accountBean2.getId() : null, str, (String) null, ((rt) Y2()).f85112e.getText(), ((rt) Y2()).f85114g.getText(), ((rt) Y2()).f85113f.getText(), Boolean.valueOf(((rt) Y2()).f85119l.I()), 4, (u) null);
            } else {
                AccountBean accountBean3 = this.f69964v2;
                accountBean = new AccountBean(accountBean3 != null ? accountBean3.getId() : null, str, ((rt) Y2()).f85117j.getText(), (String) null, (String) null, (String) null, (Boolean) null, 120, (u) null);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(accountBean);
            String str4 = this.f69963i2;
            if (str4 == null) {
                f0.S("vpnType");
                str4 = null;
            }
            if (f0.g(str4, "wireguardvpn")) {
                TPTopBar W0 = W0();
                if (W0 != null) {
                    W0.setEndOptionLoadingIndicatorVisible(true);
                }
                A4(false);
            } else {
                dismiss();
            }
            VPNServerViewModel g42 = g4();
            String str5 = this.f69963i2;
            if (str5 == null) {
                f0.S("vpnType");
            } else {
                str3 = str5;
            }
            g42.I1(str3, arrayList);
            return;
        }
        G4();
    }

    /* access modifiers changed from: private */
    public final VPNServerViewModel g4() {
        return (VPNServerViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0097, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b9, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d3, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ed, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0107, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0121, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x013c, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0157, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0176, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h4(java.lang.Integer r8) {
        /*
            r7 = this;
            com.tplink.design.topbar.TPTopBar r0 = r7.W0()
            r1 = 0
            java.lang.String r2 = "vpnType"
            java.lang.String r3 = "wireguardvpn"
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L_0x002a
            if (r8 == 0) goto L_0x0026
            java.lang.String r6 = r7.f69963i2
            if (r6 != 0) goto L_0x0017
            kotlin.jvm.internal.f0.S(r2)
            r6 = r1
        L_0x0017:
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r3)
            if (r6 == 0) goto L_0x0024
            int r6 = r8.intValue()
            if (r6 != 0) goto L_0x0024
            goto L_0x0026
        L_0x0024:
            r6 = r5
            goto L_0x0027
        L_0x0026:
            r6 = r4
        L_0x0027:
            r0.setEndOptionLoadingIndicatorVisible(r6)
        L_0x002a:
            if (r8 == 0) goto L_0x0034
            int r0 = r8.intValue()
            if (r0 == 0) goto L_0x0034
            r0 = r4
            goto L_0x0035
        L_0x0034:
            r0 = r5
        L_0x0035:
            r7.A4(r0)
            if (r8 != 0) goto L_0x0045
            com.tplink.design.topbar.TPTopBar r8 = r7.W0()
            if (r8 == 0) goto L_0x017a
            r8.setEndOptionLoadingIndicatorVisible(r4)
            goto L_0x017a
        L_0x0045:
            int r0 = r8.intValue()
            if (r0 != 0) goto L_0x0080
            java.lang.String r8 = r7.f69963i2
            if (r8 != 0) goto L_0x0053
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x0054
        L_0x0053:
            r1 = r8
        L_0x0054:
            boolean r8 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r8 == 0) goto L_0x007b
            boolean r8 = r7.f69967y2
            if (r8 == 0) goto L_0x007b
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r8 = r7.g4()
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r7.g4()
            t1.c r1 = r7.Y2()
            gk.rt r1 = (gk.rt) r1
            com.tplink.design.text.TPTextField r1 = r1.f85120m
            java.lang.String r1 = r1.getText()
            java.lang.String r0 = r0.G0(r1)
            r8.a1(r0, r4, r4)
            goto L_0x017a
        L_0x007b:
            r7.dismiss()
            goto L_0x017a
        L_0x0080:
            r0 = -5411(0xffffffffffffeadd, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x00a2
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960935(0x7f132467, float:1.9558553E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
        L_0x0099:
            int r5 = r1.getMeasuredHeight()
        L_0x009d:
            nk.b.B(r8, r0, r5)
            goto L_0x017a
        L_0x00a2:
            r0 = -5412(0xffffffffffffeadc, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x00bc
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960936(0x7f132468, float:1.9558555E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x00bc:
            r0 = -5413(0xffffffffffffeadb, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x00d6
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960933(0x7f132465, float:1.9558549E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x00d6:
            r0 = -5415(0xffffffffffffead9, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x00f0
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960937(0x7f132469, float:1.9558557E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x00f0:
            r0 = -5414(0xffffffffffffeada, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x010a
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960932(0x7f132464, float:1.9558547E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x010a:
            r0 = -5416(0xffffffffffffead8, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x0125
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960938(0x7f13246a, float:1.9558559E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x0125:
            r0 = -5417(0xffffffffffffead7, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x0140
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960934(0x7f132466, float:1.955855E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x0140:
            r0 = -5405(0xffffffffffffeae3, float:NaN)
            int r1 = r8.intValue()
            if (r1 != r0) goto L_0x015b
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131960859(0x7f13241b, float:1.9558399E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x015b:
            r0 = -5404(0xffffffffffffeae4, float:NaN)
            int r8 = r8.intValue()
            if (r8 != r0) goto L_0x0167
            r7.B4()
            goto L_0x017a
        L_0x0167:
            android.app.Dialog r8 = r7.getDialog()
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            java.lang.String r0 = r7.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r7.W0()
            if (r1 == 0) goto L_0x009d
            goto L_0x0099
        L_0x017a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.detail.AccountItemFragment.h4(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public final void i4() {
        t4();
        if (this.f69966x2) {
            if (this.f69964v2 == null) {
                Z3(((rt) Y2()).f85120m.getText());
            } else {
                e4(((rt) Y2()).f85120m.getText());
            }
        } else if (this.f69964v2 == null) {
            a4(((rt) Y2()).f85120m.getText());
        } else {
            f4(((rt) Y2()).f85120m.getText());
        }
    }

    private final void j4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f69964v2 = (AccountBean) arguments.getParcelable(f69961w3);
            String string = arguments.getString("VPN_TYPE", "");
            f0.o(string, "bundle.getString(VPN_TYPE, \"\")");
            this.f69963i2 = string;
            this.f69966x2 = arguments.getBoolean(M3, this.f69966x2);
            ArrayList<AccountBean> parcelableArrayList = arguments.getParcelableArrayList(E3);
            f0.n(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
            this.f69965w2 = parcelableArrayList;
        }
    }

    private final void k4() {
        String str;
        String str2;
        String str3;
        String str4;
        String password;
        boolean z10 = false;
        if (this.f69964v2 != null) {
            C2(Integer.valueOf(R.string.vpn_server_edit_account));
            ((rt) Y2()).f85111d.setVisibility(0);
        }
        String str5 = this.f69963i2;
        String str6 = null;
        if (str5 == null) {
            f0.S("vpnType");
            str5 = null;
        }
        if (f0.g(str5, "wireguardvpn")) {
            C2(Integer.valueOf(this.f69964v2 == null ? R.string.vpn_server_wire_guard_add_peer : R.string.vpn_server_wire_guard_edit_peer));
            ((rt) Y2()).f85120m.setHint((int) R.string.route_static_description_title);
            ((rt) Y2()).f85117j.setVisibility(8);
            ((rt) Y2()).f85109b.setVisibility(0);
            ((rt) Y2()).f85118k.setVisibility(0);
            ((rt) Y2()).f85115h.setVisibility((this.f69966x2 || this.f69964v2 == null) ? 8 : 0);
        }
        TPTextField tPTextField = ((rt) Y2()).f85120m;
        AccountBean accountBean = this.f69964v2;
        String str7 = "";
        if (accountBean == null || (str = accountBean.getUsername()) == null) {
            str = str7;
        }
        tPTextField.setText(str);
        TPIndicatorTextField tPIndicatorTextField = ((rt) Y2()).f85117j;
        AccountBean accountBean2 = this.f69964v2;
        if (!(accountBean2 == null || (password = accountBean2.getPassword()) == null)) {
            str7 = password;
        }
        tPIndicatorTextField.setText(str7);
        TPTextField tPTextField2 = ((rt) Y2()).f85112e;
        AccountBean accountBean3 = this.f69964v2;
        if (accountBean3 == null || (str2 = accountBean3.getClientAddress()) == null) {
            VPNServerViewModel g42 = g4();
            ArrayList<AccountBean> arrayList = this.f69965w2;
            if (arrayList == null) {
                f0.S("accountList");
                arrayList = null;
            }
            str2 = g42.j1(arrayList);
        }
        tPTextField2.setText(str2);
        TPTextField tPTextField3 = ((rt) Y2()).f85114g;
        AccountBean accountBean4 = this.f69964v2;
        if (accountBean4 == null || (str3 = accountBean4.getAllowedServerIPs()) == null) {
            VPNServerViewModel g43 = g4();
            ArrayList<AccountBean> arrayList2 = this.f69965w2;
            if (arrayList2 == null) {
                f0.S("accountList");
                arrayList2 = null;
            }
            str3 = g43.j1(arrayList2);
        }
        tPTextField3.setText(str3);
        TPTextField tPTextField4 = ((rt) Y2()).f85113f;
        AccountBean accountBean5 = this.f69964v2;
        if (accountBean5 == null || (str4 = accountBean5.getAllowedClientIPs()) == null) {
            str4 = G6;
        }
        tPTextField4.setText(str4);
        TPSingleLineItemView tPSingleLineItemView = ((rt) Y2()).f85119l;
        AccountBean accountBean6 = this.f69964v2;
        tPSingleLineItemView.setActionChecked(accountBean6 != null ? f0.g(accountBean6.getPskEnabled(), Boolean.TRUE) : false);
        ((rt) Y2()).f85120m.addTextChangedListener(new d(this));
        ((rt) Y2()).f85117j.addTextChangedListener(new e(this));
        ((rt) Y2()).f85112e.addTextChangedListener(new f(this));
        ((rt) Y2()).f85114g.addTextChangedListener(new g(this));
        ((rt) Y2()).f85113f.addTextChangedListener(new h(this));
        EditText editText = ((rt) Y2()).f85120m.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new b(editText, this));
        }
        EditText editText2 = ((rt) Y2()).f85117j.getEditText();
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new c(editText2, this));
            editText2.setOnEditorActionListener(new d(this));
        }
        EditText editText3 = ((rt) Y2()).f85112e.getEditText();
        if (editText3 != null) {
            editText3.setOnFocusChangeListener(new e(editText3, this));
        }
        EditText editText4 = ((rt) Y2()).f85114g.getEditText();
        if (editText4 != null) {
            editText4.setOnFocusChangeListener(new f(editText4, this));
        }
        EditText editText5 = ((rt) Y2()).f85113f.getEditText();
        if (editText5 != null) {
            editText5.setOnFocusChangeListener(new g(editText5, this));
        }
        ((rt) Y2()).f85119l.setActionCheckedChangeListener(new c(this));
        ((rt) Y2()).f85116i.setOnClickListener(new h(this));
        ((rt) Y2()).f85111d.setOnClickListener(new i(this));
        AccountBean accountBean7 = this.f69964v2;
        String password2 = accountBean7 != null ? accountBean7.getPassword() : null;
        if (password2 == null || password2.length() == 0) {
            ((rt) Y2()).f85117j.g(false);
        } else {
            ((rt) Y2()).f85117j.g(true);
            AccountBean accountBean8 = this.f69964v2;
            if (accountBean8 != null) {
                str6 = accountBean8.getPassword();
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(str6);
            TPIndicatorTextField tPIndicatorTextField2 = ((rt) Y2()).f85117j;
            String string = getString(PwdLUDSScoreUtil.s(r10));
            f0.o(string, "getString(PwdLUDSScoreUt…tPwdStrengthResId(level))");
            tPIndicatorTextField2.setIndicator(string, r10.getMinValue());
        }
        Button button = ((rt) Y2()).f85111d;
        f0.o(button, "viewBinding.accountListDeleteBtn");
        if (button.getVisibility() == 8) {
            z10 = true;
        }
        if (z10) {
            EditText editText6 = ((rt) Y2()).f85120m.getEditText();
            if (editText6 != null) {
                editText6.requestFocus();
            }
            nk.b.A(requireActivity(), requireDialog(), ((rt) Y2()).f85120m.getEditText());
        }
    }

    /* access modifiers changed from: private */
    public static final void l4(EditText editText, AccountItemFragment accountItemFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(accountItemFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((rt) accountItemFragment.Y2()).f85114g.getText();
            if (!(text.length() == 0) && !accountItemFragment.g4().y1(text)) {
                tPTextField = ((rt) accountItemFragment.Y2()).f85114g;
                str = accountItemFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                accountItemFragment.w4();
            }
        }
        tPTextField = ((rt) accountItemFragment.Y2()).f85114g;
        tPTextField.setError((CharSequence) str);
        accountItemFragment.w4();
    }

    /* access modifiers changed from: private */
    public static final void m4(EditText editText, AccountItemFragment accountItemFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(accountItemFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((rt) accountItemFragment.Y2()).f85113f.getText();
            if (!(text.length() == 0) && !accountItemFragment.g4().y1(text)) {
                tPTextField = ((rt) accountItemFragment.Y2()).f85113f;
                str = accountItemFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                accountItemFragment.w4();
            }
        }
        tPTextField = ((rt) accountItemFragment.Y2()).f85113f;
        tPTextField.setError((CharSequence) str);
        accountItemFragment.w4();
    }

    /* access modifiers changed from: private */
    public static final void n4(AccountItemFragment accountItemFragment, View view) {
        if (P7 == null) {
            P7 = new sb.c();
        }
        if (!P7.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment", "initView$lambda$13", new Object[]{view}))) {
            f0.p(accountItemFragment, "this$0");
            accountItemFragment.I4();
        }
    }

    /* access modifiers changed from: private */
    public static final void o4(AccountItemFragment accountItemFragment, View view) {
        if (P7 == null) {
            P7 = new sb.c();
        }
        if (!P7.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment", "initView$lambda$14", new Object[]{view}))) {
            f0.p(accountItemFragment, "this$0");
            if (accountItemFragment.f69966x2) {
                b bVar = accountItemFragment.f69962b2;
                if (bVar != null) {
                    if (bVar == null) {
                        f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                        bVar = null;
                    }
                    AccountBean accountBean = accountItemFragment.f69964v2;
                    if (accountBean == null) {
                        accountBean = new AccountBean((String) null, "", (String) null, (String) null, (String) null, (String) null, (Boolean) null, 125, (u) null);
                    }
                    bVar.a(accountBean);
                }
                accountItemFragment.dismiss();
                return;
            }
            accountItemFragment.D4();
        }
    }

    /* access modifiers changed from: private */
    public static final void p4(EditText editText, AccountItemFragment accountItemFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(accountItemFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
            ((rt) accountItemFragment.Y2()).f85120m.setError((CharSequence) null);
        }
        accountItemFragment.w4();
    }

    /* access modifiers changed from: private */
    public static final void q4(EditText editText, AccountItemFragment accountItemFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(accountItemFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
            ((rt) accountItemFragment.Y2()).f85117j.setError((CharSequence) null);
            TPIndicatorTextField tPIndicatorTextField = ((rt) accountItemFragment.Y2()).f85117j;
            Editable text = editText.getText();
            f0.o(text, "it.text");
            tPIndicatorTextField.g(accountItemFragment.v4(text));
        }
        accountItemFragment.w4();
    }

    /* access modifiers changed from: private */
    public static final boolean r4(AccountItemFragment accountItemFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(accountItemFragment, "this$0");
        String str = accountItemFragment.f69963i2;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        if (f0.g(str, "wireguardvpn") || 6 != i10 || !f0.g(accountItemFragment.a1(), Boolean.TRUE)) {
            return false;
        }
        accountItemFragment.i4();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void s4(EditText editText, AccountItemFragment accountItemFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(accountItemFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((rt) accountItemFragment.Y2()).f85112e.getText();
            if (!(text.length() == 0) && !accountItemFragment.g4().A1(text)) {
                tPTextField = ((rt) accountItemFragment.Y2()).f85112e;
                str = accountItemFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                accountItemFragment.w4();
            }
        }
        tPTextField = ((rt) accountItemFragment.Y2()).f85112e;
        tPTextField.setError((CharSequence) str);
        accountItemFragment.w4();
    }

    private final void t4() {
        boolean z10 = true;
        if (this.f69964v2 == null) {
            this.f69967y2 = true;
        }
        String text = ((rt) Y2()).f85112e.getText();
        AccountBean accountBean = this.f69964v2;
        String str = null;
        if (f0.g(text, accountBean != null ? accountBean.getClientAddress() : null)) {
            String text2 = ((rt) Y2()).f85114g.getText();
            AccountBean accountBean2 = this.f69964v2;
            if (f0.g(text2, accountBean2 != null ? accountBean2.getAllowedServerIPs() : null)) {
                String text3 = ((rt) Y2()).f85113f.getText();
                AccountBean accountBean3 = this.f69964v2;
                if (accountBean3 != null) {
                    str = accountBean3.getAllowedClientIPs();
                }
                if (f0.g(text3, str)) {
                    AccountBean accountBean4 = this.f69964v2;
                    if (accountBean4 != null ? f0.g(Boolean.valueOf(((rt) Y2()).f85119l.I()), accountBean4.getPskEnabled()) : false) {
                        z10 = false;
                    }
                }
            }
        }
        this.f69967y2 = z10;
    }

    private final boolean u4() {
        Boolean pskEnabled;
        String str = this.f69963i2;
        String str2 = null;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        if (f0.g(str, "wireguardvpn")) {
            String text = ((rt) Y2()).f85120m.getText();
            AccountBean accountBean = this.f69964v2;
            if (f0.g(text, accountBean != null ? accountBean.getUsername() : null)) {
                String text2 = ((rt) Y2()).f85112e.getText();
                AccountBean accountBean2 = this.f69964v2;
                if (f0.g(text2, accountBean2 != null ? accountBean2.getClientAddress() : null)) {
                    String text3 = ((rt) Y2()).f85114g.getText();
                    AccountBean accountBean3 = this.f69964v2;
                    if (f0.g(text3, accountBean3 != null ? accountBean3.getAllowedServerIPs() : null)) {
                        String text4 = ((rt) Y2()).f85113f.getText();
                        AccountBean accountBean4 = this.f69964v2;
                        if (accountBean4 != null) {
                            str2 = accountBean4.getAllowedClientIPs();
                        }
                        if (f0.g(text4, str2)) {
                            boolean I = ((rt) Y2()).f85119l.I();
                            AccountBean accountBean5 = this.f69964v2;
                            if (I == ((accountBean5 == null || (pskEnabled = accountBean5.getPskEnabled()) == null) ? true : pskEnabled.booleanValue())) {
                                return false;
                            }
                        }
                    }
                }
            }
        } else {
            String text5 = ((rt) Y2()).f85120m.getText();
            AccountBean accountBean6 = this.f69964v2;
            if (f0.g(text5, accountBean6 != null ? accountBean6.getUsername() : null)) {
                String text6 = ((rt) Y2()).f85117j.getText();
                AccountBean accountBean7 = this.f69964v2;
                if (accountBean7 != null) {
                    str2 = accountBean7.getPassword();
                }
                if (f0.g(text6, str2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean v4(CharSequence charSequence) {
        return Pattern.compile(M5).matcher(charSequence).matches();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009e, code lost:
        if (g4().y1(r4) != false) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c1, code lost:
        if (v4(r1) != false) goto L_0x00c3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00cf A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w4() {
        /*
            r8 = this;
            t1.c r0 = r8.Y2()
            gk.rt r0 = (gk.rt) r0
            com.tplink.design.text.TPTextField r0 = r0.f85120m
            java.lang.String r0 = r0.getText()
            t1.c r1 = r8.Y2()
            gk.rt r1 = (gk.rt) r1
            com.tplink.design.text.TPIndicatorTextField r1 = r1.f85117j
            java.lang.String r1 = r1.getText()
            t1.c r2 = r8.Y2()
            gk.rt r2 = (gk.rt) r2
            com.tplink.design.text.TPTextField r2 = r2.f85112e
            java.lang.String r2 = r2.getText()
            t1.c r3 = r8.Y2()
            gk.rt r3 = (gk.rt) r3
            com.tplink.design.text.TPTextField r3 = r3.f85114g
            java.lang.String r3 = r3.getText()
            t1.c r4 = r8.Y2()
            gk.rt r4 = (gk.rt) r4
            com.tplink.design.text.TPTextField r4 = r4.f85113f
            java.lang.String r4 = r4.getText()
            java.lang.String r5 = r8.f69963i2
            if (r5 != 0) goto L_0x0046
            java.lang.String r5 = "vpnType"
            kotlin.jvm.internal.f0.S(r5)
            r5 = 0
        L_0x0046:
            java.lang.String r6 = "wireguardvpn"
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x00a1
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x0058
            r1 = r6
            goto L_0x0059
        L_0x0058:
            r1 = r7
        L_0x0059:
            if (r1 == 0) goto L_0x00c5
            boolean r0 = r8.x4(r0)
            if (r0 == 0) goto L_0x00c5
            int r0 = r2.length()
            if (r0 <= 0) goto L_0x0069
            r0 = r6
            goto L_0x006a
        L_0x0069:
            r0 = r7
        L_0x006a:
            if (r0 == 0) goto L_0x00c5
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.g4()
            boolean r0 = r0.A1(r2)
            if (r0 == 0) goto L_0x00c5
            int r0 = r3.length()
            if (r0 <= 0) goto L_0x007e
            r0 = r6
            goto L_0x007f
        L_0x007e:
            r0 = r7
        L_0x007f:
            if (r0 == 0) goto L_0x00c5
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.g4()
            boolean r0 = r0.y1(r3)
            if (r0 == 0) goto L_0x00c5
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x0093
            r0 = r6
            goto L_0x0094
        L_0x0093:
            r0 = r7
        L_0x0094:
            if (r0 == 0) goto L_0x00c5
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r8.g4()
            boolean r0 = r0.y1(r4)
            if (r0 == 0) goto L_0x00c5
            goto L_0x00c3
        L_0x00a1:
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x00a9
            r2 = r6
            goto L_0x00aa
        L_0x00a9:
            r2 = r7
        L_0x00aa:
            if (r2 == 0) goto L_0x00c5
            boolean r0 = r8.x4(r0)
            if (r0 == 0) goto L_0x00c5
            int r0 = r1.length()
            if (r0 <= 0) goto L_0x00ba
            r0 = r6
            goto L_0x00bb
        L_0x00ba:
            r0 = r7
        L_0x00bb:
            if (r0 == 0) goto L_0x00c5
            boolean r0 = r8.v4(r1)
            if (r0 == 0) goto L_0x00c5
        L_0x00c3:
            r0 = r6
            goto L_0x00c6
        L_0x00c5:
            r0 = r7
        L_0x00c6:
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r1 = r8.f69964v2
            if (r1 != 0) goto L_0x00cf
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x00dd
        L_0x00cf:
            if (r0 == 0) goto L_0x00d8
            boolean r0 = r8.u4()
            if (r0 == 0) goto L_0x00d8
            goto L_0x00d9
        L_0x00d8:
            r6 = r7
        L_0x00d9:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
        L_0x00dd:
            r8.h2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.detail.AccountItemFragment.w4():void");
    }

    /* access modifiers changed from: private */
    public final boolean x4(CharSequence charSequence) {
        return Pattern.compile(G5).matcher(charSequence).matches();
    }

    private final void y4() {
        String str;
        ArrayList arrayList = new ArrayList();
        AccountBean accountBean = this.f69964v2;
        if (accountBean == null || (str = accountBean.getId()) == null) {
            str = "";
        }
        arrayList.add(str);
        String str2 = this.f69963i2;
        b bVar = null;
        if (str2 == null) {
            f0.S("vpnType");
            str2 = null;
        }
        g4().a2(new VPNAccountRemoveParams(str2, arrayList));
        b bVar2 = this.f69962b2;
        if (bVar2 != null) {
            if (bVar2 == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            } else {
                bVar = bVar2;
            }
            AccountBean accountBean2 = this.f69964v2;
            if (accountBean2 == null) {
                accountBean2 = new AccountBean((String) null, "", (String) null, (String) null, (String) null, (String) null, (Boolean) null, 125, (u) null);
            }
            bVar.a(accountBean2);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_server_add_account));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_vpn_server_account_item));
        V1(new a(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b4 */
    public rt G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        rt a10 = rt.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        String str = this.f69963i2;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        if (f0.g(str, "wireguardvpn")) {
            g4().k1();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        j4();
        k4();
        L4();
    }

    public final void z4(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69962b2 = bVar;
    }
}
