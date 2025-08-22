package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.highlight.d;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.chart.f;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.wireless.view.BandwidthSwitchDownCaFragment;
import com.tplink.tpm5.component.network.device.adapter.g0;
import com.tplink.tpm5.component.network.device.adapter.o;
import com.tplink.tpm5.component.network.device.adapter.q;
import com.tplink.tpm5.component.network.device.viewmodel.f1;
import com.tplink.tpm5.component.network.device.viewmodel.q3;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.d;
import gk.el;
import gk.j2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import kotlin.d1;
import sb.c;

public class DeviceResourceInfoActivity extends BaseMvvmActivity<j2> {
    private static final String Z = "%s : %s";

    /* renamed from: b1  reason: collision with root package name */
    private static final String f73430b1 = "is_working_mode_reboot";

    /* renamed from: i1  reason: collision with root package name */
    private static final String f73431i1 = "working_mode_reboot_time";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f73432v1 = "reboot_time";

    /* renamed from: x1  reason: collision with root package name */
    private static final String f73433x1 = "device_id";

    /* renamed from: y1  reason: collision with root package name */
    private static c f73434y1;
    private j2 M;
    private q3 P;
    private f1 Q;
    private boolean S;
    private boolean W = false;
    private o X;
    private c Y;

    class a extends h {
        a() {
        }

        public String h(float f10) {
            return ((int) f10) + "%";
        }
    }

    class b implements com.github.mikephil.charting.listener.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LineChart f73436a;

        b(LineChart lineChart) {
            this.f73436a = lineChart;
        }

        public void a(Entry entry, d dVar) {
            TPLineChartCpuUsageMarkView tPLineChartCpuUsageMarkView = new TPLineChartCpuUsageMarkView(DeviceResourceInfoActivity.this);
            tPLineChartCpuUsageMarkView.setChartView(this.f73436a);
            this.f73436a.setMarker(tPLineChartCpuUsageMarkView);
        }

