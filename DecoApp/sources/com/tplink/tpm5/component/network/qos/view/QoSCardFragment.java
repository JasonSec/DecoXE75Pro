package com.tplink.tpm5.component.network.qos.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.qos.adpater.g;
import com.tplink.tpm5.component.network.qos.bean.QoSModeBean;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.CustomDetailBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.viewmodel.d;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import gk.yc;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;

public class QoSCardFragment extends CardViewFragment<yc> {

    /* renamed from: m  reason: collision with root package name */
    private d f74377m;

    /* renamed from: n  reason: collision with root package name */
    private g f74378n;

    /* renamed from: o  reason: collision with root package name */
    private c f74379o;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74380a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode[] r0 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74380a = r0
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STANDARD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.GAMING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SURFING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CHATING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STEAMING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STREAMING_MEDIA     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.ONLINE_CONFERENCE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SOCIAL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74380a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QoSCardFragment.a.<clinit>():void");
        }
    }

    private int C1(EnumQosMode enumQosMode) {
        switch (a.f74380a[enumQosMode.ordinal()]) {
            case 1:
                return R.string.network_qos_standard_mode_tip;
            case 2:
                return R.string.network_qos_game_mode_tip;
            case 3:
                return R.string.network_qos_read_mode_tip;
            case 4:
                return R.string.network_qos_chat_mode_tip;
            case 5:
            case 6:
                return R.string.network_qos_video_mode_tip;
            case 7:
                return R.string.network_qos_conference_mode_tip;
            case 8:
                return R.string.network_qos_social_mode_tip;
            default:
                return R.string.network_qos_custom_mode_tip;
        }
    }

    private List<QoSModeBean> D1(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (EnumQosMode qoSModeBean : z10 ? EnumQosMode.getHomeCareEnumQosModeList() : EnumQosMode.getTMEnumQosModeList()) {
            arrayList.add(new QoSModeBean(qoSModeBean, false));
        }
        return arrayList;
    }

    private CustomDetailBean E1() {
        EnumQosCustomLevel enumQosCustomLevel;
        EnumQosCustomLevel enumQosCustomLevel2;
        QosBean f10 = this.f74377m.f();
        CustomDetailBean customDetailBean = new CustomDetailBean();
        if (f10 != null && f10.getCustomDetail() != null) {
            CustomDetailBean customDetail = f10.getCustomDetail();
            if (this.f74377m.m()) {
                customDetailBean.setGame(customDetail.getGame());
                customDetailBean.setStreamingMedia(customDetail.getStreamingMedia());
                customDetailBean.setOnlineConference(customDetail.getOnlineConference());
                customDetailBean.setSocial(customDetail.getSocial());
                enumQosCustomLevel2 = customDetail.getFileTransfer();
            } else {
                customDetailBean.setGame(customDetail.getGame());
                customDetailBean.setMedia(customDetail.getMedia());
                customDetailBean.setSurf(customDetail.getSurf());
                customDetailBean.setChat(customDetail.getChat());
                enumQosCustomLevel = customDetail.getDownload();
                customDetailBean.setDownload(enumQosCustomLevel);
                return customDetailBean;
            }
        } else if (this.f74377m.m()) {
            enumQosCustomLevel2 = EnumQosCustomLevel.NORMAL;
            customDetailBean.setGame(enumQosCustomLevel2);
            customDetailBean.setStreamingMedia(enumQosCustomLevel2);
            customDetailBean.setOnlineConference(enumQosCustomLevel2);
            customDetailBean.setSocial(enumQosCustomLevel2);
        } else {
            enumQosCustomLevel = EnumQosCustomLevel.NORMAL;
            customDetailBean.setGame(enumQosCustomLevel);
            customDetailBean.setMedia(enumQosCustomLevel);
            customDetailBean.setSurf(enumQosCustomLevel);
            customDetailBean.setChat(enumQosCustomLevel);
            customDetailBean.setDownload(enumQosCustomLevel);
            return customDetailBean;
        }
        customDetailBean.setFileTransfer(enumQosCustomLevel2);
        return customDetailBean;
    }

    private void F1() {
        g gVar = new g(getContext(), D1(this.f74377m.m()), true, this.f74377m.m());
        this.f74378n = gVar;
        gVar.setHasStableIds(true);
        this.f74378n.r(new d(this));
        ((yc) this.f74768l).f86673k.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((yc) this.f74768l).f86673k.setAdapter(this.f74378n);
        ((yc) this.f74768l).f86673k.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((yc) this.f74768l).f86669g.getTitle().setMaxLines(3);
        ((yc) this.f74768l).f86669g.getTitle().setEllipsize(TextUtils.TruncateAt.END);
        ((yc) this.f74768l).f86665c.getTitle().setMaxLines(3);
        ((yc) this.f74768l).f86665c.getTitle().setEllipsize(TextUtils.TruncateAt.END);
        if (!com.tplink.design.util.accessibility.g.q(requireContext())) {
            ((yc) this.f74768l).f86670h.setOnClickListener(new e(this));
            ((yc) this.f74768l).f86672j.setOnClickListener(new f(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        QoSModeBean qoSModeBean = (QoSModeBean) view.getTag();
        N1(qoSModeBean);
        this.f74378n.s(qoSModeBean.getQosMode());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f74379o == null) {
            this.f74379o = new c();
        }
        if (!this.f74379o.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QoSCardFragment", "lambda$initView$1", new Object[]{view}))) {
            String string = getString(R.string.common_turn_on);
            CharSequence buttonText = ((yc) this.f74768l).f86670h.getButtonText();
            Objects.requireNonNull(buttonText);
            if (string.contentEquals(buttonText)) {
                ((yc) this.f74768l).f86670h.setInProgress(true);
                this.f74377m.r();
                return;
            }
            ((yc) this.f74768l).f86670h.setInProgress(false);
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f74379o == null) {
            this.f74379o = new c();
        }
        if (!this.f74379o.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QoSCardFragment", "lambda$initView$2", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", this.f74377m.m() ? a.c.f59401l4 : "qosTM");
            if (this.f74377m.l()) {
                O0(QoSSettingActivity.class);
            } else {
                O1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f74379o == null) {
            this.f74379o = new c();
        }
        if (!this.f74379o.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QoSCardFragment", "lambda$updateAccessibilityFocus$3", new Object[]{view}))) {
            O0(QoSSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f74379o == null) {
            this.f74379o = new c();
        }
        if (!this.f74379o.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QoSCardFragment", "lambda$updateAccessibilityFocus$4", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", this.f74377m.m() ? a.c.f59401l4 : "qosTM");
            if (this.f74377m.l()) {
                O0(QoSSettingActivity.class);
            } else {
                O1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L1() {
        return getString(R.string.qos_active_to_enable_qos);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.network_qos_enable_title), getString(R.string.network_qos_mode_tips), getString(R.string.network_qos_priority_tips));
    }

    private void N1(QoSModeBean qoSModeBean) {
        if (qoSModeBean != null) {
            QosBean qosBean = new QosBean(qoSModeBean.getQosMode());
            ((yc) this.f74768l).f86674l.setText(C1(qoSModeBean.getQosMode()));
            TextView textView = ((yc) this.f74768l).f86664b;
            Object[] objArr = new Object[1];
            boolean m10 = this.f74377m.m();
            EnumQosMode qosMode = qoSModeBean.getQosMode();
            objArr[0] = getString(m10 ? g.i(qosMode) : g.m(qosMode));
            textView.setText(getString(R.string.dashboard_network_qos_mode, objArr));
            if (EnumQosMode.CUSTOM == qosBean.getQosMode()) {
                qosBean.setCustomDetail(E1());
            }
            this.f74377m.s(qosBean);
        }
    }

    private void O1() {
        QosBandwidthFragment.Q4(requireContext(), getChildFragmentManager(), true);
    }

    private void P1() {
        int i10;
        ConstraintLayout constraintLayout;
        if (((yc) this.f74768l).f86668f.getVisibility() == 0) {
            ((yc) this.f74768l).f86664b.setOnClickListener(new g(this));
            com.tplink.design.util.accessibility.g.g(((yc) this.f74768l).f86664b).g();
            constraintLayout = ((yc) this.f74768l).f86672j;
            i10 = 2;
        } else {
            ((yc) this.f74768l).f86672j.setOnClickListener(new h(this));
            com.tplink.design.util.accessibility.g.g(((yc) this.f74768l).f86672j).g().h(new i(this)).r(new j(this));
            constraintLayout = ((yc) this.f74768l).f86672j;
            i10 = 1;
        }
        constraintLayout.setImportantForAccessibility(i10);
    }

    /* access modifiers changed from: private */
    public void Q1(k<BandWidthBean> kVar) {
        BandWidthBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            if (!c10.isHasSetBandwidth()) {
                ((yc) this.f74768l).f86671i.setVisibility(0);
                ((yc) this.f74768l).f86668f.setVisibility(8);
                ((yc) this.f74768l).f86670h.setDefaultText((int) R.string.quicksetup_smart_switch_kc_obd_install_start_btn_text_lower);
            } else if (!this.f74377m.n() || !kVar.h()) {
                R1(c10);
            }
            P1();
        }
    }

    private void R1(BandWidthBean bandWidthBean) {
        if (!this.f74377m.n() || bandWidthBean.isEnable()) {
            ((yc) this.f74768l).f86671i.setVisibility(8);
            ((yc) this.f74768l).f86668f.setVisibility(0);
        } else {
            ((yc) this.f74768l).f86668f.setVisibility(8);
            ((yc) this.f74768l).f86671i.setVisibility(0);
            ((yc) this.f74768l).f86670h.setDefaultText((int) R.string.common_turn_on);
        }
        P1();
    }

    /* access modifiers changed from: private */
    public void S1(Boolean bool) {
        if (bool != null) {
            ((yc) this.f74768l).f86670h.O();
        }
    }

    /* access modifiers changed from: private */
    public void T1(QosBean qosBean) {
        String str;
        TextView textView;
        if (qosBean != null) {
            this.f74378n.s(qosBean.getQosMode());
            if (this.f74377m.m()) {
                textView = ((yc) this.f74768l).f86664b;
                str = getString(R.string.dashboard_network_qos_mode, getString(g.i(qosBean.getQosMode())));
            } else {
                textView = ((yc) this.f74768l).f86664b;
                str = getString(R.string.dashboard_network_qos_mode, getString(g.m(qosBean.getQosMode())));
            }
            textView.setText(str);
            ((yc) this.f74768l).f86674l.setText(C1(qosBean.getQosMode()));
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public yc o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yc.d(layoutInflater, viewGroup, true);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f74377m = (d) new w0((a1) this, (w0.b) new i((Fragment) this)).a(d.class);
        F1();
        this.f74377m.i().j(getViewLifecycleOwner(), new a(this));
        this.f74377m.j().j(getViewLifecycleOwner(), new b(this));
        this.f74377m.k().j(getViewLifecycleOwner(), new c(this));
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f74377m.g();
    }
}
