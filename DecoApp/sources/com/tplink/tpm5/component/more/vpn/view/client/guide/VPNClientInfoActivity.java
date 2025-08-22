package com.tplink.tpm5.component.more.vpn.view.client.guide;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import b.b;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import gk.il;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/guide/VPNClientInfoActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lgk/il;", "Lkotlin/d1;", "j2", "Landroid/os/Bundle;", "savedInstanceState", "i2", "e2", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNClientInfoActivity extends BaseMvvmActivity<il> {
    private static c M;

    private final void j2() {
        setTitle(R.string.vpn_client_help_title);
        ((il) J1()).f82718b.setVisibility(8);
        g registerForActivityResult = registerForActivityResult(new b.n(), new c(this));
        f0.o(registerForActivityResult, "registerForActivityResul…          }\n            }");
        ((il) J1()).f82720d.setOnClickListener(new d(this, registerForActivityResult));
        TextView textView = ((il) J1()).f82720d;
        f0.o(textView, "viewBinding.thirdPartyLearnBtn");
        com.tplink.design.util.accessibility.g.g(textView).g();
    }

    /* access modifiers changed from: private */
    public static final void k2(VPNClientInfoActivity vPNClientInfoActivity, ActivityResult activityResult) {
        Intent b10;
        f0.p(vPNClientInfoActivity, "this$0");
        boolean z10 = false;
        if (activityResult != null && activityResult.c() == -1) {
            z10 = true;
        }
        if (z10 && (b10 = activityResult.b()) != null && b10.getStringExtra(ThirdPartySubscribeActivity.f69807x1) != null) {
            vPNClientInfoActivity.setResult(-1, activityResult.b());
            vPNClientInfoActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void l2(VPNClientInfoActivity vPNClientInfoActivity, g gVar, View view) {
        if (M == null) {
            M = new c();
        }
        if (!M.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/guide/VPNClientInfoActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(vPNClientInfoActivity, "this$0");
            f0.p(gVar, "$launcher");
            Intent intent = new Intent(vPNClientInfoActivity, ThirdPartySubscribeActivity.class);
            intent.putExtra("entry", a.c.E4);
            gVar.b(intent);
            sk.c.k().u(a.b.Q0, a.C0470a.C4);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        j2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: i2 */
    public il t1(@Nullable Bundle bundle) {
        il c10 = il.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
