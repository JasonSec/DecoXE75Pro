package oh;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.EnumClientConnectionType;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.macclone.bean.MacCloneClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import sb.c;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f67501a = null;

    /* renamed from: b  reason: collision with root package name */
    private final List<MacCloneClientBean> f67502b;

    /* renamed from: c  reason: collision with root package name */
    private int f67503c = -1;

    /* renamed from: d  reason: collision with root package name */
    private c f67504d;

    public d(List<MacCloneClientBean> list) {
        this.f67502b = list;
    }

    private String g(Context context, MacCloneClientBean macCloneClientBean) {
        if (macCloneClientBean == null || macCloneClientBean.getClientModel() == null || macCloneClientBean.getClientModel().S() == null) {
            return "";
        }
        LinkedDeviceSampleModel S = macCloneClientBean.getClientModel().S();
        if (S.i() == null) {
            return "";
        }
        if (S.i().contains(EnumClientConnectionType.WIRED)) {
            return context.getString(R.string.client_list_connection_type_wired_label);
        }
        return g.s(context.getString(R.string.client_list_connection_type_wireless_label), context.getString(R.string.client_list_connection_signal_strength_label, new Object[]{Integer.valueOf(S.k())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(e eVar, int i10, View view) {
        if (this.f67504d == null) {
            this.f67504d = new c();
        }
        if (!this.f67504d.b(sb.d.b("com/tplink/tpm5/component/more/macclone/adapter/MacCloneClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().setActionChecked(true);
            this.f67501a.onClick(view);
            int i11 = this.f67503c;
            if (i11 >= 0 && i11 < getItemCount()) {
                notifyItemChanged(this.f67503c);
            }
            this.f67503c = i10;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i(MacCloneClientBean macCloneClientBean, String str, e eVar) {
        int i10 = macCloneClientBean.isOnline() ? R.string.common_online : R.string.common_offline;
        if (macCloneClientBean.isOnline() && ExtensionsKt.C(eVar.T().getContext(), macCloneClientBean.getMac(), macCloneClientBean.getIp())) {
            str = g.s(str, eVar.T().getContext().getString(R.string.client_list_me_label));
        }
        String s10 = g.s(str, eVar.T().getContext().getString(R.string.address_detail_mac_address), macCloneClientBean.getMac(), eVar.T().getContext().getString(i10));
        String g10 = g(eVar.T().getContext(), macCloneClientBean);
        if (TextUtils.isEmpty(g10)) {
            return s10;
        }
        return g.s(s10, g10);
    }

    public int getItemCount() {
        List<MacCloneClientBean> list = this.f67502b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        MacCloneClientBean macCloneClientBean = this.f67502b.get(i10);
        boolean z10 = true;
        eVar.T().setActionMode(1);
        int q10 = macCloneClientBean.isOnline() ? b.q(macCloneClientBean.getClientType()) : b.r(macCloneClientBean.getClientType());
        ClientSampleModel clientModel = macCloneClientBean.getClientModel();
        eVar.T().getStartIcon().setVisibility(0);
        ExtensionsKt.h0(clientModel, q10, eVar.T());
        ExtensionsKt.i0(clientModel, eVar);
        if (!macCloneClientBean.isOnline() || !ExtensionsKt.C(eVar.T().getContext(), macCloneClientBean.getMac(), macCloneClientBean.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
        String n10 = b.n(new ClientBean(macCloneClientBean.getName(), macCloneClientBean.getClientType()), eVar.T().getContext());
        eVar.T().getTitle().setText(n10);
        eVar.T().setContentText(macCloneClientBean.getMac());
        eVar.T().setActionChecked(macCloneClientBean.isSelected());
        eVar.T().getActionRadio().setClickable(false);
        eVar.T().setTag(macCloneClientBean);
        eVar.T().setOnClickListener(new a(this, eVar, i10));
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        g.g(eVar.T()).r(new b(this, macCloneClientBean, n10, eVar)).f(new c(macCloneClientBean));
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void l(View.OnClickListener onClickListener) {
        this.f67501a = onClickListener;
    }
}
