package com.tplink.tpm5.component.more.iptv.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.o;
import java.util.ArrayList;
import java.util.List;
import kh.b;
import sb.c;
import sb.d;

public class IPTVModeSelectActivity extends BaseActivity {
    private o Q;
    private final List<String> S = new ArrayList();
    private String W = "";
    private c X;

    private void o2() {
        Intent intent = getIntent();
        intent.putExtra(IPTVSettingActivity.f63534y1, this.W);
        setResult(-1, intent);
        finish();
    }

    private void p2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getString(IPTVSettingActivity.f63534y1, "");
            ArrayList<String> stringArrayList = extras.getStringArrayList(IPTVSettingActivity.f63533x1);
            this.S.clear();
            this.S.addAll(stringArrayList);
        }
    }

    private void q2() {
        l2(R.string.advanced_iptv_mode);
        b bVar = new b();
        this.Q.f84004c.setAdapter(bVar);
        bVar.j(new a(this, bVar));
        bVar.k(this.S, this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(b bVar, View view) {
        String str;
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/iptv/view/IPTVModeSelectActivity", "lambda$initView$0", new Object[]{view})) && (str = (String) view.getTag()) != null) {
            this.W = str;
            bVar.k(this.S, str);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        o2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        o2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o c10 = o.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        p2();
        q2();
    }
}
