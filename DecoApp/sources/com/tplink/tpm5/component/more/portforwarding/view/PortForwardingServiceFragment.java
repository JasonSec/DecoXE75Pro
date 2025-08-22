package com.tplink.tpm5.component.more.portforwarding.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.portforwarding.bean.PortService;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import gk.or;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import vh.h;

public class PortForwardingServiceFragment extends BaseMvvmModalSheet<or> {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f64304x2 = "selected_service";
    private final List<PortService> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private EnumTMPPortForwardingServiceType f64305b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f64306i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private or f64307v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f64308w2;

    public interface a {
        void a(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType);
    }

    private void u3() {
        v3();
        h hVar = new h(requireContext(), this.V1);
        hVar.g(new l1(this, hVar));
        hVar.setHasStableIds(true);
        this.f64307v2.f84266b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f64307v2.f84266b.setAdapter(hVar);
    }

    private void v3() {
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.CUSTOM, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.DNS, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.FTP, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.GOPHER, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.HTTP, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.NNTP, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.POP3, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.PPTP, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.SMTP, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.SOCK, this.f64305b2));
        this.V1.add(new PortService(EnumTMPPortForwardingServiceType.TELNET, this.f64305b2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(h hVar, View view) {
        if (this.f64308w2 == null) {
            this.f64308w2 = new c();
        }
        if (!this.f64308w2.b(d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingServiceFragment", "lambda$initContentView$0", new Object[]{view}))) {
            for (PortService d10 : this.V1) {
                d10.d(false);
            }
            PortService portService = (PortService) view.getTag();
            portService.d(true);
            hVar.notifyDataSetChanged();
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59235w0, portService.b().toString());
            a aVar = this.f64306i2;
            if (aVar != null) {
                aVar.a(portService.b());
            }
        }
    }

    @NonNull
    public static PortForwardingServiceFragment x3(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selected_service", enumTMPPortForwardingServiceType);
        PortForwardingServiceFragment portForwardingServiceFragment = new PortForwardingServiceFragment();
        portForwardingServiceFragment.setArguments(bundle);
        return portForwardingServiceFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.port_select_service_type));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        S1(Integer.valueOf(R.layout.sheet_port_forwarding_service));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.f64305b2 = (EnumTMPPortForwardingServiceType) getArguments().getSerializable("selected_service");
        }
        u3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public or G2(@NonNull View view, @Nullable Bundle bundle) {
        or a10 = or.a(view);
        this.f64307v2 = a10;
        return a10;
    }

    public void y3(a aVar) {
        this.f64306i2 = aVar;
    }
}
