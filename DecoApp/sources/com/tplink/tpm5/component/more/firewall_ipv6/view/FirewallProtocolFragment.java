package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.firewall_ipv6.adapter.g;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import gk.wo;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class FirewallProtocolFragment extends BaseMvvmModalSheet<wo> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f62823w2 = "selected_protocol_type";
    private a V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private EnumTMPPortForwardingProtocol f62824b2;

    /* renamed from: i2  reason: collision with root package name */
    private final List<EnumTMPPortForwardingProtocol> f62825i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private c f62826v2;

    public interface a {
        void a(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol);
    }

    private void u3() {
        this.f62825i2.clear();
        this.f62825i2.add(EnumTMPPortForwardingProtocol.ALL);
        this.f62825i2.add(EnumTMPPortForwardingProtocol.TCP);
        this.f62825i2.add(EnumTMPPortForwardingProtocol.UDP);
    }

    private void v3() {
        u3();
        g gVar = new g(requireContext(), this.f62825i2, this.f62824b2);
        gVar.setHasStableIds(true);
        ((wo) this.Y).f86254b.setAdapter(gVar);
        ((wo) this.Y).f86254b.setItemAnimator((RecyclerView.ItemAnimator) null);
        gVar.g(new o(this, gVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(g gVar, View view) {
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol;
        if (this.f62826v2 == null) {
            this.f62826v2 = new c();
        }
        if (!this.f62826v2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallProtocolFragment", "lambda$initView$0", new Object[]{view})) && (enumTMPPortForwardingProtocol = (EnumTMPPortForwardingProtocol) view.getTag()) != null) {
            gVar.h(enumTMPPortForwardingProtocol);
            a aVar = this.V1;
            if (aVar != null) {
                aVar.a(enumTMPPortForwardingProtocol);
            }
        }
    }

    public static FirewallProtocolFragment x3(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f62823w2, enumTMPPortForwardingProtocol);
        FirewallProtocolFragment firewallProtocolFragment = new FirewallProtocolFragment();
        firewallProtocolFragment.setArguments(bundle);
        return firewallProtocolFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        U1(Boolean.FALSE);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.ipv6_firewall_protocol_type_select));
        i2(Boolean.TRUE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        S1(Integer.valueOf(R.layout.sheet_firewall_protocol_type));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.f62824b2 = (EnumTMPPortForwardingProtocol) getArguments().getSerializable(f62823w2);
        }
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public wo G2(@NonNull View view, @Nullable Bundle bundle) {
        return wo.a(view);
    }

    public void y3(a aVar) {
        this.V1 = aVar;
    }
}
