package com.tplink.tpm5.component.more.firewall_ipv6.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.firewall_ipv6.adapter.i;
import com.tplink.tpm5.component.more.portforwarding.bean.PortService;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import gk.yo;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class FirewallServiceTypeFragment extends BaseMvvmModalSheet<yo> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f62835w2 = "selected_service";
    private a V1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private EnumTMPPortForwardingServiceType f62836b2;

    /* renamed from: i2  reason: collision with root package name */
    private final List<PortService> f62837i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private c f62838v2;

    public interface a {
        void a(PortService portService);
    }

    private void u3() {
        this.f62837i2.clear();
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.CUSTOM, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.DNS, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.FTP, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.GOPHER, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.HTTP, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.NNTP, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.POP3, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.SMTP, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.SOCK, this.f62836b2));
        this.f62837i2.add(new PortService(EnumTMPPortForwardingServiceType.TELNET, this.f62836b2));
    }

    private void v3() {
        u3();
        i iVar = new i(requireContext(), this.f62837i2);
        iVar.setHasStableIds(true);
        ((yo) this.Y).f86742b.setAdapter(iVar);
        ((yo) this.Y).f86742b.setItemAnimator((RecyclerView.ItemAnimator) null);
        iVar.g(new g0(this, iVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(i iVar, View view) {
        PortService portService;
        if (this.f62838v2 == null) {
            this.f62838v2 = new c();
        }
        if (!this.f62838v2.b(d.b("com/tplink/tpm5/component/more/firewall_ipv6/view/FirewallServiceTypeFragment", "lambda$initView$0", new Object[]{view})) && (portService = (PortService) view.getTag()) != null) {
            for (PortService d10 : this.f62837i2) {
                d10.d(false);
            }
            portService.d(true);
            iVar.notifyDataSetChanged();
            a aVar = this.V1;
            if (aVar != null) {
                aVar.a(portService);
            }
        }
    }

    public static FirewallServiceTypeFragment x3(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selected_service", enumTMPPortForwardingServiceType);
        FirewallServiceTypeFragment firewallServiceTypeFragment = new FirewallServiceTypeFragment();
        firewallServiceTypeFragment.setArguments(bundle);
        return firewallServiceTypeFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        U1(Boolean.FALSE);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.port_select_service_type));
        i2(Boolean.TRUE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        S1(Integer.valueOf(R.layout.sheet_firewall_service_type));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.f62836b2 = (EnumTMPPortForwardingServiceType) getArguments().getSerializable("selected_service");
        }
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public yo G2(@NonNull View view, @Nullable Bundle bundle) {
        return yo.a(view);
    }

    public void y3(a aVar) {
        this.V1 = aVar;
    }
}
