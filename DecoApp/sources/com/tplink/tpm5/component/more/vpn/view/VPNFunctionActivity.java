package com.tplink.tpm5.component.more.vpn.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import b.b;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import com.tplink.tpm5.component.more.vpn.view.server.VPNServerActivity;
import com.tplink.tpm5.component.more.vpn.viewmodel.q2;
import gk.g7;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/VPNFunctionActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/g7;", "Lkotlin/d1;", "q2", "p2", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "m2", "Landroid/os/Bundle;", "savedInstanceState", "l2", "e2", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/q2;", "M", "Lkotlin/p;", "o2", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/q2;", "viewModel", "P", "Landroidx/activity/result/g;", "vpnClientLauncher", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNFunctionActivity extends BaseMvvmActivity<g7> {
    private static c Q;
    @NotNull
    private final p M = r.a(new VPNFunctionActivity$viewModel$2(this));
    @Nullable
    private g<Intent> P;

    public static final /* synthetic */ g7 k2(VPNFunctionActivity vPNFunctionActivity) {
        return (g7) vPNFunctionActivity.J1();
    }

    private final g<Intent> m2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new a(this));
        f0.o(registerForActivityResult, "registerForActivityResul…}\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void n2(VPNFunctionActivity vPNFunctionActivity, ActivityResult activityResult) {
        f0.p(vPNFunctionActivity, "this$0");
        f0.p(activityResult, "result");
        if (activityResult.c() == -1 && activityResult.b() != null) {
            Intent b10 = activityResult.b();
            f0.m(b10);
            String stringExtra = b10.getStringExtra(ThirdPartySubscribeActivity.f69807x1);
            if (stringExtra != null) {
                Intent intent = new Intent(vPNFunctionActivity, VPNClientActivity.class);
                intent.putExtra(ThirdPartySubscribeActivity.f69807x1, stringExtra);
                Intent b11 = activityResult.b();
                f0.m(b11);
                intent.putExtra(ThirdPartySubscribeActivity.f69808y1, b11.getStringExtra(ThirdPartySubscribeActivity.f69808y1));
                vPNFunctionActivity.startActivity(intent);
            }
        }
    }

    private final q2 o2() {
        return (q2) this.M.getValue();
    }

    private final void p2() {
        Intent intent = new Intent(this, ThirdPartySubscribeActivity.class);
        intent.putExtra("entry", a.c.D4);
        g<Intent> gVar = this.P;
        if (gVar != null) {
            gVar.b(intent);
        }
    }

    private final void q2() {
        setTitle(R.string.fing_client_type_vpn);
        int i10 = 8;
        ((g7) J1()).f82037c.setVisibility(o2().e() ? 0 : 8);
        ((g7) J1()).f82037c.setOnClickListener(new b(this));
        ((g7) J1()).f82043i.setVisibility(o2().f() ? 0 : 8);
        ((g7) J1()).f82043i.setOnClickListener(new c(this));
        TPConstraintCardView tPConstraintCardView = ((g7) J1()).f82039e;
        if (o2().d()) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
        ((g7) J1()).f82039e.setOnClickListener(new d(this));
        ((g7) J1()).f82038d.setFocusableInTouchMode(false);
        ((g7) J1()).f82038d.setFocusable(false);
        ((g7) J1()).f82038d.setClickable(false);
        boolean q10 = com.tplink.design.util.accessibility.g.q(this);
        TPConstraintCardView tPConstraintCardView2 = ((g7) J1()).f82037c;
        f0.o(tPConstraintCardView2, "viewBinding.vpnClientCv");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).g().r(new VPNFunctionActivity$initView$4(this));
        ((g7) J1()).f82037c.setFocusable(q10);
        ((g7) J1()).f82037c.setFocusableInTouchMode(q10);
        TPConstraintCardView tPConstraintCardView3 = ((g7) J1()).f82043i;
        f0.o(tPConstraintCardView3, "viewBinding.vpnServerCv");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView3).g().r(new VPNFunctionActivity$initView$5(this));
        ((g7) J1()).f82043i.setFocusable(q10);
        ((g7) J1()).f82043i.setFocusableInTouchMode(q10);
        TPConstraintCardView tPConstraintCardView4 = ((g7) J1()).f82039e;
        f0.o(tPConstraintCardView4, "viewBinding.vpnClientGuideCard");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView4).g().r(new VPNFunctionActivity$initView$6(this));
        ((g7) J1()).f82039e.setFocusable(q10);
        ((g7) J1()).f82039e.setFocusableInTouchMode(q10);
    }

    /* access modifiers changed from: private */
    public static final void r2(VPNFunctionActivity vPNFunctionActivity, View view) {
        if (Q == null) {
            Q = new c();
        }
        if (!Q.b(d.b("com/tplink/tpm5/component/more/vpn/view/VPNFunctionActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(vPNFunctionActivity, "this$0");
            vPNFunctionActivity.K1(VPNClientActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void s2(VPNFunctionActivity vPNFunctionActivity, View view) {
        if (Q == null) {
            Q = new c();
        }
        if (!Q.b(d.b("com/tplink/tpm5/component/more/vpn/view/VPNFunctionActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(vPNFunctionActivity, "this$0");
            vPNFunctionActivity.K1(VPNServerActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(VPNFunctionActivity vPNFunctionActivity, View view) {
        if (Q == null) {
            Q = new c();
        }
        if (!Q.b(d.b("com/tplink/tpm5/component/more/vpn/view/VPNFunctionActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(vPNFunctionActivity, "this$0");
            vPNFunctionActivity.p2();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.P = m2();
        q2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public g7 t1(@Nullable Bundle bundle) {
        return g7.c(getLayoutInflater());
    }
}
