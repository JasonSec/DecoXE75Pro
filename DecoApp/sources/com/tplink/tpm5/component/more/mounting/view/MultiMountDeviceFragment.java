package com.tplink.tpm5.component.more.mounting.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.mounting.adapter.f;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import gk.l4;
import rh.a;
import sb.c;
import sb.d;

public class MultiMountDeviceFragment extends BaseFragment<l4> {

    /* renamed from: l  reason: collision with root package name */
    private a f63990l;

    /* renamed from: m  reason: collision with root package name */
    private c f63991m;

    private void q1() {
        f fVar = new f();
        ((l4) this.f21616j).f83393b.setAdapter(fVar);
        fVar.j(new c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(View view) {
        if (this.f63991m == null) {
            this.f63991m = new c();
        }
        if (!this.f63991m.b(d.b("com/tplink/tpm5/component/more/mounting/view/MultiMountDeviceFragment", "lambda$initView$0", new Object[]{view}))) {
            s1(((Integer) view.getTag()).intValue());
        }
    }

    private void s1(int i10) {
        this.f63990l.i(i10 == 0 ? EnumMountingTag.TAG_OUTDOOR_MOUNTING : EnumMountingTag.TAG_POE_MOUNTING);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f63990l = (a) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a.class);
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public l4 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return l4.d(getLayoutInflater(), viewGroup, false);
    }
}
