package com.tplink.tpm5.component.more.avs.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.avs.adapter.AvsDeviceListAdapter;
import com.tplink.tpm5.component.more.avs.adapter.f;
import com.tplink.tpm5.component.more.avs.viewmodel.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.a0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class AvsActivity extends BaseActivity {
    private static final String Y = "com.amazon.dee.app";
    /* access modifiers changed from: private */
    public a0 Q;
    /* access modifiers changed from: private */
    public r S;
    private AvsDeviceListAdapter W = null;
    private f X;

    class a implements AvsDeviceListAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f61236a;

        /* renamed from: c  reason: collision with root package name */
        private c f61238c;

        a(g gVar) {
            this.f61236a = gVar;
        }

        public void onClick(View view) {
            if (this.f61238c == null) {
                this.f61238c = new c();
            }
            if (!this.f61238c.b(d.b("com/tplink/tpm5/component/more/avs/view/AvsActivity$1", "onClick", new Object[]{view}))) {
                if (AvsActivity.this.S.v0()) {
                    AvsActivity avsActivity = AvsActivity.this;
                    avsActivity.onPageReadOnly(avsActivity.Q.getRoot());
                    return;
                }
                Intent intent = new Intent(AvsActivity.this, AvsDeviceActivity.class);
                intent.putExtra("device_id", (String) view.getTag());
                this.f61236a.b(intent);
            }
        }

        public void u(View view, boolean z10) {
            if (AvsActivity.this.S.v0()) {
                AvsActivity avsActivity = AvsActivity.this;
                avsActivity.onPageReadOnly(avsActivity.Q.getRoot());
                return;
            }
            String str = (String) view.getTag();
            if (z10) {
                AvsActivity.this.S.W(str, false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        E2();
    }

    private void B2() {
        new b(this).J(R.string.device_isp_status_bind_failed_title).m(R.string.avs_failed_tips).r(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void C2(boolean z10) {
        ViewPager2PageIndicator viewPager2PageIndicator;
        int i10;
        if (z10) {
            viewPager2PageIndicator = this.Q.f80389h;
            i10 = 0;
        } else {
            viewPager2PageIndicator = this.Q.f80389h;
            i10 = 8;
        }
        viewPager2PageIndicator.setVisibility(i10);
        this.Q.f80386e.setVisibility(i10);
    }

    private void D2() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.amazon.dee.app");
        if (launchIntentForPackage != null) {
            launchIntentForPackage.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + getPackageName()));
        }
        startActivity(launchIntentForPackage);
    }

    private void E2() {
        if (PlatformUtils.q(this, "com.amazon.dee.app")) {
            D2();
        } else {
            ExtensionsKt.x(this, "com.amazon.dee.app");
        }
    }

    private void F2() {
        this.S.k0().j(this, new c(this));
        this.S.l0().j(this, new d(this));
        this.S.A().j(this, new e(this));
        this.S.v().j(this, new f(this));
    }

    /* access modifiers changed from: private */
    public void G2(AccountLinkStatusResult accountLinkStatusResult) {
        if (accountLinkStatusResult != null) {
            this.X.k(accountLinkStatusResult.isLinkStatus());
        }
    }

    /* access modifiers changed from: private */
    public void H2(List<eg.a> list) {
        if (list != null) {
            this.Q.f80385d.setVisibility(0);
            this.W.p(list);
        }
    }

    /* access modifiers changed from: private */
    public void I2(Boolean bool) {
        C2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public void x2(Boolean bool) {
        if (bool != null) {
            this.W.q(this.S.x());
            if (!bool.booleanValue()) {
                B2();
            }
        }
    }

    private void y2() {
        g registerForActivityResult = registerForActivityResult(new b.n(), new a(this));
        if (this.S.v0()) {
            this.Q.f80390i.getRoot().setVisibility(0);
        }
        f fVar = new f(this, false);
        this.X = fVar;
        this.Q.f80386e.setAdapter(fVar);
        a0 a0Var = this.Q;
        a0Var.f80389h.setViewPager(a0Var.f80386e);
        AvsDeviceListAdapter avsDeviceListAdapter = new AvsDeviceListAdapter(this, new ArrayList());
        this.W = avsDeviceListAdapter;
        this.Q.f80385d.setAdapter(avsDeviceListAdapter);
        this.W.n(new a(registerForActivityResult));
        this.W.o(this.S.v0());
        this.Q.f80387f.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.avs_extend_note, getString(R.string.avs_extend_alexa), true, nk.b.r(this), nk.b.u(this), new b(this)));
        this.Q.f80387f.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            this.W.q(this.S.x());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (r) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(r.class);
        F2();
        this.S.C0();
        y2();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        r rVar = this.S;
        if (rVar != null) {
            rVar.t();
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.W.q(this.S.x());
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        a0 c10 = a0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        com.amazon.identity.auth.map.device.utils.a.f18106g = false;
    }
}
