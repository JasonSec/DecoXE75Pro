package bg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import sb.d;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ConnectionAlertBean> f53676a;

    /* renamed from: b  reason: collision with root package name */
    private ConnectionAlertBean f53677b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f53678c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f53679d;

    public c(List<ConnectionAlertBean> list) {
        this.f53676a = list;
    }

    private String g(String str) {
        if (str.length() > 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        for (int i10 = 2; i10 < sb2.length(); i10 += 3) {
            sb2.insert(i10, "-");
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        if (this.f53679d == null) {
            this.f53679d = new sb.c();
        }
        if (!this.f53679d.b(d.b("com/tplink/tpm5/component/more/alert/adapter/ClientAlertAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f53677b = (ConnectionAlertBean) view.getTag();
            notifyDataSetChanged();
            View.OnClickListener onClickListener = this.f53678c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void m(e eVar, ConnectionAlertBean connectionAlertBean) {
        int i10;
        ClientSampleModel m10 = connectionAlertBean.m();
        if (connectionAlertBean.w()) {
            IotClientBean iotClientBean = new IotClientBean();
            i10 = connectionAlertBean.E() ? b.z(iotClientBean) : b.B(iotClientBean);
        } else {
            i10 = connectionAlertBean.E() ? b.q(connectionAlertBean.u()) : b.r(connectionAlertBean.u());
        }
        ExtensionsKt.h0(m10, i10, eVar.T());
        ExtensionsKt.i0(m10, eVar);
        if (connectionAlertBean.w() || !connectionAlertBean.E() || !ExtensionsKt.C(eVar.T().getContext(), g(connectionAlertBean.t()), connectionAlertBean.s())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
    }

    public int getItemCount() {
        List<ConnectionAlertBean> list = this.f53676a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public ConnectionAlertBean h() {
        return this.f53677b;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        Context context = eVar.T().getContext();
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        ConnectionAlertBean connectionAlertBean = this.f53676a.get(i10);
        m(eVar, connectionAlertBean);
        eVar.T().setActionChecked(connectionAlertBean.equals(this.f53677b));
        if (connectionAlertBean.getName() != null) {
            eVar.T().getTitle().setText(connectionAlertBean.getName());
        } else {
            eVar.T().getTitle().setText(R.string.common_unknown_device);
        }
        eVar.T().setContentText(g(connectionAlertBean.t()));
        eVar.T().K(i10 < getItemCount() - 1);
        eVar.T().setTag(connectionAlertBean);
        eVar.T().setOnClickListener(new a(this));
        String string = context.getString(connectionAlertBean.E() ? R.string.common_online : R.string.common_offline);
        String str = "";
        if (connectionAlertBean.E()) {
            ClientSampleModel m10 = connectionAlertBean.m();
            LinkedDeviceSampleModel S = m10.S();
            if (S != null) {
                str = context.getString(R.string.mp_qos_dpi_signal_strength, new Object[]{Integer.valueOf(S.k())});
            }
            if (m10.Q() != null) {
                str = g.s(context.getString(R.string.mp_qos_dpi_connect_network_type, new Object[]{context.getString(m10.Q().intValue())}), str);
            }
        }
        g.g(eVar.T()).r(new b(eVar, context, string, str));
    }

    @NonNull
    /* renamed from: l */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().getStartIcon().setVisibility(0);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void n(View.OnClickListener onClickListener) {
        this.f53678c = onClickListener;
    }

    public void o(List<ConnectionAlertBean> list) {
        this.f53676a.clear();
        this.f53676a.addAll(list);
        notifyDataSetChanged();
    }
}
