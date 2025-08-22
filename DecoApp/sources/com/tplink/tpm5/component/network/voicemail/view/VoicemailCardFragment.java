package com.tplink.tpm5.component.network.voicemail.view;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.slider.Slider;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailUnreadListResult;
import com.tplink.tpm5.component.more.voip.voicemail.adapter.l;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceMailActivity;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import gk.ed;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import pj.d;
import sb.c;

public class VoicemailCardFragment extends CardViewFragment<ed> {

    /* renamed from: m  reason: collision with root package name */
    private d f75148m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final com.tplink.tpm5.util.media.a f75149n = com.tplink.tpm5.util.media.a.c();

    /* renamed from: o  reason: collision with root package name */
    private String f75150o = null;

    /* renamed from: p  reason: collision with root package name */
    private c f75151p;

    class a implements Slider.b {
        a() {
        }

        /* renamed from: a0 */
        public void c(@NonNull Slider slider) {
            VoicemailCardFragment.this.f75149n.j((int) ((slider.getValue() * ((float) VoicemailCardFragment.this.f75149n.b())) / (slider.getValueTo() - slider.getValueFrom())));
        }

        /* renamed from: w */
        public void b(@NonNull Slider slider) {
        }
    }

    class b implements Slider.b {
        b() {
        }

        /* renamed from: a0 */
        public void c(@NonNull Slider slider) {
            VoicemailCardFragment.this.f75149n.j((int) ((slider.getValue() * ((float) VoicemailCardFragment.this.f75149n.b())) / (slider.getValueTo() - slider.getValueFrom())));
        }

        /* renamed from: w */
        public void b(@NonNull Slider slider) {
        }
    }

    private void B2(dj.b bVar) {
        if (this.f75149n.f()) {
            A2();
            return;
        }
        this.f75148m.g(false, bVar.c(), bVar.d());
        ((ed) this.f74768l).getRoot().announceForAccessibility(getString(R.string.voip_downloading_voice_mail));
    }

    private void C2(ImageView imageView, boolean z10) {
        g.g(imageView).r(z10 ? new n(this) : new o(this));
    }

    private void D2(int i10, List<VoiceMailBean> list) {
        int i11 = i10;
        List<VoiceMailBean> list2 = list;
        if (i11 != 0 && !list.isEmpty()) {
            VoiceMailBean voiceMailBean = list2.get(0);
            ((ed) this.f74768l).f81646w.getTitle().setText(W1(voiceMailBean.getNumber()));
            ((ed) this.f74768l).f81646w.getContent().setText(pd.a.j(l.f69164i, voiceMailBean.getDate() * 1000));
            ((ed) this.f74768l).f81630g.setText(jk.a.F(voiceMailBean.getDuration()));
            ((ed) this.f74768l).f81633j.setVisibility(0);
            ((ed) this.f74768l).f81634k.setVisibility(0);
            ((ed) this.f74768l).f81631h.setVisibility(8);
            ((ed) this.f74768l).f81641r.setVisibility(8);
            ((ed) this.f74768l).f81627d.setText(R.string.telephony_voice_mail_show_all);
            dj.b bVar = new dj.b(voiceMailBean.getId(), voiceMailBean.getStatus(), voiceMailBean.getNumber(), voiceMailBean.getDate(), voiceMailBean.getDuration(), voiceMailBean.getMd5(), false, false);
            ((ed) this.f74768l).f81634k.setTag(bVar);
            g.g(((ed) this.f74768l).f81625b).r(new x(this, bVar));
            if (list.size() > 1) {
                VoiceMailBean voiceMailBean2 = list2.get(1);
                dj.b bVar2 = new dj.b(voiceMailBean2.getId(), voiceMailBean2.getStatus(), voiceMailBean2.getNumber(), voiceMailBean2.getDate(), voiceMailBean2.getDuration(), voiceMailBean2.getMd5(), false, false);
                ((ed) this.f74768l).f81642s.setTag(bVar2);
                ((ed) this.f74768l).f81647x.getTitle().setText(W1(voiceMailBean2.getNumber()));
                ((ed) this.f74768l).f81647x.getContent().setText(pd.a.j(l.f69164i, voiceMailBean2.getDate() * 1000));
                ((ed) this.f74768l).f81638o.setText(jk.a.F(voiceMailBean2.getDuration()));
                g.g(((ed) this.f74768l).f81626c).r(new y(this, bVar2));
                if (i11 == 2) {
                    ((ed) this.f74768l).f81627d.setText(R.string.telephony_voice_mail_show_all);
                } else {
                    ((ed) this.f74768l).f81627d.setText(getString(R.string.telephony_voice_mail_unread, Integer.valueOf(i11 - 2)));
                }
                ((ed) this.f74768l).f81647x.setVisibility(0);
                ((ed) this.f74768l).f81647x.K(true);
                return;
            }
            ((ed) this.f74768l).f81647x.setVisibility(8);
        }
    }

