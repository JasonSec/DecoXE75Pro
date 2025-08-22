package com.tplink.tpm5.component.more.scaffold.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.f;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.scaffold.adapter.a;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.viewmodel.e0;
import gk.s;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class AdvancedSettingV2Activity extends BaseActivity {
    private s Q;
    private a S = null;
    private e0 W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/scaffold/view/AdvancedSettingV2Activity", "lambda$bindView$0", new Object[]{view}))) {
            t2((MoreFunctionComponent) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(DialogInterface dialogInterface, int i10) {
        Q1("tplink://modular.platform/feature/more/ecomode/general");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(List list) {
        this.S.m(list);
    }

    private void u2() {
        new b(this).m(R.string.wifi_schedule_cannot_switch_operation_mode).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.wifi_schedule_go_to_set, new c(this)).O();
    }

    private void v2() {
        this.W.d0().j(this, new d(this));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.C;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (e0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e0.class);
        v2();
        this.W.M0();
    }

    public void t2(MoreFunctionComponent moreFunctionComponent) {
        if (!this.W.i0() || !MoreFunctionComponent.WORKING_MODE.equals(moreFunctionComponent)) {
            if (!moreFunctionComponent.isSubmoduleSupport() || f.d(moreFunctionComponent.getSubmoduleUrl())) {
                K1(moreFunctionComponent.getComponentTarget());
            } else {
                Q1(moreFunctionComponent.getSubmoduleUrl());
            }
            if (moreFunctionComponent.getTrackerLabel() != null) {
                sk.c.k().v(a.b.f59289j, "ActionEntry", moreFunctionComponent.getTrackerLabel());
            }
            if (moreFunctionComponent == MoreFunctionComponent.INTERNET_BACKUP || moreFunctionComponent == MoreFunctionComponent.MULTI_BACKUP) {
                sk.c.k().v(a.b.f59270c1, a.C0470a.A5, new InternetBackupAnalysisBean("advanced").toString());
                return;
            }
            return;
        }
        u2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        s c10 = s.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.advanced_title);
        com.tplink.tpm5.component.more.scaffold.adapter.a aVar = new com.tplink.tpm5.component.more.scaffold.adapter.a(new ArrayList());
        this.S = aVar;
        aVar.setHasStableIds(true);
        this.Q.f85148b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Q.f85148b.setAdapter(this.S);
        this.S.l(new e(this));
    }
}