        public void b() {
        }
    }

    private void A3(boolean z10) {
        ImageView imageView;
        int i10;
        if (z10) {
            imageView = this.M.B;
            i10 = R.drawable.svg_wifi_off_grey_24;
        } else {
            imageView = this.M.B;
            i10 = R.drawable.svg_warning_fail;
        }
        imageView.setImageResource(i10);
        j3(R.string.common_offline, nk.b.e(this));
    }

    private void B3(boolean z10) {
        if (z10) {
            this.M.B.setImageResource(R.drawable.svg_wifi_off_grey_24);
        } else {
            this.M.B.setVisibility(8);
        }
        boolean l02 = ld.b.l0(this.P.o());
        int i10 = R.string.common_online;
        if (l02) {
            if (ld.b.t0(this.P.o())) {
                i10 = ld.b.t(this.P.o()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g;
            }
        } else if (!this.P.I()) {
            i10 = R.string.m6_automation_add_new_task_trigger_complete_connected;
        }
        j3(i10, nk.b.n(this));
    }

    private void C3(boolean z10) {
        ImageView imageView;
        int i10;
        if (z10) {
            imageView = this.M.B;
            i10 = R.drawable.svg_wifi_off_grey_24;
        } else {
            imageView = this.M.B;
            i10 = R.drawable.svg_warning;
        }
        imageView.setImageResource(i10);
        j3((!this.P.o().isMasterDevice() || !ld.b.t0(this.P.o())) ? R.string.device_resource_unstable : ld.b.t(this.P.o()) == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.working_mode_backup_lte : R.string.working_mode_backup_5g, R.color.tpds_orange);
    }

    /* access modifiers changed from: private */
    public void E2(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (!this.S && this.Q.d2() && cpeInternetBriefInfoBean != null) {
            this.P.X(cpeInternetBriefInfoBean.isCpeSignalWeak());
            p3();
        }
    }

    private String F2(int i10) {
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

    private String G2(String str) {
        return String.format(Z, new Object[]{getString(R.string.sub_page_iot_detail_model), str});
    }

    private String H2(Long l10) {
        return new SimpleDateFormat("HH:mm").format(new Date(l10.longValue()));
    }

    private String I2(long j10) {
        return String.format(Z, new Object[]{getString(R.string.device_resource_last_online_time_title), jk.a.H(this, j10 * 1000)});
    }

    private LineDataSet J2(List<Entry> list, int i10, int i11) {
        LineDataSet lineDataSet = new LineDataSet(list, "");
        lineDataSet.v2(false);
        lineDataSet.x2(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.e2(1.0f);
        lineDataSet.w1(ik.b.c(this, i10));
        lineDataSet.d2(ik.b.e(this, i11));
        lineDataSet.M0(true);
        lineDataSet.W(false);
        lineDataSet.W1(false);
        return lineDataSet;
    }

    private String K2() {
        return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{getString(R.string.fast_roaming_hint_note), getString(R.string.device_resource_run_and_online_note)});
    }

    private String L2(String str) {
        return String.format(Z, new Object[]{getString(R.string.parent_control_insights_online_time), str});
    }

    private String M2() {
        return String.format("%s: %s", new Object[]{getString(R.string.parent_control_insights_online_time), getString(R.string.device_resource_online_introduce)});
    }

    private String N2(String str) {
        return String.format(Z, new Object[]{getString(R.string.smart_device_runtime), str});
    }

    private String O2() {
        return String.format("%s: %s", new Object[]{getString(R.string.smart_device_runtime), getString(R.string.device_resource_runtime_introduce)});
    }

    private void P2(Integer num) {
        if (this.P.o() != null && this.P.t() != null) {
            if (this.P.o().getDeviceId().equals(this.P.t().getDeviceId())) {
                this.S = false;
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra(f73430b1, true);
                intent.putExtra(f73431i1, num);
                intent.addFlags(67108864);
                startActivity(intent);
                finish();
                return;
            }
            Intent intent2 = new Intent(this, DeviceRebootActivity.class);
            intent2.putExtra(f73432v1, num);
            startActivity(intent2);
        }
    }

    private void Q2(List<Entry> list, LineChart lineChart) {
        lineChart.setData(new m(J2(list, R.color.color_report_1bcfed_ff, R.drawable.shape_report_tm_linechart_fill_bg)));
        lineChart.setVisibleXRangeMaximum(10.0f);
        lineChart.invalidate();
    }

    private void R2() {
        if (getIntent() != null && getIntent().getStringExtra("device_id") != null) {
            this.P.W(getIntent().getStringExtra("device_id"));
        }
    }

    private void S2(LineChart lineChart) {
        if (!this.W) {
            LinkedList linkedList = new LinkedList(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}));
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < linkedList.size()) {
                int i11 = i10 + 1;
                arrayList.add(new Entry((float) i11, (float) ((Integer) linkedList.get(i10)).intValue()));
                i10 = i11;
            }
            Q2(arrayList, lineChart);
            lineChart.setDrawBorders(false);
            lineChart.getLegend().g(false);
            lineChart.getDescription().g(false);
            lineChart.setExtraTopOffset(30.0f);
            lineChart.setExtraBottomOffset(10.0f);
            lineChart.setDoubleTapToZoomEnabled(false);
            lineChart.setPinchZoom(false);
            lineChart.getXAxis().g(false);
            YAxis axisLeft = lineChart.getAxisLeft();
            axisLeft.e0(0.0f);
            axisLeft.c0(100.0f);
            axisLeft.T0(10.0f);
            axisLeft.h(ContextCompat.getColor(this, R.color.tools_text_label_grey));
            axisLeft.i(8.0f);
            axisLeft.q0(2);
            axisLeft.h0(true);
            axisLeft.r(com.tplink.apps.design.chart.g.e(4.0f), com.tplink.apps.design.chart.g.e(4.0f), 0.0f);
            axisLeft.g(true);
            axisLeft.u0(new a());
            f.a(this, axisLeft, d.s.Widget_Mesh_BarChart_Axis);
            lineChart.getAxisRight().g(false);
            lineChart.O();
            lineChart.setOnChartValueSelectedListener(new b(lineChart));
            this.W = true;
        }
    }

    private void T2() {
        setTitle(R.string.smart_iot_device_info);
        this.M.f82808z.setOnClickListener(new h4(this));
        this.M.f82806x.setOnClickListener(new i4(this));
        g.g(((j2) this.J).f82808z).g().h(new j4(this));
        g.g(((j2) this.J).f82803u).r(new k4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceResourceInfoActivity", "lambda$initView$0", new Object[]{view}))) {
            m3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceResourceInfoActivity", "lambda$initView$1", new Object[]{view}))) {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W2() {
        return getString(R.string.device_runtime_info);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X2() {
        return getString(R.string.device_memory_usage, new Object[]{Integer.valueOf(this.M.f82801s.getProgress())});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(DialogInterface dialogInterface, int i10) {
        this.Q.e4(this.P.q());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Z2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f73434y1 == null) {
            f73434y1 = new c();
        }
        if (!f73434y1.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceResourceInfoActivity", "lambda$showRunTimeIntroduceBottomSheet$12", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceResourceInfoActivity", "lambda$showRunTimeIntroduceBottomSheet$13", new Object[]{view}))) {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(TPModalBottomSheet tPModalBottomSheet, View view) {
        boolean S2 = this.Q.S2();
        el a10 = el.a(view);
        a10.f81679g.setText(O2());
        a10.f81676d.setText(M2());
        a10.f81675c.setText(K2());
        int i10 = 0;
        a10.f81675c.setVisibility(S2 ? 0 : 8);
        Button button = a10.f81678f;
        if (!S2) {
            i10 = 4;
        }
        button.setVisibility(i10);
        a10.f81674b.setOnClickListener(new a4(tPModalBottomSheet));
        a10.f81678f.setOnClickListener(new l4(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c3(Void voidR) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d3(LinkedList linkedList) {
        String H2 = H2((Long) this.P.C().first);
        String H22 = H2((Long) this.P.C().second);
        return g.s(getString(R.string.device_cpu_usage, new Object[]{linkedList.get(linkedList.size() - 1)}), getString(R.string.device_max_cpu_usage_time, new Object[]{String.valueOf(this.P.w()), H2, H22}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 e3(Drawable drawable) {
        this.M.f82790h.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f3() {
        if (this.M.f82800r.getVisibility() == 0) {
            return g.s(this.M.f82793k.getText().toString(), this.M.f82800r.getText().toString(), this.M.f82796n.getText().toString());
        }
        return g.s(this.M.f82793k.getText().toString(), this.M.f82796n.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3(Integer num) {
        return g.t(new String[]{getString(R.string.smart_device_runtime), F2(num.intValue())}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3(Integer num) {
        return g.t(new String[]{getString(R.string.parent_control_insights_online_time), F2(num.intValue())}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceResourceInfoActivity", "lambda$updateSignalSourceView$9", new Object[]{view}))) {
            new BandwidthSwitchDownCaFragment().show(B0(), BandwidthSwitchDownCaFragment.class.getName());
        }
    }

    private void j3(int i10, int i11) {
        this.M.f82796n.setText(i10);
        this.M.f82796n.setTextColor(ContextCompat.getColor(this, i11));
    }

    /* access modifiers changed from: private */
    public void k3(Integer num) {
        if (num == null) {
            this.S = true;
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 1) {
            P2(num);
        } else {
            nk.b.D(getString(R.string.device_aria_reboot_fail), this.M.getRoot());
        }
    }

    private void l3() {
        new x2.b(this, 2132017987).m(R.string.reboot_selected_devices_message).B(R.string.common_reboot, new m4(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void m3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_help).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.layout_runtime_introduce).g(new g4(this)).L(B0(), "TPModalBottomSheet");
    }

    private void n3() {
        this.Q.L0().j(this, new q4(this));
        this.Q.N1().j(this, new r4(this));
        this.Q.T0().j(this, new s4(this));
        this.Q.I0().j(this, new t4(this));
        this.Q.A1().j(this, new t4(this));
        this.P.v().j(this, new u4(this));
        this.P.n().j(this, new v4(this));
        this.P.z().j(this, new w4());
        this.P.A().j(this, new b4(this));
        this.P.y().j(this, new c4(this));
    }

    /* access modifiers changed from: private */
    public void o3(LinkedList<Integer> linkedList) {
        if (this.P.o() != null && this.P.o().isMasterDevice() && this.P.M()) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < linkedList.size()) {
                int i11 = i10 + 1;
                arrayList.add(new Entry((float) i11, (float) linkedList.get(i10).intValue()));
                i10 = i11;
            }
            Q2(arrayList, this.M.f82786d);
            g.g(this.M.f82785c).r(new d4(this, linkedList));
        }
    }

    private void p3() {
        if (this.P.o() != null) {
            r3();
            x3();
            q3(this.P.E());
            s3();
        }
    }

    private void q3(String str) {
        boolean z10 = "band24_on".equals(str) || "band24_off".equals(str);
        if (this.P.L()) {
            this.M.f82796n.setVisibility(8);
            if (this.P.O()) {
                this.M.B.setVisibility(0);
                this.M.B.setImageResource(R.drawable.svg_network_disconnect);
                return;
            }
            this.M.B.setVisibility(8);
            return;
        }
        this.M.B.setVisibility(0);
        this.M.f82796n.setVisibility(0);
        int x10 = this.P.x();
        if (x10 != 0) {
            if (x10 != 1) {
                if (x10 == 3) {
                    z3(z10);
                    return;
                } else if (x10 != 4) {
                    A3(z10);
                    return;
                }
            }
            C3(z10);
            return;
        }
        B3(z10);
    }

    private void r3() {
        OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(this.P.o().getDeviceModel());
        if (this.P.o().isAgentDevice()) {
            TPResUpdateUtils.d(this.M.f82790h.getContext(), com.tplink.tpm5.util.extensions.b.d(this.P.o()), new e4(this));
        } else {
            this.M.f82790h.setImageResource(fromCloudModelOrDefault.getDeviceLargeImageResource(ld.b.d(this.P.o())));
        }
        this.M.f82793k.setText(this.P.o().getDeviceNickname());
        this.M.f82800r.setVisibility(ld.b.l0(this.P.o()) ? 0 : 8);
        this.M.f82792j.setText(G2(this.P.o().getDeviceModel()));
        g.g(this.M.f82799q).t().r(new f4(this));
    }

    private void s3() {
        List<lj.d> D = this.P.D();
        List<lj.d> m10 = this.P.m();
        List<DeviceEthPortInfo.EthPortInfoBean> s10 = this.P.s();
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        if (!D.isEmpty()) {
            concatAdapter.f(new q(D));
            concatAdapter.f(new g0());
        }
        if (this.P.K()) {
            this.X = new o();
            if (!s10.isEmpty()) {
                v3(s10);
            }
            concatAdapter.f(this.X);
        }
        if (!m10.isEmpty()) {
            concatAdapter.f(new q(m10));
        }
        this.M.f82791i.setAdapter(concatAdapter);
        c0 c0Var = (c0) this.M.f82791i.getItemAnimator();
        if (c0Var != null) {
            c0Var.Y(false);
        }
    }

    /* access modifiers changed from: private */
    public void t3(DeviceResourceInfoBean deviceResourceInfoBean) {
        if (deviceResourceInfoBean == null || !this.P.J()) {
            this.M.f82785c.setVisibility(8);
            this.M.f82803u.setVisibility(8);
            this.M.f82789g.setVisibility(8);
            return;
        }
        S2(this.M.f82786d);
        this.M.f82785c.setVisibility(0);
        this.M.f82803u.setVisibility(0);
        this.M.f82789g.setVisibility(0);
        int longValue = deviceResourceInfoBean.isMemoryInfoAvailable() ? (int) ((deviceResourceInfoBean.getMemoryUsage().longValue() * 100) / deviceResourceInfoBean.getMemoryTotal().longValue()) : 0;
        this.M.f82801s.setProgress(longValue);
        this.M.f82805w.setText(getString(R.string.common_percent_float, new Object[]{String.valueOf(longValue)}));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (ld.b.Y(r3.P.o()) != false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005a, code lost:
        if (r4 != false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u3(com.tplink.apps.network.manager.model.GenericNetwork r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r0 = r3.Q
            com.tplink.tpm5.component.network.device.viewmodel.q3 r1 = r3.P
            java.lang.String r1 = r1.q()
            r0.B4(r4, r1)
            com.tplink.tpm5.component.network.device.viewmodel.q3 r4 = r3.P
            r4.G()
            r3.p3()
            com.tplink.tpm5.component.network.device.viewmodel.q3 r4 = r3.P
            com.tplink.apps.network.manager.model.GenericDevice r4 = r4.o()
            r0 = 8
            if (r4 != 0) goto L_0x0028
            gk.j2 r4 = r3.M
            com.tplink.design.card.TPConstraintCardView r4 = r4.f82807y
            r4.setVisibility(r0)
            goto L_0x0060
        L_0x0028:
            com.tplink.tpm5.component.network.device.viewmodel.f1 r4 = r3.Q
            boolean r4 = r4.S2()
            com.tplink.tpm5.component.network.device.viewmodel.q3 r1 = r3.P
            com.tplink.apps.network.manager.model.GenericDevice r1 = r1.o()
            boolean r1 = r1.isAgentDevice()
            r2 = 0
            if (r1 == 0) goto L_0x0056
            gk.j2 r1 = r3.M
            com.tplink.design.card.TPConstraintCardView r1 = r1.f82807y
            if (r4 == 0) goto L_0x005d
            com.tplink.tpm5.component.network.device.viewmodel.q3 r4 = r3.P
            boolean r4 = r4.N()
            if (r4 != 0) goto L_0x005d
            com.tplink.tpm5.component.network.device.viewmodel.q3 r4 = r3.P
            com.tplink.apps.network.manager.model.GenericDevice r4 = r4.o()
            boolean r4 = ld.b.Y(r4)
            if (r4 == 0) goto L_0x005d
            goto L_0x005c
        L_0x0056:
            gk.j2 r1 = r3.M
            com.tplink.design.card.TPConstraintCardView r1 = r1.f82807y
            if (r4 == 0) goto L_0x005d
        L_0x005c:
            r0 = r2
        L_0x005d:
            r1.setVisibility(r0)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceResourceInfoActivity.u3(com.tplink.apps.network.manager.model.GenericNetwork):void");
    }

    /* access modifiers changed from: private */
    public void v3(List<DeviceEthPortInfo.EthPortInfoBean> list) {
        if (this.P.K()) {
            ArrayList arrayList = new ArrayList();
            for (DeviceEthPortInfo.EthPortInfoBean next : list) {
                if (next.getPortsStatusList().size() >= 1 && (next.getPortsStatusList().size() != 1 || ((!"lan".equals(next.getPortsStatusList().get(0).getPortType()) && !EthPortType.ETHERNET_BACKHAUL.equals(next.getPortsStatusList().get(0).getPortType())) || !"unplugged".equals(next.getPortsStatusList().get(0).getPortStatus())))) {
                    arrayList.add(next);
                }
            }
            o oVar = this.X;
            if (oVar != null) {
                oVar.g(arrayList);
            }
        }
    }

    /* access modifiers changed from: private */
    public void w3(List<String> list) {
        if (list != null && list.size() > 1) {
            if (list.get(0) != null) {
                this.M.f82808z.setText(N2(list.get(0)));
            }
            if (list.get(1) != null) {
                this.M.f82804v.setText(L2(list.get(1)));
            }
        }
    }

    private void x3() {
        int x10 = this.P.x();
        Long u10 = ld.b.u(this.P.o());
        if (!ld.b.l0(this.P.o()) || (!(x10 == 3 || x10 == 2) || u10 == null)) {
            this.M.f82798p.setVisibility(8);
            Integer J = ld.b.J(this.P.o());
            Integer B = ld.b.B(this.P.o());
            if (J == null || B == null) {
                this.M.f82808z.setVisibility(8);
                this.M.f82804v.setVisibility(8);
                return;
            }
            this.M.f82808z.setVisibility(0);
            this.M.f82804v.setVisibility(0);
            this.P.l(J.intValue(), B.intValue());
            g.g(this.M.f82808z).r(new n4(this, J));
            g.g(this.M.f82804v).r(new o4(this, B));
            return;
        }
        this.M.f82798p.setVisibility(0);
        this.M.f82808z.setVisibility(8);
        this.M.f82804v.setVisibility(8);
        this.M.f82798p.setText(I2(u10.longValue()));
    }

    /* access modifiers changed from: private */
    public void y3(String str) {
        TextView textView;
        p4 p4Var;
        if (xd.b.i(str)) {
            this.M.f82794l.setVisibility(8);
            return;
        }
        this.M.f82794l.setVisibility(0);
        if (this.Q.p4()) {
            this.M.f82794l.setText(this.Q.n0(this, getString(R.string.client_connected_to, new Object[]{str})));
            textView = this.M.f82794l;
            p4Var = new p4(this);
        } else {
            this.M.f82794l.setText(getString(R.string.client_connected_to, new Object[]{str}));
            textView = this.M.f82794l;
            p4Var = null;
        }
        textView.setOnClickListener(p4Var);
    }

    private void z3(boolean z10) {
        ImageView imageView;
        int i10;
        if (this.P.o().isMasterDevice() || this.P.N()) {
            if (z10) {
                imageView = this.M.B;
                i10 = R.drawable.svg_wifi_off_grey_24;
            } else {
                imageView = this.M.B;
                i10 = R.drawable.svg_warning_fail;
            }
            imageView.setImageResource(i10);
        } else {
            this.M.B.setVisibility(8);
        }
        j3(R.string.deco_device_status_no_internet, nk.b.e(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D2 */
    public j2 t1(@Nullable Bundle bundle) {
        j2 c10 = j2.c(getLayoutInflater());
        this.M = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.P = (q3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q3.class);
        this.Q = (f1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f1.class);
        R2();
        T2();
        n3();
        p3();
    }
}
