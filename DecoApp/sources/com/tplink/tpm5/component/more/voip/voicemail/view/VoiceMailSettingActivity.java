package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import com.tplink.tpm5.component.more.voip.voicemail.viewmodel.h;
import gk.y6;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class VoiceMailSettingActivity extends BaseActivity {
    private static final String Y = "default";
    private static final String Z = "custom";
    private y6 Q;
    private h S;
    private VoiceMailSettingBean W = null;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(CompoundButton compoundButton, boolean z10, boolean z11) {
        VoiceMailSettingBean voiceMailSettingBean = this.W;
        if (voiceMailSettingBean != null) {
            voiceMailSettingBean.setEnable(z10);
        }
        this.Q.f86604e.setVisibility(z10 ? 0 : 8);
        if (!z11) {
            return;
        }
        if (!this.S.p() || !z10) {
            this.S.z(z10);
            this.Q.f86607h.setClickable(true);
            return;
        }
        K2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            M2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            N2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/voip/voicemail/view/VoiceMailSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            J2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.S.z(true);
        this.Q.f86607h.setClickable(false);
        this.Q.f86607h.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.Q.f86607h.getActionSwitch().setStateLoading(false);
        this.Q.f86607h.getActionSwitch().setClickable(false);
        this.Q.f86607h.getActionSwitch().setChecked(false);
        this.Q.f86607h.setClickable(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(VoiceMailSettingBean voiceMailSettingBean) {
        this.W = voiceMailSettingBean;
    }

    private void I2() {
        String string = getString(R.string.telephony_voice_mail_setting_mail_duration);
        VoiceMailSettingBean voiceMailSettingBean = this.W;
        VoiceSettingInputFragment.D3(string, voiceMailSettingBean == null ? "" : String.valueOf(voiceMailSettingBean.getDuration())).show(B0(), VoiceSettingInputFragment.class.getName());
    }

    private void J2() {
        VoiceMailGreetingFragment.N3().show(B0(), VoiceMailGreetingFragment.class.getName());
    }

    private void K2() {
        new b(this).d(false).m(R.string.telephony_voice_mail_isp_enable_tips).B(R.string.common_ok, new c0(this)).r(R.string.common_cancel, new d0(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public void L2(Boolean bool) {
        if (bool == null) {
            this.Q.f86607h.getActionSwitch().setStateLoading(true);
            this.Q.f86607h.setClickable(false);
        } else if (bool.booleanValue()) {
            this.Q.f86607h.getActionSwitch().setStateLoading(false);
            this.Q.f86607h.getActionSwitch().setClickable(false);
            this.Q.f86607h.setClickable(true);
        } else {
            this.Q.f86607h.getActionSwitch().setStateLoading(false);
            this.Q.f86607h.getActionSwitch().setClickable(false);
            this.Q.f86607h.setClickable(true);
            nk.b.D(getString(R.string.common_save_failed), this.Q.getRoot());
        }
    }

    private void M2() {
        String string = getString(R.string.telephony_voice_mail_setting_no_answer_time);
        VoiceMailSettingBean voiceMailSettingBean = this.W;
        VoiceSettingInputFragment.D3(string, voiceMailSettingBean == null ? "" : String.valueOf(voiceMailSettingBean.getNoAnswerTime())).show(B0(), VoiceSettingInputFragment.class.getName());
    }

    private void N2() {
        VoiceRemoteAccessFragment.M3(this.W.getRemoteAccess()).show(B0(), VoiceRemoteAccessFragment.class.getName());
    }

    private void O2() {
        this.S.m();
        this.S.n().j(this, new z(this));
        this.S.l().j(this, new a0(this));
        this.S.k().j(this, new b0(this));
    }

    /* access modifiers changed from: private */
    public void P2(k<VoiceMailSettingBean> kVar) {
        VoiceMailSettingBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.Q.f86607h.getActionSwitch().setChecked(c10.isEnable());
            this.Q.f86601b.getContent().setText(String.valueOf(c10.getNoAnswerTime()));
            this.Q.f86603d.getContent().setText(String.valueOf(c10.getDuration()));
            this.Q.f86605f.getContent().setText(x2(y2(c10.getDefaultGreeting())));
            if (c10.getRemoteAccess() != null) {
                this.Q.f86602c.getContent().setText(c10.getRemoteAccess().isEnable() ? R.string.common_enabled : R.string.common_disabled);
            }
            this.W = c10;
        }
    }

    private String x2(String str) {
        int i10;
        if ("default".equals(str)) {
            i10 = R.string.telephony_voice_mail_setting_default;
        } else if (!"custom".equals(str)) {
            return str;
        } else {
            i10 = R.string.location_custom;
        }
        return getString(i10);
    }

    private String y2(String str) {
        k f10 = this.S.n().f();
        VoiceMailSettingBean voiceMailSettingBean = f10 != null ? (VoiceMailSettingBean) f10.c() : null;
        if (voiceMailSettingBean == null || voiceMailSettingBean.getGreetingList() == null) {
            return str;
        }
        for (VoiceMailSettingBean.Greeting next : voiceMailSettingBean.getGreetingList()) {
            if (next.getGreetingId().equals(str)) {
                return next.getName();
            }
        }
        return str;
    }

    private void z2() {
        l2(R.string.telephony_voice_mail_setting_title);
        this.Q.f86607h.getActionSwitch().setOnUserCheckedChangeListener(new e0(this));
        this.Q.f86601b.setOnClickListener(new f0(this));
        this.Q.f86603d.setOnClickListener(new g0(this));
        this.Q.f86602c.setOnClickListener(new h0(this));
        this.Q.f86605f.setOnClickListener(new i0(this));
        this.Q.f86606g.setVisibility(this.S.p() ? 0 : 8);
        this.Q.f86606g.setText(getString(R.string.telephony_voice_mail_isp_tips, new Object[]{this.S.i()}));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        z2();
        O2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        y6 c10 = y6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
