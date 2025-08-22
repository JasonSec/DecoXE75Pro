package com.tplink.tpm5.component.more.internetbackup.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.adapter.h;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.gp;
import java.io.Serializable;
import java.util.List;
import sb.c;
import sb.d;

public class HotspotSwitchFragment extends BaseMvvmModalSheet<gp> {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f63238x2 = "EXTRA_HOTSPOT_INFO";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f63239y2 = "EXTRA_HOTSPOT_LIST";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private List<HotspotBean> f63240b2;

    /* renamed from: i2  reason: collision with root package name */
    private h f63241i2;

    /* renamed from: v2  reason: collision with root package name */
    private k0 f63242v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f63243w2;

    private void v3() {
        List<HotspotBean> list;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V1 = arguments.getString("EXTRA_HOTSPOT_INFO", "");
            this.f63240b2 = (List) arguments.getSerializable("EXTRA_HOTSPOT_LIST");
        }
        String str = this.V1;
        if (str == null || (list = this.f63240b2) == null) {
            dismiss();
            return;
        }
        h hVar = new h(str, list);
        this.f63241i2 = hVar;
        hVar.k(new d0(this));
        ((gp) this.Y).f82210b.setAdapter(this.f63241i2);
        ((gp) this.Y).f82212d.setOnClickListener(new e0(this));
        ((gp) this.Y).f82212d.setEnabled(false);
        g.g(((gp) this.Y).f82211c).t();
        g.g(((gp) this.Y).f82214f).t();
        g.x(W0(), ((gp) this.Y).f82214f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f63243w2 == null) {
            this.f63243w2 = new c();
        }
        if (!this.f63243w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotSwitchFragment", "lambda$initView$0", new Object[]{view}))) {
            ((gp) this.Y).f82212d.setEnabled(true ^ this.V1.equals(this.f63241i2.g()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f63243w2 == null) {
            this.f63243w2 = new c();
        }
        if (!this.f63243w2.b(d.b("com/tplink/tpm5/component/more/internetbackup/view/HotspotSwitchFragment", "lambda$initView$1", new Object[]{view}))) {
            z3();
            dismiss();
        }
    }

    @NonNull
    public static HotspotSwitchFragment y3(String str, List<HotspotBean> list) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_HOTSPOT_INFO", str);
        bundle.putSerializable("EXTRA_HOTSPOT_LIST", (Serializable) list);
        HotspotSwitchFragment hotspotSwitchFragment = new HotspotSwitchFragment();
        hotspotSwitchFragment.setArguments(bundle);
        return hotspotSwitchFragment;
    }

    private void z3() {
        this.f63242v2.e1(this.f63241i2.f());
        HotspotInternetTestFragment.W3(true, true).show(getParentFragmentManager(), HotspotInternetTestFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_hotspot_switch));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63242v2 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public gp G2(@NonNull View view, @Nullable Bundle bundle) {
        return gp.a(view);
    }
}
