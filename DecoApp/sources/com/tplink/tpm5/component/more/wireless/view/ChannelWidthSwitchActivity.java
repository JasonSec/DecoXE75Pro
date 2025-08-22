package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandwidthSwitchBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import com.tplink.tpm5.component.more.wireless.viewmodel.q;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.w7;
import gm.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import sb.c;
import sb.d;

public class ChannelWidthSwitchActivity extends BaseActivity<w7> {
    public static final String E3 = "auto_channel";
    public static final String O2 = "channel_width_band_mode";
    public static final String V2 = "channel_width";

    /* renamed from: i2  reason: collision with root package name */
    public static final int f71119i2 = 1;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f71120v2 = 2;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f71121w2 = 3;

    /* renamed from: w3  reason: collision with root package name */
    public static final String f71122w3 = "channel";

    /* renamed from: x2  reason: collision with root package name */
    public static final int f71123x2 = 4;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f71124y2 = 5;
    private int Q = 1;
    private q S;
    private List<Integer> V1 = null;
    private g<Intent> W = null;
    private g<Intent> X = null;
    private Integer Y;
    private Boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private Integer f71125b1;

    /* renamed from: b2  reason: collision with root package name */
    private c f71126b2;

    /* renamed from: i1  reason: collision with root package name */
    private Boolean f71127i1;

    /* renamed from: v1  reason: collision with root package name */
    private MenuItem f71128v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private WirelessBandwidthSwitchBean f71129x1 = null;

    /* renamed from: y1  reason: collision with root package name */
    private List<Integer> f71130y1 = null;

    private void B2() {
        Intent intent = new Intent();
        intent.putExtra(O2, this.Q);
        intent.putExtra(V2, this.f71129x1.getBandwidth());
        intent.putExtra("channel", this.f71129x1.getChannel());
        intent.putExtra(E3, this.f71129x1.getAutoChannel());
        setResult(-1, intent);
        finish();
    }

    private List<Integer> C2(Integer num, List<WirelessBandwidthSwitchBean.SupportChannelWidthBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (WirelessBandwidthSwitchBean.SupportChannelWidthBean next : list) {
            if (Objects.equals(num, next.getBandwidth()) && next.getAfcChannel() != null) {
                return next.getAfcChannel();
            }
        }
        return new ArrayList();
    }

    private String D2(Integer num) {
        List<Integer> list;
        if (num == null || (list = this.V1) == null || !list.contains(num)) {
            return String.valueOf(this.f71129x1.getChannel());
        }
        return String.format(Locale.getDefault(), "%d %s", new Object[]{this.f71129x1.getChannel(), getString(R.string.common_str_with_parenthesis, new Object[]{getString(R.string.mp_ad_afc_title)})});
    }

    private String E2() {
        return Boolean.TRUE.equals(this.f71129x1.getAutoChannel()) ? getString(R.string.wireless_channel_width_switch_channel_auto) : String.valueOf(this.f71129x1.getChannel());
    }

    private String F2() {
        if (this.Q == 1 && Boolean.TRUE.equals(this.f71129x1.getAutoBandwidth())) {
            return getString(R.string.wireless_channel_width_switch_channel_auto);
        }
        return getString(R.string.common_unit_mhz, new Object[]{this.f71129x1.getBandwidth()});
    }

    private String G2() {
        if (!Objects.equals(this.Z, this.f71129x1.getAutoBandwidth())) {
            return J2();
        }
        if (!Boolean.TRUE.equals(this.Z)) {
            return K2();
        }
        return getString(R.string.wireless_channel_width_switch_confirm1, new Object[]{H2(), E2()});
    }

    private String H2() {
        return Boolean.TRUE.equals(this.f71127i1) ? getString(R.string.wireless_channel_width_switch_channel_auto) : String.valueOf(this.f71125b1);
    }

    private String I2() {
        if (this.Q == 1 && Boolean.TRUE.equals(this.Z)) {
            return getString(R.string.wireless_channel_width_switch_channel_auto);
        }
        return getString(R.string.common_unit_mhz, new Object[]{this.Y});
    }

