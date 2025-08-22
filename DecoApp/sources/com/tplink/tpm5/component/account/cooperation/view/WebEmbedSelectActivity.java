package com.tplink.tpm5.component.account.cooperation.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import gk.n7;
import lf.a;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class WebEmbedSelectActivity extends BaseActivity {
    private n7 Q;
    private a S;
    private c W;

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(g gVar, View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/cooperation/view/WebEmbedSelectActivity", "lambda$bindView$1", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59123g0, a.c.f59459v2);
            Intent intent = new Intent(this, WebInterfaceActivity.class);
            intent.setAction(this.S.c() ? l.f58365l : l.f58366m);
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(g gVar, View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/cooperation/view/WebEmbedSelectActivity", "lambda$bindView$2", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59123g0, a.c.f59471x2);
            Intent intent = new Intent(this, WebInterfaceActivity.class);
            intent.setAction(l.f58368o);
            gVar.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/cooperation/view/WebEmbedSelectActivity", "lambda$bindView$3", new Object[]{view}))) {
            K1(SpotifyIntroduceActivity.class);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.E;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        lf.a aVar = (lf.a) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(lf.a.class);
        this.S = aVar;
        int i10 = 8;
        if (aVar.d()) {
            this.Q.f83851b.setVisibility(8);
            this.Q.f83853d.setVisibility(0);
        } else {
            this.Q.f83851b.setVisibility(0);
            this.Q.f83853d.setVisibility(8);
        }
        this.Q.f83851b.setVisibility(this.S.d() ? 8 : 0);
        MaterialCardView materialCardView = this.Q.f83852c;
        if (this.S.e()) {
            i10 = 0;
        }
        materialCardView.setVisibility(i10);
        com.tplink.design.util.accessibility.g.g(this.Q.f83851b).g();
        com.tplink.design.util.accessibility.g.g(this.Q.f83852c).g();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        n7 c10 = n7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.sidebar_link_account);
        g registerForActivityResult = registerForActivityResult(new b.n(), new d(this));
        this.Q.f83851b.setOnClickListener(new e(this, registerForActivityResult));
        this.Q.f83852c.setOnClickListener(new f(this, registerForActivityResult));
        this.Q.f83853d.setOnClickListener(new g(this));
    }
}
