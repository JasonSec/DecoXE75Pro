package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallBlockingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.IncomingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.SpecifyNumberBean;
import gk.l0;
import nk.b;
import org.jetbrains.annotations.Nullable;
import qi.c;
import sb.d;

public class CallBlockingActivity extends BaseActivity {
    public static final String X = "numberType";
    public static final String Y = "outgoingType";
    private l0 Q;
    private c S;
    private sb.c W;

    /* access modifiers changed from: private */
    public void A2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            b.D(getString(R.string.common_save_failed), this.Q.getRoot());
        }
    }

    private void B2() {
        l2(R.string.call_blocking_calls);
        if (this.S.h()) {
            this.Q.f83334p.getRoot().setVisibility(0);
        }
        Intent intent = new Intent(this, CallNumberListActivity.class);
        this.Q.f83322d.setOnClickListener(new f(this, intent));
        this.Q.f83326h.setOnClickListener(new h(this, intent));
        this.Q.f83325g.setOnClickListener(new i(this, intent));
        this.Q.f83323e.getActionSwitch().setOnUserCheckedChangeListener(new j(this));
        this.Q.f83320b.getActionSwitch().setOnUserCheckedChangeListener(new k(this));
        this.Q.f83333o.getActionSwitch().setOnUserCheckedChangeListener(new l(this));
        this.Q.f83337s.getActionSwitch().setOnUserCheckedChangeListener(new m(this));
        this.Q.f83338t.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
        this.Q.f83335q.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
        this.Q.f83329k.getActionSwitch().setOnUserCheckedChangeListener(new d(this));
        this.Q.f83327i.getActionSwitch().setOnUserCheckedChangeListener(new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(Intent intent, View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/voip/callblocking/view/CallBlockingActivity", "lambda$initView$0", new Object[]{view}))) {
            intent.putExtra(X, "incoming");
            intent.putExtra(Y, OutgoingType.SPECIFY_NUMBER);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Intent intent, View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/voip/callblocking/view/CallBlockingActivity", "lambda$initView$1", new Object[]{view}))) {
            intent.putExtra(X, "outgoing");
            intent.putExtra(Y, OutgoingType.SPECIFY_NUMBER);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.S.h()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f83327i.setActionChecked(!z10);
                return;
            }
            N2(R.id.block_out_specify_number_pref_sw, z10);
        }
        this.Q.f83325g.setVisibility(z10 ? 0 : 8);
        this.Q.f83327i.K(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(Intent intent, View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/voip/callblocking/view/CallBlockingActivity", "lambda$initView$2", new Object[]{view}))) {
            intent.putExtra(X, "outgoing");
            intent.putExtra(Y, OutgoingType.SPECIFY_PREF);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.S.h()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f83323e.setActionChecked(!z10);
                return;
            }
            N2(R.id.block_in_specify_number_tv, z10);
        }
        this.Q.f83322d.setVisibility(z10 ? 0 : 8);
        this.Q.f83323e.K(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.h()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83320b.setActionChecked(!z10);
            return;
        }
        N2(R.id.anonymous_number_sw, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.h()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83333o.setActionChecked(!z10);
            return;
        }
        N2(R.id.international_call_sw, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.h()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83337s.setActionChecked(!z10);
            return;
        }
        N2(R.id.roaming_sw, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.h()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83338t.setActionChecked(!z10);
            return;
        }
        N2(R.id.telephone_sw, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.h()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f83335q.setActionChecked(!z10);
            return;
        }
        N2(R.id.mobile_phone_sw, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.S.h()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f83329k.setActionChecked(!z10);
                return;
            }
            N2(R.id.block_out_specify_number_sw, z10);
        }
        this.Q.f83326h.setVisibility(z10 ? 0 : 8);
        this.Q.f83329k.K(z10);
    }

    private void N2(int i10, boolean z10) {
        CallBlockingBean callBlockingBean;
        k f10 = this.S.g().f();
        if (f10 != null && (callBlockingBean = (CallBlockingBean) f10.c()) != null) {
            IncomingBean incoming = callBlockingBean.getIncoming();
            OutgoingBean outgoing = callBlockingBean.getOutgoing();
            SpecifyNumberBean specifyNumberBean = new SpecifyNumberBean(z10);
            switch (i10) {
                case R.id.anonymous_number_sw:
                    incoming.setAnonymous(specifyNumberBean);
                    break;
                case R.id.block_in_specify_number_tv:
                    specifyNumberBean.setNumberList(incoming.getSpecifyNumber().getNumberList());
                    incoming.setSpecifyNumber(specifyNumberBean);
                    break;
                case R.id.block_out_specify_number_pref_sw:
                    specifyNumberBean.setNumberList(outgoing.getSpecifyPrefix().getNumberList());
                    outgoing.setSpecifyPrefix(specifyNumberBean);
                    break;
                case R.id.international_call_sw:
                    outgoing.setInternational(specifyNumberBean);
                    break;
                case R.id.mobile_phone_sw:
                    outgoing.setMobilePhone(specifyNumberBean);
                    break;
                case R.id.roaming_sw:
                    outgoing.setLongDistance(specifyNumberBean);
                    break;
                case R.id.telephone_sw:
                    outgoing.setTelephone(specifyNumberBean);
                    break;
                default:
                    specifyNumberBean.setNumberList(outgoing.getSpecifyNumber().getNumberList());
                    outgoing.setSpecifyNumber(specifyNumberBean);
                    break;
            }
            if (i10 == R.id.block_in_specify_number_tv || i10 == R.id.anonymous_number_sw) {
                callBlockingBean.setIncoming(incoming);
            } else {
                callBlockingBean.setOutgoing(outgoing);
            }
            this.S.k(callBlockingBean);
        }
    }

    private void O2() {
        this.S.f().j(this, new a(this));
        this.S.g().j(this, new e(this));
    }

    /* access modifiers changed from: private */
    public void P2(k<CallBlockingBean> kVar) {
        CallBlockingBean c10;
        if (kVar != null && (c10 = kVar.c()) != null) {
            String str = "0";
            int i10 = 0;
            if (c10.getIncoming() != null) {
                SpecifyNumberBean specifyNumber = c10.getIncoming().getSpecifyNumber();
                boolean isEnable = specifyNumber.isEnable();
                this.Q.f83323e.getActionSwitch().setChecked(isEnable);
                this.Q.f83322d.setVisibility(isEnable ? 0 : 8);
                this.Q.f83322d.setContentText(specifyNumber.getNumberList() == null ? str : String.valueOf(specifyNumber.getNumberList().size()));
                SpecifyNumberBean anonymous = c10.getIncoming().getAnonymous();
                if (anonymous != null) {
                    this.Q.f83320b.getActionSwitch().setChecked(anonymous.isEnable());
                }
            }
            if (c10.getOutgoing() != null) {
                if (c10.getOutgoing().getInternational() != null) {
                    this.Q.f83333o.getActionSwitch().setChecked(c10.getOutgoing().getInternational().isEnable());
                }
                if (c10.getOutgoing().getLongDistance() != null) {
                    this.Q.f83337s.getActionSwitch().setChecked(c10.getOutgoing().getLongDistance().isEnable());
                }
                if (c10.getOutgoing().getTelephone() != null) {
                    this.Q.f83338t.getActionSwitch().setChecked(c10.getOutgoing().getTelephone().isEnable());
                }
                if (c10.getOutgoing().getMobilePhone() != null) {
                    this.Q.f83335q.getActionSwitch().setChecked(c10.getOutgoing().getMobilePhone().isEnable());
                }
                if (c10.getOutgoing().getSpecifyNumber() != null) {
                    boolean isEnable2 = c10.getOutgoing().getSpecifyNumber().isEnable();
                    this.Q.f83329k.getActionSwitch().setChecked(isEnable2);
                    this.Q.f83326h.setVisibility(isEnable2 ? 0 : 8);
                    this.Q.f83326h.setContentText(c10.getOutgoing().getSpecifyNumber().getNumberList() == null ? str : String.valueOf(c10.getOutgoing().getSpecifyNumber().getNumberList().size()));
                }
                if (c10.getOutgoing().getSpecifyPrefix() != null) {
                    boolean isEnable3 = c10.getOutgoing().getSpecifyPrefix().isEnable();
                    this.Q.f83327i.getActionSwitch().setChecked(isEnable3);
                    TPTwoLineItemView tPTwoLineItemView = this.Q.f83325g;
                    if (!isEnable3) {
                        i10 = 8;
                    }
                    tPTwoLineItemView.setVisibility(i10);
                    TPTwoLineItemView tPTwoLineItemView2 = this.Q.f83325g;
                    if (c10.getOutgoing().getSpecifyPrefix().getNumberList() != null) {
                        str = String.valueOf(c10.getOutgoing().getSpecifyPrefix().getNumberList().size());
                    }
                    tPTwoLineItemView2.setContentText(str);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        c cVar = (c) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(c.class);
        this.S = cVar;
        cVar.e();
        O2();
        B2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        l0 c10 = l0.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
