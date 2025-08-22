package com.tplink.tpm5.component.more.internetbackup.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.fixedwanport.view.AutoWanPortActivity;
import com.tplink.tpm5.component.more.internetbackup.adapter.c;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.util.spannable.d;
import gk.h3;
import gk.xj;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import nk.b;

public class InternetBackupActivity extends BaseActivity<h3> {

    /* renamed from: b1  reason: collision with root package name */
    private static final int f63244b1 = 1000;
    private xj Q;
    private k0 S;
    private c W;
    private InternetBackupBean X;
    private boolean Y = false;
    private sb.c Z;

    private void A3(boolean z10) {
        if (!this.Y) {
            ((h3) this.J).f82300o.setActionChecked(z10);
            int i10 = 0;
            ((h3) this.J).f82298m.setVisibility(z10 ? 8 : 0);
            ((h3) this.J).f82294i.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82293h.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82292g.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82303r.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82304s.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82287b.setVisibility(z10 ? 0 : 8);
            ((h3) this.J).f82289d.setVisibility(z10 ? 0 : 8);
            if (this.W.getItemCount() <= 1 || TextUtils.isEmpty(this.X.getConnectedHotspot())) {
                ((h3) this.J).f82306u.setVisibility(8);
            } else {
                TextView textView = ((h3) this.J).f82306u;
                if (!z10) {
                    i10 = 8;
                }
                textView.setVisibility(i10);
            }
            B3(z10);
            z3(z10);
        }
    }

