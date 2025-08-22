package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.wan.adapter.a;
import gk.j7;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class WanCommonSelectActivity extends BaseActivity {
    public static final String Z = "internet_info_select_title";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f70619b1 = "internet_info_select_list";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f70620i1 = "internet_info_current_select";
    private j7 Q;
    private int S;
    private int W;
    private final List<Integer> X = new ArrayList();
    private c Y;

    private void o2() {
        Intent intent = getIntent();
        intent.putExtra(f70620i1, this.S);
        setResult(-1, intent);
        finish();
    }

    private void p2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getInt(Z);
            this.S = extras.getInt(f70620i1);
            ArrayList<Integer> integerArrayList = extras.getIntegerArrayList(f70619b1);
            this.X.clear();
            if (integerArrayList != null) {
                this.X.addAll(integerArrayList);
            }
        }
    }

    private void q2() {
        l2(this.W);
        a aVar = new a(this, this.X, this.S);
        aVar.setHasStableIds(true);
        this.Q.f82874b.setAdapter(aVar);
        aVar.g(new d3(this, aVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(a aVar, View view) {
        Integer num;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/wan/view/WanCommonSelectActivity", "lambda$initView$0", new Object[]{view})) && (num = (Integer) view.getTag()) != null) {
            int intValue = num.intValue();
            this.S = intValue;
            aVar.h(intValue);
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
        j7 c10 = j7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        p2();
        q2();
    }
}
