package com.tplink.tpm5.component.more.camerasecurity.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.jm;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class BlockTimeSetFragment extends BaseFragment<jm> {

    /* renamed from: l  reason: collision with root package name */
    private boolean f61520l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f61521m;

    /* renamed from: n  reason: collision with root package name */
    private y f61522n;

    /* renamed from: o  reason: collision with root package name */
    private a f61523o;

    /* renamed from: p  reason: collision with root package name */
    private c f61524p;

    public interface a {
        void a(boolean z10);
    }

    private void A1() {
        View.OnClickListener onClickListener;
        View view;
        ((jm) this.f21616j).f83011o.setOnClickListener(new l0(this));
        ((jm) this.f21616j).f82998b.setOnClickListener(new m0(this));
        if (!g.q(requireContext())) {
            ((jm) this.f21616j).f83007k.setOnClickListener(new n0(this));
            view = ((jm) this.f21616j).f83002f;
            onClickListener = new o0(this);
        } else {
            ((jm) this.f21616j).f83004h.setOnClickListener(new p0(this));
            view = ((jm) this.f21616j).f83008l;
            onClickListener = new q0(this);
        }
        view.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$0", new Object[]{view}))) {
            L1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$1", new Object[]{view}))) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f61521m) {
                M1();
            } else {
                N1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$3", new Object[]{view}))) {
            L1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$4", new Object[]{view}))) {
            L1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f61524p == null) {
            this.f61524p = new c();
        }
        if (!this.f61524p.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/BlockTimeSetFragment", "lambda$initView$5", new Object[]{view}))) {
            if (this.f61521m) {
                M1();
            } else {
                N1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(List list) {
        if (list != null) {
            O1(list.size());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(List list) {
        if (list != null) {
            O1(list.size());
        }
    }

    private void L1() {
        BlockScheduleSetFragment blockScheduleSetFragment = new BlockScheduleSetFragment();
        blockScheduleSetFragment.C3(new i0(this));
        blockScheduleSetFragment.show(getChildFragmentManager(), BlockScheduleSetFragment.class.getName());
    }

    private void M1() {
        BlockWhenArriveHomeFragment blockWhenArriveHomeFragment = new BlockWhenArriveHomeFragment();
        blockWhenArriveHomeFragment.G3(new h0(this));
        blockWhenArriveHomeFragment.show(getChildFragmentManager(), BlockWhenArriveHomeFragment.class.getName());
    }

    private void N1() {
        BlockWhenConnectedFragment J3 = BlockWhenConnectedFragment.J3(true, new ArrayList(), true);
        J3.K3(new r0(this));
        J3.show(getChildFragmentManager(), BlockWhenConnectedFragment.class.getName());
    }

    private void O1(int i10) {
        String str;
        boolean z10 = true;
        if (i10 == 0) {
            ((jm) this.f21616j).f82999c.setVisibility(0);
            ((jm) this.f21616j).f83008l.setVisibility(8);
            ((jm) this.f21616j).f83008l.setContentText(getString(R.string.common_off));
            this.f61521m = false;
        } else {
            ((jm) this.f21616j).f82999c.setVisibility(8);
            ((jm) this.f21616j).f83008l.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView = ((jm) this.f21616j).f83008l;
            if (i10 == 1) {
                str = getString(R.string.camera_security_mobile_phone_added_single);
            } else {
                str = getString(R.string.camera_security_mobile_phone_added_multi, Integer.valueOf(i10));
            }
            tPTwoLineItemView.setContentText(str);
            this.f61521m = true;
        }
        a aVar = this.f61523o;
        if (aVar != null) {
            if (!this.f61520l && !this.f61521m) {
                z10 = false;
            }
            aVar.a(z10);
        }
    }

    /* access modifiers changed from: private */
    public void P1(TimeBlockBean timeBlockBean) {
        boolean z10 = true;
        if (timeBlockBean == null || timeBlockBean.getEnable() == null || Boolean.FALSE.equals(timeBlockBean.getEnable())) {
            ((jm) this.f21616j).f83003g.setVisibility(0);
            ((jm) this.f21616j).f83004h.setVisibility(8);
            ((jm) this.f21616j).f83004h.setContentText((int) R.string.common_off);
            this.f61520l = false;
        } else {
            ((jm) this.f21616j).f83003g.setVisibility(8);
            ((jm) this.f21616j).f83004h.setVisibility(0);
            ((jm) this.f21616j).f83004h.setContentText(Objects.equals(timeBlockBean.getMode(), "daily") ? R.string.smart_device_schedule_repeat_everyday : R.string.family_care_time_mode_workday);
            this.f61520l = true;
        }
        a aVar = this.f61523o;
        if (aVar != null) {
            if (!this.f61520l && !this.f61521m) {
                z10 = false;
            }
            aVar.a(z10);
        }
    }

    /* access modifiers changed from: private */
    public void Q1(k<CameraSecurityBean> kVar) {
        if (kVar != null && kVar.c() != null && kVar.c().getHomeMode() != null) {
            HomeModeBean homeMode = kVar.c().getHomeMode();
            if (homeMode.getTimingBlock() != null) {
                P1(homeMode.getTimingBlock());
            }
            if (homeMode.getAutoBlock() != null && homeMode.getAutoBlock().getTriggerClientList() != null) {
                O1(homeMode.getAutoBlock().getTriggerClientList().size());
            }
        }
    }

    private void z1() {
        g.g(((jm) this.f21616j).f83006j).t();
        g.g(((jm) this.f21616j).f83001e).t();
        g.g(((jm) this.f21616j).f83009m).t();
    }

    public void J1(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            Q1(this.f61522n.H().f());
        }
    }

    public void K1(a aVar) {
        this.f61523o = aVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f61522n = (y) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(y.class);
        A1();
        this.f61522n.H().j(getViewLifecycleOwner(), new j0(this));
        this.f61522n.U().j(getViewLifecycleOwner(), new k0(this));
        z1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: y1 */
    public jm q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return jm.d(layoutInflater, viewGroup, false);
    }
}
