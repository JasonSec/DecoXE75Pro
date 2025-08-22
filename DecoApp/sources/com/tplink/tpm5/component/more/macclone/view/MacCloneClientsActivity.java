package com.tplink.tpm5.component.more.macclone.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.macclone.bean.MacCloneClientBean;
import com.tplink.tpm5.component.more.macclone.viewmodel.c;
import gk.r1;
import java.util.ArrayList;
import java.util.List;
import oh.d;
import org.jetbrains.annotations.Nullable;

public class MacCloneClientsActivity extends BaseActivity<r1> {
    private final List<MacCloneClientBean> Q = new ArrayList();
    private d S = null;
    private MacCloneClientBean W = null;
    private String X = null;
    private r1 Y;
    private c Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private sb.c f63776b1;

    private void q2() {
        l2(R.string.advanced_mac_clone_select_client);
        this.X = getIntent().getStringExtra(MacCloneSettingActivity.f63777x1);
        d dVar = new d(this.Q);
        this.S = dVar;
        dVar.setHasStableIds(true);
        this.Y.f84905d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Y.f84905d.setAdapter(this.S);
        this.S.l(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.f63776b1 == null) {
            this.f63776b1 = new sb.c();
        }
        if (!this.f63776b1.b(sb.d.b("com/tplink/tpm5/component/more/macclone/view/MacCloneClientsActivity", "lambda$initView$0", new Object[]{view}))) {
            for (MacCloneClientBean selected : this.Q) {
                selected.setSelected(false);
            }
            ((MacCloneClientBean) view.getTag()).setSelected(true);
            this.W = (MacCloneClientBean) view.getTag();
            Intent intent = new Intent();
            intent.putExtra(MacCloneSettingActivity.f63777x1, this.W.getMac());
            setResult(-1, intent);
        }
    }

    private void s2() {
        this.Z.e().j(this, new a(this));
    }

    /* access modifiers changed from: private */
    public void t2(List<MacCloneClientBean> list) {
        View view;
        this.Q.clear();
        if (list != null) {
            for (MacCloneClientBean next : list) {
                if (TextUtils.equals(next.getMac(), this.X)) {
                    next.setSelected(true);
                    this.W = next;
                }
                this.Q.add(next);
            }
        }
        this.S.notifyDataSetChanged();
        if (this.Q.isEmpty()) {
            this.Y.f84904c.setVisibility(8);
            view = this.Y.f84903b;
        } else {
            this.Y.f84903b.setVisibility(8);
            view = this.Y.f84904c;
        }
        view.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.L;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Z = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        q2();
        s2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: p2 */
    public r1 t1(@androidx.annotation.Nullable Bundle bundle) {
        r1 c10 = r1.c(getLayoutInflater());
        this.Y = c10;
        return c10;
    }
}
