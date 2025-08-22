package com.tplink.tpm5.component.network.message.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.message.adapter.e0;
import com.tplink.tpm5.component.network.message.viewmodel.k;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import gk.t5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class RepeatAutomationActivity extends BaseActivity {
    private t5 Q;
    private MenuItem S;
    private final List<AutomationTaskBean> W = new ArrayList();
    private final List<AutomationTaskBean> X = new ArrayList();
    private k Y;

    private void p2() {
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= this.W.size()) {
                break;
            } else if (this.W.get(i10).is_enable() != this.X.get(i10).is_enable()) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void q2() {
        Bundle extras;
        List list;
        this.W.clear();
        this.X.clear();
        if (getIntent() != null && (extras = getIntent().getExtras()) != null && (list = (List) extras.getSerializable("repeat_task")) != null && list.size() > 0) {
            Collections.sort(list, new f0());
            this.W.addAll(list);
            for (int i10 = 0; i10 < list.size(); i10++) {
                this.X.add(((AutomationTaskBean) list.get(i10)).clone());
            }
        }
    }

    private void r2() {
        l2(R.string.m6_automation_repeat_task_title);
        this.Q.f85436b.setLayoutManager(new LinearLayoutManager(this));
        e0 e0Var = new e0(this.X);
        this.Q.f85436b.setAdapter(e0Var);
        e0Var.i(new e0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(boolean z10) {
        p2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Y = (k) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k.class);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_done, menu);
        this.S = menu.findItem(R.id.common_done);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_done) {
            this.Y.q0(this.X);
        }
        finish();
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        t5 c10 = t5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        q2();
        r2();
    }
}