    private void B3(boolean z10) {
        int i10 = 0;
        if (z10 || this.W.getItemCount() > 0) {
            l2(this.S.n0() ? R.string.internet_backup_hotspot_backup_title : R.string.internet_backup_title);
            ((h3) this.J).f82301p.setVisibility(0);
            ((h3) this.J).f82299n.setVisibility(8);
        } else {
            m2("");
            ((h3) this.J).f82301p.setVisibility(8);
            ((h3) this.J).f82299n.setVisibility(0);
        }
        ((h3) this.J).f82295j.setVisibility((!z10 || this.W.getItemCount() != 0) ? 8 : 0);
        TextView textView = ((h3) this.J).f82292g;
        if (!z10 || this.W.getItemCount() <= 0) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private CharSequence K2(ClientAccessBean clientAccessBean) {
        if (clientAccessBean == null || !"list".equals(clientAccessBean.getType())) {
            return getString(R.string.vpn_client_all_clients);
        }
        List<String> clientList = clientAccessBean.getClientList();
        if (clientList == null || clientList.isEmpty()) {
            return String.format(Locale.getDefault(), "%d %s", new Object[]{0, getString(R.string.blacklist_add_client)});
        }
        int size = clientList.size();
        Locale locale = Locale.getDefault();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(size);
        objArr[1] = size == 1 ? getString(R.string.local_device_client) : getString(R.string.blacklist_add_client);
        return String.format(locale, "%d %s", objArr);
    }

    private SpannableString L2() {
        return d.H().p(this, R.string.internet_backup_fixed_wan_port_note, getString(R.string.internet_backup_fixed_wan_port), true, b.h(this), b.k(this), new l0(this));
    }

    @NonNull
    private String M2(int i10) {
        Object[] objArr = new Object[1];
        if (i10 >= 1000) {
            objArr[0] = String.valueOf(i10 / 1000);
            return getString(R.string.common_unit_mbps, objArr);
        }
        objArr[0] = String.valueOf(i10);
        return getString(R.string.common_unit_kbps, objArr);
    }

    @NonNull
    private String N2(int i10, int i11) {
        String string = getString(R.string.ada_speed_limit_download_no_limits);
        if (i10 >= 0) {
            Object[] objArr = new Object[1];
            if (i10 >= 1000) {
                objArr[0] = Integer.valueOf(i10 / 1000);
                string = getString(R.string.ada_speed_limit_download_mbps, objArr);
            } else {
                objArr[0] = Integer.valueOf(i10);
                string = getString(R.string.ada_speed_limit_download_kbps, objArr);
            }
        }
        String string2 = getString(R.string.ada_speed_limit_upload_no_limits);
        if (i11 >= 0) {
            Object[] objArr2 = new Object[1];
            if (i11 >= 1000) {
                objArr2[0] = Integer.valueOf(i11 / 1000);
                string2 = getString(R.string.ada_speed_limit_upload_mbps, objArr2);
            } else {
                objArr2[0] = Integer.valueOf(i11);
                string2 = getString(R.string.ada_speed_limit_upload_kbps, objArr2);
            }
        }
        return g.s(getString(R.string.client_speed_limit), string, string2);
    }

    private CharSequence O2(SpeedLimitInfoBean speedLimitInfoBean) {
        if (speedLimitInfoBean == null || !speedLimitInfoBean.isEnable()) {
            return getString(R.string.common_off);
        }
        if (speedLimitInfoBean.getDownload() == null || speedLimitInfoBean.getUpload() == null) {
            return getString(R.string.common_off);
        }
        return d.H().y(this, speedLimitInfoBean.getDownload().getSpeed() < 0 ? getString(R.string.client_speed_limit_unlimited) : M2(speedLimitInfoBean.getDownload().getSpeed()), R.drawable.svg_network_download, true).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(d.H().y(this, speedLimitInfoBean.getUpload().getSpeed() < 0 ? getString(R.string.client_speed_limit_unlimited) : M2(speedLimitInfoBean.getUpload().getSpeed()), R.drawable.svg_network_upload, true));
    }

    private void P2() {
        if (this.S.h0()) {
            ((h3) this.J).f82300o.setActionChecked(false);
            q3();
            return;
        }
        this.Y = true;
        this.S.L();
    }

    /* access modifiers changed from: private */
    public void Q2(Boolean bool) {
        if (bool == null) {
            w3(true);
            return;
        }
        this.Y = false;
        w3(false);
        if (!Boolean.TRUE.equals(bool)) {
            A3(false);
            b.D(getString(R.string.common_save_failed), ((h3) this.J).getRoot());
        } else if (this.W.getItemCount() == 0) {
            t3();
            this.M.postDelayed(new f0(this), 500);
        } else {
            A3(true);
        }
    }

    private void R2() {
        ((h3) this.J).f82299n.setOnInflateListener(new w0(this));
    }

    private void S2() {
        c cVar = new c();
        this.W = cVar;
        cVar.i(new g0(this));
        ((h3) this.J).f82293h.setAdapter(this.W);
        ((h3) this.J).f82294i.getAction().setOnClickListener(new h0(this));
        ((h3) this.J).f82295j.setBlankActionClickListener(new i0(this));
        ((h3) this.J).f82295j.setBlankActionText((CharSequence) d.H().y(this, getString(R.string.internet_backup_add_hotspot), R.drawable.mp_svg_add, true));
        ((h3) this.J).f82295j.setBlankActionContentDescription(getString(R.string.internet_backup_add_hotspot));
        ((h3) this.J).f82306u.setOnClickListener(new j0(this));
        g.g(((h3) this.J).f82306u).g();
    }

    private void T2() {
        ((h3) this.J).f82296k.setLoading(true);
        ((h3) this.J).f82301p.setVisibility(8);
        ((h3) this.J).f82300o.setTitleText(this.S.n0() ? R.string.internet_backup_hotspot_backup_title : R.string.internet_backup_title);
        ((h3) this.J).f82300o.setActionCheckedChangeListener(new o0(this));
        ((h3) this.J).f82290e.setText(L2());
        ((h3) this.J).f82290e.setMovementMethod(d.H().I());
        ((h3) this.J).f82305t.setOnClickListener(new p0(this));
        ((h3) this.J).f82288c.setOnClickListener(new r0(this));
        if (this.S.m0()) {
            ((h3) this.J).f82302q.getRoot().setVisibility(0);
        }
        S2();
        R2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        K1(AutoWanPortActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2() {
        A3(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initFunctionGuideView$7", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initFunctionGuideView$8", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                this.Q.f86455f.O();
                return;
            }
            if (this.S.h0()) {
                this.Q.f86455f.setInProgress(false);
                q3();
            } else {
                this.Y = true;
                this.S.L();
            }
            p.t().K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(ViewStub viewStub, View view) {
        xj a10 = xj.a(view);
        this.Q = a10;
        a10.f86456g.f22378b.setNavigationOnClickListener(new x0(this));
        this.Q.f86453d.setText(this.S.n0() ? R.string.internet_backup_hotspot_backup_title : R.string.internet_backup_title);
        if (this.S.m0()) {
            this.Q.f86454e.getRoot().setVisibility(0);
            this.Q.f86454e.f81672b.setText(R.string.manager_permission_note_tip);
        }
        this.Q.f86455f.setOnClickListener(new y0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initHotspotView$3", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            Intent intent = new Intent(this, InternetBackupHotspotInfoActivity.class);
            intent.putExtra(InternetBackupHotspotInfoActivity.f63245b1, this.X.getConnectedHotspot());
            intent.putExtra(InternetBackupHotspotInfoActivity.f63246i1, (HotspotBean) view.getTag());
            intent.putExtra(InternetBackupHotspotInfoActivity.f63247v1, (Serializable) this.W.e());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initHotspotView$4", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            if (this.W.getItemCount() >= this.S.c0()) {
                s3();
            } else {
                t3();
            }
            p.t().K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initHotspotView$5", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            t3();
            p.t().K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initHotspotView$6", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            u3();
            p.t().H3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            x3(false);
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                ((h3) this.J).f82300o.setActionChecked(!z10);
            } else if (z10) {
                P2();
            } else if (this.S.l0()) {
                ((h3) this.J).f82300o.setActionChecked(true);
                r3();
            } else {
                this.S.f1(new InternetBackupBean(Boolean.FALSE));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            SpeedLimitInfoBean speedLimit = (this.S.Y().f() == null || this.S.Y().f().c() == null) ? null : ((InternetBackupBean) this.S.Y().f().c()).getSpeedLimit();
            Intent intent = new Intent(this, InternetBackupSpeedLimitActivity.class);
            intent.putExtra("SPEED_LIMIT_INFO", speedLimit);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        if (this.Z == null) {
            this.Z = new sb.c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/internetbackup/view/InternetBackupActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.m0()) {
                onPageReadOnly(((h3) this.J).getRoot());
                return;
            }
            ClientAccessBean clientAccess = (this.S.Y().f() == null || this.S.Y().f().c() == null) ? null : ((InternetBackupBean) this.S.Y().f().c()).getClientAccess();
            Intent intent = new Intent(this, InternetBackupClientAccessActivity.class);
            intent.putExtra(InternetBackupClientAccessActivity.Z, clientAccess);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3(SpeedLimitInfoBean speedLimitInfoBean) {
        if (speedLimitInfoBean == null || !speedLimitInfoBean.isEnable()) {
            return g.s(getString(R.string.client_speed_limit), getString(R.string.common_off));
        } else if (speedLimitInfoBean.getDownload() != null && speedLimitInfoBean.getUpload() != null) {
            return N2(speedLimitInfoBean.getDownload().getSpeed(), speedLimitInfoBean.getUpload().getSpeed());
        } else {
            return g.s(getString(R.string.client_speed_limit), getString(R.string.common_off));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(DialogInterface dialogInterface, int i10) {
        this.Y = true;
        this.S.L();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(DialogInterface dialogInterface, int i10) {
        ((h3) this.J).f82300o.setActionChecked(false);
        this.S.f1(new InternetBackupBean(Boolean.FALSE));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(k kVar) {
        if (kVar != null && kVar.c() != null) {
            InternetBackupBean internetBackupBean = (InternetBackupBean) kVar.c();
            this.X = internetBackupBean;
            this.W.h(internetBackupBean.getConnectedHotspot(), this.X.getHotspotList());
            ((h3) this.J).f82305t.setContentText(O2(this.X.getSpeedLimit()));
            p3(this.X.getSpeedLimit());
            ((h3) this.J).f82288c.setContentText(K2(this.X.getClientAccess()));
            A3(Boolean.TRUE.equals(this.X.isEnable()));
            ((h3) this.J).f82296k.setLoading(false);
            p.t().P2(this.X);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(FixedWanPortBean fixedWanPortBean) {
        int i10 = 8;
        if (fixedWanPortBean == null || !WanPortType.FIXED.equals(fixedWanPortBean.getWanPortType())) {
            T t10 = this.J;
            TextView textView = ((h3) t10).f82290e;
            if (((h3) t10).f82300o.I()) {
                i10 = 0;
            }
            textView.setVisibility(i10);
            return;
        }
        ((h3) this.J).f82290e.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            b.D(getString(R.string.common_save_failed), ((h3) this.J).getRoot());
        }
    }

    private void p3(SpeedLimitInfoBean speedLimitInfoBean) {
        g.g(((h3) this.J).f82305t).r(new k0(this, speedLimitInfoBean));
    }

    private void q3() {
        new x2.b(this).m(R.string.internet_backup_backup_conflict_tip).B(R.string.common_continue, new z0(this)).r(R.string.common_cancel, new a1()).O();
    }

    private void r3() {
        new x2.b(this).m(R.string.internet_backup_close_warning_tip).B(R.string.advanced_notify_disable, new m0(this)).r(R.string.common_cancel, new n0()).O();
    }

    private void s3() {
        new x2.b(this).n(getString(R.string.internet_backup_hotspot_up_to_limit, new Object[]{Integer.valueOf(this.S.c0())})).B(R.string.common_got_it_lowercase, new s0()).O();
    }

    private void t3() {
        new HotspotSelectFragment().show(B0(), HotspotSelectFragment.class.getSimpleName());
    }

    private void u3() {
        HotspotSwitchFragment.y3(this.X.getConnectedHotspot(), this.X.getHotspotList()).show(B0(), HotspotSwitchFragment.class.getSimpleName());
    }

    private void v3() {
        this.S.Q().j(this, new q0(this));
        this.S.Y().j(this, new t0(this));
        if (this.S.k0()) {
            this.S.S().j(this, new u0(this));
        } else {
            ((h3) this.J).f82290e.setVisibility(8);
        }
        this.S.f0().j(this, new v0(this));
    }

    private void w3(boolean z10) {
        boolean z11;
        if (z10) {
            xj xjVar = this.Q;
            z11 = true;
            if (xjVar != null) {
                xjVar.f86455f.setInProgress(true);
            }
            x3(true);
        } else {
            xj xjVar2 = this.Q;
            z11 = false;
            if (xjVar2 != null) {
                xjVar2.f86455f.setInProgress(false);
            }
        }
        y3(z11);
    }

    private void x3(boolean z10) {
        ((h3) this.J).f82300o.getActionSwitch().setLoadingEnable(z10);
        ((h3) this.J).f82300o.getActionSwitch().setClickable(false);
    }

    private void y3(boolean z10) {
        ((h3) this.J).f82300o.getActionSwitch().setStateLoading(z10);
        ((h3) this.J).f82300o.getActionSwitch().setClickable(false);
    }

    private void z3(boolean z10) {
        TextView textView;
        int i10 = 8;
        if (!this.S.k0() || !z10) {
            textView = ((h3) this.J).f82290e;
        } else {
            textView = ((h3) this.J).f82290e;
            if (!this.S.j0()) {
                i10 = 0;
            }
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: J2 */
    public h3 t1(@Nullable Bundle bundle) {
        return h3.c(getLayoutInflater());
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.Y || ((h3) this.J).f82299n.getVisibility() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (k0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k0.class);
        T2();
        v3();
    }

    public void onBackPressed() {
        if (!this.Y || ((h3) this.J).f82299n.getVisibility() != 0) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.S.b1();
    }
}
