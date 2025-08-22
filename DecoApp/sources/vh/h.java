package vh;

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

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<PortService> f68241a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, String> f68242b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f68243c = null;

    public h(@NonNull Context context, List<PortService> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f68242b = linkedHashMap;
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
        this.f68241a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        PortService portService = this.f68241a.get(i10);
        cVar.T().getTitle().setText(this.f68242b.get(portService.b()));
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setActionChecked(portService.c());
        cVar.T().setTag(portService);
        cVar.T().setOnClickListener(this.f68243c);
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
        this.f68243c = onClickListener;
    }

    public int getItemCount() {
        List<PortService> list = this.f68241a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }
}
