package com.tplink.tpm5.component.network.qos.view;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.adpater.ClientInfoAdapter;
import com.tplink.tpm5.component.network.qos.adpater.d0;
import com.tplink.tpm5.component.network.qos.adpater.v;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumBandwidthMode;
import com.tplink.tpm5.component.network.qos.viewmodel.o;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.k5;
import gm.l;
import io.reactivex.disposables.b;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class QosAviraActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public k5 Q;
    private MenuItem S;
    /* access modifiers changed from: private */
    public boolean W = false;
    private ViewTreeObserver.OnGlobalLayoutListener X;
    private ClientInfoAdapter Y;
    private o Z;

    /* renamed from: b1  reason: collision with root package name */
    private b f74390b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private b f74391i1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private c f74392v1;

    class a extends AppBarLayout.Behavior.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f74394a;

        a(boolean z10) {
            this.f74394a = z10;
        }

        public boolean a(@NonNull AppBarLayout appBarLayout) {
            return this.f74394a;
        }
    }

    private void B3() {
        this.Q.f83113h.setOnClickListener(new c2(this));
        this.Q.f83121o.setOnClickListener(new d2(this));
        this.Q.f83123q.setOnClickListener(new e2(this));
    }

    private void C3() {
        QosBandwidthFragment.Q4(this, B0(), true);
    }

    private void D3() {
        new QosAviraModeFragment().show(B0(), QosAviraModeFragment.class.getSimpleName());
    }

    private void E3() {
        new TPModalBottomSheet.Builder().m(R.drawable.mp_svg_nav_cross).o(R.color.tpds_color_on_surface).j(R.string.talkback_close).h(false).f(R.layout.sheet_qos_avira_help).L(B0(), "QosHelpSheet");
    }

    private void F3() {
        QosNetworkServiceFragment.R3(this.Z.t(), false, true).show(B0(), QosNetworkServiceFragment.class.getSimpleName());
    }

    private void G3() {
        QosNetworkServiceFragment.R3(this.Z.t(), false, true).show(B0(), QosNetworkServiceFragment.class.getSimpleName());
    }

    private void H3() {
        this.Z.n().j(this, new o1(this));
        this.Z.x().j(this, new p1(this));
        this.Z.v().j(this, new q1(this));
        this.Z.o().j(this, new r1(this));
    }

    /* access modifiers changed from: private */
    public void I3(k<BandWidthBean> kVar) {
        BandWidthBean c10 = kVar != null ? kVar.c() : null;
        if (c10 == null) {
            return;
        }
        if (c10.isEnable()) {
            c3(true);
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            if (!this.W) {
                this.Q.f83111f.setExpanded(true);
            }
            this.Q.f83129w.setVisibility(0);
            this.Q.S.setVisibility(8);
            if (this.Z.A()) {
                this.Q.C.getRoot().setVisibility(0);
                this.Q.B.getRoot().setVisibility(8);
            }
            O3(this.Z.s());
            P3(c10);
            N3(c10);
            Q3(c10);
            return;
        }
        MenuItem menuItem2 = this.S;
        if (menuItem2 != null) {
            menuItem2.setVisible(false);
        }
        this.Q.S.setVisibility(0);
        this.Q.f83129w.setVisibility(8);
        if (this.Z.A()) {
            this.Q.C.getRoot().setVisibility(8);
            this.Q.B.getRoot().setVisibility(0);
        }
        if (this.W) {
            this.Q.f83111f.setExpanded(false);
        }
        c3(false);
    }

    private void J3() {
        LinesFlexBoxLayoutManager U2 = U2();
        this.Q.f83124r.setLayoutManager(U2);
        this.Q.f83124r.setAdapter(this.Y);
        U2.c0(new l1(this));
        this.Q.f83124r.suppressLayout(true);
        int size = this.Z.s().size();
        List<ClientBean> s10 = this.Z.s();
        if (size == 1) {
            this.Q.f83125s.setText(R.string.qos_client_count);
            g.g(this.Q.f83121o).r(new m1(this, size, s10));
            return;
        }
        this.Q.f83125s.setText(getString(R.string.qos_clients_count, new Object[]{Integer.valueOf(size)}));
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < s10.size(); i10++) {
            sb2.append(s10.get(i10).getName());
            if (i10 < s10.size() - 1) {
                sb2.append(", ");
            }
        }
        g.g(this.Q.f83121o).r(new n1(this, size, sb2));
    }

    private void K3() {
        int i10;
        GridLayout gridLayout;
        if (g.E(this)) {
            gridLayout = this.Q.f83130x;
            i10 = 1;
        } else {
            gridLayout = this.Q.f83130x;
            i10 = 2;
        }
        gridLayout.setColumnCount(i10);
    }

    /* access modifiers changed from: private */
    public void L3() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setIcon(this.W ? R.drawable.mp_svg_nav_help_surface : R.drawable.mp_svg_nav_help);
        }
    }

    private void M3(TextView textView, boolean z10, int i10) {
        textView.setVisibility(z10 ? 0 : 4);
        if (this.X == null) {
            this.X = new t1(this, textView, i10);
        }
        textView.getViewTreeObserver().addOnGlobalLayoutListener(this.X);
    }

    private void N3(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            int size = this.Z.q().size();
            List<ClientBean> q10 = this.Z.q();
            if (!bandWidthBean.isSupportServicePriority() || bandWidthBean.getNetworkServices() == null || bandWidthBean.getNetworkServices().isEmpty()) {
                k5 k5Var = this.Q;
                if (size > 0) {
                    k5Var.A.setImageResource(R.drawable.svg_qos_rocket);
                    this.Q.f83106b.setVisibility(0);
                    if (size == 1) {
                        this.Q.f83110e.setText(getString(R.string.qos_accelerating_scene_client));
                        this.Q.f83109d.setText(getString(R.string.qos_accelerated_client));
                        g.g(this.Q.f83106b).r(new v1(this, size, q10));
                    } else {
                        this.Q.f83110e.setText(getString(R.string.qos_accelerating_scene_clients, new Object[]{Integer.valueOf(size)}));
                        this.Q.f83109d.setText(getString(R.string.qos_accelerated_clients, new Object[]{Integer.valueOf(size)}));
                        StringBuilder sb2 = new StringBuilder();
                        for (int i10 = 0; i10 < q10.size(); i10++) {
                            sb2.append(q10.get(i10).getName());
                            if (i10 < q10.size() - 1) {
                                sb2.append(", ");
                            }
                        }
                        g.g(this.Q.f83106b).r(new w1(this, size, sb2));
                    }
                    LinesFlexBoxLayoutManager U2 = U2();
                    this.Q.f83108c.setLayoutManager(U2);
                    this.Q.f83108c.setAdapter(new v(this.Z.q(), true));
                    U2.c0(new x1(this));
                    return;
                }
                k5Var.f83110e.setText(R.string.qos_avira_no_clients_accelerated);
                this.Q.f83106b.setVisibility(8);
                this.Q.A.setImageResource(R.drawable.svg_qos_evening);
                return;
            }
            this.Q.f83110e.setText(R.string.qos_avira_network_service_accelerating);
            this.Q.A.setImageResource(R.drawable.svg_qos_rocket);
            this.Q.f83106b.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: Q2 */
    public void c3(boolean z10) {
        this.Q.Y.setNestedScrollingEnabled(z10);
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) this.Q.f83111f.getLayoutParams();
        if (eVar.f() == null) {
            this.Q.Y.postDelayed(new s1(this, z10), 500);
        } else {
            ((AppBarLayout.Behavior) eVar.f()).L0(new a(z10));
        }
    }

    private void Q3(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            if (!bandWidthBean.isSupportServicePriority()) {
                this.Q.J.setVisibility(8);
                this.Q.F.setVisibility(8);
            } else if (bandWidthBean.getNetworkServices() == null || bandWidthBean.getNetworkServices().isEmpty()) {
                this.Q.J.setVisibility(0);
                this.Q.F.setVisibility(8);
            } else {
                this.Q.J.setVisibility(8);
                this.Q.F.setVisibility(0);
                this.Q.L.setText(getString(R.string.qos_avira_network_services_count, new Object[]{Integer.valueOf(bandWidthBean.getNetworkServices().size())}));
                this.Q.K.setAdapter(new d0(bandWidthBean.getNetworkServices()));
                LinesFlexBoxLayoutManager U2 = U2();
                U2.c0(new z1(this));
                this.Q.K.setLayoutManager(U2);
                this.Q.K.suppressLayout(true);
            }
        }
    }

    private void R2() {
        this.Z.u();
    }

    private LinesFlexBoxLayoutManager U2() {
        LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(this, 0, 1);
        linesFlexBoxLayoutManager.d0(1);
        return linesFlexBoxLayoutManager;
    }

    private void V2() {
        K1(QosClientAccelerationActivity.class);
    }

    private void W2() {
        BandWidthBean t10 = this.Z.t();
        if (t10 != null) {
            if (t10.isHasSetBandwidth()) {
                X2(true);
                return;
            } else if (t10.isSupportServicePriority()) {
                D3();
                return;
            }
        }
        C3();
    }

    private void X2(boolean z10) {
        if (this.Z.t() != null && this.Z.t().isHasSetBandwidth()) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            BandWidthBean t10 = this.Z.t();
            t10.setEnable(z10);
            t10.setBandwidthMode(EnumBandwidthMode.CUSTOM);
            this.Z.O(t10);
        }
    }

    private void Y2() {
        g.g(this.Q.f83123q).g().r(new j1(this));
        g.g(this.Q.f83121o).g().h(new u1(this));
        g.g(this.Q.J).g().r(new a2(this));
        g.g(this.Q.F).g().h(new b2(this));
        this.Q.f83117k.setClickable(false);
        this.Q.I.setClickable(false);
        K3();
    }

    private void Z2() {
        this.Q.f83111f.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                boolean unused = QosAviraActivity.this.W = abs != 0.0f;
                if (QosAviraActivity.this.W) {
                    QosAviraActivity.this.Q.Z.setTitleTextColor(ContextCompat.getColor(QosAviraActivity.this, R.color.tpds_white));
                    QosAviraActivity.this.Q.Z.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start_surface);
                } else {
                    QosAviraActivity.this.Q.Z.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
                    QosAviraActivity.this.Q.Z.setTitleTextColor(ContextCompat.getColor(QosAviraActivity.this, R.color.tpds_color_text_color_primary));
                }
                QosAviraActivity.this.L3();
                QosAviraActivity.this.Q.X.setAlpha(abs);
                QosAviraActivity.this.Q.P.setAlpha(abs);
            }
        });
    }

    private void a3() {
        this.Q.J.setOnClickListener(new h2(this));
        this.Q.F.setOnClickListener(new k1(this));
    }

    private void b3() {
        l2(R.string.qos_main_title);
        Z2();
        a3();
        this.Q.B.f81672b.setText(getString(R.string.manager_permission_note_tip));
        this.Q.f83118l.setOnClickListener(new f2(this));
        this.Q.Q.setOnClickListener(new g2(this));
        this.Y = new ClientInfoAdapter(this.Z.r(), false);
        J3();
        B3();
        this.Q.B.f81672b.setText(getString(R.string.manager_permission_note_tip));
        Y2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d3() {
        return g.s(getString(R.string.advanced_notify_enable), this.Q.f83120n.getText().toString(), this.Q.f83119m.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f3() {
        return g.s(getString(R.string.advanced_notify_enable), this.Q.E.getText().toString(), this.Q.D.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return getString(R.string.mp_qos_dpi_activate_to_edit);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$initServiceCard$5", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                G3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$initServiceCard$6", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                F3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                X2(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                W2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$setOnAddAndSetClickListener$12", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                K1(QosBandwidthSetActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$setOnAddAndSetClickListener$13", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                V2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.f74392v1 == null) {
            this.f74392v1 = new c();
        }
        if (!this.f74392v1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosAviraActivity", "lambda$setOnAddAndSetClickListener$14", new Object[]{view}))) {
            if (this.Z.A()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                V2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && !bool.booleanValue()) {
            TPSnackBar.p(this.Q.getRoot(), getString(R.string.common_failed), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool != null && !bool.booleanValue()) {
            TPSnackBar.p(this.Q.getRoot(), getString(R.string.common_failed), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(List list) {
        N3(this.Z.t());
        if (this.Q.f83129w.getVisibility() == 0) {
            O3(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(int i10, int i11) {
        TextView textView = this.Q.f83122p;
        boolean z10 = true;
        if (i10 <= 1) {
            z10 = false;
        }
        M3(textView, z10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String s3(int i10, List list) {
        return g.s(getString(R.string.mp_qos_dpi_accelerating_client, new Object[]{Integer.valueOf(i10)}), ((ClientBean) list.get(0)).getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t3(int i10, StringBuilder sb2) {
        return g.s(getString(R.string.mp_qos_dpi_accelerating_clients, new Object[]{Integer.valueOf(i10)}), sb2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(TextView textView, int i10) {
        textView.setPaddingRelative(i10, textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v3(int i10, List list) {
        return g.s(getString(R.string.mp_qos_dpi_accelerating_client, new Object[]{Integer.valueOf(i10)}), ((ClientBean) list.get(0)).getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w3(int i10, StringBuilder sb2) {
        return g.s(getString(R.string.mp_qos_dpi_accelerating_client, new Object[]{Integer.valueOf(i10)}), sb2.toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(int i10, int i11) {
        TextView textView = this.Q.M;
        boolean z10 = true;
        if (i10 <= 1) {
            z10 = false;
        }
        M3(textView, z10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y3(BandWidthBean bandWidthBean) {
        return g.s(getString(R.string.qos_bandwidth_total_bandwidth_title), getString(R.string.mp_qos_dpi_download_bandwidth_ada_tip, new Object[]{getString(R.string.common_complete_unit_mbps, new Object[]{S2(bandWidthBean)})}), getString(R.string.mp_qos_dpi_upload_bandwidth_ada_tip, new Object[]{getString(R.string.common_complete_unit_mbps, new Object[]{T2(bandWidthBean)})}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(int i10, int i11) {
        TextView textView = this.Q.M;
        boolean z10 = true;
        if (i10 <= 1) {
            z10 = false;
        }
        M3(textView, z10, i11);
    }

    public void A3(int i10, ClientBean clientBean) {
        com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        this.Z.M(i10, clientBean);
    }

    public void O3(List<ClientBean> list) {
        if (list.isEmpty()) {
            this.Q.f83123q.setVisibility(0);
            this.Q.f83121o.setVisibility(8);
        } else {
            this.Q.f83123q.setVisibility(8);
            this.Q.f83121o.setVisibility(0);
            this.Y.e(this.Z.r());
            J3();
        }
        int size = list.size();
        if (size == 1) {
            this.Q.f83125s.setText(R.string.qos_client_count);
            return;
        }
        this.Q.f83125s.setText(getString(R.string.qos_clients_count, new Object[]{Integer.valueOf(size)}));
    }

    public void P3(BandWidthBean bandWidthBean) {
        int g10 = (int) (AccessibilityManager.f58274a.g() * 22.0f);
        SpannableString l10 = com.tplink.tpm5.util.spannable.d.H().l(this, R.string.common_unit_mbps, T2(bandWidthBean), "sans-serif-medium", g10, nk.b.p(this));
        SpannableString l11 = com.tplink.tpm5.util.spannable.d.H().l(this, R.string.common_unit_mbps, S2(bandWidthBean), "sans-serif-medium", g10, nk.b.p(this));
        this.Q.f83115i1.setText(l10);
        this.Q.f83128v.setText(l11);
        g.g(this.Q.f83113h).g().r(new y1(this, bandWidthBean));
    }

    public String S2(BandWidthBean bandWidthBean) {
        if (bandWidthBean == null) {
            return "--";
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat.format((double) (((float) bandWidthBean.getDownstreamBandwidth()) / 1024.0f));
    }

    public String T2(BandWidthBean bandWidthBean) {
        if (bandWidthBean == null) {
            return "--";
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat.format((double) (((float) bandWidthBean.getUpstreamBandwidth()) / 1024.0f));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Z = (o) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(o.class);
        R2();
        b3();
        H3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_help, menu);
        MenuItem findItem = menu.findItem(R.id.menu_item_help);
        this.S = findItem;
        findItem.setIcon(R.drawable.mp_svg_nav_help_surface);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        b bVar = this.f74390b1;
        if (bVar != null) {
            bVar.dispose();
            this.f74390b1 = null;
        }
        b bVar2 = this.f74391i1;
        if (bVar2 != null) {
            bVar2.dispose();
            this.f74391i1 = null;
        }
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_item_help) {
            return super.onOptionsItemSelected(menuItem);
        }
        E3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        k5 c10 = k5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
