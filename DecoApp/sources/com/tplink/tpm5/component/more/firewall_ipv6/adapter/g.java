package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class g extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<EnumTMPPortForwardingProtocol> f62785a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingProtocol, String> f62786b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f62787c = null;

    /* renamed from: d  reason: collision with root package name */
    private EnumTMPPortForwardingProtocol f62788d;

    public g(Context context, List<EnumTMPPortForwardingProtocol> list, EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f62786b = linkedHashMap;
        linkedHashMap.put(EnumTMPPortForwardingProtocol.ALL, context.getString(R.string.port_protocol_all));
        linkedHashMap.put(EnumTMPPortForwardingProtocol.TCP, context.getString(R.string.port_protocol_tcp));
        linkedHashMap.put(EnumTMPPortForwardingProtocol.UDP, context.getString(R.string.port_protocol_udp));
        this.f62785a = list;
        this.f62788d = enumTMPPortForwardingProtocol;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol = this.f62785a.get(i10);
        cVar.T().getTitle().setText(this.f62786b.get(enumTMPPortForwardingProtocol));
        cVar.T().setActionChecked(this.f62788d == enumTMPPortForwardingProtocol);
        cVar.T().setTag(enumTMPPortForwardingProtocol);
        cVar.T().setOnClickListener(this.f62787c);
        if (i10 == getItemCount() - 1) {
            cVar.T().K(false);
        }
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void g(View.OnClickListener onClickListener) {
        this.f62787c = onClickListener;
    }

    public int getItemCount() {
        List<EnumTMPPortForwardingProtocol> list = this.f62785a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        this.f62788d = enumTMPPortForwardingProtocol;
        notifyDataSetChanged();
    }
}