    private String J2() {
        Boolean bool = Boolean.TRUE;
        if ((!bool.equals(this.f71129x1.getAutoChannel()) || !bool.equals(this.f71127i1)) && (bool.equals(this.f71129x1.getAutoChannel()) || bool.equals(this.f71127i1) || !Objects.equals(this.f71125b1, this.f71129x1.getChannel()))) {
            return getString(R.string.wireless_channel_width_switch_confirm2, new Object[]{I2(), F2(), H2(), E2()});
        }
        return getString(R.string.wireless_channel_width_switch_confirm3, new Object[]{I2(), F2()});
    }

    private String K2() {
        if (!Objects.equals(this.Y, this.f71129x1.getBandwidth())) {
            return J2();
        }
        return getString(R.string.wireless_channel_width_switch_confirm1, new Object[]{H2(), E2()});
    }

    private List<Integer> L2(Integer num, List<WirelessBandwidthSwitchBean.SupportChannelWidthBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (WirelessBandwidthSwitchBean.SupportChannelWidthBean next : list) {
            if (Objects.equals(num, next.getBandwidth()) && next.getSupportChannel() != null) {
                return next.getSupportChannel();
            }
        }
        return new ArrayList();
    }

    private void M2(g<Intent> gVar, Integer num) {
        Intent intent = new Intent(this, BandwidthSwitchCountDownActivity.class);
        intent.putExtra("time", num);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public void N2(Integer num) {
        if (num == null) {
            b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        } else if (num.intValue() == 0) {
            b.d();
            B2();
        } else {
            int intValue = num.intValue();
            b.d();
            if (intValue == -1) {
                nk.b.D(getString(R.string.common_save_failed), ((w7) this.J).getRoot());
            } else {
                M2(this.X, num);
            }
        }
    }

    private void O2() {
        if (getIntent() != null && getIntent().getExtras() != null) {
            this.Q = getIntent().getExtras().getInt(O2, 1);
        }
    }

    private void P2() {
        this.S.D().j(this, new a4(this));
        this.S.x().j(this, new b4(this));
    }

    private void Q2() {
        String string;
        ((w7) this.J).f86115m.setLoading(true);
        int i10 = this.Q;
        if (i10 == 1) {
            string = getString(R.string.wireless_channel_width_channel_setting, new Object[]{getString(R.string.wireless_band_2_4)});
        } else if (i10 == 2) {
            Object[] objArr = new Object[1];
            objArr[0] = getString(this.S.y() == null ? R.string.wireless_band_5 : R.string.wireless_band_5_1);
            string = getString(R.string.wireless_channel_width_channel_setting, objArr);
        } else if (i10 == 3) {
            string = getString(R.string.wireless_channel_width_channel_setting, new Object[]{getString(R.string.wireless_band_5_2)});
        } else if (i10 == 4) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = getString(this.S.z() == null ? R.string.wireless_band_6 : R.string.wireless_band_6_1);
            string = getString(R.string.wireless_channel_width_channel_setting, objArr2);
        } else {
            if (i10 == 5) {
                string = getString(R.string.wireless_channel_width_channel_setting, new Object[]{getString(R.string.wireless_band_6_2)});
            }
            this.W = d3();
            this.X = e3();
        }
        m2(string);
        this.W = d3();
        this.X = e3();
    }

    private boolean R2() {
        int i10 = this.Q;
        return i10 == 2 || i10 == 3;
    }

