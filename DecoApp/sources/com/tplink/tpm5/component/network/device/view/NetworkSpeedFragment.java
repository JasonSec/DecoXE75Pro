package com.tplink.tpm5.component.network.device.view;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.network.device.viewmodel.e5;
import com.tplink.tpm5.util.spannable.d;
import gk.cd;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class NetworkSpeedFragment extends BaseFragment<cd> {

    /* renamed from: l  reason: collision with root package name */
    private cd f73522l;

    /* renamed from: m  reason: collision with root package name */
    private e5 f73523m;

    /* renamed from: n  reason: collision with root package name */
    private c f73524n;

    private void A1() {
        if (!this.f73523m.q()) {
            this.f73522l.f81010c.setVisibility(8);
            this.f73522l.f81011d.setVisibility(8);
            this.f73522l.f81012e.setVisibility(8);
            this.f73522l.f81013f.setVisibility(8);
        }
        if (this.f73523m.r()) {
            this.f73522l.f81014g.setVisibility(8);
            this.f73522l.f81022o.setVisibility(8);
        }
    }

    private void B1(DataSettingBean dataSettingBean) {
        this.f73522l.f81011d.setVisibility(0);
        int doubleValue = (int) ((dataSettingBean.getDataUsage().doubleValue() * 100.0d) / dataSettingBean.getDataAllowance().doubleValue());
        if (doubleValue < 80) {
            this.f73522l.f81011d.setIndicatorColor(h.e(getResources(), R.color.tpds_green, (Resources.Theme) null));
        } else if (doubleValue >= 90) {
            this.f73522l.f81011d.setIndicatorColor(h.e(getResources(), R.color.tpds_red, (Resources.Theme) null));
        } else {
            this.f73522l.f81011d.setIndicatorColor(h.e(getResources(), R.color.tpds_orange, (Resources.Theme) null));
        }
        this.f73522l.f81011d.setProgress(doubleValue);
    }

    /* access modifiers changed from: private */
    public void C1(k<DataSettingBean> kVar) {
        SpannableString spannableString;
        TextView textView;
        DataSettingBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null && this.f73523m.q()) {
            this.f73522l.f81015h.setTextSize(12.0f);
            this.f73522l.f81023p.setTextSize(12.0f);
            if (c10.getDownlinkRate() == null || c10.getUplinkRate() == null) {
                this.f73522l.f81015h.setText(v1(0, 22));
                textView = this.f73522l.f81023p;
                spannableString = v1(0, 22);
            } else {
                this.f73522l.f81015h.setText(v1(c10.getDownlinkRate().intValue(), 22));
                textView = this.f73522l.f81023p;
                spannableString = v1(c10.getUplinkRate().intValue(), 22);
            }
            textView.setText(spannableString);
            this.f73522l.f81010c.setVisibility(0);
            if (c10.getDataUsage() == null) {
                this.f73522l.f81011d.setVisibility(8);
                this.f73522l.f81012e.setVisibility(0);
                this.f73522l.f81013f.setText(x1((Double) null));
            } else if (c10.getDataAllowance() == null || ((c10.getEnable() != null && !c10.getEnable().booleanValue()) || (c10.getDataAllowance() != null && c10.getDataAllowance().doubleValue() == 0.0d))) {
                this.f73522l.f81011d.setVisibility(8);
                this.f73522l.f81012e.setVisibility(0);
                this.f73522l.f81013f.setTextSize(12.0f);
                this.f73522l.f81013f.setText(x1(c10.getDataUsage()));
            } else {
                B1(c10);
                this.f73522l.f81012e.setVisibility(8);
                this.f73522l.f81013f.setTextSize(12.0f);
                this.f73522l.f81013f.setText(x1(c10.getDataUsage()));
                TextView textView2 = this.f73522l.f81013f;
                textView2.append(b.K + FlowUnitUtils.j(getContext(), Long.valueOf(Math.round(c10.getDataAllowance().doubleValue()))));
            }
        }
    }

    private void D1() {
        new WanCableLowTipFragment().show(getChildFragmentManager(), WanCableLowTipFragment.class.getName());
    }

    private void E1() {
        this.f73523m.m().j(getViewLifecycleOwner(), new l6(this));
        this.f73523m.k().j(getViewLifecycleOwner(), new m6(this));
        this.f73523m.j().j(getViewLifecycleOwner(), new n6(this));
        this.f73523m.l().j(getViewLifecycleOwner(), new o6(this));
        this.f73523m.n().j(getViewLifecycleOwner(), new o6(this));
    }

    private void F1() {
        String str;
        TextView textView;
        if (this.f73523m.o() == 1) {
            textView = this.f73522l.f81009b;
            str = getString(R.string.online_client_with_placeholder, TerminalMeta.ANDROID);
        } else {
            textView = this.f73522l.f81009b;
            str = getString(R.string.network_clients_with_placeholder, Integer.valueOf(this.f73523m.o()));
        }
        textView.setText(str);
    }

    /* access modifiers changed from: private */
    public void G1(GenericNetwork genericNetwork) {
        if (this.f73523m.t()) {
            this.f73522l.f81020m.setVisibility((genericNetwork == null || !ld.b.B0(genericNetwork.p()) || ld.b.t0(genericNetwork.p())) ? 8 : 0);
        } else {
            this.f73522l.f81020m.setVisibility(8);
        }
        if (genericNetwork == null || (ld.b.A(genericNetwork).isEmpty() && ld.b.y(genericNetwork).isEmpty())) {
            this.f73522l.f81017j.setVisibility(0);
            this.f73522l.f81018k.setVisibility(8);
            return;
        }
        this.f73522l.f81017j.setVisibility(8);
        this.f73522l.f81018k.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void H1(DeviceSpeedBean deviceSpeedBean) {
        if (!this.f73523m.q()) {
            this.f73522l.f81010c.setVisibility(8);
            this.f73522l.f81015h.setTextSize(14.0f);
            this.f73522l.f81023p.setTextSize(14.0f);
            if (deviceSpeedBean == null) {
                this.f73522l.f81015h.setText(R.string.common_speed_no_info);
                this.f73522l.f81023p.setText(R.string.common_speed_no_info);
                return;
            }
            this.f73522l.f81015h.setText(deviceSpeedBean.getDownloadSpeed() < 0 ? getString(R.string.common_speed_no_info) : u1(deviceSpeedBean.getDownloadSpeed()));
            this.f73522l.f81023p.setText(deviceSpeedBean.getUploadSpeed() < 0 ? getString(R.string.common_speed_no_info) : u1(deviceSpeedBean.getUploadSpeed()));
            ConstraintLayout constraintLayout = this.f73522l.f81014g;
            constraintLayout.setContentDescription(getString(R.string.common_download) + u1(deviceSpeedBean.getDownloadSpeed()));
            ConstraintLayout constraintLayout2 = this.f73522l.f81022o;
            constraintLayout2.setContentDescription(getString(R.string.common_upload) + u1(deviceSpeedBean.getUploadSpeed()));
        }
    }

    private SpannableString u1(int i10) {
        return d.H().k(getContext(), FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", 28);
    }

    private SpannableString v1(int i10, int i11) {
        return d.H().k(getContext(), FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", i11);
    }

    private SpannableString w1(double d10, int i10) {
        return d.H().k(getContext(), FlowUnitUtils.g(d10), FlowUnitUtils.r(d10), "sans-serif-medium", i10);
    }

    private SpannableString x1(Double d10) {
        double d11;
        int i10;
        if (d10 != null) {
            d11 = d10.doubleValue();
            i10 = 22;
        } else {
            d11 = 0.0d;
            i10 = R.string.homecare_report_kb_num;
        }
        return w1(d11, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f73524n == null) {
            this.f73524n = new c();
        }
        if (!this.f73524n.b(sb.d.b("com/tplink/tpm5/component/network/device/view/NetworkSpeedFragment", "lambda$bindView$0", new Object[]{view}))) {
            D1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(Void voidR) {
        F1();
    }

    public void f1() {
        super.onPause();
        this.f73523m.C();
    }

    public void g1() {
        super.onResume();
        this.f73523m.B();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f73523m = (e5) new w0((a1) getParentFragment() == null ? this : getParentFragment(), (w0.b) new i((Fragment) this)).a(e5.class);
        E1();
        A1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: t1 */
    public cd q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        cd d10 = cd.d(layoutInflater, viewGroup, false);
        this.f73522l = d10;
        d10.f81019l.setOnClickListener(new k6(this));
        return this.f73522l;
    }
}
