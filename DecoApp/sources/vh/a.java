package vh;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.portforwarding.bean.PortDevice;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<PortDevice> f68226a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68227b = null;

    public a(List<PortDevice> list) {
        this.f68226a = list;
    }

    private int e(String str) {
        return b.q(str);
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        if (i10 == getItemCount() - 1) {
            eVar.T().K(false);
        }
        PortDevice portDevice = this.f68226a.get(i10);
        eVar.T().getStartIcon().setImageResource(e(portDevice.getClientType()));
        eVar.T().getStartIcon().setVisibility(0);
        ExtensionsKt.h0(portDevice.getClientModel(), portDevice.isOnline() ? b.q(portDevice.getClientType()) : b.r(portDevice.getClientType()), eVar.T());
        if (!portDevice.isOnline() || !ExtensionsKt.C(eVar.T().getContext(), portDevice.getMac(), portDevice.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
        eVar.T().getTitle().setText(b.n(new ClientBean(portDevice.getName(), portDevice.getClientType()), eVar.T().getContext()));
        eVar.T().setContentText(portDevice.getIp());
        eVar.T().getActionRadio().setChecked(portDevice.isSelected());
        eVar.T().getActionRadio().setClickable(false);
        eVar.f13134a.setTag(portDevice);
        eVar.f13134a.setOnClickListener(this.f68227b);
    }

    @NonNull
    /* renamed from: g */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public int getItemCount() {
        List<PortDevice> list = this.f68226a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(View.OnClickListener onClickListener) {
        this.f68227b = onClickListener;
    }
}
