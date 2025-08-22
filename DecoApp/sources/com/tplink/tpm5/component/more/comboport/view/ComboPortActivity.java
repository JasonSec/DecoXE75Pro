package com.tplink.tpm5.component.more.comboport.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import gk.o1;
import java.util.List;
import mg.b;
import ng.a;
import qg.f;
import sb.c;
import sb.d;

public class ComboPortActivity extends BaseActivity {
    private o1 Q;
    private f S;
    private b W;
    private g<Intent> X;
    private c Y;

    private void q2(a aVar) {
        if (aVar != null && aVar.a() != null) {
            Intent intent = new Intent(this, ComboPortSwitchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(ComboPortSwitchActivity.f61903v1, aVar.a().b().intValue());
            bundle.putString(ComboPortSwitchActivity.f61904x1, aVar.a().c());
            bundle.putString("device_id", aVar.c());
            intent.putExtras(bundle);
            this.X.b(intent);
        }
    }

    private void r2() {
        l2(R.string.port_device_select_title);
        b bVar = new b(this);
        this.W = bVar;
        this.Q.f84031b.setAdapter(bVar);
        this.W.i(new a(this));
        this.X = registerForActivityResult(new b.n(), new b(this));
        if (this.S.l()) {
            this.Q.f84033d.f81672b.setText(R.string.manager_permission_note_tip);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/comboport/view/ComboPortActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.l()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                q2((a) view.getTag());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            finish();
        }
    }

    private void u2() {
        this.S.g().j(this, new c(this));
    }

    /* access modifiers changed from: private */
    public void v2(List<a> list) {
        if (list == null || list.isEmpty()) {
            this.Q.f84032c.setVisibility(0);
            this.Q.f84031b.setVisibility(8);
            if (this.S.l()) {
                this.Q.f84034e.getRoot().setVisibility(8);
                this.Q.f84033d.getRoot().setVisibility(0);
                return;
            }
            return;
        }
        this.W.j(list);
        this.Q.f84031b.setVisibility(0);
        this.Q.f84032c.setVisibility(8);
        if (this.S.l()) {
            this.Q.f84034e.getRoot().setVisibility(0);
            this.Q.f84033d.getRoot().setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        u2();
        r2();
        this.S.h();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o1 c10 = o1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
