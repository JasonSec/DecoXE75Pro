package com.tplink.tpm5.component.more.firmware.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.viewmodel.i;
import com.zyyoona7.wheel.WheelView;
import gk.w9;
import java.util.ArrayList;
import jk.a;
import sb.c;
import sb.d;

public class FirmwareAutoUpgradeFragment extends BaseFragment<w9> {

    /* renamed from: l  reason: collision with root package name */
    private i f62912l;

    /* renamed from: m  reason: collision with root package name */
    private int f62913m = 3;

    /* renamed from: n  reason: collision with root package name */
    private final ArrayList<String> f62914n = new ArrayList<>();

    /* renamed from: o  reason: collision with root package name */
    private c f62915o;

    private void A1() {
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
        autoUpdateBean.setEnableAutoUpdate(Boolean.TRUE);
        autoUpdateBean.setTimeBegin(Integer.valueOf((this.f62913m * 60) % 1440));
        autoUpdateBean.setTimeEnd(Integer.valueOf(((this.f62913m + 2) * 60) % 1440));
        this.f62912l.x(autoUpdateBean);
        p.t().x0(autoUpdateBean);
    }

    private void B1(boolean z10) {
        String str;
        int i10 = this.f62913m;
        int i11 = (i10 * 60) % 1440;
        int i12 = ((i10 + 2) * 60) % 1440;
        Object[] objArr = new Object[2];
        if (PlatformUtils.h(requireContext())) {
            objArr[0] = a.x(i11);
            objArr[1] = a.x(i12);
            str = getString(R.string.firmware_auto_update_time_select, objArr);
        } else {
            objArr[0] = a.I(requireContext(), i11 / 60);
            objArr[1] = a.I(requireContext(), i12 / 60);
            str = getString(R.string.firmware_auto_update_time_select, objArr);
        }
        ((w9) this.f21616j).f86127b.setContentText(str);
        ((w9) this.f21616j).f86132g.setContentDescription(str);
        if (z10) {
            ((w9) this.f21616j).f86132g.setSelectedPosition(this.f62914n.indexOf(str));
        }
    }

    private void t1() {
        T t10 = this.f21616j;
        ((w9) t10).f86132g.setVisibility(((w9) t10).f86132g.getVisibility() == 0 ? 8 : 0);
    }

    private void u1() {
        String str;
        ArrayList<String> arrayList;
        this.f62914n.clear();
        for (int i10 = 0; i10 < 24; i10++) {
            if (PlatformUtils.h(requireContext())) {
                arrayList = this.f62914n;
                str = getString(R.string.firmware_auto_update_time_select, a.x(i10 * 60), a.x((i10 + 2) * 60));
            } else {
                arrayList = this.f62914n;
                str = getString(R.string.firmware_auto_update_time_select, a.I(requireContext(), i10), a.I(requireContext(), i10 + 2));
            }
            arrayList.add(str);
        }
    }

    private void v1() {
        u1();
        ((w9) this.f21616j).f86132g.setData(this.f62914n);
        ((w9) this.f21616j).f86132g.setFocusable(true);
        ((w9) this.f21616j).f86132g.setOnItemSelectedListener(new o(this));
        ((w9) this.f21616j).f86128c.setOnClickListener(new p(this));
        ((w9) this.f21616j).f86134i.setOnClickListener(new q(this));
        B1(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.f62913m = i10;
        B1(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(View view) {
        if (this.f62915o == null) {
            this.f62915o = new c();
        }
        if (!this.f62915o.b(d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareAutoUpgradeFragment", "lambda$initView$2", new Object[]{view}))) {
            t1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f62915o == null) {
            this.f62915o = new c();
        }
        if (!this.f62915o.b(d.b("com/tplink/tpm5/component/more/firmware/view/FirmwareAutoUpgradeFragment", "lambda$initView$3", new Object[]{view}))) {
            A1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(AutoUpdateBean autoUpdateBean) {
        if (autoUpdateBean != null) {
            this.f62913m = autoUpdateBean.getTimeBegin().intValue() / 60;
            B1(true);
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        i iVar = (i) new w0((a1) requireParentFragment(), (w0.b) new com.tplink.tpm5.component.core.i(requireParentFragment())).a(i.class);
        this.f62912l = iVar;
        iVar.l().j(getViewLifecycleOwner(), new n(this));
        v1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: s1 */
    public w9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return w9.d(layoutInflater, viewGroup, false);
    }
}
