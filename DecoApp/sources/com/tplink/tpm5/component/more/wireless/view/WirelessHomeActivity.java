package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.advanced.more.afc.view.AfcActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import gk.a8;

public class WirelessHomeActivity extends BaseActivity {
    private a3 Q = null;

    private void n2(@Nullable Intent intent) {
        if (intent != null && AfcActivity.f29898y1.equals(intent.getStringExtra(AfcActivity.f29897x1))) {
            Intent intent2 = new Intent(this, WirelessSettingActivity.class);
            intent2.putExtra("mode", 3);
            startActivity(intent2);
            finish();
        }
    }

    private void o2() {
        Class cls = this.Q.L() ? WirelessAgentFragment.class : WirelessSettingSupport6GFragment.class;
        p2(cls.getName(), cls);
        n2(getIntent());
    }

    private void p2(String str, Class<? extends Fragment> cls) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.wireless_content, cls, (Bundle) null, str);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59630y;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (a3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a3.class);
        o2();
        l2(R.string.wireless_settings);
        this.Q.X0();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        n2(intent);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        setContentView((View) a8.c(getLayoutInflater()).getRoot());
    }
}
