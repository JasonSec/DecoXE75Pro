package com.tplink.tpm5.component.more.scaffold.view;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.network.device.view.DeviceInfoListActivity;
import com.tplink.tpm5.component.network.device.view.DeviceResourceInfoActivity;
import com.tplink.tpm5.component.network.device.viewmodel.f1;
import com.tplink.tpm5.component.network.device.viewmodel.q3;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.b;
import gk.g9;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class DeviceInfoFragment extends BaseFragment<g9> {

    /* renamed from: q  reason: collision with root package name */
    private static final String f64755q = "device_id";

    /* renamed from: r  reason: collision with root package name */
    private static final String f64756r = "show_all_device_btn";

    /* renamed from: s  reason: collision with root package name */
    private static final String f64757s = "%s : %s";

    /* renamed from: l  reason: collision with root package name */
    private q3 f64758l;

    /* renamed from: m  reason: collision with root package name */
    private f1 f64759m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f64760n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f64761o = false;

    /* renamed from: p  reason: collision with root package name */
    private c f64762p;

    private void A1() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments.containsKey("device_id")) {
                this.f64758l.W(arguments.getString("device_id"));
            }
            if (arguments.containsKey(f64756r)) {
                ((g9) this.f21616j).f82056f.setVisibility(arguments.getBoolean(f64756r) ? 0 : 8);
            }
        }
    }

    private String B1(String str) {
        return String.format(f64757s, new Object[]{getString(R.string.sub_page_iot_detail_model), str});
    }

    private String C1(String str) {
        return String.format(f64757s, new Object[]{getString(R.string.common_fw_version), str});
    }

    private String D1(String str) {
        return String.format(f64757s, new Object[]{getString(R.string.common_imei), str});
    }

    private String E1(String str) {
        return String.format(f64757s, new Object[]{getString(R.string.common_mac), str});
    }

    private int F1() {
        return b.D(ld.b.N(this.f64758l.o()));
    }

    private int G1() {
        return b.E(ld.b.N(this.f64758l.o()));
    }

    private void H1() {
        if (!this.f64758l.M()) {
            ((g9) this.f21616j).f82075y.setVisibility(8);
        }
        ((g9) this.f21616j).getRoot().setOnClickListener(new g(this));
        ((g9) this.f21616j).f82056f.setOnClickListener(new h(this));
        g.g(((g9) this.f28066b).C).g().r(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f64762p == null) {
            this.f64762p = new c();
        }
        if (!this.f64762p.b(d.b("com/tplink/tpm5/component/more/scaffold/view/DeviceInfoFragment", "lambda$initView$0", new Object[]{view}))) {
            d2();
            Intent intent = new Intent(requireActivity(), DeviceResourceInfoActivity.class);
            intent.putExtra("device_id", this.f64758l.q());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f64762p == null) {
            this.f64762p = new c();
        }
        if (!this.f64762p.b(d.b("com/tplink/tpm5/component/more/scaffold/view/DeviceInfoFragment", "lambda$initView$1", new Object[]{view}))) {
            d2();
            O0(DeviceInfoListActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 K1(Drawable drawable) {
        ((g9) this.f21616j).f82058h.setImageDrawable(drawable);
        return null;
    }

    public static DeviceInfoFragment L1(String str, Boolean bool) {
        Bundle bundle = new Bundle();
        bundle.putString("device_id", str);
        bundle.putBoolean(f64756r, bool.booleanValue());
        DeviceInfoFragment deviceInfoFragment = new DeviceInfoFragment();
        deviceInfoFragment.setArguments(bundle);
        return deviceInfoFragment;
    }

    private void M1(int i10, int i11) {
        ((g9) this.f21616j).f82062l.setText(i10);
        ((g9) this.f21616j).f82062l.setTextColor(ContextCompat.getColor(requireContext(), i11));
    }

    private void N1() {
        this.f64759m.L0().j(getViewLifecycleOwner(), new j(this));
        this.f64759m.I0().j(getViewLifecycleOwner(), new k(this));
        this.f64759m.A1().j(getViewLifecycleOwner(), new k(this));
        this.f64758l.v().j(getViewLifecycleOwner(), new l(this));
        this.f64758l.A().j(getViewLifecycleOwner(), new m(this));
    }

    private void O1() {
        if (ld.b.t0(this.f64758l.o())) {
            ((g9) this.f21616j).f82064n.setText(ld.b.t(this.f64758l.o()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.common_3g_4g : R.string.common_4g_5g);
            ((g9) this.f21616j).f82064n.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, (int) R.drawable.mp_svg_arrow_end, 0);
            ((g9) this.f21616j).f82064n.setVisibility(0);
            return;
        }
        ((g9) this.f21616j).f82064n.setVisibility(8);
    }

    private void P1() {
        if (this.f64758l.o() != null) {
            R1();
            V1(this.f64758l.E());
            S1();
            W1();
        }
    }

    /* access modifiers changed from: private */
    public void Q1(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            this.f64758l.G();
            P1();
        }
    }

    private void R1() {
        OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(this.f64758l.o().getDeviceModel());
        if (this.f64758l.o().isAgentDevice()) {
            TPResUpdateUtils.d(((g9) this.f21616j).f82058h.getContext(), b.d(this.f64758l.o()), new f(this));
        } else {
            ((g9) this.f21616j).f82058h.setImageResource(fromCloudModelOrDefault.getDeviceLargeImageResource(ld.b.d(this.f64758l.o())));
        }
        ((g9) this.f21616j).f82061k.setText(this.f64758l.o().getDeviceNickname());
        ((g9) this.f21616j).f82068r.setVisibility(ld.b.l0(this.f64758l.o()) ? 0 : 8);
        ((g9) this.f21616j).f82060j.setText(B1(this.f64758l.o().getDeviceModel()));
        if (!TextUtils.isEmpty(ld.b.r(this.f64758l.o()))) {
            ((g9) this.f21616j).f82059i.setText(D1(ld.b.r(this.f64758l.o())));
            T t10 = this.f21616j;
            ((g9) t10).f82059i.setContentDescription(((g9) t10).f82059i.getText());
        } else {
            ((g9) this.f21616j).f82059i.setText(E1(this.f64758l.o().getDeviceMac()));
            ((g9) this.f21616j).f82059i.setContentDescription(getString(R.string.mp_qos_dpi_mac_address, this.f64758l.o().getDeviceMac()));
        }
        if (TextUtils.isEmpty(this.f64758l.o().getFirmwareVersion())) {
            ((g9) this.f21616j).f82057g.setVisibility(8);
            return;
        }
        ((g9) this.f21616j).f82057g.setVisibility(0);
        ((g9) this.f21616j).f82057g.setText(C1(this.f64758l.o().getFirmwareVersion()));
    }

    private void S1() {
        int x10 = this.f64758l.x();
        if ((x10 == 0 || x10 == 1 || x10 == 4) && ((!ld.b.l0(this.f64758l.o()) || ld.b.t0(this.f64758l.o())) && !this.f64758l.I())) {
            T1();
            return;
        }
        ((g9) this.f21616j).f82064n.setText("");
        ((g9) this.f21616j).f82064n.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, (int) R.drawable.mp_svg_arrow_end, 0);
    }

    private void T1() {
        int i10;
        TPTextViewDrawable tPTextViewDrawable;
        List<EnumConnectionType> c10 = ld.b.c(this.f64758l.o());
        if (!c10.isEmpty()) {
            EnumConnectionType enumConnectionType = EnumConnectionType.PLC;
            if (c10.contains(enumConnectionType) && b.N(c10)) {
                ((g9) this.f21616j).f82064n.setText(R.string.connection_plc_wifi);
                tPTextViewDrawable = ((g9) this.f21616j).f82064n;
                i10 = F1();
            } else if (c10.contains(EnumConnectionType.WIRED)) {
                ((g9) this.f21616j).f82064n.setText(R.string.common_ethernet);
                tPTextViewDrawable = ((g9) this.f21616j).f82064n;
                i10 = R.drawable.svg_cable;
            } else if (c10.contains(enumConnectionType)) {
                ((g9) this.f21616j).f82064n.setText(R.string.common_plc);
                tPTextViewDrawable = ((g9) this.f21616j).f82064n;
                i10 = R.drawable.svg_connection_plc;
            } else if (c10.contains(EnumConnectionType.ZIGBEE)) {
                ((g9) this.f21616j).f82064n.setText(R.string.sub_page_iot_detail_connect_type_zigbee);
                tPTextViewDrawable = ((g9) this.f21616j).f82064n;
                i10 = R.drawable.svg_zigbee;
            } else {
                if (ld.b.L(this.f64758l.o()) != null) {
                    ((g9) this.f21616j).f82064n.setText("");
                    tPTextViewDrawable = ((g9) this.f21616j).f82064n;
                    i10 = G1();
                }
                ((g9) this.f21616j).f82064n.setVisibility(0);
                return;
            }
            tPTextViewDrawable.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, (int) R.drawable.mp_svg_arrow_end, 0);
            ((g9) this.f21616j).f82064n.setVisibility(0);
            return;
        }
        O1();
    }

    /* access modifiers changed from: private */
    public void U1(DeviceResourceInfoBean deviceResourceInfoBean) {
        if (deviceResourceInfoBean != null) {
            if (!deviceResourceInfoBean.isInfoEmpty() || this.f64760n) {
                if (this.f64758l.q().equals(deviceResourceInfoBean.getDeviceId())) {
                    ((g9) this.f21616j).f82075y.setVisibility(0);
                } else {
                    ((g9) this.f21616j).f82075y.setVisibility(8);
                }
                this.f64761o = (deviceResourceInfoBean.getCpuUsage() == null || deviceResourceInfoBean.getMemoryTotal() == null || deviceResourceInfoBean.getMemoryUsage() == null) ? false : true;
                if (deviceResourceInfoBean.getCpuUsage() != null) {
                    ((g9) this.f21616j).f82053c.setVisibility(0);
                    ((g9) this.f21616j).f82052b.setText(getString(R.string.common_percent_float, String.valueOf(deviceResourceInfoBean.getCpuUsage())));
                } else {
                    ((g9) this.f21616j).f82053c.setVisibility(8);
                }
                if (deviceResourceInfoBean.isMemoryInfoAvailable()) {
                    ((g9) this.f21616j).f82070t.setVisibility(0);
                    ((g9) this.f21616j).f82069s.setText(getString(R.string.common_percent_float, String.valueOf((deviceResourceInfoBean.getMemoryUsage().longValue() * 100) / deviceResourceInfoBean.getMemoryTotal().longValue())));
                    return;
                }
                ((g9) this.f21616j).f82070t.setVisibility(8);
                return;
            }
            ((g9) this.f21616j).f82075y.setVisibility(8);
        }
    }

    private void V1(String str) {
        boolean z10 = "band24_on".equals(str) || "band24_off".equals(str);
        if (this.f64758l.L()) {
            ((g9) this.f21616j).f82062l.setVisibility(8);
            if (this.f64758l.O()) {
                ((g9) this.f21616j).f82063m.setVisibility(0);
                int b10 = a.b(requireContext(), 5.0f);
                ((g9) this.f21616j).f82063m.setPadding(b10, b10, b10, b10);
                ((g9) this.f21616j).f82063m.setImageResource(R.drawable.svg_network_disconnect);
                return;
            }
            ((g9) this.f21616j).f82063m.setVisibility(8);
            return;
        }
        ((g9) this.f21616j).f82063m.setVisibility(0);
        ((g9) this.f21616j).f82062l.setVisibility(0);
        int x10 = this.f64758l.x();
        if (x10 != 0) {
            if (x10 != 1) {
                if (x10 == 3) {
                    Z1(z10);
                    return;
                } else if (x10 != 4) {
                    a2(z10);
                    return;
                }
            }
            c2(z10);
            return;
        }
        b2(z10);
    }

    private void W1() {
        if (this.f64758l.t() != null && this.f64758l.t().getTmpDevice() != null && this.f64758l.M()) {
            GenericDevice t10 = this.f64758l.t();
            if (ld.b.J(t10) == null && ld.b.B(t10) == null && ld.b.u(t10) == null && !this.f64761o) {
                ((g9) this.f21616j).f82075y.setVisibility(8);
            } else {
                Y1(t10);
            }
        }
    }

    /* access modifiers changed from: private */
    public void X1(List<String> list) {
        if (list != null && list.size() > 1) {
            if (list.get(0) != null) {
                ((g9) this.f21616j).A.setText(list.get(0));
            }
            if (list.get(1) != null) {
                ((g9) this.f21616j).f82072v.setText(list.get(1));
            }
        }
    }

    private void Y1(GenericDevice genericDevice) {
        if (ld.b.l0(this.f64758l.o())) {
            ((g9) this.f21616j).f82075y.setVisibility(0);
        } else {
            ((g9) this.f21616j).f82075y.setVisibility(8);
        }
        Long u10 = ld.b.u(genericDevice);
        Integer J = ld.b.J(genericDevice);
        Integer B = ld.b.B(genericDevice);
        this.f64760n = (J == null && B == null && (ld.b.s0(genericDevice) || u10 == null)) ? false : true;
        if (ld.b.s0(genericDevice) || u10 == null) {
            ((g9) this.f21616j).f82066p.setVisibility(8);
            if (J == null || B == null) {
                ((g9) this.f21616j).f82076z.setVisibility(8);
                ((g9) this.f21616j).f82073w.setVisibility(8);
                return;
            }
            ((g9) this.f21616j).f82076z.setVisibility(0);
            ((g9) this.f21616j).f82073w.setVisibility(0);
            this.f64758l.l(J.intValue(), B.intValue());
            Group group = ((g9) this.f21616j).f82076z;
            String[] strArr = {getString(R.string.smart_device_runtime), y1(J.intValue())};
            Boolean bool = Boolean.TRUE;
            group.setContentDescription(g.t(strArr, bool));
            ((g9) this.f21616j).f82073w.setContentDescription(g.t(new String[]{getString(R.string.parent_control_insights_online_time), y1(B.intValue())}, bool));
            return;
        }
        ((g9) this.f21616j).f82076z.setVisibility(8);
        ((g9) this.f21616j).f82073w.setVisibility(8);
        ((g9) this.f21616j).f82066p.setVisibility(0);
        ((g9) this.f21616j).f82065o.setText(jk.a.H(requireContext(), u10.longValue() * 1000));
    }

    private void Z1(boolean z10) {
        ImageView imageView;
        int i10;
        if (!this.f64758l.o().isMasterDevice()) {
            ((g9) this.f21616j).f82063m.setVisibility(8);
        } else {
            if (z10) {
                imageView = ((g9) this.f21616j).f82063m;
                i10 = R.drawable.svg_wifi_off_grey_24;
            } else {
                imageView = ((g9) this.f21616j).f82063m;
                i10 = R.drawable.svg_warning_fail;
            }
            imageView.setImageResource(i10);
        }
        M1(R.string.deco_device_status_no_internet, nk.b.g(this));
    }

    private void a2(boolean z10) {
        ImageView imageView;
        int i10;
        if (z10) {
            imageView = ((g9) this.f21616j).f82063m;
            i10 = R.drawable.svg_wifi_off_grey_24;
        } else {
            imageView = ((g9) this.f21616j).f82063m;
            i10 = R.drawable.svg_warning_fail;
        }
        imageView.setImageResource(i10);
        M1(R.string.common_offline, nk.b.g(this));
    }

    private void b2(boolean z10) {
        if (z10) {
            ((g9) this.f21616j).f82063m.setImageResource(R.drawable.svg_wifi_off_grey_24);
        } else {
            ((g9) this.f21616j).f82063m.setVisibility(8);
        }
        boolean l02 = ld.b.l0(this.f64758l.o());
        int i10 = R.string.common_online;
        if (l02) {
            if (ld.b.t0(this.f64758l.o())) {
                i10 = ld.b.t(this.f64758l.o()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g;
            }
        } else if (!this.f64758l.I()) {
            i10 = R.string.m6_automation_add_new_task_trigger_complete_connected;
        }
        M1(i10, nk.b.n(requireContext()));
    }

    private void c2(boolean z10) {
        ImageView imageView;
        int i10;
        if (z10) {
            imageView = ((g9) this.f21616j).f82063m;
            i10 = R.drawable.svg_wifi_off_grey_24;
        } else {
            imageView = ((g9) this.f21616j).f82063m;
            i10 = R.drawable.svg_warning;
        }
        imageView.setImageResource(i10);
        M1((!this.f64758l.o().isMasterDevice() || !ld.b.t0(this.f64758l.o())) ? R.string.device_resource_unstable : ld.b.t(this.f64758l.o()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g, R.color.tpds_orange);
    }

    private void d2() {
        sk.c.k().v(a.b.f59289j, "ActionEntry", a.c.f59425p4);
    }

    /* access modifiers changed from: private */
    public void x1(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (this.f64759m.d2() && cpeInternetBriefInfoBean != null) {
            this.f64758l.X(cpeInternetBriefInfoBean.isCpeSignalWeak());
            P1();
        }
    }

    private String y1(int i10) {
        String str;
        String str2;
        int i11 = i10 / 86400;
        int i12 = i10 % 86400;
        int i13 = i12 / 3600;
        int i14 = (i12 % 3600) / 60;
        String str3 = "";
        if (i11 == 1) {
            str = g.t(new String[]{String.valueOf(i11), getString(R.string.device_day)}, Boolean.TRUE);
        } else if (i11 == 0) {
            str = str3;
        } else {
            str = g.t(new String[]{String.valueOf(i11), getString(R.string.device_days)}, Boolean.TRUE);
        }
        if (i13 == 1) {
            str2 = g.t(new String[]{String.valueOf(i13), getString(R.string.speedtest_unit_hour)}, Boolean.TRUE);
        } else if (i13 == 0) {
            str2 = str3;
        } else {
            str2 = g.t(new String[]{String.valueOf(i13), getString(R.string.common_hours)}, Boolean.TRUE);
        }
        if (i14 == 1) {
            str3 = g.t(new String[]{String.valueOf(i14), getString(R.string.common_minute)}, Boolean.TRUE);
        } else if (i14 != 0) {
            str3 = g.t(new String[]{String.valueOf(i14), getString(R.string.common_minutes)}, Boolean.TRUE);
        }
        return g.t(new String[]{str, str2, str3}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public String z1() {
        String str;
        String str2;
        String str3;
        String str4 = "";
        String charSequence = ((g9) this.f21616j).f82068r.getVisibility() == 0 ? ((g9) this.f21616j).f82068r.getText().toString() : str4;
        String charSequence2 = ((g9) this.f21616j).f82062l.getVisibility() == 0 ? ((g9) this.f21616j).f82062l.getText().toString() : str4;
        String charSequence3 = ((g9) this.f21616j).f82057g.getVisibility() == 0 ? ((g9) this.f21616j).f82057g.getText().toString() : str4;
        String charSequence4 = ((g9) this.f21616j).f82076z.getVisibility() == 0 ? ((g9) this.f21616j).f82076z.getContentDescription().toString() : str4;
        String charSequence5 = ((g9) this.f21616j).f82073w.getVisibility() == 0 ? ((g9) this.f21616j).f82073w.getContentDescription().toString() : str4;
        if (((g9) this.f21616j).f82066p.getVisibility() == 0) {
            str = ((g9) this.f21616j).f82067q.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((g9) this.f21616j).f82065o.getText().toString();
        } else {
            str = str4;
        }
        if (((g9) this.f21616j).f82053c.getVisibility() == 0) {
            str2 = ((g9) this.f21616j).f82054d.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((g9) this.f21616j).f82052b.getText().toString();
        } else {
            str2 = str4;
        }
        if (((g9) this.f21616j).f82070t.getVisibility() == 0) {
            str3 = ((g9) this.f21616j).f82071u.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((g9) this.f21616j).f82069s.getText().toString();
        } else {
            str3 = str4;
        }
        if (((g9) this.f21616j).f82075y.getVisibility() == 0) {
            str4 = g.s(charSequence4, charSequence5, str, str2, str3);
        }
        return g.s(((g9) this.f21616j).f82061k.getText().toString(), charSequence, charSequence2, ((g9) this.f21616j).f82060j.getText().toString(), ((g9) this.f21616j).f82059i.getContentDescription().toString(), charSequence3, str4);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64758l = (q3) new w0((a1) this, (w0.b) new i((Fragment) this)).a(q3.class);
        this.f64759m = (f1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f1.class);
        A1();
        H1();
        N1();
    }

    public void onResume() {
        super.onResume();
        P1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w1 */
    public g9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return g9.d(layoutInflater, viewGroup, false);
    }
}
