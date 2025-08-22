package com.tplink.tpm5.component.more.cpe.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.cpe.adapter.d;
import gk.v0;
import java.util.ArrayList;
import sb.c;

public class CellLockSettingActivity extends BaseActivity<v0> {
    public static final String S = "param_type";
    public static final String W = "default_selected_param";
    public static final String X = "selected_param";
    public static final String Y = "item_list";
    public static final int Z = 0;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f62074b1 = 1;
    private c Q;

    private void p2(String str) {
        Intent intent = new Intent();
        intent.putExtra(X, str.replace(getString(R.string.cell_lock_scs_unit_suffix), ""));
        setResult(-1, intent);
        finish();
    }

    private void q2() {
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(Y);
        String stringExtra = getIntent().getStringExtra(W);
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        int intExtra = getIntent().getIntExtra(S, 0);
        if (intExtra == 0) {
            l2(R.string.common_band);
            ((v0) this.J).f85824c.setVisibility(0);
        } else if (intExtra == 1) {
            l2(R.string.common_scs);
            ((v0) this.J).f85824c.setVisibility(8);
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str : stringArrayListExtra) {
                arrayList.add(str + getString(R.string.cell_lock_scs_unit_suffix));
            }
            stringExtra = stringExtra + getString(R.string.cell_lock_scs_unit_suffix);
            stringArrayListExtra = arrayList;
        }
        d dVar = new d(stringArrayListExtra, stringExtra);
        dVar.setHasStableIds(true);
        dVar.j(new n0(this));
        ((v0) this.J).f85823b.setAdapter(dVar);
        ((v0) this.J).f85823b.setLayoutManager(new LinearLayoutManager(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.Q == null) {
            this.Q = new c();
        }
        if (!this.Q.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/CellLockSettingActivity", "lambda$initView$0", new Object[]{view}))) {
            p2((String) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o2 */
    public v0 t1(@Nullable Bundle bundle) {
        return v0.c(getLayoutInflater());
    }
}
