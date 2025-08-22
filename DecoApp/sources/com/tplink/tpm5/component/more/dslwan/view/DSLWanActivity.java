package com.tplink.tpm5.component.more.dslwan.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.dslwan.repository.bo.DslWanBean;
import com.tplink.tpm5.component.more.lan.view.LanIPSettingActivity;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslWanFragment;
import gk.t2;
import org.jetbrains.annotations.Nullable;
import zg.e;

public class DSLWanActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public e Q;
    private t2 S;

    class a implements MeshDslWanFragment.u {
        a() {
        }

        public void a(QsDslWanBean qsDslWanBean) {
            b.l(DSLWanActivity.this);
            DSLWanActivity.this.Q.t(qsDslWanBean);
        }

        public void b() {
            DSLWanActivity.this.Q1("tplink://modular.platform/feature/lan/ip/dhcp");
        }

        public void c() {
            DSLWanActivity.this.K1(LanIPSettingActivity.class);
        }

        public void d() {
            DSLWanActivity.this.Z1();
        }
    }

    /* access modifiers changed from: private */
    public void t2(DslWanBean dslWanBean) {
        if (dslWanBean != null) {
            b.d();
            MeshDslWanFragment B4 = MeshDslWanFragment.B4(dslWanBean.getTrainedMode(), dslWanBean.getDslWan(), false, this.Q.o(), this.Q.n(), this.Q.m(), this.Q.l(), this.Q.k(), this.Q.g());
            B4.E4(new a());
            B0().u().f(R.id.fl_content, B4).r();
        }
    }

    /* access modifiers changed from: private */
    public void u2(Boolean bool) {
        if (bool != null) {
            b.d();
            this.S.f85414c.setVisibility(8);
            if (bool.booleanValue()) {
                finish();
            } else {
                nk.b.D(getString(R.string.common_failed), this.S.getRoot());
            }
        }
    }

    private void v2() {
        this.S.f85414c.setVisibility(0);
    }

    private void w2() {
        this.Q.j().j(this, new a(this));
        this.Q.h().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e.class);
        v2();
        w2();
        this.Q.i();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        t2 c10 = t2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