    private boolean S2() {
        int i10 = this.Q;
        return i10 == 4 || i10 == 5;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(DialogInterface dialogInterface, int i10) {
        this.S.g0(this.f71129x1, this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = (WirelessBandwidthSwitchBean) b10.getSerializableExtra(q.f71853l);
            this.f71129x1 = wirelessBandwidthSwitchBean;
            if (Objects.equals(this.Y, wirelessBandwidthSwitchBean.getBandwidth()) && Objects.equals(this.f71127i1, this.f71129x1.getAutoChannel()) && Boolean.TRUE.equals(this.f71127i1)) {
                this.f71129x1.setChannel(this.f71125b1);
            }
            if (!Boolean.TRUE.equals(this.f71129x1.getAutoChannel())) {
                ((w7) this.J).f86107e.setVisibility(8);
            }
            o3();
            r3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(ActivityResult activityResult) {
        if (activityResult.c() == 11) {
            nk.b.D(getString(R.string.common_save_failed), ((w7) this.J).getRoot());
        } else {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(DialogInterface dialogInterface, int i10) {
        this.S.g0(this.f71129x1, this.Q);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, View view) {
        List<Integer> list;
        if (this.f71126b2 == null) {
            this.f71126b2 = new c();
        }
        if (!this.f71126b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/ChannelWidthSwitchActivity", "lambda$updateBandwidthView$0", new Object[]{view}))) {
            Integer num = (Integer) view.getTag();
            if (this.Q != 1 || !Objects.equals(num, Integer.MAX_VALUE)) {
                this.f71130y1 = L2(num, wirelessBandwidthSwitchBean.getSupportBandwidth());
                list = C2(num, wirelessBandwidthSwitchBean.getSupportBandwidth());
            } else {
                this.f71130y1 = L2(this.Y, wirelessBandwidthSwitchBean.getSupportBandwidth());
                list = C2(this.Y, wirelessBandwidthSwitchBean.getSupportBandwidth());
            }
            this.V1 = list;
            ((w7) this.J).f86109g.setEnabled(true);
            ((w7) this.J).f86109g.getTitle().setEnabled(true);
            s3(num);
            r3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f71126b2 == null) {
            this.f71126b2 = new c();
        }
        if (!this.f71126b2.b(d.b("com/tplink/tpm5/component/more/wireless/view/ChannelWidthSwitchActivity", "lambda$updateBandwidthView$1", new Object[]{view}))) {
            Intent intent = new Intent(this, ChannelSwitchActivity.class);
            intent.putExtra(q.f71853l, this.f71129x1);
            intent.putIntegerArrayListExtra(q.f71855n, new ArrayList(this.V1));
            intent.putIntegerArrayListExtra(q.f71854m, new ArrayList(this.f71130y1));
            this.W.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("url", e.f70985d);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        return com.tplink.design.util.accessibility.g.s(((w7) this.J).f86109g.getTitle().getText().toString(), getString(R.string.wireless_network_channel_auto_desc_full, new Object[]{D2(this.f71129x1.getChannel())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3() {
        return com.tplink.design.util.accessibility.g.s(((w7) this.J).f86109g.getTitle().getText().toString(), getString(R.string.wireless_network_channel_desc, new Object[]{D2(this.f71129x1.getChannel())}));
    }

    private g<Intent> d3() {
        return registerForActivityResult(new b.n(), new f4(this));
    }

    private g<Intent> e3() {
        return registerForActivityResult(new b.n(), new z3(this));
    }

    private void f3(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean, String str) {
        if (Boolean.TRUE.equals(wirelessBandwidthSwitchBean.getNotice())) {
            ((w7) this.J).f86111i.setText(getString(R.string.wireless_channel_width_down_mesh, new Object[]{str, String.valueOf(wirelessBandwidthSwitchBean.getBandwidth())}));
            ((w7) this.J).f86111i.setVisibility(0);
            return;
        }
        ((w7) this.J).f86111i.setVisibility(8);
    }

    private boolean g3() {
        if (R2()) {
            return this.S.h0(this.f71129x1.getBandwidth(), this.f71129x1.getChannel());
        }
        return false;
    }

    private void h3() {
        String string = getString(R.string.common_unit_mhz, new Object[]{this.f71129x1.getBandwidth()});
        ExtensionsKt.p0(new x2.b(this, 2132017853).K(getString(R.string.wireless_bandwidth_switch_ca_dialog_title, new Object[]{string})).n(getString(R.string.wireless_bandwidth_switch_ca_dialog_message, new Object[]{string, getString(R.string.wireless_common_5g_backhaul)})).B(R.string.common_continue_anyway, new g4(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O(), -1);
    }

    private void i3(boolean z10) {
        FragmentContainerView fragmentContainerView;
        int i10;
        FragmentManager B0 = B0();
        f0 u10 = B0.u();
        Class<BandwidthSwitchFailedCardFragment> cls = BandwidthSwitchFailedCardFragment.class;
        Fragment s02 = B0.s0(cls.getName());
        if (z10) {
            if (s02 == null || !s02.isAdded()) {
                u10.g(R.id.status_fcv, new BandwidthSwitchFailedCardFragment(), cls.getName());
            } else {
                u10.T(s02);
            }
            fragmentContainerView = ((w7) this.J).f86116n;
            i10 = 0;
        } else {
            if (s02 != null) {
                u10.B(s02);
            }
            fragmentContainerView = ((w7) this.J).f86116n;
            i10 = 8;
        }
        fragmentContainerView.setVisibility(i10);
        u10.r();
    }

    @NonNull
    private List<Integer> j3(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        ArrayList arrayList = new ArrayList();
        if (!(wirelessBandwidthSwitchBean == null || wirelessBandwidthSwitchBean.getSupportBandwidth() == null)) {
            Iterator it2 = new ArrayList(wirelessBandwidthSwitchBean.getSupportBandwidth()).iterator();
            while (it2.hasNext()) {
                WirelessBandwidthSwitchBean.SupportChannelWidthBean supportChannelWidthBean = (WirelessBandwidthSwitchBean.SupportChannelWidthBean) it2.next();
                if (supportChannelWidthBean.getAfcChannel() == null || supportChannelWidthBean.getAfcChannel().isEmpty()) {
                    arrayList.add(supportChannelWidthBean.getBandwidth());
                }
            }
        }
        if (arrayList.isEmpty()) {
            ((w7) this.J).f86104b.setVisibility(8);
        } else {
            ((w7) this.J).f86104b.setVisibility(0);
            Integer num = this.Y;
            if (num != null && arrayList.contains(num)) {
                ((w7) this.J).f86109g.setEnabled(false);
                ((w7) this.J).f86109g.getTitle().setEnabled(false);
            }
        }
        return arrayList;
    }

    private void k3() {
        if (Boolean.TRUE.equals(this.Z)) {
            this.f71129x1.setBandwidth(this.Y);
            this.f71129x1.setAutoChannel(this.f71127i1);
            this.f71129x1.setChannel(this.f71125b1);
            return;
        }
        this.f71129x1.setBandwidth((Integer) null);
        n3();
    }

    /* access modifiers changed from: private */
    public void l3(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        if (wirelessBandwidthSwitchBean != null) {
            ((w7) this.J).f86115m.setLoading(false);
            ((w7) this.J).f86112j.setVisibility(0);
            int i10 = this.Q;
            WirelessBandwidthSwitchBean channelWidth2G4 = i10 == 1 ? wirelessBandwidthSwitchBean.getChannelWidth2G4() : i10 == 2 ? wirelessBandwidthSwitchBean.getChannelWidth5G() : i10 == 3 ? wirelessBandwidthSwitchBean.getChannelWidth5G2() : i10 == 4 ? wirelessBandwidthSwitchBean.getChannelWidth6G() : i10 == 5 ? wirelessBandwidthSwitchBean.getChannelWidth6G2() : null;
            if (channelWidth2G4 != null) {
                p3(channelWidth2G4);
                this.Y = channelWidth2G4.getBandwidth();
                this.f71125b1 = channelWidth2G4.getChannel();
                this.f71127i1 = channelWidth2G4.getAutoChannel();
                WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean2 = new WirelessBandwidthSwitchBean();
                this.f71129x1 = wirelessBandwidthSwitchBean2;
                wirelessBandwidthSwitchBean2.setBandwidth(channelWidth2G4.getBandwidth());
                this.f71129x1.setChannel(channelWidth2G4.getChannel());
                this.f71129x1.setAutoChannel(channelWidth2G4.getAutoChannel());
                this.f71129x1.setAutoBandwidth(channelWidth2G4.getAutoBandwidth());
                this.f71130y1 = L2(channelWidth2G4.getBandwidth(), channelWidth2G4.getSupportBandwidth());
                this.V1 = C2(channelWidth2G4.getBandwidth(), channelWidth2G4.getSupportBandwidth());
                List<Integer> generateSupportChannelWidth = channelWidth2G4.generateSupportChannelWidth();
                int i11 = Integer.MAX_VALUE;
                if (this.Q == 1) {
                    this.Z = channelWidth2G4.getAutoBandwidth();
                    generateSupportChannelWidth.add(0, Integer.MAX_VALUE);
                }
                if (this.Q != 1 || !Boolean.TRUE.equals(this.Z)) {
                    i11 = this.Y.intValue();
                }
                com.tplink.tpm5.component.more.wireless.adapter.c cVar = new com.tplink.tpm5.component.more.wireless.adapter.c(this, 1, generateSupportChannelWidth, Integer.valueOf(i11), channelWidth2G4.getRecommendBandwidth(), (List<Integer>) null, this.S.K(), R2() && this.S.i0());
                cVar.setHasStableIds(true);
                if (S2() && this.S.I()) {
                    cVar.n(j3(channelWidth2G4));
                }
                cVar.o(new h4(this, channelWidth2G4));
                ((w7) this.J).f86113k.setAdapter(cVar);
                m3();
                o3();
                ((w7) this.J).f86109g.setOnClickListener(new i4(this));
                r3();
            }
        }
    }

    private void m3() {
        if (!R2() || !this.S.i0()) {
            i3(false);
        } else if (this.S.F()) {
            i3(true);
            this.S.e0();
        } else {
            ((w7) this.J).f86105c.setVisibility(0);
            ((w7) this.J).f86105c.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            ((w7) this.J).f86105c.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.wireless_bandwidth_switch_ca_bandwidth_guide, getString(R.string.ddns_enable_learn_more), true, nk.b.r(this), nk.b.u(this), new e4(this)));
            return;
        }
        ((w7) this.J).f86105c.setVisibility(8);
    }

    private void n3() {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.f71127i1)) {
            this.f71129x1.setAutoChannel(bool);
            this.f71129x1.setChannel((Integer) null);
        } else if (this.f71130y1.contains(this.f71125b1)) {
            this.f71129x1.setAutoChannel(this.f71127i1);
            this.f71129x1.setChannel(this.f71125b1);
        } else {
            this.f71129x1.setAutoChannel(bool);
            this.f71129x1.setChannel((Integer) null);
            ((w7) this.J).f86107e.setVisibility(0);
        }
    }

    private void o3() {
        a aVar;
        com.tplink.design.util.accessibility.d dVar;
        String str;
        if (Boolean.TRUE.equals(this.f71129x1.getAutoChannel())) {
            if (this.f71129x1.getChannel() == null) {
                str = getString(R.string.advanced_ipv6_address_type_auto);
            } else {
                str = String.format("%s%s", new Object[]{getString(R.string.advanced_ipv6_address_type_auto), getString(R.string.common_str_with_parenthesis, new Object[]{D2(this.f71129x1.getChannel())})});
            }
            ((w7) this.J).f86109g.setContentText(str);
            dVar = com.tplink.design.util.accessibility.g.g(((w7) this.J).f86109g);
            aVar = new c4(this);
        } else {
            ((w7) this.J).f86109g.setContentText(D2(this.f71129x1.getChannel()));
            dVar = com.tplink.design.util.accessibility.g.g(((w7) this.J).f86109g);
            aVar = new d4(this);
        }
        dVar.r(aVar);
    }

    private void p3(WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean) {
        TextView textView;
        int i10;
        int i11 = this.Q;
        if (i11 == 1) {
            i10 = R.string.wireless_band_2_4;
        } else if (i11 == 2 || i11 == 3) {
            int channelWidthDown5GNotice = wirelessBandwidthSwitchBean.getChannelWidthDown5GNotice();
            String string = getString(this.Q == 2 ? R.string.wireless_band_5_1 : R.string.wireless_band_5_2);
            if (channelWidthDown5GNotice == 1) {
                ((w7) this.J).f86111i.setText(getString(R.string.wireless_channel_width_down_mesh, new Object[]{string, String.valueOf(wirelessBandwidthSwitchBean.getBandwidth())}));
                textView = ((w7) this.J).f86111i;
            } else if (channelWidthDown5GNotice == -1) {
                ((w7) this.J).f86111i.setText(getString(R.string.wireless_channel_width_down_radar, new Object[]{string, String.valueOf(wirelessBandwidthSwitchBean.getBandwidth()), String.valueOf(wirelessBandwidthSwitchBean.getConfiguredBandwidth())}));
                ((w7) this.J).f86111i.setVisibility(0);
                ((w7) this.J).f86106d.setText(getString(R.string.wireless_channel_width_down_radar_channel, new Object[]{string}));
                textView = ((w7) this.J).f86106d;
            } else {
                ((w7) this.J).f86111i.setVisibility(8);
                ((w7) this.J).f86106d.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            return;
        } else if (i11 == 4) {
            i10 = R.string.wireless_band_6_1;
        } else if (i11 == 5) {
            i10 = R.string.wireless_band_6_2;
        } else {
            return;
        }
        f3(wirelessBandwidthSwitchBean, getString(i10));
    }

    private void q3(Integer num) {
        if (Objects.equals(this.Y, num)) {
            this.f71129x1.setBandwidth(this.Y);
            this.f71129x1.setAutoChannel(this.f71127i1);
            this.f71129x1.setChannel(this.f71125b1);
            return;
        }
        this.f71129x1.setBandwidth(num);
        n3();
    }

    private void r3() {
        MenuItem menuItem = this.f71128v1;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private void s3(Integer num) {
        Boolean bool;
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean;
        ((w7) this.J).f86107e.setVisibility(8);
        if (this.Q != 1) {
            wirelessBandwidthSwitchBean = this.f71129x1;
            bool = null;
        } else if (Objects.equals(num, Integer.MAX_VALUE)) {
            this.f71129x1.setAutoBandwidth(Boolean.TRUE);
            k3();
            o3();
        } else {
            wirelessBandwidthSwitchBean = this.f71129x1;
            bool = Boolean.FALSE;
        }
        wirelessBandwidthSwitchBean.setAutoBandwidth(bool);
        q3(num);
        o3();
    }

    private void z2() {
        new x2.b(this).n(G2()).B(R.string.delta_device_switch, new j4(this)).r(R.string.common_cancel, new k4()).O();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A2 */
    public w7 t1(@Nullable Bundle bundle) {
        return w7.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        WirelessBandwidthSwitchBean wirelessBandwidthSwitchBean = this.f71129x1;
        if (wirelessBandwidthSwitchBean == null) {
            return false;
        }
        return !Objects.equals(this.Y, wirelessBandwidthSwitchBean.getBandwidth()) || !Objects.equals(this.Z, this.f71129x1.getAutoBandwidth()) || !Objects.equals(this.f71125b1, this.f71129x1.getChannel()) || !Objects.equals(this.f71127i1, this.f71129x1.getAutoChannel());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        O2();
        Q2();
        P2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_apply, menu);
        MenuItem item = menu.getItem(0);
        this.f71128v1 = item;
        item.setEnabled(O1());
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_apply) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (g3()) {
            h3();
            return true;
        }
        z2();
        return true;
    }
}
