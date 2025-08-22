package com.tplink.tpm5.component.account.appearance.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.b;
import gk.y;
import jf.c;
import sb.d;

public class AppearanceSettingsActivity extends BaseActivity {
    private y Q;
    private c S;
    private sb.c W;

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(Integer num) {
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        int intValue = num.intValue();
        if (intValue != -1) {
            if (intValue == 1) {
                this.Q.f86548f.setActionChecked(true);
                tPTwoLineItemView2 = this.Q.f86547e;
            } else if (intValue == 2) {
                this.Q.f86547e.setActionChecked(true);
                tPTwoLineItemView2 = this.Q.f86548f;
            } else {
                return;
            }
            tPTwoLineItemView2.setActionChecked(false);
            tPTwoLineItemView = this.Q.f86545c;
        } else {
            this.Q.f86545c.setActionChecked(true);
            this.Q.f86548f.setActionChecked(false);
            tPTwoLineItemView = this.Q.f86547e;
        }
        tPTwoLineItemView.setActionChecked(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/appearance/view/AppearanceSettingsActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            this.S.h(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/appearance/view/AppearanceSettingsActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.S.h(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/account/appearance/view/AppearanceSettingsActivity", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            this.S.h(2);
        }
    }

    private void v2() {
        this.S.e().j(this, new d(this));
    }

    /* access modifiers changed from: protected */
    public void a1(int i10) {
        super.a1(i10);
        L1(AppearanceSettingsActivity.class);
        finish();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (c) new w0((a1) this, (w0.b) new b((FragmentActivity) this)).a(c.class);
        l2(R.string.appearance);
        this.Q.f86545c.getContent().setSingleLine(false);
        this.Q.f86545c.getActionRadio().setClickable(false);
        this.Q.f86545c.setOnClickListener(new a(this));
        this.Q.f86548f.getActionRadio().setClickable(false);
        this.Q.f86548f.setOnClickListener(new b(this));
        this.Q.f86547e.getActionRadio().setClickable(false);
        this.Q.f86547e.setOnClickListener(new c(this));
        v2();
        this.S.d();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        y c10 = y.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