    private void E2() {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        if (this.f75149n.f()) {
            float valueTo = ((ed) this.f74768l).f81636m.getValueTo() - ((ed) this.f74768l).f81636m.getValueFrom();
            if (((ed) this.f74768l).f81633j.getVisibility() == 0) {
                float a10 = (((float) this.f75149n.a()) * valueTo) / ((float) this.f75149n.b());
                if (a10 > 99.0f) {
                    T t10 = this.f74768l;
                    ((ed) t10).f81636m.setValue(((ed) t10).f81636m.getValueFrom());
                    ((ed) this.f74768l).f81637n.setText(jk.a.F(0));
                    dVar = g.g(((ed) this.f74768l).f81625b);
                    aVar = new a(this);
                } else {
                    ((ed) this.f74768l).f81636m.setValue(a10);
                    ((ed) this.f74768l).f81637n.setText(jk.a.F(this.f75149n.a() / 1000));
                    dVar = g.g(((ed) this.f74768l).f81625b);
                    aVar = new l(this);
                }
            } else {
                float a11 = (((float) this.f75149n.a()) * valueTo) / ((float) this.f75149n.b());
                if (a11 > 99.0f) {
                    T t11 = this.f74768l;
                    ((ed) t11).f81644u.setValue(((ed) t11).f81644u.getValueFrom());
                    ((ed) this.f74768l).f81645v.setText(jk.a.F(0));
                    dVar = g.g(((ed) this.f74768l).f81626c);
                    aVar = new v(this);
                } else {
                    ((ed) this.f74768l).f81644u.setValue(a11);
                    ((ed) this.f74768l).f81645v.setText(jk.a.F(this.f75149n.a() / 1000));
                    dVar = g.g(((ed) this.f74768l).f81626c);
                    aVar = new w(this);
                }
            }
            dVar.r(aVar);
        }
        if (this.f75149n.d() == 0 && !this.f75149n.f()) {
            this.f75148m.f();
        }
    }

    /* access modifiers changed from: private */
    public void F2(VoiceFileBean voiceFileBean) {
        TextView textView;
        TPLoadingIndicator tPLoadingIndicator;
        if (voiceFileBean == null) {
            nk.b.D(getString(R.string.telephony_voice_mail_failed_download_tips), requireParentFragment().getView());
            return;
        }
        String audioId = voiceFileBean.getAudioId();
        String voiceFilePath = voiceFileBean.getVoiceFilePath();
        if (voiceFilePath == null) {
            if (((ed) this.f74768l).f81633j.getVisibility() == 0) {
                ((ed) this.f74768l).f81634k.setVisibility(8);
                tPLoadingIndicator = ((ed) this.f74768l).f81631h;
            } else {
                ((ed) this.f74768l).f81642s.setVisibility(8);
                tPLoadingIndicator = ((ed) this.f74768l).f81639p;
            }
            tPLoadingIndicator.setVisibility(0);
            return;
        }
        if (((ed) this.f74768l).f81633j.getVisibility() == 0) {
            ((ed) this.f74768l).f81631h.setVisibility(8);
            ((ed) this.f74768l).f81634k.setVisibility(0);
            dj.b bVar = (dj.b) ((ed) this.f74768l).f81642s.getTag();
            if (bVar != null) {
                ((ed) this.f74768l).f81638o.setText(jk.a.F(bVar.b()));
            }
            ((ed) this.f74768l).f81634k.setImageResource(R.drawable.svg_network_pause);
            C2(((ed) this.f74768l).f81634k, false);
            ((ed) this.f74768l).f81644u.setValue(0.0f);
            textView = ((ed) this.f74768l).f81645v;
        } else {
            ((ed) this.f74768l).f81639p.setVisibility(8);
            ((ed) this.f74768l).f81642s.setVisibility(0);
            dj.b bVar2 = (dj.b) ((ed) this.f74768l).f81634k.getTag();
            if (bVar2 != null) {
                ((ed) this.f74768l).f81630g.setText(jk.a.F(bVar2.b()));
            }
            ((ed) this.f74768l).f81642s.setImageResource(R.drawable.svg_network_pause);
            C2(((ed) this.f74768l).f81642s, false);
            ((ed) this.f74768l).f81636m.setValue(0.0f);
            textView = ((ed) this.f74768l).f81637n;
        }
        textView.setText(jk.a.F(0));
        String str = this.f75150o;
        if (str == null) {
            this.f75149n.e(voiceFilePath);
        } else {
            this.f75149n.h(voiceFilePath, str);
        }
        this.f75148m.r(audioId);
        this.f75150o = voiceFilePath;
        if (this.f75148m.m(audioId)) {
            VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean = new VoiceMailModifyParams.VoiceMailModifyBean(audioId, "read");
            ArrayList arrayList = new ArrayList();
            arrayList.add(voiceMailModifyBean);
            this.f75148m.q(new VoiceMailModifyParams(arrayList));
        }
    }

