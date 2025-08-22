package com.tplink.apps.feature.tss.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.tss.c;
import com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/tss/view/DownloadAppGuideActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lv9/a;", "Lkotlin/d1;", "x2", "", "p2", "", "v2", "brandType", "q2", "Landroidx/appcompat/app/c;", "r2", "Landroid/os/Bundle;", "savedInstanceState", "o2", "Landroid/view/View;", "rootBindView", "s1", "e2", "onBackPressed", "S", "Ljava/lang/String;", "appType", "Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "W", "Lkotlin/p;", "w2", "()Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "viewModel", "<init>", "()V", "X", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class DownloadAppGuideActivity extends Hilt_DownloadAppGuideActivity<v9.a> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "EXTRA_BRAND_TYPE";
    private static c Z;
    @Nullable
    private String S;
    @NotNull
    private final p W = r.a(new DownloadAppGuideActivity$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/tss/view/DownloadAppGuideActivity$a;", "", "", "EXTRA_BRAND_TYPE", "Ljava/lang/String;", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        kotlin.jvm.internal.f0.o(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String p2() {
        /*
            r2 = this;
            java.lang.String r0 = r2.S
            if (r0 == 0) goto L_0x0056
            int r1 = r0.hashCode()
            switch(r1) {
                case -1419579974: goto L_0x0041;
                case -877151214: goto L_0x002f;
                case 3079341: goto L_0x001d;
                case 3552556: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x0056
        L_0x000c:
            java.lang.String r1 = "tapo"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0056
            int r0 = com.tplink.apps.feature.tss.c.f.mp_tss_v2_tapo_app_name
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(R.string.mp_tss_v2_tapo_app_name)"
            goto L_0x0052
        L_0x001d:
            java.lang.String r1 = "deco"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0026
            goto L_0x0056
        L_0x0026:
            int r0 = com.tplink.apps.feature.tss.c.f.mp_tss_v2_deco_app_name
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(R.string.mp_tss_v2_deco_app_name)"
            goto L_0x0052
        L_0x002f:
            java.lang.String r1 = "tether"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0038
            goto L_0x0056
        L_0x0038:
            int r0 = com.tplink.apps.feature.tss.c.f.mp_tss_v2_tether_app_name
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(R.string.mp_tss_v2_tether_app_name)"
            goto L_0x0052
        L_0x0041:
            java.lang.String r1 = "aginet"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x004a
            goto L_0x0056
        L_0x004a:
            int r0 = com.tplink.apps.feature.tss.c.f.mp_tss_v2_aginet_app_name
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(R.string.mp_tss_v2_aginet_app_name)"
        L_0x0052:
            kotlin.jvm.internal.f0.o(r0, r1)
            goto L_0x0058
        L_0x0056:
            java.lang.String r0 = "TP-Link"
        L_0x0058:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.tss.view.DownloadAppGuideActivity.p2():java.lang.String");
    }

    private final String q2(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case 2126029:
                if (!str.equals("Deco")) {
                    return null;
                }
                return "deco";
            case 2599244:
                if (!str.equals("Tapo")) {
                    return null;
                }
                return "tapo";
            case 1959254490:
                if (!str.equals("Aginet")) {
                    return null;
                }
                return "aginet";
            case 1969228707:
                if (!str.equals("Archer")) {
                    return null;
                }
                return "tether";
            default:
                return null;
        }
    }

    private final androidx.appcompat.app.c r2() {
        if (!w2().o()) {
            return null;
        }
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        int i10 = c.f.mp_tss_v2_quit_setup_tip;
        String string = getString(c.f.mp_tss_v2_feedback);
        f0.o(string, "getString(R.string.mp_tss_v2_feedback)");
        androidx.appcompat.app.c a10 = new b(this).J(c.f.mp_tss_v2_quit_title).n(H.r(this, i10, string, true, C1(16842907), C1(b.c.textColorLinkVariant), new a(this))).B(c.f.mp_tss_v2_quit, new b(this)).r(c.k.common_cancel, new c()).a();
        f0.o(a10, "MaterialAlertDialogBuild…                .create()");
        return a10;
    }

    /* access modifiers changed from: private */
    public static final void s2(DownloadAppGuideActivity downloadAppGuideActivity, View view) {
        f0.p(downloadAppGuideActivity, "this$0");
        Bundle bundle = new Bundle();
        bundle.putBoolean("goto_feedback", true);
        bundle.putBoolean("CONTACT_TECHNICAL_SUPPORT", true);
        BaseMvvmActivity.T1(downloadAppGuideActivity, "tplink://modular.platform/feature/account/feedback", bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void t2(DownloadAppGuideActivity downloadAppGuideActivity, DialogInterface dialogInterface, int i10) {
        f0.p(downloadAppGuideActivity, "this$0");
        downloadAppGuideActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void u2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final int v2() {
        String str = this.S;
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1419579974:
                boolean equals = str.equals("aginet");
                return 0;
            case -877151214:
                if (!str.equals("tether")) {
                    return 0;
                }
                return c.e.mp_tss_ill_download_tether;
            case 3079341:
                if (!str.equals("deco")) {
                    return 0;
                }
                return c.e.mp_tss_ill_download_deco;
            case 3552556:
                if (str.equals("tapo")) {
                    return c.b.mp_tss_svg_download_tapo_app;
                }
                return 0;
            default:
                return 0;
        }
    }

    private final TssCloudDeviceViewModel w2() {
        return (TssCloudDeviceViewModel) this.W.getValue();
    }

    private final void x2() {
        TextView textView = ((v9.a) J1()).f52597d;
        f0.o(textView, "viewBinding.guideTitle");
        g.g(textView).m(true);
        View findViewById = findViewById(c.C0367c.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setNavigationIcon(c.f.mp_svg_nav_cross);
            toolbar.setNavigationContentDescription(c.k.common_close);
        }
        ((v9.a) J1()).f52595b.setImageResource(v2());
        ((v9.a) J1()).f52597d.setText(getString(c.f.mp_tss_v2_download_app_title, new Object[]{p2()}));
        ((v9.a) J1()).f52596c.setText(getString(c.k.common_download));
        ((v9.a) J1()).f52596c.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void y2(DownloadAppGuideActivity downloadAppGuideActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(d.b("com/tplink/apps/feature/tss/view/DownloadAppGuideActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(downloadAppGuideActivity, "this$0");
            Uri parse = Uri.parse(w9.a.f52658b + downloadAppGuideActivity.S);
            f0.o(parse, "parse(this)");
            Intent intent = new Intent("android.intent.action.VIEW", parse);
            intent.setFlags(268435456);
            downloadAppGuideActivity.startActivity(intent);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        String q22 = q2(getIntent() != null ? getIntent().getStringExtra(Y) : null);
        this.S = q22;
        if (q22 == null) {
            finish();
        } else {
            x2();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o2 */
    public v9.a t1(@Nullable Bundle bundle) {
        v9.a c10 = v9.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    public void onBackPressed() {
        androidx.appcompat.app.c r22 = r2();
        if (r22 != null) {
            r22.show();
            TextView textView = (TextView) r22.findViewById(16908299);
            if (textView != null) {
                textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        g.x(((v9.a) J1()).f52598e.f22378b, ((v9.a) J1()).f52597d);
    }
}
