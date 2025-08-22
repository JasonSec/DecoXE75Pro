package com.tplink.tpm5.component.more.dslstatus.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.dslstatus.adapter.a;
import com.tplink.tpm5.component.more.dslstatus.adapter.b;
import gk.s2;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import yg.f;

public class DslStatusActivity extends BaseActivity {
    private f Q;
    private s2 S;
    private a W;
    private b X;

    private void p2() {
        l2(R.string.advanced_dsl_status);
        a aVar = new a();
        this.W = aVar;
        aVar.setHasStableIds(true);
        this.S.f85174b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.S.f85174b.setAdapter(this.W);
        b bVar = new b();
        this.X = bVar;
        bVar.setHasStableIds(true);
        this.S.f85177e.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.S.f85177e.setAdapter(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(List list) {
        if (list != null) {
            this.W.g(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(List list) {
        if (list != null) {
            this.X.e(list);
        }
    }

    private void s2() {
        this.Q.j().j(this, new a(this));
        this.Q.k().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        p2();
        s2();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        f fVar = this.Q;
        if (fVar != null) {
            fVar.y();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        f fVar = this.Q;
        if (fVar != null) {
            fVar.x();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        s2 c10 = s2.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