    /* access modifiers changed from: private */
    public void G2(k<VoiceMailUnreadListResult> kVar) {
        VoiceMailUnreadListResult c10 = kVar != null ? kVar.c() : null;
        if (c10 != null && c10.getVoiceMailList() != null) {
            this.f75149n.k(new u(this));
            if (!this.f75149n.f()) {
                D2(c10.getUnreadCount(), c10.getVoiceMailList());
            }
        }
    }

    private String W1(String str) {
        k f10 = this.f75148m.h().f();
        ContactInfoResult contactInfoResult = f10 != null ? (ContactInfoResult) f10.c() : null;
        return (contactInfoResult == null || contactInfoResult.getContactMap() == null || contactInfoResult.getContactMap().get(str) == null) ? str : contactInfoResult.getContactMap().get(str);
    }

    private void X1() {
        g.g(((ed) this.f74768l).f81648y).t();
        g.g(((ed) this.f74768l).f81627d).g();
        g.g(((ed) this.f74768l).f81646w).r(new z(this)).h(new c0(this));
        g.g(((ed) this.f74768l).f81647x).r(new b(this)).h(new c(this));
        g.g(((ed) this.f74768l).f81634k).g();
        g.g(((ed) this.f74768l).f81642s).g();
        if (g.q(requireContext())) {
            g.g(((ed) this.f74768l).f81631h).g();
            g.g(((ed) this.f74768l).f81639p).g();
            ((ed) this.f74768l).f81631h.setOnClickListener(new d(this));
            ((ed) this.f74768l).f81639p.setOnClickListener(new e(this));
        }
        g.g(((ed) this.f74768l).f81625b).s().h(new f(this)).c(new g(this)).j(new h(this));
        g.g(((ed) this.f74768l).f81626c).s().h(new i(this)).c(new a0(this)).j(new b0(this));
    }

