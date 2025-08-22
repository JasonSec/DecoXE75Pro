package vh;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import sb.d;

public class g extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingProtocol, String> f68236a;

    /* renamed from: b  reason: collision with root package name */
    private final List<EnumTMPPortForwardingProtocol> f68237b;

    /* renamed from: c  reason: collision with root package name */
    private EnumTMPPortForwardingProtocol f68238c;

    /* renamed from: d  reason: collision with root package name */
    private a f68239d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f68240e;

    public interface a {
        void a(String str);
    }

    public g(@NonNull Context context, EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f68236a = linkedHashMap;
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol2 = EnumTMPPortForwardingProtocol.ALL;
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol3 = EnumTMPPortForwardingProtocol.TCP;
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol4 = EnumTMPPortForwardingProtocol.UDP;
        this.f68237b = Arrays.asList(new EnumTMPPortForwardingProtocol[]{enumTMPPortForwardingProtocol2, enumTMPPortForwardingProtocol3, enumTMPPortForwardingProtocol4});
        this.f68238c = enumTMPPortForwardingProtocol;
        linkedHashMap.put(enumTMPPortForwardingProtocol2, context.getString(R.string.port_protocol_tcp_and_udp));
        linkedHashMap.put(enumTMPPortForwardingProtocol3, context.getString(R.string.port_protocol_tcp));
        linkedHashMap.put(enumTMPPortForwardingProtocol4, context.getString(R.string.port_protocol_udp));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        if (this.f68240e == null) {
            this.f68240e = new sb.c();
        }
        if (!this.f68240e.b(d.b("com/tplink/tpm5/component/more/portforwarding/adapter/PortProtocolAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol = (EnumTMPPortForwardingProtocol) view.getTag();
            this.f68238c = enumTMPPortForwardingProtocol;
            a aVar = this.f68239d;
            if (aVar != null) {
                aVar.a(this.f68236a.get(enumTMPPortForwardingProtocol));
            }
            notifyDataSetChanged();
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        boolean z10 = true;
        cVar.T().K(i10 != getItemCount() - 1);
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol = this.f68237b.get(i10);
        cVar.T().getTitle().setText(this.f68236a.get(this.f68237b.get(i10)));
        TPRadioButton actionRadio = cVar.T().getActionRadio();
        if (enumTMPPortForwardingProtocol != this.f68238c) {
            z10 = false;
        }
        actionRadio.setChecked(z10);
        cVar.T().setTag(enumTMPPortForwardingProtocol);
        cVar.T().setOnClickListener(new f(this));
    }

    public int getItemCount() {
        return this.f68237b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void i(a aVar) {
        this.f68239d = aVar;
    }
}
