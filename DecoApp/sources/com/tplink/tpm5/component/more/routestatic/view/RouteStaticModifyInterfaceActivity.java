package com.tplink.tpm5.component.more.routestatic.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.routestatic.adapter.d;
import ei.l;
import gk.w5;

public class RouteStaticModifyInterfaceActivity extends BaseActivity<w5> {
    private w5 Q;
    private l S;
    private d W;

    private void o2() {
        Intent intent = new Intent();
        intent.putExtra("interfaceType", this.W.f());
        setResult(-1, intent);
        finish();
    }

    private void p2() {
        l2(R.string.route_static_interface_title);
        d dVar = new d(this.S.t(), getIntent().getStringExtra("interfaceType"));
        this.W = dVar;
        dVar.setHasStableIds(true);
        this.Q.f86099c.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Q.f86099c.setAdapter(this.W);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        p2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n2 */
    public w5 t1(@Nullable Bundle bundle) {
        w5 c10 = w5.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        o2();
        return true;
    }
}
