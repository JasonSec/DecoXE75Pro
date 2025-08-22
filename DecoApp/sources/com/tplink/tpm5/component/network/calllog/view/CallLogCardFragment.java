package com.tplink.tpm5.component.network.calllog.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.calllog.view.CallLogActivity;
import com.tplink.tpm5.component.more.voip.calllog.view.CallLogInfoFragment;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogUnreadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.voicemail.adapter.l;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import gk.tc;
import java.util.List;
import jj.a;
import sb.c;
import sb.d;

public class CallLogCardFragment extends CardViewFragment<tc> {

    /* renamed from: m  reason: collision with root package name */
    private a f72163m;

    /* renamed from: n  reason: collision with root package name */
    private c f72164n;

    private String C1(String str) {
        int i10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1073880421:
                if (str.equals(CallType.MISSED)) {
                    c10 = 0;
                    break;
                }
                break;
            case -677145915:
                if (str.equals(CallType.FORWARD)) {
                    c10 = 1;
                    break;
                }
                break;
            case 61682540:
                if (str.equals("outgoing")) {
                    c10 = 2;
                    break;
                }
                break;
            case 92796966:
                if (str.equals("incoming")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = R.string.telephony_call_log_missed_call;
                break;
            case 1:
                i10 = R.string.voip_call_forwarding;
                break;
            case 2:
                i10 = R.string.voip_call_log_call_type_outgoing;
                break;
            case 3:
                i10 = R.string.voip_call_log_call_type_incoming;
                break;
            default:
                return "";
        }
        return getString(i10);
    }

    private String D1(String str) {
        k f10 = this.f72163m.e().f();
        ContactInfoResult contactInfoResult = f10 != null ? (ContactInfoResult) f10.c() : null;
        return (contactInfoResult == null || contactInfoResult.getContactMap() == null || contactInfoResult.getContactMap().get(str) == null) ? str : contactInfoResult.getContactMap().get(str);
    }

    private void E1() {
        g.g(((tc) this.f74768l).f85488d).t();
        g.g(((tc) this.f74768l).f85489e).g();
    }

    private void F1() {
        View.OnClickListener onClickListener;
        View view;
        if (g.q(requireContext())) {
            ((tc) this.f74768l).f85486b.setOnClickListener(new a(this));
            view = ((tc) this.f74768l).f85487c;
            onClickListener = new b(this);
        } else {
            ((tc) this.f74768l).f85486b.getEndIcon().setOnClickListener(new c(this));
            view = ((tc) this.f74768l).f85487c.getEndIcon();
            onClickListener = new d(this);
        }
        view.setOnClickListener(onClickListener);
        ((tc) this.f74768l).f85489e.setOnClickListener(new e(this));
        E1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f72164n == null) {
            this.f72164n = new c();
        }
        if (!this.f72164n.b(d.b("com/tplink/tpm5/component/network/calllog/view/CallLogCardFragment", "lambda$initView$0", new Object[]{view}))) {
            P1((CallLogBean) ((tc) this.f74768l).f85486b.getEndIcon().getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f72164n == null) {
            this.f72164n = new c();
        }
        if (!this.f72164n.b(d.b("com/tplink/tpm5/component/network/calllog/view/CallLogCardFragment", "lambda$initView$1", new Object[]{view}))) {
            P1((CallLogBean) ((tc) this.f74768l).f85487c.getEndIcon().getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f72164n == null) {
            this.f72164n = new c();
        }
        if (!this.f72164n.b(d.b("com/tplink/tpm5/component/network/calllog/view/CallLogCardFragment", "lambda$initView$2", new Object[]{view}))) {
            P1((CallLogBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f72164n == null) {
            this.f72164n = new c();
        }
        if (!this.f72164n.b(d.b("com/tplink/tpm5/component/network/calllog/view/CallLogCardFragment", "lambda$initView$3", new Object[]{view}))) {
            P1((CallLogBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f72164n == null) {
            this.f72164n = new c();
        }
        if (!this.f72164n.b(d.b("com/tplink/tpm5/component/network/calllog/view/CallLogCardFragment", "lambda$initView$4", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.T3);
            O0(CallLogActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L1() {
        return getString(R.string.camera_security_activate_to_view_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1(CallLogBean callLogBean) {
        String C1 = C1(callLogBean.getCallType());
        if (CallType.FORWARD.equals(callLogBean.getCallType())) {
            C1 = g.t(new String[]{C1, callLogBean.getForwardNumber()}, Boolean.TRUE);
        }
        return g.s(((tc) this.f74768l).f85486b.getTitle().getText().toString(), C1, ((tc) this.f74768l).f85486b.getContent().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N1() {
        return getString(R.string.camera_security_activate_to_view_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O1(CallLogBean callLogBean) {
        String C1 = C1(callLogBean.getCallType());
        if (CallType.FORWARD.equals(callLogBean.getCallType())) {
            C1 = g.t(new String[]{C1, callLogBean.getForwardNumber()}, Boolean.TRUE);
        }
        return g.s(((tc) this.f74768l).f85487c.getTitle().getText().toString(), C1, pd.a.j(l.f69164i, callLogBean.getDate().longValue() * 1000));
    }

    private void P1(CallLogBean callLogBean) {
        if (callLogBean != null) {
            this.f72163m.f(callLogBean.getId());
            CallLogInfoFragment.J3(false, callLogBean).show(getChildFragmentManager(), CallLogInfoFragment.class.getName());
        }
    }

    private void Q1(int i10, List<CallLogBean> list) {
        CallLogBean callLogBean = list.get(0);
        ((tc) this.f74768l).f85486b.getTitle().setText(D1(callLogBean.getNumber()));
        ((tc) this.f74768l).f85486b.getContent().setText(pd.a.j(l.f69164i, callLogBean.getDate().longValue() * 1000));
        ((tc) this.f74768l).f85486b.getEndIcon().setTag(callLogBean);
        g.g(((tc) this.f74768l).f85486b).h(new g(this)).r(new h(this, callLogBean));
        if (list.size() == 1) {
            ((tc) this.f74768l).f85487c.setVisibility(8);
        } else if (list.size() > 1) {
            CallLogBean callLogBean2 = list.get(1);
            ((tc) this.f74768l).f85487c.getTitle().setText(D1(callLogBean2.getNumber()));
            ((tc) this.f74768l).f85487c.getContent().setText(pd.a.j(l.f69164i, callLogBean2.getDate().longValue() * 1000));
            ((tc) this.f74768l).f85487c.getEndIcon().setTag(callLogBean2);
            ((tc) this.f74768l).f85487c.setVisibility(0);
            g.g(((tc) this.f74768l).f85487c).h(new i(this)).r(new j(this, callLogBean2));
            if (list.size() != 2) {
                ((tc) this.f74768l).f85489e.setText(getString(R.string.telephony_call_log_other_missed_call, Integer.valueOf(i10 - 2)));
                return;
            }
        } else {
            return;
        }
        ((tc) this.f74768l).f85489e.setText(R.string.telephony_voice_mail_show_all);
    }

    /* access modifiers changed from: private */
    public void R1(k<CallLogUnreadResult> kVar) {
        CallLogUnreadResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null && c10.getCallLogList() != null && !c10.getCallLogList().isEmpty()) {
            Q1(c10.getUnreadCount(), c10.getCallLogList());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public tc o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return tc.d(layoutInflater, viewGroup, true);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f72163m = (jj.a) new w0((a1) this, (w0.b) new i((Fragment) this)).a(jj.a.class);
        F1();
        this.f72163m.d().j(getViewLifecycleOwner(), new f(this));
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f72163m.c();
    }
}
