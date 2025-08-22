package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientBean;
import com.tplink.tpm5.component.more.vpn.view.server.detail.AccountItemFragment;
import com.tplink.tpm5.component.more.vpn.view.server.detail.AccountListFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gk.du;
import gk.qt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\f\b&\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u001a\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\"\u001a\u00020\u0003H\u0014J\b\u0010#\u001a\u00020\u0003H\u0014J\b\u0010$\u001a\u00020\u0003H\u0004J\b\u0010%\u001a\u00020\u0003H\u0004R\"\u0010-\u001a\u00020&8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00104\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0014058\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006A"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment;", "Lgk/du;", "Lkotlin/d1;", "i5", "f5", "m5", "G5", "E5", "J5", "H5", "M5", "y5", "t5", "Q5", "W5", "", "id", "Z5", "T5", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "account", "O5", "", "clientCount", "", "isAdd", "P5", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "T4", "q3", "F3", "H3", "U4", "c6", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;", "V2", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;", "Y4", "()Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;", "s5", "(Lcom/tplink/tpm5/component/more/vpn/adapter/server/c;)V", "adapter", "w3", "Ljava/lang/String;", "q5", "()Ljava/lang/String;", "L5", "(Ljava/lang/String;)V", "isSaveAndShare", "", "E3", "Ljava/util/List;", "X4", "()Ljava/util/List;", "r5", "(Ljava/util/List;)V", "accountList", "<init>", "()V", "M3", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WireGuardVPNBaseFragment extends VPNBaseFragment<du> {
    private static final int E4 = 64;
    @NotNull
    private static final String G5 = "10.5.5.1/32";
    /* access modifiers changed from: private */
    public static final int G6 = 65535;
    @NotNull
    public static final a M3 = new a((u) null);
    private static final int M4 = 51820;
    /* access modifiers changed from: private */
    public static final int M5 = 1024;
    /* access modifiers changed from: private */
    public static final int P7 = 10;
    /* access modifiers changed from: private */
    public static final int P9 = 4;
    private static final int S4 = 25;
    /* access modifiers changed from: private */
    public static final int S7 = 65535;
    /* access modifiers changed from: private */

    /* renamed from: cc  reason: collision with root package name */
    public static final int f69864cc = 2;
    /* access modifiers changed from: private */

    /* renamed from: dc  reason: collision with root package name */
    public static final int f69865dc = 5;

    /* renamed from: pc  reason: collision with root package name */
    private static sb.c f69866pc;
    /* access modifiers changed from: private */

    /* renamed from: sa  reason: collision with root package name */
    public static final int f69867sa = 5;
    @NotNull
    private List<AccountBean> E3 = new ArrayList();
    protected com.tplink.tpm5.component.more.vpn.adapter.server.c V2;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private String f69868w3 = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R \u0010\u0012\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\u0006R \u0010\u0015\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u0012\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0006R \u0010\u0018\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0019\u0010\u0006R \u0010\u001b\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u0012\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010!\u001a\u00020 8\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b#\u0010\u0004¨\u0006%"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$a;", "", "", "MIN_PORT", "I", "k", "()I", "getMIN_PORT$annotations", "()V", "MAX_PORT", "g", "getMAX_PORT$annotations", "MIN_KEEP_ALIVE", "i", "getMIN_KEEP_ALIVE$annotations", "MAX_KEEP_ALIVE", "e", "getMAX_KEEP_ALIVE$annotations", "PORT_MIN_LENGTH", "o", "getPORT_MIN_LENGTH$annotations", "PORT_MAX_LENGTH", "m", "getPORT_MAX_LENGTH$annotations", "ALIVE_MIN_LENGTH", "c", "getALIVE_MIN_LENGTH$annotations", "ALIVE_MAX_LENGTH", "a", "getALIVE_MAX_LENGTH$annotations", "KEEP_ALIVE_DEFAULT_VALUE", "PORT_DEFAULT_VALUE", "", "TUNNEL_IP_DEFAULT", "Ljava/lang/String;", "VALID_VPN_NAME_LENGTH", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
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

        /* access modifiers changed from: protected */
        public final int a() {
            return WireGuardVPNBaseFragment.f69865dc;
        }

        /* access modifiers changed from: protected */
        public final int c() {
            return WireGuardVPNBaseFragment.f69864cc;
        }

        /* access modifiers changed from: protected */
        public final int e() {
            return WireGuardVPNBaseFragment.S7;
        }

        /* access modifiers changed from: protected */
        public final int g() {
            return WireGuardVPNBaseFragment.G6;
        }

        /* access modifiers changed from: protected */
        public final int i() {
            return WireGuardVPNBaseFragment.P7;
        }

        /* access modifiers changed from: protected */
        public final int k() {
            return WireGuardVPNBaseFragment.M5;
        }

        /* access modifiers changed from: protected */
        public final int m() {
            return WireGuardVPNBaseFragment.f69867sa;
        }

        /* access modifiers changed from: protected */
        public final int o() {
            return WireGuardVPNBaseFragment.P9;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69869a;

        b(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69869a = wireGuardVPNBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                if (valueOf.length() > 64) {
                    tPTextField = WireGuardVPNBaseFragment.S4(this.f69869a).f81453q;
                    str = this.f69869a.getString(R.string.common_invalid_params_exceed_limit, 64);
                } else if (!this.f69869a.L3(valueOf)) {
                    tPTextField = WireGuardVPNBaseFragment.S4(this.f69869a).f81453q;
                    str = this.f69869a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69869a.P3();
            }
            WireGuardVPNBaseFragment.S4(this.f69869a).f81453q.setError((CharSequence) null);
            this.f69869a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69870a;

        c(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69870a = wireGuardVPNBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardVPNBaseFragment.S4(this.f69870a).f81444h.setError((CharSequence) null);
            this.f69870a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69871a;

        d(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69871a = wireGuardVPNBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardVPNBaseFragment.S4(this.f69871a).f81456t.setError((CharSequence) null);
            this.f69871a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69872a;

        e(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69872a = wireGuardVPNBaseFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardVPNBaseFragment.S4(this.f69872a).f81461y.setError((CharSequence) null);
            this.f69872a.P3();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$f", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$b;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "item", "Lkotlin/d1;", "a", "c", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements AccountItemFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69873a;

        f(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69873a = wireGuardVPNBaseFragment;
        }

        public void a(@NotNull AccountBean accountBean) {
            f0.p(accountBean, "item");
            this.f69873a.X4().remove(accountBean);
            this.f69873a.c6();
            this.f69873a.P3();
        }

        public void b() {
            this.f69873a.c6();
            this.f69873a.P3();
        }

        public void c(@NotNull AccountBean accountBean) {
            f0.p(accountBean, "item");
            this.f69873a.X4().add(accountBean);
            this.f69873a.c6();
            this.f69873a.P3();
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment$g", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "list", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements AccountListFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardVPNBaseFragment f69874a;

        g(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
            this.f69874a = wireGuardVPNBaseFragment;
        }

        public void a(@NotNull List<AccountBean> list) {
            f0.p(list, "list");
            this.f69874a.r5(list);
            this.f69874a.Y4().j(this.f69874a.X4());
            this.f69874a.c6();
            this.f69874a.P3();
        }
    }

    /* access modifiers changed from: private */
    public static final void A5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "setConfigViewListener$lambda$18", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            wireGuardVPNBaseFragment.T5();
        }
    }

    /* access modifiers changed from: private */
    public static final void B5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        TextView titleView;
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "setConfigViewListener$lambda$20", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            ((du) wireGuardVPNBaseFragment.Y2()).f81441e.setVisibility(8);
            ((du) wireGuardVPNBaseFragment.Y2()).f81439c.setVisibility(0);
            ((du) wireGuardVPNBaseFragment.Y2()).f81443g.setVisibility(8);
            wireGuardVPNBaseFragment.u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
            wireGuardVPNBaseFragment.q2(Integer.valueOf(R.string.talkback_back));
            wireGuardVPNBaseFragment.C2(Integer.valueOf(R.string.advanced_title));
            wireGuardVPNBaseFragment.n2((String) null);
            TPTopBar W0 = wireGuardVPNBaseFragment.W0();
            if (W0 != null && (titleView = W0.getTitleView()) != null) {
                titleView.requestFocus();
                titleView.sendAccessibilityEvent(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        int i10 = 0;
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "setConfigViewListener$lambda$21", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            List<ClientBean> clientList = wireGuardVPNBaseFragment.D3().getClientList();
            if (clientList != null) {
                i10 = clientList.size();
            }
            wireGuardVPNBaseFragment.P5(i10, wireGuardVPNBaseFragment.I3());
        }
    }

    /* access modifiers changed from: private */
    public static final void D5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        int i10 = 0;
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "setConfigViewListener$lambda$22", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            if (wireGuardVPNBaseFragment.E3.size() >= wireGuardVPNBaseFragment.C3().n1()) {
                wireGuardVPNBaseFragment.Q5();
                return;
            }
            List<ClientBean> clientList = wireGuardVPNBaseFragment.D3().getClientList();
            if (clientList != null) {
                i10 = clientList.size();
            }
            if (i10 >= wireGuardVPNBaseFragment.C3().q1()) {
                wireGuardVPNBaseFragment.W5();
            } else {
                wireGuardVPNBaseFragment.O5((AccountBean) null);
            }
        }
    }

    private final void E5() {
        ((du) Y2()).f81453q.addTextChangedListener(new b(this));
        EditText editText = ((du) Y2()).f81453q.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new l1(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void F5(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(wireGuardVPNBaseFragment, "this$0");
        if (z10) {
            editText.setSelection(((du) wireGuardVPNBaseFragment.Y2()).f81453q.getText().length());
            ((du) wireGuardVPNBaseFragment.Y2()).f81453q.setError((CharSequence) null);
        }
        wireGuardVPNBaseFragment.P3();
    }

    private final void G5() {
        E5();
        J5();
        H5();
        M5();
    }

    private final void H5() {
        ((du) Y2()).f81444h.addTextChangedListener(new c(this));
        EditText editText = ((du) Y2()).f81444h.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new p1(editText, this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if ((r7 <= r4 && r4 <= r2) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void I5(android.widget.EditText r4, com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment r5, android.view.View r6, boolean r7) {
        /*
            java.lang.String r6 = "$it"
            kotlin.jvm.internal.f0.p(r4, r6)
            java.lang.String r6 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r6)
            r6 = 0
            if (r7 == 0) goto L_0x0025
            android.text.Editable r7 = r4.getText()
            int r7 = r7.length()
            r4.setSelection(r7)
        L_0x0018:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81444h
        L_0x0020:
            r4.setError((java.lang.CharSequence) r6)
            goto L_0x0084
        L_0x0025:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81444h
            java.lang.String r4 = r4.getText()
            int r7 = r4.length()
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x003b
            r7 = r0
            goto L_0x003c
        L_0x003b:
            r7 = r1
        L_0x003c:
            if (r7 != 0) goto L_0x0018
            int r7 = f69864cc
            int r2 = f69865dc
            int r3 = r4.length()
            if (r7 > r3) goto L_0x004c
            if (r3 > r2) goto L_0x004c
            r7 = r0
            goto L_0x004d
        L_0x004c:
            r7 = r1
        L_0x004d:
            if (r7 == 0) goto L_0x0061
            int r7 = P7
            int r2 = S7
            int r4 = java.lang.Integer.parseInt(r4)
            if (r7 > r4) goto L_0x005d
            if (r4 > r2) goto L_0x005d
            r4 = r0
            goto L_0x005e
        L_0x005d:
            r4 = r1
        L_0x005e:
            if (r4 == 0) goto L_0x0061
            goto L_0x0018
        L_0x0061:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81444h
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r7 = P7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r1] = r7
            int r7 = S7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r0] = r7
            r7 = 2131953139(0x7f1305f3, float:1.954274E38)
            java.lang.String r6 = r5.getString(r7, r6)
            goto L_0x0020
        L_0x0084:
            r5.P3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.I5(android.widget.EditText, com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment, android.view.View, boolean):void");
    }

    private final void J5() {
        ((du) Y2()).f81456t.addTextChangedListener(new d(this));
        EditText editText = ((du) Y2()).f81456t.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new m1(editText, this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if ((r7 <= r4 && r4 <= r2) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void K5(android.widget.EditText r4, com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment r5, android.view.View r6, boolean r7) {
        /*
            java.lang.String r6 = "$it"
            kotlin.jvm.internal.f0.p(r4, r6)
            java.lang.String r6 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r6)
            r6 = 0
            if (r7 == 0) goto L_0x0025
            android.text.Editable r7 = r4.getText()
            int r7 = r7.length()
            r4.setSelection(r7)
        L_0x0018:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81456t
        L_0x0020:
            r4.setError((java.lang.CharSequence) r6)
            goto L_0x0084
        L_0x0025:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81456t
            java.lang.String r4 = r4.getText()
            int r7 = r4.length()
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x003b
            r7 = r0
            goto L_0x003c
        L_0x003b:
            r7 = r1
        L_0x003c:
            if (r7 != 0) goto L_0x0018
            int r7 = P9
            int r2 = f69867sa
            int r3 = r4.length()
            if (r7 > r3) goto L_0x004c
            if (r3 > r2) goto L_0x004c
            r7 = r0
            goto L_0x004d
        L_0x004c:
            r7 = r1
        L_0x004d:
            if (r7 == 0) goto L_0x0061
            int r7 = M5
            int r2 = G6
            int r4 = java.lang.Integer.parseInt(r4)
            if (r7 > r4) goto L_0x005d
            if (r4 > r2) goto L_0x005d
            r4 = r0
            goto L_0x005e
        L_0x005d:
            r4 = r1
        L_0x005e:
            if (r4 == 0) goto L_0x0061
            goto L_0x0018
        L_0x0061:
            t1.c r4 = r5.Y2()
            gk.du r4 = (gk.du) r4
            com.tplink.design.text.TPTextField r4 = r4.f81456t
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r7 = M5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r1] = r7
            int r7 = G6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r0] = r7
            r7 = 2131953139(0x7f1305f3, float:1.954274E38)
            java.lang.String r6 = r5.getString(r7, r6)
            goto L_0x0020
        L_0x0084:
            r5.P3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment.K5(android.widget.EditText, com.tplink.tpm5.component.more.vpn.view.server.config.WireGuardVPNBaseFragment, android.view.View, boolean):void");
    }

    private final void M5() {
        ((du) Y2()).f81461y.addTextChangedListener(new e(this));
        EditText editText = ((du) Y2()).f81461y.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new a1(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void N5(EditText editText, WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardVPNBaseFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((du) wireGuardVPNBaseFragment.Y2()).f81461y.getText();
            if (!(text.length() == 0) && !wireGuardVPNBaseFragment.C3().A1(text)) {
                tPTextField = ((du) wireGuardVPNBaseFragment.Y2()).f81461y;
                str = wireGuardVPNBaseFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                wireGuardVPNBaseFragment.P3();
            }
        }
        tPTextField = ((du) wireGuardVPNBaseFragment.Y2()).f81461y;
        tPTextField.setError((CharSequence) str);
        wireGuardVPNBaseFragment.P3();
    }

    private final void O5(AccountBean accountBean) {
        AccountItemFragment.a aVar = AccountItemFragment.O2;
        boolean I3 = I3();
        List<AccountBean> list = this.E3;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
        AccountItemFragment a10 = aVar.a(accountBean, "wireguardvpn", I3, (ArrayList) list);
        a10.z4(new f(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, AccountListFragment.class.getName());
    }

    private final void P5(int i10, boolean z10) {
        AccountListFragment.a aVar = AccountListFragment.V2;
        int n12 = C3().n1();
        List<AccountBean> list = this.E3;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
        AccountListFragment a10 = aVar.a(i10, n12, (ArrayList) list, "wireguardvpn", z10);
        a10.b4(new g(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, AccountListFragment.class.getName());
    }

    private final void Q5() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(C3().n1())));
        bVar.B(R.string.common_ok, new t0());
        bVar.s(getString(R.string.common_cancel), new u0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void R5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public static final /* synthetic */ du S4(WireGuardVPNBaseFragment wireGuardVPNBaseFragment) {
        return (du) wireGuardVPNBaseFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void S5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void T5() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).G(R.string.vpn_server_client_access).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).f(R.layout.sheet_vpn_select_options).g(new v0(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        String name = WireGuardVPNServerFragment.class.getName();
        f0.o(name, "WireGuardVPNServerFragment::class.java.name");
        g10.L(childFragmentManager, name);
    }

    /* access modifiers changed from: private */
    public static final void U5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        f0.p(view, "view");
        qt a10 = qt.a(view);
        f0.o(a10, "bind(view)");
        String str = "internet";
        List M = CollectionsKt__CollectionsKt.M(new com.tplink.tpm5.component.more.vpn.bean.b(str, R.string.vpn_server_internet_and_home_network), new com.tplink.tpm5.component.more.vpn.bean.b("home", R.string.vpn_server_home_network_only));
        if (f0.g(((du) wireGuardVPNBaseFragment.Y2()).f81450n.getContent().getText().toString(), wireGuardVPNBaseFragment.getString(R.string.vpn_server_home_network_only))) {
            str = "home";
        }
        com.tplink.tpm5.component.more.vpn.adapter.server.d dVar = new com.tplink.tpm5.component.more.vpn.adapter.server.d(M, str);
        dVar.g(new j1(wireGuardVPNBaseFragment, tPModalBottomSheet));
        a10.f84845b.setAdapter(dVar);
    }

    protected static final int V4() {
        return M3.a();
    }

    /* access modifiers changed from: private */
    public static final void V5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "showClientAccessFragment$lambda$38$lambda$37", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            TPTwoLineItemView tPTwoLineItemView = ((du) wireGuardVPNBaseFragment.Y2()).f81450n;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.bean.VPNOptionBean");
            tPTwoLineItemView.setContentText(((com.tplink.tpm5.component.more.vpn.bean.b) tag).f());
            wireGuardVPNBaseFragment.P3();
            tPModalBottomSheet.dismiss();
        }
    }

    protected static final int W4() {
        return M3.c();
    }

    private final void W5() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.K(getString(R.string.vpn_server_clients_num_title, Integer.valueOf(C3().q1())));
        bVar.m(R.string.vpn_server_clients_num_message);
        bVar.B(R.string.vpn_server_continue_add_account, new w0(this));
        bVar.s(getString(R.string.common_cancel), new x0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void X5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        wireGuardVPNBaseFragment.O5((AccountBean) null);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void Y5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    protected static final int Z4() {
        return M3.e();
    }

    private final void Z5(String str) {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.m(R.string.vpn_server_wire_guard_share_title);
        bVar.B(R.string.wireless_dialog_save_and_share, new t1(this, str));
        bVar.s(getString(R.string.common_cancel), new s0());
        bVar.O();
    }

    protected static final int a5() {
        return M3.g();
    }

    /* access modifiers changed from: private */
    public static final void a6(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, String str, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(str, "$id");
        wireGuardVPNBaseFragment.f69868w3 = str;
        if (wireGuardVPNBaseFragment.I3()) {
            wireGuardVPNBaseFragment.C3().q0(wireGuardVPNBaseFragment.B3());
        } else {
            wireGuardVPNBaseFragment.R3();
        }
        dialogInterface.dismiss();
    }

    protected static final int b5() {
        return M3.i();
    }

    /* access modifiers changed from: private */
    public static final void b6(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    protected static final int c5() {
        return M3.k();
    }

    protected static final int d5() {
        return M3.m();
    }

    protected static final int e5() {
        return M3.o();
    }

    private final void f5() {
        String str;
        ((du) Y2()).f81442f.setActionChecked(!f0.g(D3().getDnsAllowed(), Boolean.FALSE));
        TPTextField tPTextField = ((du) Y2()).f81444h;
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(P7), Integer.valueOf(S7)}, 2));
        f0.o(format, "format(locale, format, *args)");
        tPTextField.setPlaceholderText(format);
        TPTextField tPTextField2 = ((du) Y2()).f81444h;
        Integer keepAlive = D3().getKeepAlive();
        if (keepAlive == null || (str = keepAlive.toString()) == null) {
            str = "25";
        }
        tPTextField2.setText(str);
        ((du) Y2()).f81459w.getContent().setSingleLine(false);
        TPTwoLineItemView tPTwoLineItemView = ((du) Y2()).f81459w;
        String privateKey = D3().getPrivateKey();
        if (privateKey == null) {
            privateKey = C3().s1().getPrivateKey();
        }
        tPTwoLineItemView.setContentText(privateKey);
        ((du) Y2()).f81459w.getEndIcon().setContentDescription(getString(R.string.common_copy));
        ((du) Y2()).f81459w.getEndIcon().setOnClickListener(new y0(this));
        ((du) Y2()).f81460x.getContent().setSingleLine(false);
        TPTwoLineItemView tPTwoLineItemView2 = ((du) Y2()).f81460x;
        String publicKey = D3().getPublicKey();
        if (publicKey == null) {
            publicKey = C3().s1().getPublicKey();
        }
        tPTwoLineItemView2.setContentText(publicKey);
        ((du) Y2()).f81460x.getEndIcon().setContentDescription(getString(R.string.common_copy));
        ((du) Y2()).f81460x.getEndIcon().setOnClickListener(new z0(this));
    }

    /* access modifiers changed from: private */
    public static final void g5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        int i10 = 0;
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "initAdvancedView$lambda$5", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            Object systemService = wireGuardVPNBaseFragment.requireActivity().getSystemService("clipboard");
            f0.n(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(wireGuardVPNBaseFragment.getString(R.string.vpn_wire_guard_private_key), ((du) wireGuardVPNBaseFragment.Y2()).f81459w.getContent().getText()));
            Dialog dialog = wireGuardVPNBaseFragment.getDialog();
            String string = wireGuardVPNBaseFragment.getString(R.string.vpn_server_wire_guard_key_copied, wireGuardVPNBaseFragment.getString(R.string.vpn_wire_guard_private_key));
            TPTopBar W0 = wireGuardVPNBaseFragment.W0();
            if (W0 != null) {
                i10 = W0.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    /* access modifiers changed from: private */
    public static final void h5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        int i10 = 0;
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "initAdvancedView$lambda$6", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            Object systemService = wireGuardVPNBaseFragment.requireActivity().getSystemService("clipboard");
            f0.n(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(wireGuardVPNBaseFragment.getString(R.string.vpn_wire_guard_public_key), ((du) wireGuardVPNBaseFragment.Y2()).f81460x.getContent().getText()));
            Dialog dialog = wireGuardVPNBaseFragment.getDialog();
            String string = wireGuardVPNBaseFragment.getString(R.string.vpn_server_wire_guard_key_copied, wireGuardVPNBaseFragment.getString(R.string.vpn_wire_guard_public_key));
            TPTopBar W0 = wireGuardVPNBaseFragment.W0();
            if (W0 != null) {
                i10 = W0.getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    private final void i5() {
        String str;
        TPTextField tPTextField = ((du) Y2()).f81453q;
        String name = D3().getName();
        if (name == null) {
            name = "";
        }
        tPTextField.setText(name);
        TPTextField tPTextField2 = ((du) Y2()).f81461y;
        String tunnelIp = D3().getTunnelIp();
        if (tunnelIp == null) {
            tunnelIp = G5;
        }
        tPTextField2.setText(tunnelIp);
        TPTextField tPTextField3 = ((du) Y2()).f81456t;
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(M5), Integer.valueOf(G6)}, 2));
        f0.o(format, "format(locale, format, *args)");
        tPTextField3.setPlaceholderText(format);
        TPTextField tPTextField4 = ((du) Y2()).f81456t;
        Integer listenPort = D3().getListenPort();
        if (listenPort == null || (str = listenPort.toString()) == null) {
            str = "51820";
        }
        tPTextField4.setText(str);
        ((du) Y2()).f81450n.setContentText(getString(f0.g(D3().getClientAccessType(), "home") ? R.string.vpn_server_home_network_only : R.string.vpn_server_internet_and_home_network));
    }

    /* access modifiers changed from: private */
    public static final void j5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        Integer o12 = wireGuardVPNBaseFragment.o1();
        if (o12 != null && o12.intValue() == R.drawable.mp_svg_nav_cross) {
            wireGuardVPNBaseFragment.dismiss();
            return;
        }
        wireGuardVPNBaseFragment.U4();
        ((du) wireGuardVPNBaseFragment.Y2()).f81441e.setVisibility(0);
        ((du) wireGuardVPNBaseFragment.Y2()).f81439c.setVisibility(8);
        wireGuardVPNBaseFragment.u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        wireGuardVPNBaseFragment.q2(Integer.valueOf(R.string.common_close));
        if (wireGuardVPNBaseFragment.I3()) {
            wireGuardVPNBaseFragment.D2(wireGuardVPNBaseFragment.getString(R.string.vpn_server_add_vpn, wireGuardVPNBaseFragment.getString(R.string.vpn_wire_guard)));
            ((du) wireGuardVPNBaseFragment.Y2()).f81443g.setVisibility(8);
        } else {
            wireGuardVPNBaseFragment.C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            ((du) wireGuardVPNBaseFragment.Y2()).f81443g.setVisibility(0);
        }
        wireGuardVPNBaseFragment.o2(Integer.valueOf(R.string.common_save));
        wireGuardVPNBaseFragment.V1(new k1(wireGuardVPNBaseFragment));
        wireGuardVPNBaseFragment.P3();
    }

    /* access modifiers changed from: private */
    public static final void k5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        wireGuardVPNBaseFragment.f69868w3 = "";
        wireGuardVPNBaseFragment.T3();
    }

    /* access modifiers changed from: private */
    public static final void l5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        wireGuardVPNBaseFragment.f69868w3 = (!wireGuardVPNBaseFragment.I3() || wireGuardVPNBaseFragment.E3.size() != 1) ? "" : "0";
        wireGuardVPNBaseFragment.T3();
    }

    private final void m5() {
        s5(new com.tplink.tpm5.component.more.vpn.adapter.server.c(this.E3));
        Y4().h(new r1(this));
        Y4().g(new s1(this));
        ((du) Y2()).f81445i.setAdapter(Y4());
        c6();
    }

    /* access modifiers changed from: private */
    public static final void n5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "initPeerListView$lambda$7", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean");
            AccountBean accountBean = (AccountBean) tag;
            if (wireGuardVPNBaseFragment.I3()) {
                wireGuardVPNBaseFragment.Z5(accountBean.getUsername());
                return;
            }
            String str = "";
            if (f0.g(wireGuardVPNBaseFragment.a1(), Boolean.TRUE)) {
                String id2 = accountBean.getId();
                if (id2 != null) {
                    str = id2;
                }
                wireGuardVPNBaseFragment.Z5(str);
                return;
            }
            wireGuardVPNBaseFragment.f69868w3 = str;
            VPNServerViewModel C3 = wireGuardVPNBaseFragment.C3();
            String id3 = accountBean.getId();
            if (id3 != null) {
                str = id3;
            }
            C3.a1(str, false, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void o5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "initPeerListView$lambda$8", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean");
            wireGuardVPNBaseFragment.O5((AccountBean) tag);
        }
    }

    /* access modifiers changed from: private */
    public static final void p5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            if (f0.g(wireGuardVPNBaseFragment.D3().getEnable(), Boolean.TRUE)) {
                wireGuardVPNBaseFragment.Z3();
            } else {
                wireGuardVPNBaseFragment.W3();
            }
        }
    }

    private final void t5() {
        ((du) Y2()).f81442f.setActionCheckedChangeListener(new n1(this));
        ((du) Y2()).f81447k.setOnClickListener(new o1(this));
    }

    /* access modifiers changed from: private */
    public static final void u5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            wireGuardVPNBaseFragment.U4();
            wireGuardVPNBaseFragment.P3();
        }
    }

    /* access modifiers changed from: private */
    public static final void v5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, View view) {
        if (f69866pc == null) {
            f69866pc = new sb.c();
        }
        if (!f69866pc.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/config/WireGuardVPNBaseFragment", "setAdvancedViewListener$lambda$27", new Object[]{view}))) {
            f0.p(wireGuardVPNBaseFragment, "this$0");
            wireGuardVPNBaseFragment.U4();
            x2.b bVar = new x2.b(wireGuardVPNBaseFragment.requireContext());
            bVar.d(false);
            Boolean a12 = wireGuardVPNBaseFragment.a1();
            Boolean bool = Boolean.TRUE;
            bVar.J(f0.g(a12, bool) ? R.string.vpn_server_wire_guard_save_key_title : R.string.vpn_server_wire_guard_renew_ket_title);
            bVar.m(R.string.vpn_server_wire_guard_renew_key_message);
            bVar.B(f0.g(wireGuardVPNBaseFragment.a1(), bool) ? R.string.vpn_server_wire_guard_renew_and_save : R.string.vpn_server_wire_guard_renew, new r0(wireGuardVPNBaseFragment));
            bVar.s(wireGuardVPNBaseFragment.getString(R.string.common_cancel), new c1());
            bVar.O();
        }
    }

    /* access modifiers changed from: private */
    public static final void w5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        wireGuardVPNBaseFragment.C3().k2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void x5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void y5() {
        ((du) Y2()).f81454r.setActionCheckedChangeListener(new b1(this));
        ((du) Y2()).f81450n.setOnClickListener(new d1(this));
        ((du) Y2()).f81440d.setOnClickListener(new e1(this));
        ((du) Y2()).f81458v.setOnClickListener(new f1(this));
        ((du) Y2()).f81438b.setOnClickListener(new g1(this));
    }

    /* access modifiers changed from: private */
    public static final void z5(WireGuardVPNBaseFragment wireGuardVPNBaseFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(wireGuardVPNBaseFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        wireGuardVPNBaseFragment.U3(!z10);
        if (z11) {
            wireGuardVPNBaseFragment.U4();
            wireGuardVPNBaseFragment.P3();
        }
    }

    /* access modifiers changed from: protected */
    public void F3() {
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_wire_guard_vpn_server));
        b2(new h1(this));
        V1(new i1(this));
    }

    /* access modifiers changed from: protected */
    public void H3() {
        super.H3();
        List<AccountBean> accountList = D3().getAccountList();
        if (accountList != null) {
            this.E3.addAll(accountList);
        }
        i5();
        f5();
        m5();
        G5();
        y5();
        t5();
        if (I3()) {
            D2(getString(R.string.vpn_server_add_vpn, getString(R.string.vpn_wire_guard)));
            ((du) Y2()).f81453q.requestFocus();
            com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            ((du) Y2()).f81454r.setVisibility(0);
            TPSingleLineItemView tPSingleLineItemView = ((du) Y2()).f81454r;
            Boolean enable = D3().getEnable();
            tPSingleLineItemView.setActionChecked(enable != null ? enable.booleanValue() : false);
            ((du) Y2()).f81460x.K(true);
            ((du) Y2()).f81447k.setVisibility(0);
            ((du) Y2()).f81443g.setVisibility(0);
            ((du) Y2()).f81443g.setOnClickListener(new q1(this));
        }
        if (f0.g(D3().getEnable(), Boolean.FALSE)) {
            U3(true);
        }
    }

    /* access modifiers changed from: protected */
    public final void L5(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f69868w3 = str;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: T4 */
    public du G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        du a10 = du.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public final void U4() {
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        ((du) Y2()).f81453q.clearFocus();
        ((du) Y2()).f81461y.clearFocus();
        ((du) Y2()).f81456t.clearFocus();
        ((du) Y2()).f81444h.clearFocus();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final List<AccountBean> X4() {
        return this.E3;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.tplink.tpm5.component.more.vpn.adapter.server.c Y4() {
        com.tplink.tpm5.component.more.vpn.adapter.server.c cVar = this.V2;
        if (cVar != null) {
            return cVar;
        }
        f0.S("adapter");
        return null;
    }

    /* access modifiers changed from: protected */
    public final void c6() {
        TPTwoLineItemView tPTwoLineItemView = ((du) Y2()).f81458v;
        s0 s0Var = s0.f92571a;
        int i10 = 0;
        String format = String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.E3.size())}, 1));
        f0.o(format, "format(locale, format, *args)");
        tPTwoLineItemView.setContentText(format);
        ((du) Y2()).f81446j.setVisibility(this.E3.isEmpty() ? 0 : 8);
        RecyclerView recyclerView = ((du) Y2()).f81445i;
        if (this.E3.isEmpty()) {
            i10 = 8;
        }
        recyclerView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        super.q3(bundle);
        C3().k1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String q5() {
        return this.f69868w3;
    }

    /* access modifiers changed from: protected */
    public final void r5(@NotNull List<AccountBean> list) {
        f0.p(list, "<set-?>");
        this.E3 = list;
    }

    /* access modifiers changed from: protected */
    public final void s5(@NotNull com.tplink.tpm5.component.more.vpn.adapter.server.c cVar) {
        f0.p(cVar, "<set-?>");
        this.V2 = cVar;
    }
}
