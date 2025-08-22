package com.tplink.tpm5.component.more.cpe.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.k;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.RadioFrequencyResult;
import com.tplink.tpm5.component.more.cpe.viewmodel.l1;
import gk.o5;

public class RadioFrequencyActivity extends BaseActivity {
    private k Q;
    private k S;
    private o5 W;
    private l1 X;

    private void p2() {
        l2(R.string.additional_information);
        k kVar = new k();
        this.Q = kVar;
        this.W.f84090e.setAdapter(kVar);
        k kVar2 = new k();
        this.S = kVar2;
        this.W.f84087b.setAdapter(kVar2);
    }

    private void q2() {
        this.X.d().j(this, new f2(this));
    }

    /* access modifiers changed from: private */
    public void r2(RadioFrequencyResult radioFrequencyResult) {
        if (radioFrequencyResult != null) {
            this.Q.e(radioFrequencyResult.getQengList());
            this.S.e(radioFrequencyResult.getQcainfoList());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (l1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o2());
        p2();
        q2();
        this.X.e();
    }

    /* access modifiers changed from: protected */
    public Class<? extends l1> o2() {
        return l1.class;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o5 c10 = o5.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}
