package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.portforwarding.bean.PortService;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class i extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<PortService> f62792a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, String> f62793b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f62794c = null;

    public i(Context context, List<PortService> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f62793b = linkedHashMap;
        linkedHashMap.put(EnumTMPPortForwardingServiceType.CUSTOM, context.getString(R.string.location_custom).toUpperCase());
        linkedHashMap.put(EnumTMPPortForwardingServiceType.DNS, context.getString(R.string.port_service_type_dns));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.FTP, context.getString(R.string.port_service_type_ftp));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.GOPHER, context.getString(R.string.port_service_type_gopher));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.HTTP, context.getString(R.string.port_service_type_http));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.NNTP, context.getString(R.string.port_service_type_nntp));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.POP3, context.getString(R.string.port_service_type_pop));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.PPTP, context.getString(R.string.port_service_type_pptp));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.SMTP, context.getString(R.string.port_service_type_smtp));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.SOCK, context.getString(R.string.port_service_type_sock));
        linkedHashMap.put(EnumTMPPortForwardingServiceType.TELNET, context.getString(R.string.port_service_type_telnet));
        this.f62792a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        PortService portService = this.f62792a.get(i10);
        cVar.T().getTitle().setText(this.f62793b.get(portService.b()));
        cVar.T().getActionRadio().setChecked(portService.c());
        cVar.T().getActionRadio().setClickable(false);
        cVar.f13134a.setTag(portService);
        cVar.f13134a.setOnClickListener(this.f62794c);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void g(View.OnClickListener onClickListener) {
        this.f62794c = onClickListener;
    }

    public int getItemCount() {
        List<PortService> list = this.f62792a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }
}