    private void Y1() {
        ((ed) this.f74768l).f81646w.setOnClickListener(new p(this));
        ((ed) this.f74768l).f81634k.setOnClickListener(new q(this));
        ((ed) this.f74768l).f81647x.setOnClickListener(new r(this));
        ((ed) this.f74768l).f81642s.setOnClickListener(new s(this));
        ((ed) this.f74768l).f81627d.setOnClickListener(new t(this));
        ((ed) this.f74768l).f81637n.setText(jk.a.F(0));
        ((ed) this.f74768l).f81645v.setText(jk.a.F(0));
        ((ed) this.f74768l).f81636m.h(new a());
        ((ed) this.f74768l).f81644u.h(new b());
        C2(((ed) this.f74768l).f81634k, true);
        C2(((ed) this.f74768l).f81642s, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z1() {
        return g.s(((ed) this.f74768l).f81646w.getTitle().getText().toString(), getString(R.string.dashboard_network_unread), ((ed) this.f74768l).f81646w.getContent().getText().toString(), getString(((ed) this.f74768l).f81635l.getVisibility() == 0 ? R.string.mp_security_expanded : R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String a2() {
        return ((ed) this.f74768l).f81635l.getVisibility() == 8 ? getString(R.string.mp_hs_parent_control_insights_age_collapsed_hint) : "";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b2() {
        return g.s(((ed) this.f74768l).f81647x.getTitle().getText().toString(), getString(R.string.dashboard_network_unread), ((ed) this.f74768l).f81647x.getContent().getText().toString(), getString(((ed) this.f74768l).f81643t.getVisibility() == 0 ? R.string.mp_security_expanded : R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c2() {
        return ((ed) this.f74768l).f81643t.getVisibility() == 8 ? getString(R.string.mp_hs_parent_control_insights_age_collapsed_hint) : "";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initAccessibility$17", new Object[]{view}))) {
            ((ed) this.f74768l).f81631h.announceForAccessibility(getString(R.string.voip_downloading_voice_mail));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initAccessibility$18", new Object[]{view}))) {
            ((ed) this.f74768l).f81639p.announceForAccessibility(getString(R.string.voip_downloading_voice_mail));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f2() {
        return getString(R.string.voip_adjust_voice_mail_position);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 g2() {
        float value = ((ed) this.f74768l).f81636m.getValue() - 1.0f;
        if (value >= 0.0f) {
            ((ed) this.f74768l).f81636m.setValue(value);
        }
        this.f75149n.j((int) ((((ed) this.f74768l).f81636m.getValue() * ((float) this.f75149n.b())) / (((ed) this.f74768l).f81636m.getValueTo() - ((ed) this.f74768l).f81636m.getValueFrom())));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 h2() {
        float value = ((ed) this.f74768l).f81636m.getValue() + 1.0f;
        if (value <= 100.0f) {
            ((ed) this.f74768l).f81636m.setValue(value);
        }
        this.f75149n.j((int) ((((ed) this.f74768l).f81636m.getValue() * ((float) this.f75149n.b())) / (((ed) this.f74768l).f81636m.getValueTo() - ((ed) this.f74768l).f81636m.getValueFrom())));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i2() {
        return getString(R.string.voip_adjust_voice_mail_position);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j2() {
        float value = ((ed) this.f74768l).f81644u.getValue() - 1.0f;
        if (value >= 0.0f) {
            ((ed) this.f74768l).f81644u.setValue(value);
        }
        this.f75149n.j((int) ((((ed) this.f74768l).f81644u.getValue() * ((float) this.f75149n.b())) / (((ed) this.f74768l).f81644u.getValueTo() - ((ed) this.f74768l).f81644u.getValueFrom())));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 k2() {
        float value = ((ed) this.f74768l).f81644u.getValue() + 1.0f;
        if (value <= 100.0f) {
            ((ed) this.f74768l).f81644u.setValue(value);
        }
        this.f75149n.j((int) ((((ed) this.f74768l).f81644u.getValue() * ((float) this.f75149n.b())) / (((ed) this.f74768l).f81644u.getValueTo() - ((ed) this.f74768l).f81644u.getValueFrom())));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initView$1", new Object[]{view}))) {
            ((ed) this.f74768l).f81641r.setVisibility(8);
            ((ed) this.f74768l).f81646w.K(false);
            ((ed) this.f74768l).f81647x.K(true);
            if (((ed) this.f74768l).f81633j.getVisibility() == 8) {
                ((ed) this.f74768l).f81633j.setVisibility(0);
            }
            ((ed) this.f74768l).f81625b.setVisibility(0);
            ((ed) this.f74768l).f81626c.setVisibility(8);
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        dj.b bVar;
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initView$2", new Object[]{view})) && (bVar = (dj.b) ((ed) this.f74768l).f81634k.getTag()) != null) {
            B2(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initView$3", new Object[]{view}))) {
            ((ed) this.f74768l).f81633j.setVisibility(8);
            ((ed) this.f74768l).f81647x.K(false);
            ((ed) this.f74768l).f81646w.K(true);
            if (((ed) this.f74768l).f81641r.getVisibility() == 8) {
                ((ed) this.f74768l).f81641r.setVisibility(0);
            }
            ((ed) this.f74768l).f81625b.setVisibility(8);
            ((ed) this.f74768l).f81626c.setVisibility(0);
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        dj.b bVar;
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initView$4", new Object[]{view})) && (bVar = (dj.b) ((ed) this.f74768l).f81642s.getTag()) != null) {
            B2(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(View view) {
        if (this.f75151p == null) {
            this.f75151p = new c();
        }
        if (!this.f75151p.b(sb.d.b("com/tplink/tpm5/component/network/voicemail/view/VoicemailCardFragment", "lambda$initView$5", new Object[]{view}))) {
            A2();
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.U3);
            O0(VoiceMailActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q2() {
        return getString(R.string.voip_play_voice_mail);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String r2() {
        return getString(R.string.voip_pause_voice_mail);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s2(dj.b bVar) {
        return g.s(getString(R.string.mp_hs_parent_control_bedtime_duration_label), jk.a.E(requireContext(), (long) bVar.b()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t2(dj.b bVar) {
        return g.s(getString(R.string.mp_hs_parent_control_bedtime_duration_label), jk.a.E(requireContext(), (long) bVar.b()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(String str) {
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v2() {
        return g.s(getString(R.string.voip_voice_mail_position), getString(R.string.voip_start_time_of_total_time, jk.a.E(requireContext(), (long) (this.f75149n.a() / 1000)), jk.a.E(requireContext(), (long) (this.f75149n.b() / 1000))));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2() {
        return g.s(getString(R.string.voip_voice_mail_position), getString(R.string.voip_start_time_of_total_time, jk.a.E(requireContext(), 0), jk.a.E(requireContext(), (long) (this.f75149n.b() / 1000))));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2() {
        return g.s(getString(R.string.voip_voice_mail_position), getString(R.string.voip_start_time_of_total_time, jk.a.E(requireContext(), (long) (this.f75149n.a() / 1000)), jk.a.E(requireContext(), (long) (this.f75149n.b() / 1000))));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y2() {
        return g.s(getString(R.string.voip_voice_mail_position), getString(R.string.voip_start_time_of_total_time, jk.a.E(requireContext(), 0), jk.a.E(requireContext(), (long) (this.f75149n.b() / 1000))));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(MediaPlayer mediaPlayer) {
        dj.b bVar;
        TextView textView;
        if (((ed) this.f74768l).f81633j.getVisibility() == 0) {
            ((ed) this.f74768l).f81634k.setImageResource(R.drawable.svg_network_play);
            C2(((ed) this.f74768l).f81634k, true);
            bVar = (dj.b) ((ed) this.f74768l).f81634k.getTag();
            if (bVar != null) {
                textView = ((ed) this.f74768l).f81630g;
            } else {
                return;
            }
        } else {
            ((ed) this.f74768l).f81642s.setImageResource(R.drawable.svg_network_play);
            C2(((ed) this.f74768l).f81642s, true);
            bVar = (dj.b) ((ed) this.f74768l).f81642s.getTag();
            if (bVar != null) {
                textView = ((ed) this.f74768l).f81638o;
            } else {
                return;
            }
        }
        textView.setText(jk.a.F(bVar.b()));
    }

    public void A2() {
        this.f75149n.g();
        ((ed) this.f74768l).f81634k.setImageResource(R.drawable.svg_network_play);
        ((ed) this.f74768l).f81642s.setImageResource(R.drawable.svg_network_play);
        C2(((ed) this.f74768l).f81634k, true);
        C2(((ed) this.f74768l).f81642s, true);
    }

    /* access modifiers changed from: protected */
    /* renamed from: V1 */
    public ed o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ed.d(layoutInflater, viewGroup, true);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f75148m = (d) new w0((a1) this, (w0.b) new i((Fragment) this)).a(d.class);
        Y1();
        this.f75148m.l().j(getViewLifecycleOwner(), new j(this));
        this.f75148m.j().j(getViewLifecycleOwner(), new k(this));
        this.f75148m.i().j(getViewLifecycleOwner(), new m(this));
        X1();
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f75148m.k();
    }
}
