package com.tplink.tpm5.component.more.datasetting.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import gk.b2;
import sb.c;
import sb.d;

public class DataUsageTypeActivity extends BaseActivity {
    public static final String X = "selected_mode";
    private b2 Q;
    private String S;
    private c W;

    private void p2() {
        if (getIntent() != null) {
            this.S = getIntent().getStringExtra(X);
        }
    }

    private void q2() {
        l2(R.string.advanced_data_setting_usage_type);
        t2();
        this.Q.f80647c.getActionRadio().setClickable(false);
        this.Q.f80646b.getActionRadio().setClickable(false);
        this.Q.f80647c.setOnClickListener(new b0(this));
        this.Q.f80646b.setOnClickListener(new c0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataUsageTypeActivity", "lambda$initView$0", new Object[]{view}))) {
            this.S = DataSettingBean.LimitMode.DATA_FLOW;
            t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/datasetting/view/DataUsageTypeActivity", "lambda$initView$1", new Object[]{view}))) {
            this.S = "monthly";
            t2();
        }
    }

    private void t2() {
        if (DataSettingBean.LimitMode.DATA_FLOW.equals(this.S)) {
            this.Q.f80647c.getActionRadio().setChecked(true);
            this.Q.f80646b.getActionRadio().setChecked(false);
        } else if ("monthly".equals(this.S)) {
            this.Q.f80647c.getActionRadio().setChecked(false);
            this.Q.f80646b.getActionRadio().setChecked(true);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(X, this.S);
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        b2 c10 = b2.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        p2();
        q2();
    }
}
