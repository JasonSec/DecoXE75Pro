package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.h;
import com.github.mikephil.charting.formatter.l;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.design.chart.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TrafficInfoBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.d;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.d3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.d1;

public class HomeModeActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public d3 Q;
    private y S;
    private sb.c V1;
    private com.tplink.tpm5.component.more.camerasecurity.adapter.e W;
    private CameraClientBean X;
    private int Y = 2;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f61596b1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f61597i1;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f61598v1 = false;

    /* renamed from: x1  reason: collision with root package name */
    private com.tplink.apps.design.chart.c f61599x1 = null;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public String f61600y1 = "";

    class a extends h {
        a() {
        }

        public String h(float f10) {
            return f10 < 23.0f ? jk.a.z((int) ((((double) f10) - 0.5d) * 60.0d)) : "";
        }
    }

    class b implements com.github.mikephil.charting.listener.c {
        b() {
        }

        public void a(Entry entry, com.github.mikephil.charting.highlight.d dVar) {
            TPBarChartFlowUploadedMarkerView tPBarChartFlowUploadedMarkerView = new TPBarChartFlowUploadedMarkerView(HomeModeActivity.this);
            tPBarChartFlowUploadedMarkerView.setChartView(HomeModeActivity.this.Q.f81205m);
            HomeModeActivity.this.Q.f81205m.setMarker(tPBarChartFlowUploadedMarkerView);
            HomeModeActivity.this.Q.f81208p.setVisibility(4);
            sk.c.k().u(a.b.f59315t0, a.C0470a.f59238w3);
            float d10 = entry.d();
            HomeModeActivity homeModeActivity = HomeModeActivity.this;
            String unused = homeModeActivity.f61600y1 = homeModeActivity.X2((int) entry.o(), d10);
            HomeModeActivity.this.Q.getRoot().announceForAccessibility(HomeModeActivity.this.f61600y1);
        }

        public void b() {
            HomeModeActivity.this.Q.f81208p.setVisibility(0);
            HomeModeActivity.this.Q.getRoot().announceForAccessibility(HomeModeActivity.this.f61600y1);
        }
    }

    class c extends l {
        c() {
        }

        public String h(float f10) {
            return "";
        }
    }

    class d extends h {
        d() {
        }

        public String h(float f10) {
            double d10 = (double) f10;
            return HomeModeActivity.this.getString(FlowUnitUtils.g(d10), new Object[]{FlowUnitUtils.r(d10)});
        }
    }

    class e implements c.b {
        e() {
        }

        @NonNull
        public String a(int i10) {
            if (((com.github.mikephil.charting.data.a) HomeModeActivity.this.Q.f81205m.getData()).m() <= 0) {
                return "";
            }
            List N1 = ((com.github.mikephil.charting.data.b) ((com.github.mikephil.charting.data.a) HomeModeActivity.this.Q.f81205m.getData()).k(0)).N1();
            if (N1.size() <= i10) {
                return "";
            }
            BarEntry barEntry = (BarEntry) N1.get(i10);
            float d10 = barEntry.d();
            return HomeModeActivity.this.X2((int) barEntry.o(), d10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(DialogInterface dialogInterface, int i10) {
        this.f61596b1 = false;
        y yVar = this.S;
        yVar.I0(!yVar.Y());
        this.Q.f81198f.getActionLoading().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C3(ClientSpeedBean clientSpeedBean) {
        return g.s(getString(R.string.client_list_connection_download_speed_label, new Object[]{FlowUnitUtils.k(this, clientSpeedBean.getDownSpeed())}), getString(R.string.client_list_connection_upload_speed_label, new Object[]{FlowUnitUtils.k(this, clientSpeedBean.getUpSpeed())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(ClientSpeedBean clientSpeedBean) {
        if (clientSpeedBean != null) {
            SpannableString Y2 = Y2(clientSpeedBean.getDownSpeed());
            SpannableString Y22 = Y2(clientSpeedBean.getUpSpeed());
            this.Q.f81203k.setText(Y2);
            this.Q.f81209q.setText(Y22);
            g.g(this.Q.f81210r).r(new m3(this, clientSpeedBean));
            return;
        }
        this.Q.f81203k.setText(R.string.common_speed_no_info);
        this.Q.f81209q.setText(R.string.common_speed_no_info);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 E3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(Integer num) {
        if (num != null) {
            this.Q.f81198f.getActionLoading().setVisibility(8);
            this.Q.f81214v.getActionLoading().setVisibility(8);
            this.Q.f81214v.getEndIcon().setVisibility(0);
            if (num.intValue() != 0) {
                TPSnackBar.p(this.Q.getRoot(), getString(R.string.advanced_setting_failed), new l3());
            } else if (this.f61596b1) {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G3() {
        return jk.a.m(this, System.currentTimeMillis() - 86400000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3(boolean z10) {
        return jk.a.m(this, System.currentTimeMillis() - ((long) (z10 ? 0 : 172800000)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I3() {
        return jk.a.m(this, System.currentTimeMillis() - 86400000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3() {
        this.f61599x1.G0();
    }

    private void K3() {
        YAxis axisLeft = this.Q.f81205m.getAxisLeft();
        axisLeft.r0(3, true);
        axisLeft.u0(new d());
    }

    private void L3() {
        String name = HomeModeAddFragment.class.getName();
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(name);
        if (s02 == null || !s02.isAdded()) {
            u10.k(new HomeModeAddFragment(), name);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    private void M3() {
        new x2.b(this).m(this.f61598v1 ? R.string.camera_security_block_for_today_tip_24 : R.string.camera_security_block_for_today_tip_12).B(R.string.camera_security_block_for_today, new t3(this)).r(R.string.common_cancel, new u3()).O();
    }

    private void N3() {
        if (this.X != null) {
            new x2.b(this).K(this.Z ? getString(R.string.camera_security_home_mode_remove_all_title) : null).n(this.Z ? getString(R.string.camera_security_home_mode_remove_all_message) : getString(R.string.camera_security_home_mode_remove, new Object[]{this.X.getName()})).C(getString(R.string.common_remove), new y3(this)).s(getString(R.string.common_cancel), new z3()).O();
        }
    }

    /* access modifiers changed from: private */
    public void O3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "showRemovePopupMenu", new Object[]{view})) && this.X != null) {
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, Collections.singletonList(new TPSimplePopupMenuItem((int) R.string.common_remove, 0)))).o(new v2(this)).l(d0.f9815c).s();
        }
    }

    private void P3() {
        new x2.b(this).m(this.f61598v1 ? R.string.camera_security_unblock_for_today_tip_24 : R.string.camera_security_unblock_for_today_tip_12).B(R.string.unblock, new j3(this)).r(R.string.common_cancel, new k3()).O();
    }

    private void Q3() {
        this.S.L().j(this, new v3(this));
        this.S.H().j(this, new w3(this));
        this.S.I().j(this, new x3(this));
    }

    private void R3(ig.a aVar) {
        int i10;
        TextView textView;
        TrafficInfoBean b32;
        if (aVar != null) {
            this.X = this.S.O(aVar.e());
            this.Q.f81214v.getStartIcon().setImageResource(a3(aVar));
            this.Q.f81214v.getTitle().setText(aVar.f());
            int i11 = 0;
            this.Q.f81214v.getContent().setVisibility(0);
            if (aVar.h()) {
                textView = this.Q.f81214v.getContent();
                i10 = this.f61597i1 ? R.string.deco_device_status_no_internet : R.string.common_online;
            } else {
                textView = this.Q.f81214v.getContent();
                i10 = R.string.common_offline;
            }
            textView.setText(i10);
            this.Q.f81214v.getContent().setPadding(5, 0, 0, 0);
            this.Q.f81214v.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this, 5.0f));
            this.Q.f81214v.getContent().setCompoundDrawablesWithIntrinsicBounds((!aVar.h() || this.f61597i1) ? R.drawable.shape_circle_deep_grey : R.drawable.shape_circle_network_normal, 0, 0, 0);
            Group group = this.Q.F;
            if (!aVar.h() || aVar.a() != null || this.f61597i1) {
                i11 = 8;
            }
            group.setVisibility(i11);
            CameraClientBean cameraClientBean = this.X;
            if (cameraClientBean != null && (b32 = b3(cameraClientBean.getTrafficInfo(), String.valueOf(this.Y))) != null && b32.getUploadTrafficSlot() != null) {
                W3(b32.getUploadTrafficSlot());
                this.Q.f81208p.setText(Z2(b32.getUploadTotalUsage()));
            }
        }
    }

    private void S3(boolean z10) {
        com.tplink.design.util.accessibility.d dVar;
        gm.a aVar;
        TrafficInfoBean b32;
        TrafficInfoBean b33;
        int i10 = this.Y;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                this.Y = z10 ? 2 : 0;
                int i12 = 8;
                this.Q.A.setVisibility(z10 ? 0 : 8);
                ImageButton imageButton = this.Q.B;
                if (!z10) {
                    i12 = 0;
                }
                imageButton.setVisibility(i12);
                CameraClientBean cameraClientBean = this.X;
                if (!(cameraClientBean == null || cameraClientBean.getTrafficInfo() == null || this.X.getTrafficInfo().size() <= 2)) {
                    TrafficInfoBean b34 = b3(this.X.getTrafficInfo(), z10 ? "2" : "0");
                    if (!(b34 == null || b34.getUploadTrafficSlot() == null)) {
                        W3(b34.getUploadTrafficSlot());
                        this.Q.f81208p.setText(Z2(b34.getUploadTotalUsage()));
                    }
                }
                TextView textView = this.Q.f81200h;
                long currentTimeMillis = System.currentTimeMillis();
                if (!z10) {
                    i11 = 172800000;
                }
                textView.setText(jk.a.e(this, currentTimeMillis - ((long) i11)));
                g.g(this.Q.f81200h).r(new f3(this, z10));
            } else if (i10 == 2) {
                this.Y = 1;
                this.Q.A.setVisibility(0);
                this.Q.B.setVisibility(0);
                CameraClientBean cameraClientBean2 = this.X;
                if (!(cameraClientBean2 == null || cameraClientBean2.getTrafficInfo() == null || this.X.getTrafficInfo().size() <= 2 || (b33 = b3(this.X.getTrafficInfo(), TerminalMeta.ANDROID)) == null || b33.getUploadTrafficSlot() == null)) {
                    W3(b33.getUploadTrafficSlot());
                    this.Q.f81208p.setText(Z2(b33.getUploadTotalUsage()));
                }
                this.Q.f81200h.setText(jk.a.e(this, System.currentTimeMillis() - 86400000));
                dVar = g.g(this.Q.f81200h);
                aVar = new q3(this);
            }
            T3();
        }
        this.Y = 1;
        this.Q.B.setVisibility(0);
        this.Q.A.setVisibility(0);
        CameraClientBean cameraClientBean3 = this.X;
        if (!(cameraClientBean3 == null || cameraClientBean3.getTrafficInfo() == null || this.X.getTrafficInfo().size() <= 2 || (b32 = b3(this.X.getTrafficInfo(), TerminalMeta.ANDROID)) == null || b32.getUploadTrafficSlot() == null)) {
            W3(b32.getUploadTrafficSlot());
            this.Q.f81208p.setText(Z2(b32.getUploadTotalUsage()));
        }
        this.Q.f81200h.setText(jk.a.e(this, System.currentTimeMillis() - 86400000));
        dVar = g.g(this.Q.f81200h);
        aVar = new u2(this);
        dVar.r(aVar);
        T3();
    }

    private void T3() {
        View view;
        d3 d3Var;
        if (this.Q.B.getVisibility() == 0) {
            d3 d3Var2 = this.Q;
            d3Var2.f81211s.setAccessibilityTraversalAfter(d3Var2.B.getId());
            d3Var = this.Q;
            view = d3Var.B;
        } else {
            d3Var = this.Q;
            view = d3Var.f81211s;
        }
        view.setAccessibilityTraversalAfter(d3Var.f81200h.getId());
        d3 d3Var3 = this.Q;
        d3Var3.f81200h.setAccessibilityTraversalAfter(d3Var3.A.getId());
    }

    private void U3() {
        int i10;
        GridLayout gridLayout;
        if (g.E(this)) {
            gridLayout = this.Q.f81210r;
            i10 = 1;
        } else {
            gridLayout = this.Q.f81210r;
            i10 = 2;
        }
        gridLayout.setColumnCount(i10);
    }

    /* access modifiers changed from: private */
    public void V3(k<CameraSecurityBean> kVar) {
        int i10;
        TextView textView;
        if (kVar != null && kVar.c() != null && kVar.c().getHomeMode() != null && kVar.c().getHomeMode().getCameraList() != null) {
            this.S.y();
            HomeModeBean homeMode = kVar.c().getHomeMode();
            if (Objects.equals(homeMode.getStatus(), "blocked")) {
                this.Q.f81217y.setText(homeMode.getCameraList().size() > 1 ? getString(R.string.camera_security_home_mode_status_unavailable, new Object[]{Integer.valueOf(homeMode.getCameraList().size())}) : getString(R.string.camera_security_home_mode_status_unavailable_single));
                this.Q.f81215w.setAccessInternetEnable(false);
                this.f61597i1 = true;
            } else {
                if (homeMode.isTimeBlockOff()) {
                    this.Q.f81217y.setText(R.string.camera_security_home_mode_status_off);
                } else {
                    this.Q.f81217y.setText(homeMode.getCameraList().size() > 1 ? getString(R.string.camera_security_home_mode_status_available, new Object[]{Integer.valueOf(homeMode.getCameraList().size())}) : getString(R.string.camera_security_home_mode_status_available_single));
                }
                this.Q.f81215w.setAccessInternetEnable(true);
                this.f61597i1 = false;
            }
            if (homeMode.getCameraList() != null && !homeMode.getCameraList().isEmpty()) {
                this.Q.G.getTitle().setText(getString(R.string.camera_security_home_mode_added_cameras, new Object[]{Integer.valueOf(homeMode.getCameraList().size())}));
                List<ig.a> M = this.S.M(homeMode.getCameraList());
                if (homeMode.getCameraList().size() > 1) {
                    this.Q.f81194b.setVisibility(0);
                    this.W.p(M);
                    this.Z = false;
                } else {
                    this.Q.f81194b.setVisibility(8);
                    this.W.p(M);
                    this.Z = true;
                }
                if (M != null && !M.isEmpty()) {
                    ig.a h10 = this.W.h() != null ? this.W.h() : M.get(0);
                    this.S.A0(h10.e());
                    R3(h10);
                }
            }
            if (homeMode.getTimingBlock() == null || homeMode.getTimingBlock().getEnable() == null || !homeMode.getTimingBlock().getEnable().booleanValue()) {
                this.Q.E.setContentText((int) R.string.common_off);
            } else {
                this.Q.E.setContentText(Objects.equals(homeMode.getTimingBlock().getMode(), "daily") ? R.string.smart_device_schedule_repeat_everyday : R.string.family_care_time_mode_workday);
            }
            if (homeMode.getAutoBlock() == null || homeMode.getAutoBlock().getTriggerClientList() == null || homeMode.getAutoBlock().getTriggerClientList().size() <= 0) {
                this.Q.f81199g.setContentText((int) R.string.common_off);
            } else {
                this.Q.f81199g.setContentText(homeMode.getAutoBlock().getTriggerClientList().size() > 1 ? getString(R.string.camera_security_mobile_phone_added_multi, new Object[]{Integer.valueOf(homeMode.getAutoBlock().getTriggerClientList().size())}) : getString(R.string.camera_security_mobile_phone_added_single));
            }
            if (homeMode.isInternetBlocked() != null) {
                this.Q.f81198f.setTitleText(homeMode.isInternetBlocked().booleanValue() ? R.string.unblock : R.string.camera_security_block_for_today);
                if (this.f61598v1) {
                    textView = this.Q.f81197e;
                    i10 = homeMode.isInternetBlocked().booleanValue() ? R.string.camera_security_unblock_description_24 : R.string.camera_security_block_for_today_description_24;
                } else {
                    textView = this.Q.f81197e;
                    i10 = homeMode.isInternetBlocked().booleanValue() ? R.string.camera_security_unblock_description_12 : R.string.camera_security_block_for_today_description_12;
                }
                textView.setText(i10);
            }
        }
    }

    private void W3(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < 24) {
            int i11 = i10 + 1;
            arrayList.add(new BarEntry((float) i11, (float) list.get(i10).intValue()));
            i10 = i11;
        }
        com.github.mikephil.charting.data.b bVar = new com.github.mikephil.charting.data.b(arrayList, "hello");
        bVar.w1(ContextCompat.getColor(this, R.color.tpds_color_secondary_variant));
        bVar.a2(0);
        bVar.b(true);
        bVar.W(true);
        bVar.N0(new c());
        this.Q.f81205m.setData(new com.github.mikephil.charting.data.a(bVar));
        this.Q.f81205m.invalidate();
        d3();
        if (this.f61599x1 != null) {
            this.Q.f81205m.post(new s3(this));
        }
    }

    /* access modifiers changed from: private */
    public String X2(int i10, float f10) {
        StringBuilder sb2;
        int i11 = i10;
        float f11 = f10;
        if (i11 == 1) {
            return g.s(getString(R.string.camera_security_time_to_time, new Object[]{getString(R.string.camera_security_clock, new Object[]{12}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am), getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i10)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am)}), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
        } else if (i11 < 12) {
            return g.s(getString(R.string.camera_security_time_to_time, new Object[]{getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 1)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am), getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i10)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am)}), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
        } else if (i11 == 12) {
            return g.s(getString(R.string.camera_security_time_to_time, new Object[]{getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 1)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am), getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i10)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_pm)}), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
        } else if (i11 == 24) {
            return g.s(getString(R.string.camera_security_time_to_time, new Object[]{getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 13)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_pm), getString(R.string.camera_security_clock, new Object[]{12}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_am)}), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
        } else {
            Object[] objArr = new Object[2];
            if (i11 == 13) {
                sb2.append(getString(R.string.camera_security_clock, new Object[]{12}));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(getString(R.string.common_unit_pm));
                objArr[0] = sb2.toString();
                objArr[1] = getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 12)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_pm);
                return g.s(getString(R.string.camera_security_time_to_time, objArr), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
            }
            sb2 = new StringBuilder();
            sb2.append(getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 13)}));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getString(R.string.common_unit_pm));
            objArr[0] = sb2.toString();
            objArr[1] = getString(R.string.camera_security_clock, new Object[]{Integer.valueOf(i11 - 12)}) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_unit_pm);
            return g.s(getString(R.string.camera_security_time_to_time, objArr), g.t(new String[]{getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) f11))}, Boolean.TRUE));
        }
    }

    private SpannableString Y2(int i10) {
        return com.tplink.tpm5.util.spannable.d.H().k(this, FlowUnitUtils.o(i10), FlowUnitUtils.r((double) i10), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 24.0f));
    }

    private SpannableString Z2(int i10) {
        g.g(this.Q.f81211s).r(new w2(this, i10));
        double d10 = (double) i10;
        return com.tplink.tpm5.util.spannable.d.H().k(this, FlowUnitUtils.g(d10), FlowUnitUtils.r(d10), "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 24.0f));
    }

    private int a3(ig.a aVar) {
        if (aVar.a() != null) {
            IotClientBean iotClientBean = new IotClientBean();
            iotClientBean.setCategory(x.v(aVar.a()));
            iotClientBean.setSubcategory(aVar.g());
            return aVar.h() ? com.tplink.tpm5.util.extensions.b.z(iotClientBean) : com.tplink.tpm5.util.extensions.b.B(iotClientBean);
        }
        boolean h10 = aVar.h();
        String c10 = aVar.c();
        return h10 ? com.tplink.tpm5.util.extensions.b.q(c10) : com.tplink.tpm5.util.extensions.b.r(c10);
    }

    private TrafficInfoBean b3(List<TrafficInfoBean> list, String str) {
        TrafficInfoBean trafficInfoBean = new TrafficInfoBean();
        trafficInfoBean.setUploadTotalUsage(0);
        trafficInfoBean.setUploadTrafficSlot(new ArrayList(Collections.nCopies(24, 0)));
        if (list == null) {
            return trafficInfoBean;
        }
        for (TrafficInfoBean next : list) {
            if (next != null && next.getDate() != null && Objects.equals(str, next.getDate())) {
                return next;
            }
        }
        return trafficInfoBean;
    }

    private void c3() {
        g.g(this.Q.f81218z).t();
        d3 d3Var = this.Q;
        g.x(d3Var.I, d3Var.f81218z);
        g.g(this.Q.C).t();
        g.g(this.Q.f81214v).g().h(new n3(this)).r(new o3(this));
        g.g(this.Q.A).r(new p3(this));
        g.g(this.Q.B).r(new r3(this));
        this.Q.f81210r.setFocusable(true);
        this.Q.f81210r.setFocusableInTouchMode(true);
    }

    private void d3() {
        BarChart barChart = this.Q.f81205m;
        com.tplink.apps.design.chart.c cVar = new com.tplink.apps.design.chart.c(barChart, (com.tplink.apps.design.chart.a) barChart.getRenderer(), new e());
        ViewCompat.B1(this.Q.f81205m, cVar);
        this.f61599x1 = cVar;
    }

    private void e3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(Collections.nCopies(24, 0));
        int i10 = 0;
        while (i10 < 24) {
            int i11 = i10 + 1;
            arrayList.add(new BarEntry((float) i11, (float) ((Integer) arrayList2.get(i10)).intValue()));
            i10 = i11;
        }
        this.Q.f81205m.getLegend().g(false);
        this.Q.f81205m.setTouchEnabled(true);
        this.Q.f81205m.setDragEnabled(true);
        this.Q.f81205m.setScaleEnabled(false);
        this.Q.f81205m.getDescription().g(false);
        this.Q.f81205m.setExtraTopOffset(20.0f);
        this.Q.f81205m.setExtraBottomOffset(20.0f);
        this.Q.f81205m.setExtraLeftOffset(50.0f);
        this.Q.f81205m.setExtraRightOffset(20.0f);
        YAxis axisLeft = this.Q.f81205m.getAxisLeft();
        axisLeft.P0(0.1f);
        axisLeft.h0(true);
        axisLeft.j0(true);
        axisLeft.e0(0.0f);
        axisLeft.g0(false);
        axisLeft.r0(3, true);
        axisLeft.h(ContextCompat.getColor(this, C1(16842906)));
        axisLeft.Y(getResources().getColor(R.color.parent_control_bar_chart_line));
        com.tplink.tpm5.widget.chart.b.a(this, axisLeft, d.s.Widget_Mesh_BarChart_Axis);
        K3();
        YAxis axisRight = this.Q.f81205m.getAxisRight();
        axisRight.h0(false);
        axisRight.e0(0.0f);
        axisRight.g(false);
        XAxis xAxis = this.Q.f81205m.getXAxis();
        xAxis.A0(XAxis.XAxisPosition.BOTTOM);
        xAxis.r0(5, true);
        xAxis.a0(1.0f);
        xAxis.h(ContextCompat.getColor(this, C1(16842906)));
        xAxis.n0(getResources().getColor(R.color.parent_control_bar_chart_line));
        xAxis.Y(getResources().getColor(R.color.parent_control_bar_chart_line));
        xAxis.r(com.tplink.tpm5.widget.chart.c.e(4.0f), com.tplink.tpm5.widget.chart.c.e(4.0f), 0.0f);
        com.tplink.tpm5.widget.chart.b.a(this, xAxis, d.s.Widget_Mesh_BarChart_Axis);
        xAxis.u0(new a());
        BarChart barChart = this.Q.f81205m;
        com.tplink.tpm5.widget.chart.d dVar = new com.tplink.tpm5.widget.chart.d(barChart, barChart.getAnimator(), this.Q.f81205m.getViewPortHandler());
        dVar.r(com.tplink.tpm5.widget.chart.c.e(8.0f));
        this.Q.f81205m.setRenderer(dVar);
        this.Q.f81205m.setOnChartValueSelectedListener(new b());
        W3(arrayList2);
    }

    private void f3() {
        View.OnClickListener onClickListener;
        View view;
        this.f61598v1 = PlatformUtils.h(this);
        this.Q.f81195c.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                HomeModeActivity.this.Q.f81216x.setAlpha(abs);
                HomeModeActivity.this.Q.H.setAlpha(abs);
            }
        });
        this.Q.E.setOnClickListener(new x2(this));
        this.Q.f81199g.setOnClickListener(new z2(this));
        this.Q.G.setActionListener(new a3(this));
        this.W = new com.tplink.tpm5.component.more.camerasecurity.adapter.e(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.Q.f81194b.setLayoutManager(linearLayoutManager);
        this.Q.f81194b.setAdapter(this.W);
        this.W.o(new b3(this));
        if (g.q(this)) {
            view = this.Q.f81214v;
            onClickListener = new c3(this);
        } else {
            view = this.Q.f81214v.getEndIcon();
            onClickListener = new d3(this);
        }
        view.setOnClickListener(onClickListener);
        this.Q.f81200h.setText(jk.a.e(this, System.currentTimeMillis()));
        g.g(this.Q.f81200h).r(new e3(this));
        T3();
        this.Q.f81208p.setText(Z2(0));
        this.Q.A.setOnClickListener(new g3(this));
        this.Q.B.setOnClickListener(new h3(this));
        this.Q.f81198f.setOnClickListener(new i3(this));
        this.Q.f81215w.setMeshDevice(this.S.Q());
        this.Q.f81213u.setOnTouchListener(new y2(this));
        e3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3(int i10) {
        return g.s(getString(R.string.camera_security_home_mode_upload_traffic), FlowUnitUtils.a(this, Double.valueOf((double) i10)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return getString(R.string.camera_security_remove_camera);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i3() {
        return g.s(this.Q.f81214v.getTitle().getText().toString(), this.Q.f81214v.getContent().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j3() {
        return getString(R.string.mp_gc_traffic_usage_previous_day);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k3() {
        return getString(R.string.mp_gc_traffic_usage_next_day);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$10", new Object[]{view}))) {
            S3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$11", new Object[]{view}))) {
            S3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$12", new Object[]{view}))) {
            if (this.S.Y()) {
                P3();
            } else {
                M3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean o3(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && !(view instanceof com.tplink.tpm5.widget.chart.BarChart)) {
            this.Q.f81205m.setMarker((com.github.mikephil.charting.components.d) null);
            this.Q.f81205m.E((com.github.mikephil.charting.highlight.d) null);
            this.Q.f81208p.setVisibility(0);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$4", new Object[]{view}))) {
            K1(BlockScheduleActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$5", new Object[]{view}))) {
            K1(BlockWhenConnectedActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$6", new Object[]{view}))) {
            L3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$7", new Object[]{view}))) {
            ig.a aVar = (ig.a) view.getTag();
            if (aVar.a() == null) {
                this.S.A0(aVar.e());
            }
            R3(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/more/camerasecurity/view/HomeModeActivity", "lambda$initView$8", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u3() {
        return jk.a.m(this, System.currentTimeMillis());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(DialogInterface dialogInterface, int i10) {
        this.f61596b1 = false;
        y yVar = this.S;
        yVar.I0(!yVar.Y());
        this.Q.f81198f.getActionLoading().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(DialogInterface dialogInterface, int i10) {
        this.f61596b1 = this.Z;
        this.S.B0(this.X.getMac());
        this.Q.f81214v.getActionLoading().setVisibility(0);
        this.Q.f81214v.getEndIcon().setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(AdapterView adapterView, View view, int i10, long j10) {
        if (i10 == 0) {
            N3();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        f3();
        Q3();
        c3();
        U3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_help, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_help) {
            CameraSecurityHelpFragment.x3(1).show(B0(), CameraSecurityHelpFragment.class.getName());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        d3 c10 = d3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
