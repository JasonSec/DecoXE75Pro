package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.slider.Slider;
import com.google.android.material.slider.d;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.qos.repository.bo.CustomDetailBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.viewmodel.w0;
import gk.pd;
import kotlin.d1;

public class QoSModeFragment extends BaseMvvmModalSheet<pd> implements Slider.b, d {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f74381v2 = "qos_bean";
    private w0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private b f74382b2;

    /* renamed from: i2  reason: collision with root package name */
    private QosBean f74383i2 = new QosBean();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74384a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel[] r0 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74384a = r0
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel.RESTRICTIVE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74384a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel.NORMAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74384a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosCustomLevel.PRIOR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QoSModeFragment.a.<clinit>():void");
        }
    }

    public interface b {
        void a(QosBean qosBean);
    }

    private void A4() {
        ((pd) this.Y).f84436k.setLabelFormatter(this);
        ((pd) this.Y).f84438m.setLabelFormatter(this);
        ((pd) this.Y).f84440o.setLabelFormatter(this);
        ((pd) this.Y).f84427b.setLabelFormatter(this);
        ((pd) this.Y).f84434i.setLabelFormatter(this);
        if (!g.q(requireContext())) {
            ((pd) this.Y).f84436k.h(this);
            ((pd) this.Y).f84438m.h(this);
            ((pd) this.Y).f84440o.h(this);
            ((pd) this.Y).f84427b.h(this);
            ((pd) this.Y).f84434i.h(this);
        }
    }

    private void B4() {
        int i10;
        TextView textView;
        EnumQosCustomLevel enumQosCustomLevel;
        Slider slider;
        EnumQosCustomLevel enumQosCustomLevel2;
        Slider slider2;
        EnumQosCustomLevel enumQosCustomLevel3;
        Slider slider3;
        EnumQosCustomLevel enumQosCustomLevel4;
        Slider slider4;
        EnumQosCustomLevel enumQosCustomLevel5;
        Slider slider5;
        EnumQosCustomLevel enumQosCustomLevel6;
        Slider slider6;
        EnumQosCustomLevel enumQosCustomLevel7;
        Slider slider7;
        EnumQosCustomLevel enumQosCustomLevel8;
        Slider slider8;
        EnumQosCustomLevel enumQosCustomLevel9;
        Slider slider9;
        if (this.f74383i2.getQosMode() == null && this.f74383i2.getCustomDetail() == null) {
            Slider slider10 = ((pd) this.Y).f84436k;
            EnumQosCustomLevel enumQosCustomLevel10 = EnumQosCustomLevel.NORMAL;
            z4(slider10, enumQosCustomLevel10);
            z4(((pd) this.Y).f84438m, enumQosCustomLevel10);
            z4(((pd) this.Y).f84440o, enumQosCustomLevel10);
            z4(((pd) this.Y).f84427b, enumQosCustomLevel10);
            z4(((pd) this.Y).f84434i, enumQosCustomLevel10);
            this.f74383i2.setQosMode(EnumQosMode.CUSTOM);
            this.f74383i2.setCustomDetail(new CustomDetailBean());
            if (this.V1.N()) {
                this.f74383i2.getCustomDetail().setGame(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setStreamingMedia(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setOnlineConference(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setSocial(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setFileTransfer(enumQosCustomLevel10);
            } else {
                this.f74383i2.getCustomDetail().setGame(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setMedia(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setSurf(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setChat(enumQosCustomLevel10);
                this.f74383i2.getCustomDetail().setDownload(enumQosCustomLevel10);
            }
        } else {
            if (this.V1.N()) {
                if (this.f74383i2.getGame() != null) {
                    slider6 = ((pd) this.Y).f84436k;
                    enumQosCustomLevel6 = this.f74383i2.getGame();
                } else {
                    slider6 = ((pd) this.Y).f84436k;
                    enumQosCustomLevel6 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider6, enumQosCustomLevel6);
                if (this.f74383i2.getStreamingMedia() != null) {
                    slider7 = ((pd) this.Y).f84438m;
                    enumQosCustomLevel7 = this.f74383i2.getStreamingMedia();
                } else {
                    slider7 = ((pd) this.Y).f84438m;
                    enumQosCustomLevel7 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider7, enumQosCustomLevel7);
                if (this.f74383i2.getSocial() != null) {
                    slider8 = ((pd) this.Y).f84440o;
                    enumQosCustomLevel8 = this.f74383i2.getSocial();
                } else {
                    slider8 = ((pd) this.Y).f84440o;
                    enumQosCustomLevel8 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider8, enumQosCustomLevel8);
                if (this.f74383i2.getOnlineConference() != null) {
                    slider9 = ((pd) this.Y).f84427b;
                    enumQosCustomLevel9 = this.f74383i2.getOnlineConference();
                } else {
                    slider9 = ((pd) this.Y).f84427b;
                    enumQosCustomLevel9 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider9, enumQosCustomLevel9);
                if (this.f74383i2.getFileTransfer() != null) {
                    slider = ((pd) this.Y).f84434i;
                    enumQosCustomLevel = this.f74383i2.getFileTransfer();
                    z4(slider, enumQosCustomLevel);
                    this.f74383i2.setQosMode(EnumQosMode.CUSTOM);
                }
            } else {
                if (this.f74383i2.getGame() != null) {
                    slider2 = ((pd) this.Y).f84436k;
                    enumQosCustomLevel2 = this.f74383i2.getGame();
                } else {
                    slider2 = ((pd) this.Y).f84436k;
                    enumQosCustomLevel2 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider2, enumQosCustomLevel2);
                if (this.f74383i2.getMedia() != null) {
                    slider3 = ((pd) this.Y).f84438m;
                    enumQosCustomLevel3 = this.f74383i2.getMedia();
                } else {
                    slider3 = ((pd) this.Y).f84438m;
                    enumQosCustomLevel3 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider3, enumQosCustomLevel3);
                if (this.f74383i2.getSurf() != null) {
                    slider4 = ((pd) this.Y).f84440o;
                    enumQosCustomLevel4 = this.f74383i2.getSurf();
                } else {
                    slider4 = ((pd) this.Y).f84440o;
                    enumQosCustomLevel4 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider4, enumQosCustomLevel4);
                if (this.f74383i2.getChat() != null) {
                    slider5 = ((pd) this.Y).f84427b;
                    enumQosCustomLevel5 = this.f74383i2.getChat();
                } else {
                    slider5 = ((pd) this.Y).f84427b;
                    enumQosCustomLevel5 = EnumQosCustomLevel.NORMAL;
                }
                z4(slider5, enumQosCustomLevel5);
                if (this.f74383i2.getDownload() != null) {
                    slider = ((pd) this.Y).f84434i;
                    enumQosCustomLevel = this.f74383i2.getDownload();
                    z4(slider, enumQosCustomLevel);
                    this.f74383i2.setQosMode(EnumQosMode.CUSTOM);
                }
            }
            slider = ((pd) this.Y).f84434i;
            enumQosCustomLevel = EnumQosCustomLevel.NORMAL;
            z4(slider, enumQosCustomLevel);
            this.f74383i2.setQosMode(EnumQosMode.CUSTOM);
        }
        if (this.V1.N()) {
            ((pd) this.Y).f84437l.setText(R.string.qos_scene_name_game);
            ((pd) this.Y).f84439n.setText(R.string.qos_scene_name_streaming_media);
            ((pd) this.Y).f84441p.setText(R.string.qos_scene_name_social);
            ((pd) this.Y).f84428c.setText(R.string.qos_scene_name_online_conference);
            textView = ((pd) this.Y).f84435j;
            i10 = R.string.qos_scene_name_file_transfer;
        } else {
            ((pd) this.Y).f84437l.setText(R.string.qos_main_setting_game);
            ((pd) this.Y).f84439n.setText(R.string.qos_main_setting_video);
            ((pd) this.Y).f84441p.setText(R.string.qos_main_setting_web);
            ((pd) this.Y).f84428c.setText(R.string.qos_main_setting_netchat);
            textView = ((pd) this.Y).f84435j;
            i10 = R.string.qos_custom_download;
        }
        textView.setText(i10);
        T t10 = this.Y;
        ((pd) t10).f84436k.setContentDescription(T3(((pd) t10).f84436k.getValue()));
        T t11 = this.Y;
        ((pd) t11).f84438m.setContentDescription(T3(((pd) t11).f84438m.getValue()));
        T t12 = this.Y;
        ((pd) t12).f84440o.setContentDescription(T3(((pd) t12).f84440o.getValue()));
        T t13 = this.Y;
        ((pd) t13).f84427b.setContentDescription(T3(((pd) t13).f84427b.getValue()));
        T t14 = this.Y;
        ((pd) t14).f84434i.setContentDescription(T3(((pd) t14).f84434i.getValue()));
        h2(Boolean.valueOf(Q3()));
    }

    private void C4() {
        new x2.b(getContext()).B(R.string.common_leave, new y(this)).r(R.string.common_stay, (DialogInterface.OnClickListener) null).m(R.string.advanced_change_alert_message).O();
    }

    private void D4(Slider slider) {
        String string;
        if (slider.getValue() < slider.getValueTo() / 4.0f) {
            z4(slider, EnumQosCustomLevel.NORMAL);
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        } else if (slider.getValue() >= slider.getValueTo()) {
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        } else {
            z4(slider, EnumQosCustomLevel.PRIOR);
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        }
        slider.announceForAccessibility(string);
    }

    private void E4(Slider slider) {
        String string;
        if (slider.getValue() < slider.getValueTo() / 4.0f) {
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        } else if (slider.getValue() >= slider.getValueTo()) {
            z4(slider, EnumQosCustomLevel.NORMAL);
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        } else {
            z4(slider, EnumQosCustomLevel.RESTRICTIVE);
            string = getString(R.string.qos_priority_level, T3(slider.getValue()));
        }
        slider.announceForAccessibility(string);
    }

    private boolean Q3() {
        if (this.V1.v() == null || this.V1.u().getCustomDetail() == null || EnumQosMode.CUSTOM != this.V1.v()) {
            return true;
        }
        return X3();
    }

    private boolean R3(Slider slider, EnumQosCustomLevel enumQosCustomLevel) {
        return slider.getValue() < slider.getValueTo() / 4.0f ? EnumQosCustomLevel.RESTRICTIVE != enumQosCustomLevel : slider.getValue() > (slider.getValueTo() * 3.0f) / 4.0f ? EnumQosCustomLevel.PRIOR != enumQosCustomLevel : EnumQosCustomLevel.NORMAL != enumQosCustomLevel;
    }

    /* access modifiers changed from: private */
    public void S3() {
        if (Q3()) {
            C4();
        } else {
            u4();
        }
    }

    private String T3(float f10) {
        return getString(f10 < ((pd) this.Y).f84436k.getValueTo() / 4.0f ? R.string.qos_custom_restrictive : f10 >= (((pd) this.Y).f84436k.getValueTo() * 3.0f) / 4.0f ? R.string.qos_custom_unrestrictive : R.string.qos_custom_normal);
    }

    private EnumQosCustomLevel U3(Slider slider) {
        return slider.getValue() < slider.getValueTo() / 4.0f ? EnumQosCustomLevel.RESTRICTIVE : slider.getValue() >= (slider.getValueTo() * 3.0f) / 4.0f ? EnumQosCustomLevel.PRIOR : EnumQosCustomLevel.NORMAL;
    }

    private void V3() {
        g.g(((pd) this.Y).f84429d).r(new k(this)).h(new m(this)).s().c(new n(this)).j(new o(this));
        g.g(((pd) this.Y).f84430e).r(new p(this)).h(new q(this)).s().c(new r(this)).j(new s(this));
        g.g(((pd) this.Y).f84431f).r(new t(this)).h(new u(this)).s().c(new v(this)).j(new z(this));
        g.g(((pd) this.Y).f84432g).r(new a0(this)).h(new b0(this)).s().c(new c0(this)).j(new d0(this));
        g.g(((pd) this.Y).f84433h).r(new e0(this)).h(new f0(this)).s().c(new g0(this)).j(new l(this));
    }

    private void W3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f74383i2 = (QosBean) arguments.getSerializable(f74381v2);
        }
    }

    private boolean X3() {
        if (R3(((pd) this.Y).f84436k, this.V1.u().getGame())) {
            return true;
        }
        return this.V1.N() ? R3(((pd) this.Y).f84438m, this.V1.u().getStreamingMedia()) || R3(((pd) this.Y).f84440o, this.V1.u().getSocial()) || R3(((pd) this.Y).f84427b, this.V1.u().getOnlineConference()) || R3(((pd) this.Y).f84434i, this.V1.u().getFileTransfer()) : R3(((pd) this.Y).f84438m, this.V1.u().getMedia()) || R3(((pd) this.Y).f84440o, this.V1.u().getSurf()) || R3(((pd) this.Y).f84427b, this.V1.u().getChat()) || R3(((pd) this.Y).f84434i, this.V1.u().getDownload());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Y3() {
        return g.s(getString(R.string.qos_main_setting_netchat), getString(R.string.qos_priority_level, T3(((pd) this.Y).f84427b.getValue())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z3() {
        return getString(R.string.qos_active_to_change_priority_level);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 a4() {
        E4(((pd) this.Y).f84436k);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 b4() {
        D4(((pd) this.Y).f84436k);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c4() {
        return g.s(getString(R.string.qos_main_setting_video), getString(R.string.qos_priority_level, T3(((pd) this.Y).f84438m.getValue())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d4() {
        return getString(R.string.qos_active_to_change_priority_level);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 e4() {
        E4(((pd) this.Y).f84438m);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 f4() {
        D4(((pd) this.Y).f84438m);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g4() {
        return g.s(getString(R.string.qos_main_setting_web), getString(R.string.qos_priority_level, T3(((pd) this.Y).f84440o.getValue())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h4() {
        return getString(R.string.qos_active_to_change_priority_level);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 i4() {
        E4(((pd) this.Y).f84440o);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j4() {
        return getString(R.string.qos_active_to_change_priority_level);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 k4() {
        D4(((pd) this.Y).f84440o);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 l4() {
        E4(((pd) this.Y).f84427b);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 m4() {
        D4(((pd) this.Y).f84427b);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n4() {
        return g.s(getString(R.string.qos_custom_download), getString(R.string.qos_priority_level, T3(((pd) this.Y).f84434i.getValue())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o4() {
        return getString(R.string.qos_active_to_change_priority_level);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 p4() {
        E4(((pd) this.Y).f84434i);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 q4() {
        D4(((pd) this.Y).f84434i);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String r4() {
        return g.s(getString(R.string.qos_main_setting_game), getString(R.string.qos_priority_level, T3(((pd) this.Y).f84436k.getValue())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DialogInterface dialogInterface, int i10) {
        u4();
    }

    public static QoSModeFragment t4(QosBean qosBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f74381v2, qosBean);
        QoSModeFragment qoSModeFragment = new QoSModeFragment();
        qoSModeFragment.setArguments(bundle);
        return qoSModeFragment;
    }

    private void u4() {
        b bVar = this.f74382b2;
        if (bVar != null) {
            bVar.a((QosBean) null);
        }
        dismiss();
    }

    private void v4() {
        b bVar = this.f74382b2;
        if (bVar != null) {
            bVar.a(this.f74383i2);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void w4() {
        CustomDetailBean customDetailBean = new CustomDetailBean();
        if (this.V1.N()) {
            customDetailBean.setGame(U3(((pd) this.Y).f84436k));
            customDetailBean.setStreamingMedia(U3(((pd) this.Y).f84438m));
            customDetailBean.setSocial(U3(((pd) this.Y).f84440o));
            customDetailBean.setOnlineConference(U3(((pd) this.Y).f84427b));
            customDetailBean.setFileTransfer(U3(((pd) this.Y).f84434i));
        } else {
            customDetailBean.setGame(U3(((pd) this.Y).f84436k));
            customDetailBean.setMedia(U3(((pd) this.Y).f84438m));
            customDetailBean.setSurf(U3(((pd) this.Y).f84440o));
            customDetailBean.setChat(U3(((pd) this.Y).f84427b));
            customDetailBean.setDownload(U3(((pd) this.Y).f84434i));
        }
        this.f74383i2.setCustomDetail(customDetailBean);
        y4();
    }

    private void y4() {
        if (Q3()) {
            v4();
        } else {
            u4();
        }
    }

    private void z4(Slider slider, EnumQosCustomLevel enumQosCustomLevel) {
        int i10 = a.f74384a[enumQosCustomLevel.ordinal()];
        slider.setValue(i10 != 1 ? i10 != 2 ? slider.getValueTo() : slider.getValueTo() / 2.0f : 0.0f);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.location_custom));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        w2(new w(this));
        m2(new x(this));
        S1(Integer.valueOf(R.layout.fragment_qos_mode_custom));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: P3 */
    public pd G2(@NonNull View view, @Nullable Bundle bundle) {
        return pd.a(view);
    }

    /* renamed from: a0 */
    public void c(@NonNull Slider slider) {
        slider.getId();
        h2(Boolean.valueOf(Q3()));
        ((pd) this.Y).getRoot().announceForAccessibility(T3(slider.getValue()));
        slider.setContentDescription(T3(slider.getValue()));
    }

    @NonNull
    public String f0(float f10) {
        return T3(f10);
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        S3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (w0) new androidx.lifecycle.w0((a1) this, (w0.b) new i((Fragment) this)).a(com.tplink.tpm5.component.network.qos.viewmodel.w0.class);
        A4();
        W3();
        B4();
        V3();
    }

    /* renamed from: w */
    public void b(@NonNull Slider slider) {
    }

    public void x4(b bVar) {
        this.f74382b2 = bVar;
    }
}
