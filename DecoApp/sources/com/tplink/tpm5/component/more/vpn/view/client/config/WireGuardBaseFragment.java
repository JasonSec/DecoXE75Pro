package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.x;
import b.b;
import com.alibaba.android.arouter.utils.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.media.l;
import com.tplink.apps.design.media.o;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.detail.VPNScanActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel;
import gk.cu;
import gm.l;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\f\b&\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\bS\u0010TJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\u0012\u0010&\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u001a\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010*\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\b\u0010+\u001a\u00020\u0003H\u0014J\b\u0010,\u001a\u00020\u0003H\u0004J\b\u0010-\u001a\u00020\u0003H\u0004J\b\u0010.\u001a\u00020\u001fH\u0004J\b\u0010/\u001a\u00020\u001fH\u0004J\b\u00100\u001a\u00020\u0003H$J\b\u00101\u001a\u00020\u0003H$J\b\u00102\u001a\u00020\u0003H$J\b\u00103\u001a\u00020\u0010H$R\u001b\u00109\u001a\u0002048DX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010C\u001a\u00020\u00108\u0004@\u0004X.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010J\u001a\u00020\u001f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006W"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardBaseFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/cu;", "Lkotlin/d1;", "l5", "N4", "P4", "M4", "O4", "Landroid/net/Uri;", "document", "L4", "j5", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "o4", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "analysisData", "y4", "E4", "H4", "F4", "I4", "G4", "J4", "K4", "A4", "C4", "B4", "z4", "D4", "", "V4", "T4", "W4", "U4", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "X3", "q3", "o5", "b5", "Y4", "S4", "R4", "X4", "g5", "h5", "Z3", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "V1", "Lkotlin/p;", "x4", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/WireGuardVPNClientViewModel;", "viewModel", "b2", "Landroidx/activity/result/g;", "scanQrCodeLauncher", "i2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "s4", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "i5", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V", "serverSetting", "v2", "Z", "Q4", "()Z", "e5", "(Z)V", "isAddServer", "", "w2", "Ljava/lang/String;", "b4", "()Ljava/lang/String;", "f5", "(Ljava/lang/String;)V", "currentId", "<init>", "()V", "x2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WireGuardBaseFragment extends BaseMvvmModalSheet<cu> {
    /* access modifiers changed from: private */
    @NotNull
    public static final String E3 = "^[a-zA-Z0-9`%\\-~!#$^()_'{} @&]{1,64}$";
    /* access modifiers changed from: private */
    public static final int E4 = 1420;
    /* access modifiers changed from: private */
    public static final int G5 = 1;
    /* access modifiers changed from: private */
    public static final int G6 = 25;
    /* access modifiers changed from: private */
    @NotNull
    public static final String M3 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:?@]+$";
    /* access modifiers changed from: private */
    public static final int M4 = 64;
    /* access modifiers changed from: private */
    public static final int M5 = 65535;
    /* access modifiers changed from: private */
    @NotNull
    public static final String O2 = "CURRENT_VPN_SERVER_ID";
    /* access modifiers changed from: private */
    public static final int P7 = 1;
    /* access modifiers changed from: private */
    public static final int P9 = 44;
    /* access modifiers changed from: private */
    public static final int S4 = 1500;
    /* access modifiers changed from: private */
    public static final int S7 = 65535;
    /* access modifiers changed from: private */
    @NotNull
    public static final String V2 = ".conf";
    /* access modifiers changed from: private */

    /* renamed from: cc  reason: collision with root package name */
    public static final int f69531cc = 5;
    /* access modifiers changed from: private */

    /* renamed from: dc  reason: collision with root package name */
    public static final int f69532dc = 2;
    /* access modifiers changed from: private */

    /* renamed from: pc  reason: collision with root package name */
    public static final int f69533pc = 4;
    /* access modifiers changed from: private */

    /* renamed from: sa  reason: collision with root package name */
    public static final int f69534sa = 5;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public static final int f69535w3 = 64;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    public static final a f69536x2 = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final String f69537y2 = "VPN_SERVER_DATA";
    @NotNull
    private final p V1 = r.a(new WireGuardBaseFragment$viewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    private g<Intent> f69538b2;

    /* renamed from: i2  reason: collision with root package name */
    protected ServerSettingBean f69539i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f69540v2 = true;
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private String f69541w2 = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b3\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bA\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u0010\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0014\u0010\u0004\u0012\u0004\b\u0016\u0010\b\u001a\u0004\b\u0015\u0010\u0006R \u0010\u0017\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0017\u0010\u0004\u0012\u0004\b\u0019\u0010\b\u001a\u0004\b\u0018\u0010\u0006R \u0010\u001a\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b\u001a\u0010\u0011\u0012\u0004\b\u001c\u0010\b\u001a\u0004\b\u001b\u0010\u0012R \u0010\u001d\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b\u001d\u0010\u0011\u0012\u0004\b\u001f\u0010\b\u001a\u0004\b\u001e\u0010\u0012R \u0010 \u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b \u0010\u0011\u0012\u0004\b\"\u0010\b\u001a\u0004\b!\u0010\u0012R \u0010#\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b#\u0010\u0011\u0012\u0004\b%\u0010\b\u001a\u0004\b$\u0010\u0012R \u0010&\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b&\u0010\u0011\u0012\u0004\b(\u0010\b\u001a\u0004\b'\u0010\u0012R \u0010)\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b)\u0010\u0011\u0012\u0004\b+\u0010\b\u001a\u0004\b*\u0010\u0012R \u0010,\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b,\u0010\u0011\u0012\u0004\b.\u0010\b\u001a\u0004\b-\u0010\u0012R \u0010/\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b/\u0010\u0011\u0012\u0004\b1\u0010\b\u001a\u0004\b0\u0010\u0012R \u00102\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b2\u0010\u0011\u0012\u0004\b4\u0010\b\u001a\u0004\b3\u0010\u0012R \u00105\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b5\u0010\u0011\u0012\u0004\b7\u0010\b\u001a\u0004\b6\u0010\u0012R \u00108\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b8\u0010\u0011\u0012\u0004\b:\u0010\b\u001a\u0004\b9\u0010\u0012R \u0010;\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b;\u0010\u0011\u0012\u0004\b=\u0010\b\u001a\u0004\b<\u0010\u0012R \u0010>\u001a\u00020\u000f8\u0004XD¢\u0006\u0012\n\u0004\b>\u0010\u0011\u0012\u0004\b@\u0010\b\u001a\u0004\b?\u0010\u0012¨\u0006B"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardBaseFragment$a;", "", "", "VPN_SERVER_DATA", "Ljava/lang/String;", "K", "()Ljava/lang/String;", "getVPN_SERVER_DATA$annotations", "()V", "CURRENT_VPN_SERVER_ID", "a", "getCURRENT_VPN_SERVER_ID$annotations", "VALID_FILE_TYPE", "E", "getVALID_FILE_TYPE$annotations", "", "VALID_VPN_NAME_LENGTH", "I", "()I", "getVALID_VPN_NAME_LENGTH$annotations", "REX_VPN_NAME", "C", "getREX_VPN_NAME$annotations", "REX_VPN_KEY", "A", "getREX_VPN_KEY$annotations", "DEFAULT_MTU_SIZE", "c", "getDEFAULT_MTU_SIZE$annotations", "MIN_MTU_SIZE", "u", "getMIN_MTU_SIZE$annotations", "MAX_MTU_SIZE", "k", "getMAX_MTU_SIZE$annotations", "MIN_PORT", "y", "getMIN_PORT$annotations", "MAX_PORT", "q", "getMAX_PORT$annotations", "KEEP_ALIVE_DEFAULT_VALUE", "e", "getKEEP_ALIVE_DEFAULT_VALUE$annotations", "MIN_KEEP_ALIVE", "s", "getMIN_KEEP_ALIVE$annotations", "MAX_KEEP_ALIVE", "i", "getMAX_KEEP_ALIVE$annotations", "VALID_KEY_LENGTH", "G", "getVALID_KEY_LENGTH$annotations", "MAX_PERSISTENT_ALIVE_LENGTH", "o", "getMAX_PERSISTENT_ALIVE_LENGTH$annotations", "MAX_END_PORT_LENGTH", "g", "getMAX_END_PORT_LENGTH$annotations", "MIN_MTU_SIZE_LENGTH", "w", "getMIN_MTU_SIZE_LENGTH$annotations", "MAX_MTU_SIZE_LENGTH", "m", "getMAX_MTU_SIZE_LENGTH$annotations", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        protected static /* synthetic */ void B() {
        }

        @JvmStatic
        protected static /* synthetic */ void D() {
        }

        @JvmStatic
        protected static /* synthetic */ void F() {
        }

        @JvmStatic
        protected static /* synthetic */ void H() {
        }

        @JvmStatic
        protected static /* synthetic */ void J() {
        }

        @JvmStatic
        protected static /* synthetic */ void L() {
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

        @JvmStatic
        protected static /* synthetic */ void v() {
        }

        @JvmStatic
        protected static /* synthetic */ void x() {
        }

        @JvmStatic
        protected static /* synthetic */ void z() {
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String A() {
            return WireGuardBaseFragment.M3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String C() {
            return WireGuardBaseFragment.E3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String E() {
            return WireGuardBaseFragment.V2;
        }

        /* access modifiers changed from: protected */
        public final int G() {
            return WireGuardBaseFragment.P9;
        }

        /* access modifiers changed from: protected */
        public final int I() {
            return WireGuardBaseFragment.f69535w3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String K() {
            return WireGuardBaseFragment.f69537y2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String a() {
            return WireGuardBaseFragment.O2;
        }

        /* access modifiers changed from: protected */
        public final int c() {
            return WireGuardBaseFragment.E4;
        }

        /* access modifiers changed from: protected */
        public final int e() {
            return WireGuardBaseFragment.G6;
        }

        /* access modifiers changed from: protected */
        public final int g() {
            return WireGuardBaseFragment.f69531cc;
        }

        /* access modifiers changed from: protected */
        public final int i() {
            return WireGuardBaseFragment.S7;
        }

        /* access modifiers changed from: protected */
        public final int k() {
            return WireGuardBaseFragment.S4;
        }

        /* access modifiers changed from: protected */
        public final int m() {
            return WireGuardBaseFragment.f69533pc;
        }

        /* access modifiers changed from: protected */
        public final int o() {
            return WireGuardBaseFragment.f69534sa;
        }

        /* access modifiers changed from: protected */
        public final int q() {
            return WireGuardBaseFragment.M5;
        }

        /* access modifiers changed from: protected */
        public final int s() {
            return WireGuardBaseFragment.P7;
        }

        /* access modifiers changed from: protected */
        public final int u() {
            return WireGuardBaseFragment.M4;
        }

        /* access modifiers changed from: protected */
        public final int w() {
            return WireGuardBaseFragment.f69532dc;
        }

        /* access modifiers changed from: protected */
        public final int y() {
            return WireGuardBaseFragment.G5;
        }
    }

    private final void A4(ServerSettingBean serverSettingBean) {
        C4(serverSettingBean);
        B4(serverSettingBean);
        z4(serverSettingBean);
        D4(serverSettingBean);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void B4(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r4) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getSecondaryDnsServer()
            r1 = 0
            if (r0 == 0) goto L_0x0029
            t1.c r2 = r3.Y2()
            gk.cu r2 = (gk.cu) r2
            com.tplink.design.text.TPTextField r2 = r2.f81141e
            r2.setText(r0)
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81141e
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0029
            r0.requestFocus()
            r0.clearFocus()
            kotlin.d1 r0 = kotlin.d1.f92397a
            goto L_0x002a
        L_0x0029:
            r0 = r1
        L_0x002a:
            java.lang.String r2 = ""
            if (r0 != 0) goto L_0x0039
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81141e
            r0.setText(r2)
        L_0x0039:
            java.lang.String r4 = r4.getFirstDnsServer()
            if (r4 == 0) goto L_0x0061
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81140d
            r0.setText(r4)
            t1.c r4 = r3.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81140d
            android.widget.EditText r4 = r4.getEditText()
            if (r4 == 0) goto L_0x0061
            r4.requestFocus()
            r4.clearFocus()
            kotlin.d1 r4 = kotlin.d1.f92397a
            r1 = r4
        L_0x0061:
            if (r1 != 0) goto L_0x006e
            t1.c r4 = r3.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81140d
            r4.setText(r2)
        L_0x006e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.B4(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):void");
    }

    private final void C4(ServerSettingBean serverSettingBean) {
        Integer mtuSize = serverSettingBean.getMtuSize();
        d1 d1Var = null;
        if (mtuSize != null) {
            ((cu) Y2()).f81148l.setText(String.valueOf(mtuSize.intValue()));
            EditText editText = ((cu) Y2()).f81148l.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81148l.setText("");
        }
    }

    private final void D4(ServerSettingBean serverSettingBean) {
        String privateKey = serverSettingBean.getPrivateKey();
        d1 d1Var = null;
        if (privateKey != null) {
            ((cu) Y2()).f81153q.setText(privateKey);
            EditText editText = ((cu) Y2()).f81153q.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81153q.setText("");
        }
    }

    private final void E4(ServerSettingBean serverSettingBean) {
        Boolean natEnable = serverSettingBean.getNatEnable();
        if (natEnable != null) {
            ((cu) Y2()).f81149m.setActionChecked(natEnable.booleanValue());
        }
    }

    private final void F4(ServerSettingBean serverSettingBean) {
        Integer keepAlive = serverSettingBean.getKeepAlive();
        d1 d1Var = null;
        if (keepAlive != null) {
            ((cu) Y2()).f81151o.setText(String.valueOf(keepAlive.intValue()));
            EditText editText = ((cu) Y2()).f81151o.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81151o.setText("");
        }
    }

    private final void G4(ServerSettingBean serverSettingBean) {
        String allowIps = serverSettingBean.getAllowIps();
        d1 d1Var = null;
        if (allowIps != null) {
            ((cu) Y2()).f81139c.setText(allowIps);
            EditText editText = ((cu) Y2()).f81139c.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81139c.setText("");
        }
    }

    private final void H4(ServerSettingBean serverSettingBean) {
        F4(serverSettingBean);
        I4(serverSettingBean);
        G4(serverSettingBean);
        K4(serverSettingBean);
        J4(serverSettingBean);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I4(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r4) {
        /*
            r3 = this;
            java.lang.Integer r0 = r4.getEndpointPort()
            r1 = 0
            if (r0 == 0) goto L_0x0031
            int r0 = r0.intValue()
            t1.c r2 = r3.Y2()
            gk.cu r2 = (gk.cu) r2
            com.tplink.design.text.TPTextField r2 = r2.f81144h
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.setText(r0)
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81144h
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0031
            r0.requestFocus()
            r0.clearFocus()
            kotlin.d1 r0 = kotlin.d1.f92397a
            goto L_0x0032
        L_0x0031:
            r0 = r1
        L_0x0032:
            java.lang.String r2 = ""
            if (r0 != 0) goto L_0x0041
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81144h
            r0.setText(r2)
        L_0x0041:
            java.lang.String r4 = r4.getEndpointAddress()
            if (r4 == 0) goto L_0x0069
            t1.c r0 = r3.Y2()
            gk.cu r0 = (gk.cu) r0
            com.tplink.design.text.TPTextField r0 = r0.f81143g
            r0.setText(r4)
            t1.c r4 = r3.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81143g
            android.widget.EditText r4 = r4.getEditText()
            if (r4 == 0) goto L_0x0069
            r4.requestFocus()
            r4.clearFocus()
            kotlin.d1 r4 = kotlin.d1.f92397a
            r1 = r4
        L_0x0069:
            if (r1 != 0) goto L_0x0076
            t1.c r4 = r3.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81143g
            r4.setText(r2)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.I4(com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):void");
    }

    private final void J4(ServerSettingBean serverSettingBean) {
        String publicKey = serverSettingBean.getPublicKey();
        d1 d1Var = null;
        if (publicKey != null) {
            ((cu) Y2()).f81154r.setText(publicKey);
            EditText editText = ((cu) Y2()).f81154r.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81154r.setText("");
        }
    }

    private final void K4(ServerSettingBean serverSettingBean) {
        String psk;
        ClientIpSecBean ipSec = serverSettingBean.getIpSec();
        d1 d1Var = null;
        if (!(ipSec == null || (psk = ipSec.getPsk()) == null)) {
            ((cu) Y2()).f81152p.setText(psk);
            EditText editText = ((cu) Y2()).f81152p.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81152p.setText("");
        }
    }

    private final void L4(Uri uri) {
        if (uri != null) {
            WireGuardVPNClientViewModel x42 = x4();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            String a02 = x42.a0(requireContext, uri);
            int r32 = StringsKt__StringsKt.r3(a02, b.f17338h, 0, false, 6, (Object) null);
            if (r32 > 0) {
                String substring = a02.substring(r32);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                String lowerCase = substring.toLowerCase(Locale.ROOT);
                f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (f0.g(lowerCase, V2)) {
                    WireGuardVPNClientViewModel x43 = x4();
                    Context requireContext2 = requireContext();
                    f0.o(requireContext2, "requireContext()");
                    x43.p1(requireContext2, uri);
                    return;
                }
            }
            j5();
        }
    }

    private final void M4() {
        String str;
        String str2;
        String str3;
        String num;
        ((cu) Y2()).f81140d.setHint((CharSequence) getString(R.string.vpn_client_wire_guard_dns, 1));
        ((cu) Y2()).f81141e.setHint((CharSequence) getString(R.string.vpn_client_wire_guard_dns, 2));
        TPTextField tPTextField = ((cu) Y2()).f81157u;
        String name = s4().getName();
        String str4 = "";
        if (name == null) {
            name = str4;
        }
        tPTextField.setText(name);
        ((cu) Y2()).f81149m.setActionChecked(true ^ f0.g(s4().getNatEnable(), Boolean.FALSE));
        TPTextField tPTextField2 = ((cu) Y2()).f81153q;
        String privateKey = s4().getPrivateKey();
        if (privateKey == null) {
            privateKey = str4;
        }
        tPTextField2.setText(privateKey);
        TPTextField tPTextField3 = ((cu) Y2()).f81138b;
        String address = s4().getAddress();
        if (address == null) {
            address = str4;
        }
        tPTextField3.setText(address);
        TPTextField tPTextField4 = ((cu) Y2()).f81140d;
        String firstDnsServer = s4().getFirstDnsServer();
        if (firstDnsServer == null) {
            firstDnsServer = str4;
        }
        tPTextField4.setText(firstDnsServer);
        TPTextField tPTextField5 = ((cu) Y2()).f81141e;
        String secondaryDnsServer = s4().getSecondaryDnsServer();
        if (secondaryDnsServer == null) {
            secondaryDnsServer = str4;
        }
        tPTextField5.setText(secondaryDnsServer);
        TPTextField tPTextField6 = ((cu) Y2()).f81148l;
        Integer mtuSize = s4().getMtuSize();
        if (mtuSize == null || (str = mtuSize.toString()) == null) {
            str = this.f69540v2 ? String.valueOf(E4) : str4;
        }
        tPTextField6.setText(str);
        TPTextField tPTextField7 = ((cu) Y2()).f81154r;
        String publicKey = s4().getPublicKey();
        if (publicKey == null) {
            publicKey = str4;
        }
        tPTextField7.setText(publicKey);
        TPTextField tPTextField8 = ((cu) Y2()).f81152p;
        ClientIpSecBean ipSec = s4().getIpSec();
        if (ipSec == null || (str2 = ipSec.getPsk()) == null) {
            str2 = str4;
        }
        tPTextField8.setText(str2);
        TPTextField tPTextField9 = ((cu) Y2()).f81139c;
        String allowIps = s4().getAllowIps();
        if (allowIps == null) {
            allowIps = str4;
        }
        tPTextField9.setText(allowIps);
        TPTextField tPTextField10 = ((cu) Y2()).f81143g;
        String endpointAddress = s4().getEndpointAddress();
        if (endpointAddress == null) {
            endpointAddress = str4;
        }
        tPTextField10.setText(endpointAddress);
        TPTextField tPTextField11 = ((cu) Y2()).f81144h;
        Integer endpointPort = s4().getEndpointPort();
        if (!(endpointPort == null || (num = endpointPort.toString()) == null)) {
            str4 = num;
        }
        tPTextField11.setText(str4);
        TPTextField tPTextField12 = ((cu) Y2()).f81151o;
        Integer keepAlive = s4().getKeepAlive();
        if (keepAlive == null || (str3 = keepAlive.toString()) == null) {
            str3 = String.valueOf(G6);
        }
        tPTextField12.setText(str3);
    }

    private final void N4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ServerSettingBean serverSettingBean = (ServerSettingBean) arguments.getParcelable(f69537y2);
            if (serverSettingBean == null) {
                serverSettingBean = new ServerSettingBean((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null);
            }
            i5(serverSettingBean);
            this.f69540v2 = s4().getId() == null;
            String string = arguments.getString(O2, "");
            f0.o(string, "bundle.getString(CURRENT_VPN_SERVER_ID, \"\")");
            this.f69541w2 = string;
        }
        this.f69538b2 = o4();
    }

    private final void O4() {
        String vendors;
        int i10;
        TPTextField tPTextField;
        if (x4().s0() && (vendors = s4().getVendors()) != null) {
            switch (vendors.hashCode()) {
                case -1896108446:
                    if (vendors.equals("ipvanish")) {
                        tPTextField = ((cu) Y2()).f81157u;
                        i10 = R.string.vpn_client_ipvanish;
                        break;
                    } else {
                        return;
                    }
                case -220784900:
                    if (vendors.equals("purevpn")) {
                        tPTextField = ((cu) Y2()).f81157u;
                        i10 = R.string.vpn_client_pure_vpn;
                        break;
                    } else {
                        return;
                    }
                case 1472291215:
                    if (vendors.equals("surfshark")) {
                        tPTextField = ((cu) Y2()).f81157u;
                        i10 = R.string.vpn_client_surk_shark;
                        break;
                    } else {
                        return;
                    }
                case 2127370337:
                    if (vendors.equals("nordvpn")) {
                        tPTextField = ((cu) Y2()).f81157u;
                        i10 = R.string.vpn_client_nord_vpn;
                        break;
                    } else {
                        return;
                    }
                default:
                    return;
            }
            tPTextField.setPlaceholderText(getString(i10));
        }
    }

    private final void P4() {
        if (!this.f69540v2) {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
            ((cu) Y2()).f81142f.setVisibility(0);
        }
        M4();
        O4();
        g5();
        h5();
        h2(Boolean.FALSE);
    }

    private final boolean T4() {
        String text = ((cu) Y2()).f81153q.getText();
        if (!(text.length() == 0) && x4().x0(text)) {
            String text2 = ((cu) Y2()).f81138b.getText();
            if (!(text2.length() == 0) && x4().p0(text2)) {
                String text3 = ((cu) Y2()).f81140d.getText();
                if ((text3.length() > 0) && !x4().m0(text3)) {
                    return false;
                }
                String text4 = ((cu) Y2()).f81141e.getText();
                if ((text4.length() > 0) && !x4().m0(text4)) {
                    return false;
                }
                String text5 = ((cu) Y2()).f81148l.getText();
                if (text5.length() == 0) {
                    return true;
                }
                int i10 = f69532dc;
                int i11 = f69533pc;
                int length = text5.length();
                if (i10 <= length && length <= i11) {
                    int i12 = M4;
                    int i13 = S4;
                    int parseInt = Integer.parseInt(text5);
                    if (i12 <= parseInt && parseInt <= i13) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    private final boolean U4() {
        String num;
        if (!f0.g(((cu) Y2()).f81153q.getText(), s4().getPrivateKey()) || !f0.g(((cu) Y2()).f81138b.getText(), s4().getAddress())) {
            return true;
        }
        String text = ((cu) Y2()).f81140d.getText();
        String firstDnsServer = s4().getFirstDnsServer();
        String str = "";
        if (firstDnsServer == null) {
            firstDnsServer = str;
        }
        if (!f0.g(text, firstDnsServer)) {
            return true;
        }
        String text2 = ((cu) Y2()).f81141e.getText();
        String secondaryDnsServer = s4().getSecondaryDnsServer();
        if (secondaryDnsServer == null) {
            secondaryDnsServer = str;
        }
        if (!f0.g(text2, secondaryDnsServer)) {
            return true;
        }
        String text3 = ((cu) Y2()).f81148l.getText();
        Integer mtuSize = s4().getMtuSize();
        if (!(mtuSize == null || (num = mtuSize.toString()) == null)) {
            str = num;
        }
        return !f0.g(text3, str);
    }

    private final boolean V4() {
        int i10;
        String text = ((cu) Y2()).f81154r.getText();
        if (!(text.length() == 0) && x4().x0(text)) {
            String text2 = ((cu) Y2()).f81152p.getText();
            if ((text2.length() > 0) && !x4().x0(text2)) {
                return false;
            }
            String text3 = ((cu) Y2()).f81139c.getText();
            if (!(text3.length() == 0) && x4().l0(text3)) {
                String text4 = ((cu) Y2()).f81143g.getText();
                if (!(text4.length() == 0) && (x4().m0(text4) || x4().n0(text4))) {
                    String text5 = ((cu) Y2()).f81144h.getText();
                    if (!(text5.length() == 0) && text5.length() <= (i10 = f69531cc)) {
                        int i11 = G5;
                        int i12 = M5;
                        int parseInt = Integer.parseInt(text5);
                        if (i11 <= parseInt && parseInt <= i12) {
                            String text6 = ((cu) Y2()).f81151o.getText();
                            if ((text6.length() > 0) && text6.length() <= i10) {
                                int i13 = P7;
                                int i14 = S7;
                                int parseInt2 = Integer.parseInt(text6);
                                if (i13 <= parseInt2 && parseInt2 <= i14) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final boolean W4() {
        String str;
        if (!f0.g(((cu) Y2()).f81154r.getText(), s4().getPublicKey())) {
            return true;
        }
        String text = ((cu) Y2()).f81152p.getText();
        ClientIpSecBean ipSec = s4().getIpSec();
        if (ipSec == null || (str = ipSec.getPsk()) == null) {
            str = "";
        }
        if (!f0.g(text, str) || !f0.g(((cu) Y2()).f81139c.getText(), s4().getAllowIps()) || !f0.g(((cu) Y2()).f81143g.getText(), s4().getEndpointAddress())) {
            return true;
        }
        String text2 = ((cu) Y2()).f81144h.getText();
        Integer endpointPort = s4().getEndpointPort();
        String str2 = null;
        if (!f0.g(text2, endpointPort != null ? endpointPort.toString() : null)) {
            return true;
        }
        String text3 = ((cu) Y2()).f81151o.getText();
        Integer keepAlive = s4().getKeepAlive();
        if (keepAlive != null) {
            str2 = keepAlive.toString();
        }
        return !f0.g(text3, str2);
    }

    /* access modifiers changed from: private */
    public static final void Y3(WireGuardBaseFragment wireGuardBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(wireGuardBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        if (wireGuardBaseFragment.f69540v2) {
            wireGuardBaseFragment.x4().N(wireGuardBaseFragment.Z3(), wireGuardBaseFragment.requireActivity() instanceof VPNClientActivity);
        } else if (f0.g(wireGuardBaseFragment.s4().getId(), wireGuardBaseFragment.f69541w2)) {
            wireGuardBaseFragment.l5();
        } else {
            wireGuardBaseFragment.x4().C0(wireGuardBaseFragment.Z3());
            wireGuardBaseFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z4(WireGuardBaseFragment wireGuardBaseFragment) {
        f0.p(wireGuardBaseFragment, "this$0");
        wireGuardBaseFragment.x4().setCameraPermissionApply();
    }

    @NotNull
    protected static final String a4() {
        return f69536x2.a();
    }

    /* access modifiers changed from: private */
    public static final void a5(WireGuardBaseFragment wireGuardBaseFragment) {
        f0.p(wireGuardBaseFragment, "this$0");
        g<Intent> gVar = wireGuardBaseFragment.f69538b2;
        if (gVar == null) {
            f0.S("scanQrCodeLauncher");
            gVar = null;
        }
        gVar.b(new Intent(wireGuardBaseFragment.requireContext(), VPNScanActivity.class));
    }

    protected static final int c4() {
        return f69536x2.c();
    }

    /* access modifiers changed from: private */
    public static final void c5(WireGuardBaseFragment wireGuardBaseFragment) {
        f0.p(wireGuardBaseFragment, "this$0");
        wireGuardBaseFragment.x4().W0();
    }

    protected static final int d4() {
        return f69536x2.e();
    }

    /* access modifiers changed from: private */
    public static final void d5(WireGuardBaseFragment wireGuardBaseFragment, Uri uri) {
        f0.p(wireGuardBaseFragment, "this$0");
        wireGuardBaseFragment.L4(uri);
    }

    protected static final int e4() {
        return f69536x2.g();
    }

    protected static final int f4() {
        return f69536x2.i();
    }

    protected static final int g4() {
        return f69536x2.k();
    }

    protected static final int h4() {
        return f69536x2.m();
    }

    protected static final int i4() {
        return f69536x2.o();
    }

    protected static final int j4() {
        return f69536x2.q();
    }

    /* access modifiers changed from: private */
    public final void j5() {
        x2.b bVar = new x2.b(requireContext());
        bVar.m(R.string.vpn_client_wire_guard_invalid_config_file);
        bVar.B(R.string.common_ok, new h0());
        bVar.O();
    }

    protected static final int k4() {
        return f69536x2.s();
    }

    /* access modifiers changed from: private */
    public static final void k5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    protected static final int l4() {
        return f69536x2.u();
    }

    private final void l5() {
        x2.b bVar = new x2.b(requireContext());
        bVar.J(R.string.vpn_server_update_title);
        bVar.m(R.string.vpn_server_update_message);
        bVar.B(R.string.update, new d0(this));
        bVar.s(getString(R.string.common_cancel), new e0());
        bVar.O();
    }

    protected static final int m4() {
        return f69536x2.w();
    }

    /* access modifiers changed from: private */
    public static final void m5(WireGuardBaseFragment wireGuardBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardBaseFragment, "this$0");
        wireGuardBaseFragment.x4().C0(wireGuardBaseFragment.Z3());
        dialogInterface.dismiss();
        wireGuardBaseFragment.dismiss();
    }

    protected static final int n4() {
        return f69536x2.y();
    }

    /* access modifiers changed from: private */
    public static final void n5(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final g<Intent> o4() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new c0(this));
        f0.o(registerForActivityResult, "registerForActivityResul…}\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void p4(WireGuardBaseFragment wireGuardBaseFragment, ActivityResult activityResult) {
        Intent b10;
        ServerSettingBean serverSettingBean;
        f0.p(wireGuardBaseFragment, "this$0");
        f0.p(activityResult, "result");
        if (activityResult.c() == -1 && activityResult.b() != null && (b10 = activityResult.b()) != null && (serverSettingBean = (ServerSettingBean) b10.getParcelableExtra(VPNScanActivity.f69637i1)) != null) {
            wireGuardBaseFragment.y4(serverSettingBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void p5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    protected static final String q4() {
        return f69536x2.A();
    }

    @NotNull
    protected static final String r4() {
        return f69536x2.C();
    }

    @NotNull
    protected static final String t4() {
        return f69536x2.E();
    }

    protected static final int u4() {
        return f69536x2.G();
    }

    protected static final int v4() {
        return f69536x2.I();
    }

    @NotNull
    protected static final String w4() {
        return f69536x2.K();
    }

    /* access modifiers changed from: private */
    public final void y4(ServerSettingBean serverSettingBean) {
        View currentFocus;
        E4(serverSettingBean);
        H4(serverSettingBean);
        A4(serverSettingBean);
        ((cu) Y2()).f81155s.P(0, 0);
        Dialog dialog = getDialog();
        if (!(dialog == null || (currentFocus = dialog.getCurrentFocus()) == null)) {
            currentFocus.clearFocus();
        }
        X4();
    }

    private final void z4(ServerSettingBean serverSettingBean) {
        String address = serverSettingBean.getAddress();
        d1 d1Var = null;
        if (address != null) {
            ((cu) Y2()).f81138b.setText(address);
            EditText editText = ((cu) Y2()).f81138b.getEditText();
            if (editText != null) {
                editText.requestFocus();
                editText.clearFocus();
                d1Var = d1.f92397a;
            }
        }
        if (d1Var == null) {
            ((cu) Y2()).f81138b.setText("");
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D2(getString(R.string.vpn_server_add_vpn, getString(R.string.vpn_wire_guard)));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_wire_guard_vpn));
        V1(new a0(this));
    }

    /* access modifiers changed from: protected */
    public final boolean Q4() {
        return this.f69540v2;
    }

    /* access modifiers changed from: protected */
    public final boolean R4() {
        return !f0.g(Boolean.valueOf(((cu) Y2()).f81149m.I()), s4().getNatEnable()) || !f0.g(((cu) Y2()).f81157u.getText(), s4().getName()) || W4() || U4();
    }

    /* access modifiers changed from: protected */
    public final boolean S4() {
        String text = ((cu) Y2()).f81157u.getText();
        if (!(text.length() > 0) || Pattern.compile(E3).matcher(text).matches()) {
            return V4() && T4();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: X3 */
    public cu G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        cu a10 = cu.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public abstract void X4();

    /* access modifiers changed from: protected */
    public final void Y4() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new l.a(requireActivity).b(x4().isFirstTimeApplyCameraPermission()).g(true).f(new f0(this)).e(new g0(this)).h();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract ServerSettingBean Z3();

    /* access modifiers changed from: protected */
    @NotNull
    public final String b4() {
        return this.f69541w2;
    }

    /* access modifiers changed from: protected */
    public final void b5() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(x4().o0()).f(new y(this)).d(new z(this)).a();
    }

    /* access modifiers changed from: protected */
    public final void e5(boolean z10) {
        this.f69540v2 = z10;
    }

    /* access modifiers changed from: protected */
    public final void f5(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f69541w2 = str;
    }

    /* access modifiers changed from: protected */
    public abstract void g5();

    /* access modifiers changed from: protected */
    public abstract void h5();

    /* access modifiers changed from: protected */
    public final void i5(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "<set-?>");
        this.f69539i2 = serverSettingBean;
    }

    /* access modifiers changed from: protected */
    public void o5() {
        SingleLiveEvent<ServerSettingBean> E1 = x4().E1();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        E1.j(viewLifecycleOwner, new b0(new WireGuardBaseFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        N4();
        P4();
        o5();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ServerSettingBean s4() {
        ServerSettingBean serverSettingBean = this.f69539i2;
        if (serverSettingBean != null) {
            return serverSettingBean;
        }
        f0.S("serverSetting");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final WireGuardVPNClientViewModel x4() {
        return (WireGuardVPNClientViewModel) this.V1.getValue();
    }
}
