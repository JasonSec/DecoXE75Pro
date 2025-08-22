package com.tplink.tpm5.component.more.lab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import gk.s3;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class LaboratoryFeatureActivity extends BaseActivity<s3> {
    private LaboratoryFeatureViewModel Q;
    private g<Intent> S;
    private c W;

    /* access modifiers changed from: private */
    public /* synthetic */ String A2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.laboratory_title), getString(R.string.ada_beta_features));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/lab/LaboratoryFeatureActivity", "lambda$initView$1", new Object[]{view}))) {
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.deco_lab_vpn_client_title), getString(R.string.deco_lab_vpn_client_tip));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/lab/LaboratoryFeatureActivity", "lambda$initView$3", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.ada_lab_try_wifi_assistant), getString(R.string.ada_lab_wifi_assistant_label));
    }

    @NonNull
    private g<Intent> u2() {
        return registerForActivityResult(new b.n(), new a(this));
    }

    @NonNull
    private CharSequence v2() {
        return com.tplink.tpm5.util.spannable.d.H().y(this, getString(R.string.laboratory_title), R.drawable.svg_laboratory_beta_tip, false);
    }

    private void w2() {
        Intent intent = new Intent(this, ThirdPartySubscribeActivity.class);
        intent.putExtra("entry", a.c.F4);
        this.S.b(intent);
    }

    private void x2() {
        sk.c.k().v("CategoryToolBoxEntry", "ActionEntry", "SideCardEntry");
        NetworkToolsBox.Companion.b().launch((Activity) this, 0, (NavigationCallback) null);
    }

    private void y2() {
        ((s3) this.J).f85182c.setText(v2());
        com.tplink.design.util.accessibility.g.g(((s3) this.J).f85182c).t().r(new b(this));
        ((s3) this.J).f85184e.setClickable(false);
        ((s3) this.J).f85184e.setFocusable(false);
        ((s3) this.J).f85184e.setFocusableInTouchMode(false);
        ((s3) this.J).f85185f.setOnClickListener(new c(this));
        ((s3) this.J).f85185f.setVisibility(this.Q.e() ? 0 : 8);
        com.tplink.design.util.accessibility.g.g(((s3) this.J).f85185f).g().r(new d(this));
        ((s3) this.J).f85188i.setClickable(false);
        ((s3) this.J).f85188i.setFocusable(false);
        ((s3) this.J).f85188i.setFocusableInTouchMode(false);
        ((s3) this.J).f85189j.setOnClickListener(new e(this));
        com.tplink.design.util.accessibility.g.g(((s3) this.J).f85189j).g().r(new f(this));
        T t10 = this.J;
        com.tplink.design.util.accessibility.g.x(((s3) t10).f85183d.f22378b, ((s3) t10).f85182c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(ActivityResult activityResult) {
        String stringExtra;
        if (activityResult.c() == -1 && activityResult.b() != null && (stringExtra = activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69807x1)) != null) {
            Intent intent = new Intent(this, VPNClientActivity.class);
            intent.putExtra(ThirdPartySubscribeActivity.f69807x1, stringExtra);
            intent.putExtra(ThirdPartySubscribeActivity.f69808y1, activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69808y1));
            startActivity(intent);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (LaboratoryFeatureViewModel) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(LaboratoryFeatureViewModel.class);
        this.S = u2();
        y2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: t2 */
    public s3 t1(@androidx.annotation.Nullable Bundle bundle) {
        return s3.c(getLayoutInflater());
    }
}
