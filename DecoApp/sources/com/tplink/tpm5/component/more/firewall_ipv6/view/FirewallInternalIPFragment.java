package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.firewall_ipv6.adapter.f;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.IPv6ClientBean;
import gk.vo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sb.c;
import sb.d;

public class FirewallInternalIPFragment extends BaseMvvmModalSheet<vo> {
    private static final String V2 = "selected_internal_ip";
    private c O2;
    private fh.c V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f62816b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f62817i2 = null;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public com.tplink.tpm5.component.more.firewall_ipv6.adapter.b f62818v2;

    /* renamed from: w2  reason: collision with root package name */
    private f f62819w2;

    /* renamed from: x2  reason: collision with root package name */
    private b f62820x2 = null;
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public final List<eh.a> f62821y2 = new ArrayList();

    class a implements f.c {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d() {
            for (eh.a f10 : FirewallInternalIPFragment.this.f62821y2) {
                f10.f(false);
            }
            FirewallInternalIPFragment.this.f62818v2.notifyDataSetChanged();
        }

        public void a(boolean z10) {
            FirewallInternalIPFragment.this.h2(Boolean.valueOf(z10));
        }

        public void b() {
            if (((vo) FirewallInternalIPFragment.this.Y).f86011b.isComputingLayout()) {
                ((vo) FirewallInternalIPFragment.this.Y).f86011b.post(new n(this));
                return;
            }
            for (eh.a f10 : FirewallInternalIPFragment.this.f62821y2) {
                f10.f(false);
            }
            FirewallInternalIPFragment.this.f62818v2.notifyDataSetChanged();
        }
    }

    public interface b {
        void a(String str);
    }

    private void B3() {
        this.f62819w2 = new f(new a());
        com.tplink.tpm5.component.more.firewall_ipv6.adapter.b bVar = new com.tplink.tpm5.component.more.firewall_ipv6.adapter.b(requireContext(), this.f62821y2);
        this.f62818v2 = bVar;
        bVar.i(new k(this));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.f62819w2);
        concatAdapter.f(this.f62818v2);
        ((vo) this.Y).f86011b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        eh.a aVar;
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallInternalIPFragment", "lambda$initView$1", new Object[]{view})) && (aVar = (eh.a) view.getTag()) != null) {
            for (eh.a f10 : this.f62821y2) {
                f10.f(false);
            }
            aVar.f(true);
            this.f62817i2 = aVar.a().getMac();
            this.f62819w2.u(false);
            h2(Boolean.TRUE);
            this.f62818v2.notifyDataSetChanged();
        }
    }

    public static FirewallInternalIPFragment E3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        FirewallInternalIPFragment firewallInternalIPFragment = new FirewallInternalIPFragment();
        firewallInternalIPFragment.setArguments(bundle);
        return firewallInternalIPFragment;
    }

    private void F3() {
        String str;
        eh.a aVar;
        if (this.f62819w2.m()) {
            this.f62819w2.notifyDataSetChanged();
            if (!this.f62819w2.l()) {
                return;
            }
        }
        if (this.f62819w2.m()) {
            str = this.f62819w2.k();
        } else {
            Iterator<eh.a> it2 = this.f62821y2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = it2.next();
                if (aVar.c()) {
                    break;
                }
            }
            str = (aVar == null || aVar.a() == null || aVar.a().getIp() == null) ? "" : aVar.a().getIp();
        }
        b bVar = this.f62820x2;
        if (bVar != null) {
            bVar.a(str);
        }
        dismiss();
    }

    private void H3() {
        this.V1.f().j(getViewLifecycleOwner(), new l(this));
    }

    /* access modifiers changed from: private */
    public void I3(List<IPv6ClientBean> list) {
        this.f62821y2.clear();
        boolean z10 = false;
        for (IPv6ClientBean next : list) {
            eh.a aVar = new eh.a();
            aVar.d(next);
            aVar.e(false);
            if (!TextUtils.isEmpty(this.f62816b2) && this.f62816b2.equals(next.getIp())) {
                aVar.f(true);
                z10 = true;
            }
            String str = this.f62817i2;
            if (str != null && str.equals(aVar.a().getMac())) {
                aVar.f(true);
                z10 = true;
            }
            this.f62821y2.add(aVar);
        }
        if (!z10 && !this.f62816b2.isEmpty()) {
            this.f62819w2.v(this.f62816b2);
        }
        this.f62819w2.t(this.f62821y2.isEmpty());
        com.tplink.tpm5.component.more.firewall_ipv6.adapter.b bVar = this.f62818v2;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public vo G2(@NonNull View view, @Nullable Bundle bundle) {
        return vo.a(view);
    }

    public void G3(b bVar) {
        this.f62820x2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.port_internal_ip_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        V1(new m(this));
        S1(Integer.valueOf(R.layout.sheet_firewall_internal_ip));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (fh.c) new w0((a1) requireActivity(), (w0.b) new i(getActivity())).a(fh.c.class);
        if (getArguments() != null) {
            String string = getArguments().getString(V2);
            this.f62816b2 = string;
            if (string == null) {
                this.f62816b2 = "";
            }
        }
        B3();
        H3();
        this.V1.e();
    }
}
