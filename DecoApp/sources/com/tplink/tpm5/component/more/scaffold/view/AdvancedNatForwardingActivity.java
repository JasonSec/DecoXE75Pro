package com.tplink.tpm5.component.more.scaffold.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.scaffold.adapter.d;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.viewmodel.e0;
import gk.r1;
import java.util.List;
import sb.c;

public class AdvancedNatForwardingActivity extends BaseActivity {
    private d Q;
    private c S;

    private void p2(MoreFunctionComponent moreFunctionComponent) {
        K1(moreFunctionComponent.getComponentTarget());
        if (moreFunctionComponent.getTrackerLabel() != null) {
            sk.c.k().v(a.b.f59289j, "ActionEntry", moreFunctionComponent.getTrackerLabel());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        MoreFunctionComponent moreFunctionComponent;
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/AdvancedNatForwardingActivity", "lambda$bindView$0", new Object[]{view})) && (moreFunctionComponent = (MoreFunctionComponent) view.getTag()) != null) {
            p2(moreFunctionComponent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(List list) {
        this.Q.h(list);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ((e0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e0.class)).e0().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        r1 c10 = r1.c(getLayoutInflater());
        setContentView((View) c10.getRoot());
        l2(R.string.advanced_nat_forwarding_title);
        d dVar = new d();
        this.Q = dVar;
        dVar.g(new b(this));
        c10.f84905d.setAdapter(this.Q);
    }
}
