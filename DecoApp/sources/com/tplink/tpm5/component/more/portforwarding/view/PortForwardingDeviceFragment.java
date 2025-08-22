package com.tplink.tpm5.component.more.portforwarding.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.portforwarding.bean.PortDevice;
import gk.ir;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import vh.a;
import wh.s;

public class PortForwardingDeviceFragment extends BaseFragment<ir> {

    /* renamed from: l  reason: collision with root package name */
    private s f64257l;

    /* renamed from: m  reason: collision with root package name */
    private final List<PortDevice> f64258m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private a f64259n = null;

    /* renamed from: o  reason: collision with root package name */
    private PortDevice f64260o = null;

    /* renamed from: p  reason: collision with root package name */
    private c f64261p;

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(View view) {
        if (this.f64261p == null) {
            this.f64261p = new c();
        }
        if (!this.f64261p.b(d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingDeviceFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            for (PortDevice selected : this.f64258m) {
                selected.setSelected(false);
            }
            ((PortDevice) view.getTag()).setSelected(true);
            this.f64260o = (PortDevice) view.getTag();
            this.f64259n.notifyDataSetChanged();
            this.f64257l.o(this.f64260o.getIp());
            this.f64257l.p(this.f64260o.getMac());
            this.f64257l.q(this.f64260o.getIp());
            this.f64257l.n(true);
        }
    }

    private void s1() {
        this.f64257l = (s) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(s.class);
        ((wh.a) new w0((a1) this, (w0.b) new i((Fragment) this)).a(wh.a.class)).c().j(getViewLifecycleOwner(), new a0(this));
    }

    /* access modifiers changed from: private */
    public void t1(List<PortDevice> list) {
        this.f64258m.clear();
        this.f64258m.addAll(list);
        u1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        ((ir) this.f21616j).f82752b.getTitle().setSingleLine(false);
        a aVar = new a(this.f64258m);
        this.f64259n = aVar;
        ((ir) this.f21616j).f82753c.setAdapter(aVar);
        this.f64259n.h(new z(this));
        s1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q1 */
    public ir q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ir.d(layoutInflater, viewGroup, false);
    }

    public void u1() {
        View view;
        String h10 = this.f64257l.h();
        if (!this.f64258m.isEmpty()) {
            for (PortDevice next : this.f64258m) {
                if (TextUtils.equals(next.getIp(), h10)) {
                    next.setSelected(true);
                    this.f64260o = next;
                }
            }
        }
        this.f64259n.notifyDataSetChanged();
        if (this.f64258m.isEmpty()) {
            ((ir) this.f21616j).f82753c.setVisibility(4);
            view = ((ir) this.f21616j).f82754d;
        } else {
            ((ir) this.f21616j).f82754d.setVisibility(8);
            view = ((ir) this.f21616j).f82753c;
        }
        view.setVisibility(0);
    }
}
