package com.tplink.tpm5.component.more.ofdma.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaMode;
import gk.u4;
import org.slf4j.Marker;
import sb.c;
import sb.d;

public class OfdmaModeActivity extends BaseActivity<u4> {
    private static final String X = "EXTRA_MODE";
    private u4 Q;
    private String S;
    private c W;

    private void r2() {
        if (getIntent() != null) {
            this.S = getIntent().getStringExtra(X);
        }
        if (this.S == null) {
            this.S = OfdmaMode.MUMIMO;
        }
    }

    private void s2() {
        l2(R.string.m6_automation_add_new_task_action_complete_thermostat_mode);
        if (this.S.equals(OfdmaMode.MUMIMO)) {
            this.Q.f85624b.setActionChecked(true);
            this.Q.f85625c.setActionChecked(false);
        } else {
            this.Q.f85624b.setActionChecked(false);
            this.Q.f85625c.setActionChecked(true);
        }
        this.Q.f85624b.getActionRadio().setClickable(false);
        this.Q.f85624b.setOnClickListener(new i(this));
        this.Q.f85625c.getActionRadio().setClickable(false);
        this.Q.f85625c.setOnClickListener(new j(this));
        g.g(this.Q.f85624b).r(new k(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/ofdma/view/OfdmaModeActivity", "lambda$initView$0", new Object[]{view}))) {
            this.S = OfdmaMode.MUMIMO;
            this.Q.f85624b.setActionChecked(true);
            this.Q.f85625c.setActionChecked(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/ofdma/view/OfdmaModeActivity", "lambda$initView$1", new Object[]{view}))) {
            this.S = "ofdma";
            this.Q.f85624b.setActionChecked(false);
            this.Q.f85625c.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v2() {
        String charSequence = this.Q.f85624b.getTitle().getText().toString();
        return charSequence.replace(Marker.ANY_NON_NULL_MARKER, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.mp_report_and) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        r2();
        s2();
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(X, this.S);
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q2 */
    public u4 t1(@Nullable Bundle bundle) {
        u4 c10 = u4.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
