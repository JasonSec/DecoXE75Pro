package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.media.o;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.VpnTypeSelectFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartyWebViewActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gk.ys;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\r\b&\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002jkB\u0007¢\u0006\u0004\bg\u0010hJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0019\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010#\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$H\u0016J\u001a\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010*\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\b\u0010+\u001a\u00020\u0003H\u0014J\b\u0010,\u001a\u00020\u0003H\u0004J\b\u0010-\u001a\u00020\u001aH\u0004J\u0018\u0010.\u001a\u00020\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0004J\b\u0010/\u001a\u00020\u0003H$J\b\u00100\u001a\u00020\u0003H$J\b\u00101\u001a\u00020\u0003H$J\b\u00102\u001a\u00020\u0010H$J\b\u00103\u001a\u00020\u0003H$J\b\u00104\u001a\u00020\u0003H$J\b\u00105\u001a\u00020\u0003H$J\b\u00106\u001a\u00020\u0003H$J\u0010\u00108\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0015H$J\u000e\u0010;\u001a\u00020\u00032\u0006\u0010:\u001a\u000209R\u001b\u0010A\u001a\u00020<8DX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0004@\u0004X.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0004@\u0004X.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010X\u001a\u00020\u001a8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010:\u001a\u0002098\u0004@\u0004X.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00100_8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006l"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/ys;", "Lkotlin/d1;", "B4", "D4", "A4", "Landroid/text/SpannableString;", "h4", "L4", "Landroid/net/Uri;", "uri", "v4", "U4", "m4", "n4", "", "vendors", "type", "p4", "", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "serverList", "z4", "T3", "I4", "", "G4", "", "errorCode", "w4", "(Ljava/lang/Integer;)V", "y4", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Landroid/view/View;", "container", "U3", "q3", "W4", "o4", "H4", "x4", "C4", "J4", "K4", "j4", "q4", "t4", "r4", "u4", "server", "s4", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;", "listener", "R4", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "V1", "Lkotlin/p;", "l4", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "viewModel", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;", "b2", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;", "f4", "()Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;", "S4", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;)V", "serverConfigAdapter", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "i2", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "g4", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "T4", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V", "serverSetting", "v2", "Z", "F4", "()Z", "O4", "(Z)V", "isAddServer", "w2", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;", "e4", "()Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;", "Q4", "(Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;)V", "", "x2", "[Ljava/lang/String;", "d4", "()[Ljava/lang/String;", "P4", "([Ljava/lang/String;)V", "keyPair", "<init>", "()V", "y2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class ThirdPartyVpnBaseFragment extends BaseMvvmModalSheet<ys> {
    /* access modifiers changed from: private */
    public static final int E3 = 51820;
    /* access modifiers changed from: private */
    @NotNull
    public static final String E4 = "0.0.0.0/0";
    private static final int G5 = 6;
    private static sb.c G6 = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final String M3 = "10.14.0.2/16";
    /* access modifiers changed from: private */
    @NotNull
    public static final String M4 = "162.252.172.57";
    @NotNull
    private static final String M5 = "ovpn";
    /* access modifiers changed from: private */
    @NotNull
    public static final String O2 = "VPN_SERVER_SETTINGS";
    /* access modifiers changed from: private */
    @NotNull
    public static final String S4 = "149.154.159.92";
    /* access modifiers changed from: private */
    public static final int V2 = 1420;
    /* access modifiers changed from: private */

    /* renamed from: w3  reason: collision with root package name */
    public static final int f69700w3 = 25;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f69701y2 = new a((u) null);
    @NotNull
    private final p V1 = r.a(new ThirdPartyVpnBaseFragment$viewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    protected ThirdPartyServerConfigAdapter f69702b2;

    /* renamed from: i2  reason: collision with root package name */
    protected ServerSettingBean f69703i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f69704v2 = true;

    /* renamed from: w2  reason: collision with root package name */
    protected b f69705w2;

    /* renamed from: x2  reason: collision with root package name */
    protected String[] f69706x2;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b#\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u00020\t8\u0004XD¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\u00020\t8\u0004XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\rR \u0010\u0012\u001a\u00020\t8\u0004XD¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\rR \u0010\u0015\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u0012\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0006R \u0010\u0018\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0019\u0010\u0006R \u0010\u001b\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u0012\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\u0006R \u0010\u001e\u001a\u00020\u00028\u0004XD¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u0012\u0004\b \u0010\b\u001a\u0004\b\u001f\u0010\u0006R\u0014\u0010!\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004¨\u0006$"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$a;", "", "", "VPN_SERVER_SETTINGS", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "getVPN_SERVER_SETTINGS$annotations", "()V", "", "DEFAULT_MTU_SIZE", "I", "k", "()I", "getDEFAULT_MTU_SIZE$annotations", "DEFAULT_KEEP_ALIVE", "i", "getDEFAULT_KEEP_ALIVE$annotations", "DEFAULT_ENDPOINT_PORT", "e", "getDEFAULT_ENDPOINT_PORT$annotations", "DEFAULT_ADDRESS", "a", "getDEFAULT_ADDRESS$annotations", "DEFAULT_ALLOWED_IPS", "c", "getDEFAULT_ALLOWED_IPS$annotations", "DEFAULT_FIRST_DNS", "g", "getDEFAULT_FIRST_DNS$annotations", "DEFAULT_SECOND_DNS", "m", "getDEFAULT_SECOND_DNS$annotations", "DEFAULT_MAX_SERVER", "VALID_FILE_TYPE", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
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
        @NotNull
        public final String a() {
            return ThirdPartyVpnBaseFragment.M3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String c() {
            return ThirdPartyVpnBaseFragment.E4;
        }

        /* access modifiers changed from: protected */
        public final int e() {
            return ThirdPartyVpnBaseFragment.E3;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String g() {
            return ThirdPartyVpnBaseFragment.M4;
        }

        /* access modifiers changed from: protected */
        public final int i() {
            return ThirdPartyVpnBaseFragment.f69700w3;
        }

        /* access modifiers changed from: protected */
        public final int k() {
            return ThirdPartyVpnBaseFragment.V2;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String m() {
            return ThirdPartyVpnBaseFragment.S4;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final String o() {
            return ThirdPartyVpnBaseFragment.O2;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$b;", "", "Lkotlin/d1;", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void b();
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$c", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/VpnTypeSelectFragment$b;", "", "type", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements VpnTypeSelectFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyVpnBaseFragment f69707a;

        c(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment) {
            this.f69707a = thirdPartyVpnBaseFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "type");
            this.f69707a.f4().q0(str);
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¨\u0006\u0013"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment$d", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$f;", "", "isSaveEnable", "Lkotlin/d1;", "a", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "server", "e", "", "serverList", "d", "f", "c", "b", "", "vendors", "type", "g", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements ThirdPartyServerConfigAdapter.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyVpnBaseFragment f69708a;

        d(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment) {
            this.f69708a = thirdPartyVpnBaseFragment;
        }

        public void a(boolean z10) {
            this.f69708a.h2(Boolean.valueOf(z10));
        }

        public void b() {
            this.f69708a.n4();
        }

        public void c() {
            this.f69708a.m4();
        }

        public void d(@NotNull List<ThirdPartyServerBean> list) {
            f0.p(list, "serverList");
            this.f69708a.z4(list);
        }

        public void e(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
            f0.p(thirdPartyServerBean, "server");
            this.f69708a.s4(thirdPartyServerBean);
        }

        public void f() {
            this.f69708a.L4();
        }

        public void g(@NotNull String str, @NotNull String str2) {
            f0.p(str, "vendors");
            f0.p(str2, "type");
            this.f69708a.p4(str, str2);
        }
    }

    private final void A4() {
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

    private final void B4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ServerSettingBean serverSettingBean = (ServerSettingBean) arguments.getParcelable(O2);
            if (serverSettingBean == null) {
                serverSettingBean = new ServerSettingBean((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null);
            }
            T4(serverSettingBean);
            String id2 = g4().getId();
            this.f69704v2 = id2 == null || id2.length() == 0;
        }
    }

    private final void D4() {
        if (this.f69704v2) {
            C4();
        } else {
            C2(Integer.valueOf(R.string.vpn_server_edit_vpn));
        }
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        S4(new ThirdPartyServerConfigAdapter(requireContext, parentFragmentManager, g4(), new ArrayList(), this.f69704v2, l4().x4()));
        f4().setHasStableIds(true);
        f4().k0(new d(this));
        ((ys) Y2()).f86760d.setAdapter(f4());
        ((ys) Y2()).f86763g.setText(h4());
        ((ys) Y2()).f86763g.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((ys) Y2()).f86761e.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void E4(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment, View view) {
        if (G6 == null) {
            G6 = new sb.c();
        }
        if (!G6.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(thirdPartyVpnBaseFragment, "this$0");
            thirdPartyVpnBaseFragment.J4();
        }
    }

    private final boolean G4() {
        if (f0.g(f4().P().getType(), "openvpn")) {
            return f0.g(g4().getVendors(), "nordvpn");
        }
        return false;
    }

    private final void I4() {
        String type = g4().getType();
        if (f0.g(type, "openvpn")) {
            t4();
        } else if (f0.g(type, "wireguardvpn")) {
            u4();
        }
    }

    /* access modifiers changed from: private */
    public final void L4() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(l4().o0()).f(new k(this)).d(new l(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void M4(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment) {
        f0.p(thirdPartyVpnBaseFragment, "this$0");
        thirdPartyVpnBaseFragment.l4().W0();
    }

    /* access modifiers changed from: private */
    public static final void N4(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment, Uri uri) {
        f0.p(thirdPartyVpnBaseFragment, "this$0");
        thirdPartyVpnBaseFragment.v4(uri);
    }

    private final void T3() {
        String type = f4().P().getType();
        if (f0.g(type, "openvpn")) {
            q4();
        } else if (f0.g(type, "wireguardvpn")) {
            r4();
        }
    }

    private final void U4() {
        x2.b bVar = new x2.b(requireContext());
        bVar.m(R.string.vpn_client_invalid_file_title);
        bVar.C(getString(R.string.common_ok), new m());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void V3(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(thirdPartyVpnBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        FragmentActivity requireActivity = thirdPartyVpnBaseFragment.requireActivity();
        Dialog dialog = thirdPartyVpnBaseFragment.getDialog();
        Dialog dialog2 = thirdPartyVpnBaseFragment.getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        if (thirdPartyVpnBaseFragment.f69704v2) {
            thirdPartyVpnBaseFragment.T3();
        } else {
            thirdPartyVpnBaseFragment.I4();
        }
    }

    /* access modifiers changed from: private */
    public static final void V4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    @NotNull
    protected static final String W3() {
        return f69701y2.a();
    }

    @NotNull
    protected static final String X3() {
        return f69701y2.c();
    }

    /* access modifiers changed from: private */
    public static final void X4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    protected static final int Y3() {
        return f69701y2.e();
    }

    /* access modifiers changed from: private */
    public static final void Y4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    protected static final String Z3() {
        return f69701y2.g();
    }

    /* access modifiers changed from: private */
    public static final void Z4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    protected static final int a4() {
        return f69701y2.i();
    }

    /* access modifiers changed from: private */
    public static final void a5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    protected static final int b4() {
        return f69701y2.k();
    }

    @NotNull
    protected static final String c4() {
        return f69701y2.m();
    }

    private final SpannableString h4() {
        SpannableString p10 = com.tplink.tpm5.util.spannable.d.H().p(requireContext(), R.string.vpn_client_server_not_found_tip2, getString(R.string.vpn_client_technical_support), false, nk.b.s(requireContext()), nk.b.v(requireContext()), new j(this));
        f0.o(p10, "getInstance().generateSp…ctivity(intent)\n        }");
        return p10;
    }

    /* access modifiers changed from: private */
    public static final void i4(ThirdPartyVpnBaseFragment thirdPartyVpnBaseFragment, View view) {
        f0.p(thirdPartyVpnBaseFragment, "this$0");
        Intent intent = new Intent(thirdPartyVpnBaseFragment.requireActivity(), ThirdPartyWebViewActivity.class);
        intent.putExtra("url", thirdPartyVpnBaseFragment.j4());
        thirdPartyVpnBaseFragment.requireActivity().startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public static final String k4() {
        return f69701y2.o();
    }

    /* access modifiers changed from: private */
    public final void m4() {
        try {
            Uri parse = Uri.parse(ThirdPartyVPNClientViewModel.f70071cc);
            f0.o(parse, "parse(this)");
            requireContext().startActivity(new Intent("android.intent.action.VIEW", parse));
        } catch (ActivityNotFoundException unused) {
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            TPTopBar W0 = W0();
            nk.b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
        }
        sk.c.k().u(a.b.Q0, a.C0470a.J4);
    }

    /* access modifiers changed from: private */
    public final void n4() {
        TPModalBottomSheet.Builder f10 = new TPModalBottomSheet.Builder().A(R.drawable.mp_svg_nav_arrow_start).x(R.string.talkback_back).G(R.string.vpn_client_protocol_title).f(R.layout.sheet_vpn_protocol);
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        f10.L(childFragmentManager, "SheetVpnProtocol");
        sk.c.k().u(a.b.Q0, a.C0470a.K4);
    }

    /* access modifiers changed from: private */
    public final void p4(String str, String str2) {
        VpnTypeSelectFragment a10 = VpnTypeSelectFragment.f69722v2.a(str, str2);
        a10.C3(new c(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, VpnTypeSelectFragment.class.getName());
    }

    private final void v4(Uri uri) {
        if (uri != null) {
            ThirdPartyVPNClientViewModel l42 = l4();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            String a02 = l42.a0(requireContext, uri);
            String substring = a02.substring(StringsKt__StringsKt.F3(a02, com.alibaba.android.arouter.utils.b.f17338h, 0, false, 6, (Object) null) + 1, a02.length());
            f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (f0.g(lowerCase, M5)) {
                f4().r0(a02);
                l4().f1(uri);
                return;
            }
            U4();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0072, code lost:
        r9 = r9.getMaxCount();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w4(java.lang.Integer r9) {
        /*
            r8 = this;
            java.lang.String r0 = "requireContext()"
            if (r9 != 0) goto L_0x001e
            com.tplink.design.dialog.b$a r1 = com.tplink.design.dialog.b.f46261a
            android.content.Context r2 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r2, r0)
            r9 = 2131960817(0x7f1323f1, float:1.9558313E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            r4 = 0
            r5 = 0
            r6 = 8
            r7 = 0
            com.tplink.design.dialog.b.a.A(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00be
        L_0x001e:
            int r1 = r9.intValue()
            if (r1 != 0) goto L_0x002e
            com.tplink.design.dialog.b$a r9 = com.tplink.design.dialog.b.f46261a
            r9.d()
            r8.dismiss()
            goto L_0x00be
        L_0x002e:
            r1 = -5502(0xffffffffffffea82, float:NaN)
            int r2 = r9.intValue()
            r3 = 0
            if (r2 != r1) goto L_0x0055
            com.tplink.design.dialog.b$a r9 = com.tplink.design.dialog.b.f46261a
            r9.d()
            android.app.Dialog r9 = r8.getDialog()
            r0 = 2131960892(0x7f13243c, float:1.9558466E38)
            java.lang.String r0 = r8.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r8.W0()
            if (r1 == 0) goto L_0x0051
            int r3 = r1.getMeasuredHeight()
        L_0x0051:
            nk.b.B(r9, r0, r3)
            goto L_0x00be
        L_0x0055:
            r1 = -5501(0xffffffffffffea83, float:NaN)
            int r9 = r9.intValue()
            if (r9 != r1) goto L_0x00a0
            com.tplink.design.dialog.b$a r9 = com.tplink.design.dialog.b.f46261a
            r9.d()
            com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r9 = r8.l4()
            androidx.lifecycle.LiveData r9 = r9.i0()
            java.lang.Object r9 = r9.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r9 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r9
            if (r9 == 0) goto L_0x007d
            java.lang.Integer r9 = r9.getMaxCount()
            if (r9 == 0) goto L_0x007d
            int r9 = r9.intValue()
            goto L_0x007e
        L_0x007d:
            r9 = 6
        L_0x007e:
            android.app.Dialog r0 = r8.getDialog()
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r1[r3] = r9
            r9 = 2131960750(0x7f1323ae, float:1.9558177E38)
            java.lang.String r9 = r8.getString(r9, r1)
            com.tplink.design.topbar.TPTopBar r1 = r8.W0()
            if (r1 == 0) goto L_0x009c
            int r3 = r1.getMeasuredHeight()
        L_0x009c:
            nk.b.B(r0, r9, r3)
            goto L_0x00be
        L_0x00a0:
            boolean r9 = r8.G4()
            if (r9 == 0) goto L_0x00aa
            r9 = 2131960756(0x7f1323b4, float:1.955819E38)
            goto L_0x00ad
        L_0x00aa:
            r9 = 2131960809(0x7f1323e9, float:1.9558297E38)
        L_0x00ad:
            com.tplink.design.dialog.b$a r1 = com.tplink.design.dialog.b.f46261a
            android.content.Context r2 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r2, r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r0 = 0
            r1.u(r2, r9, r0)
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment.w4(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public final void y4(Integer num) {
        if (num != null && num.intValue() == 0) {
            if (this.f69705w2 != null) {
                e4().a();
            }
            com.tplink.design.dialog.b.f46261a.d();
            dismiss();
        } else if (num != null && num.intValue() == -5502) {
            com.tplink.design.dialog.b.f46261a.d();
            Dialog dialog = getDialog();
            String string = getString(R.string.vpn_server_description_exists);
            TPTopBar W0 = W0();
            nk.b.B(dialog, string, W0 != null ? W0.getMeasuredHeight() : 0);
        } else {
            int i10 = G4() ? R.string.vpn_client_config_file_failed : R.string.vpn_client_select_server_failed;
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            aVar.u(requireContext, Integer.valueOf(i10), (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public final void z4(List<ThirdPartyServerBean> list) {
        A4();
        l4().b4(list);
        sk.c.k().u(a.b.Q0, a.C0470a.H4);
    }

    /* access modifiers changed from: protected */
    public abstract void C4();

    /* access modifiers changed from: protected */
    public final boolean F4() {
        return this.f69704v2;
    }

    /* access modifiers changed from: protected */
    public final boolean H4() {
        return this.f69706x2 != null;
    }

    /* access modifiers changed from: protected */
    public abstract void J4();

    /* access modifiers changed from: protected */
    public abstract void K4();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_third_party_vpn));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new d(this));
    }

    /* access modifiers changed from: protected */
    public final void O4(boolean z10) {
        this.f69704v2 = z10;
    }

    /* access modifiers changed from: protected */
    public final void P4(@NotNull String[] strArr) {
        f0.p(strArr, "<set-?>");
        this.f69706x2 = strArr;
    }

    /* access modifiers changed from: protected */
    public final void Q4(@NotNull b bVar) {
        f0.p(bVar, "<set-?>");
        this.f69705w2 = bVar;
    }

    public final void R4(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Q4(bVar);
    }

    /* access modifiers changed from: protected */
    public final void S4(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter) {
        f0.p(thirdPartyServerConfigAdapter, "<set-?>");
        this.f69702b2 = thirdPartyServerConfigAdapter;
    }

    /* access modifiers changed from: protected */
    public final void T4(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "<set-?>");
        this.f69703i2 = serverSettingBean;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: U3 */
    public ys G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        ys a10 = ys.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void W4() {
        K4();
        l4().W().j(getViewLifecycleOwner(), new f(new ThirdPartyVpnBaseFragment$subscribeToViewModel$1(this)));
        l4().d0().j(getViewLifecycleOwner(), new g(new ThirdPartyVpnBaseFragment$subscribeToViewModel$2(this)));
        l4().a4().j(getViewLifecycleOwner(), new h(new ThirdPartyVpnBaseFragment$subscribeToViewModel$3(this)));
        l4().E3().j(getViewLifecycleOwner(), new i(new ThirdPartyVpnBaseFragment$subscribeToViewModel$4(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String[] d4() {
        String[] strArr = this.f69706x2;
        if (strArr != null) {
            return strArr;
        }
        f0.S("keyPair");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final b e4() {
        b bVar = this.f69705w2;
        if (bVar != null) {
            return bVar;
        }
        f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ThirdPartyServerConfigAdapter f4() {
        ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter = this.f69702b2;
        if (thirdPartyServerConfigAdapter != null) {
            return thirdPartyServerConfigAdapter;
        }
        f0.S("serverConfigAdapter");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ServerSettingBean g4() {
        ServerSettingBean serverSettingBean = this.f69703i2;
        if (serverSettingBean != null) {
            return serverSettingBean;
        }
        f0.S("serverSetting");
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String j4();

    /* access modifiers changed from: protected */
    @NotNull
    public final ThirdPartyVPNClientViewModel l4() {
        return (ThirdPartyVPNClientViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: protected */
    public final void o4() {
        n nVar = n.f69721a;
        String vendors = g4().getVendors();
        if (vendors == null) {
            vendors = "";
        }
        ThirdPartyLoginBaseFragment b10 = n.b(nVar, vendors, true, false, 4, (Object) null);
        if (b10 != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            b10.show(parentFragmentManager, g4().getVendors() + " login page");
        }
        dismiss();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        if (this.f69705w2 != null) {
            e4().b();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        B4();
        D4();
        W4();
    }

    /* access modifiers changed from: protected */
    public abstract void q4();

    /* access modifiers changed from: protected */
    public abstract void r4();

    /* access modifiers changed from: protected */
    public abstract void s4(@NotNull ThirdPartyServerBean thirdPartyServerBean);

    /* access modifiers changed from: protected */
    public abstract void t4();

    /* access modifiers changed from: protected */
    public abstract void u4();

    /* access modifiers changed from: protected */
    public final void x4(@Nullable List<ThirdPartyServerBean> list) {
        int i10 = 0;
        ((ys) Y2()).f86759c.setLoading(list == null);
        if (list == null) {
            ((ys) Y2()).f86759c.setVisibility(0);
            ((ys) Y2()).f86760d.setVisibility(8);
            ((ys) Y2()).f86758b.setVisibility(8);
            return;
        }
        ((ys) Y2()).f86759c.setVisibility(8);
        ((ys) Y2()).f86758b.setVisibility(list.isEmpty() ? 0 : 8);
        RecyclerView recyclerView = ((ys) Y2()).f86760d;
        if (list.isEmpty()) {
            i10 = 8;
        }
        recyclerView.setVisibility(i10);
        if (list.isEmpty()) {
            sk.c.k().y(a.d.f59584q1);
        }
        f4().p0(list);
    }
}
