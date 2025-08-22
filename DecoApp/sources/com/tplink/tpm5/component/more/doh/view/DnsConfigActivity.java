package com.tplink.tpm5.component.more.doh.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsMode;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsType;
import gk.o2;
import sb.c;
import sb.d;

public class DnsConfigActivity extends BaseActivity<o2> {
    public static final String W = "EXTRA_PAGE_TAG";
    public static final String X = "EXTRA_DNS_TYPE";
    public static final String Y = "EXTRA_DNS_MODE";
    public static final int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f62559b1 = 1;
    private int Q = 0;
    private c S;

    private void q2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        String str2;
        if (this.Q == 0) {
            l2(R.string.advanced_dns_privacy);
            ((o2) this.J).f84036b.setTitleText((int) R.string.advanced_doh_title);
            ((o2) this.J).f84036b.setContentText((int) R.string.advanced_doh_tip);
            ((o2) this.J).f84037c.setTitleText((int) R.string.advanced_dot_title);
            ((o2) this.J).f84037c.setContentText((int) R.string.advanced_dot_tip);
            if (getIntent() != null && getIntent().hasExtra(X)) {
                str2 = getIntent().getStringExtra(X);
                ((o2) this.J).f84036b.setActionChecked(DnsType.DOH.equals(str2));
                tPTwoLineItemView = ((o2) this.J).f84037c;
                str = DnsType.DOT;
            }
            ((o2) this.J).f84036b.getActionRadio().setClickable(false);
            ((o2) this.J).f84036b.setOnClickListener(new a(this));
            ((o2) this.J).f84037c.getActionRadio().setClickable(false);
            ((o2) this.J).f84037c.setOnClickListener(new b(this));
        }
        l2(R.string.advanced_dns_mode);
        ((o2) this.J).f84036b.setTitleText((int) R.string.advanced_dns_mode_default_title);
        ((o2) this.J).f84036b.getContent().setSingleLine(false);
        ((o2) this.J).f84036b.setContentText((int) R.string.advanced_dns_mode_default_tip);
        ((o2) this.J).f84037c.setTitleText((int) R.string.advanced_dns_mode_secure_title);
        ((o2) this.J).f84037c.getContent().setSingleLine(false);
        ((o2) this.J).f84037c.setContentText((int) R.string.advanced_dns_mode_secure_tip);
        if (getIntent() != null && getIntent().hasExtra(Y)) {
            str2 = getIntent().getStringExtra(Y);
            ((o2) this.J).f84036b.setActionChecked("default".equals(str2));
            tPTwoLineItemView = ((o2) this.J).f84037c;
            str = DnsMode.SECURE;
        }
        ((o2) this.J).f84036b.getActionRadio().setClickable(false);
        ((o2) this.J).f84036b.setOnClickListener(new a(this));
        ((o2) this.J).f84037c.getActionRadio().setClickable(false);
        ((o2) this.J).f84037c.setOnClickListener(new b(this));
        tPTwoLineItemView.setActionChecked(str.equals(str2));
        ((o2) this.J).f84036b.getActionRadio().setClickable(false);
        ((o2) this.J).f84036b.setOnClickListener(new a(this));
        ((o2) this.J).f84037c.getActionRadio().setClickable(false);
        ((o2) this.J).f84037c.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/more/doh/view/DnsConfigActivity", "lambda$initView$0", new Object[]{view})) && ((o2) this.J).f84037c.I()) {
            ((o2) this.J).f84036b.setActionChecked(true);
            ((o2) this.J).f84037c.setActionChecked(false);
            t2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/tpm5/component/more/doh/view/DnsConfigActivity", "lambda$initView$1", new Object[]{view})) && ((o2) this.J).f84036b.I()) {
            ((o2) this.J).f84036b.setActionChecked(false);
            ((o2) this.J).f84037c.setActionChecked(true);
            t2();
        }
    }

    private void t2() {
        String str;
        String str2;
        Intent intent = new Intent();
        if (this.Q == 0) {
            str2 = ((o2) this.J).f84036b.I() ? DnsType.DOH : DnsType.DOT;
            str = X;
        } else {
            str2 = ((o2) this.J).f84036b.I() ? "default" : DnsMode.SECURE;
            str = Y;
        }
        intent.putExtra(str, str2);
        setResult(-1, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        if (getIntent() != null) {
            this.Q = getIntent().getIntExtra(W, 0);
        }
        q2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: p2 */
    public o2 t1(@Nullable Bundle bundle) {
        return o2.c(getLayoutInflater());
    }
}
