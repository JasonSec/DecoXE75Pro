package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;
import sb.c;
import sb.d;

public class o extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SelectClientBean> f74322a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f74323b;

    /* renamed from: c  reason: collision with root package name */
    private a f74324c;

    /* renamed from: d  reason: collision with root package name */
    private c f74325d;

    public interface a {
        void a(CheckBox checkBox, boolean z10, String str);
    }

    public o(Context context, List<SelectClientBean> list) {
        this.f74323b = context;
        this.f74322a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(e eVar, SelectClientBean selectClientBean, ClientBean clientBean, View view) {
        if (this.f74325d == null) {
            this.f74325d = new c();
        }
        if (!this.f74325d.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosAviraSelectListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().getActionCheckbox().toggle();
            selectClientBean.setSelected(eVar.T().getActionCheckbox().isChecked());
            a aVar = this.f74324c;
            if (aVar != null) {
                aVar.a(eVar.T().getActionCheckbox(), eVar.T().getActionCheckbox().isChecked(), clientBean.getMac());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h(e eVar, ClientBean clientBean, String str, String str2) {
        return g.s(eVar.T().getTitle().getText().toString(), this.f74323b.getString(R.string.easy_mesh_device_mac, new Object[]{clientBean.getMac().replace("-", "")}), str, str2);
    }

    public int getItemCount() {
        List<SelectClientBean> list = this.f74322a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        Context context;
        int i11;
        SelectClientBean selectClientBean = this.f74322a.get(i10);
        ClientBean clientBean = selectClientBean.getClientBean();
        if (clientBean != null) {
            eVar.T().getTitle().setText(b.n(clientBean, eVar.T().getContext()));
            eVar.T().setContentText(clientBean.getMac());
            eVar.T().setActionChecked(selectClientBean.isSelected());
            int q10 = clientBean.isOnline() ? b.q(clientBean.getClientType()) : b.r(clientBean.getClientType());
            LinkedDeviceBean linkedDeviceInfo = clientBean.isOnline() ? clientBean.getLinkedDeviceInfo() : null;
            ClientSampleModel clientModel = selectClientBean.getClientModel();
            eVar.T().getStartIcon().setVisibility(0);
            ExtensionsKt.h0(clientModel, q10, eVar.T());
            ExtensionsKt.m0(linkedDeviceInfo, eVar);
            if (ExtensionsKt.C(this.f74323b, clientBean.getMac(), clientBean.getIp())) {
                eVar.T().setLabelText((int) R.string.common_me);
            } else {
                eVar.T().setLabelText((String) null);
            }
            eVar.T().getActionCheckbox().setClickable(false);
            eVar.T().K(i10 + 1 != getItemCount());
            eVar.T().setOnClickListener(new m(this, eVar, selectClientBean, clientBean));
            String str = "";
            if (clientBean.isOnline()) {
                LinkedDeviceSampleModel S = clientModel.S();
                if (S != null) {
                    str = this.f74323b.getString(R.string.mp_qos_dpi_signal_strength, new Object[]{Integer.valueOf(S.k())});
                }
                if (clientModel.Q() != null) {
                    Context context2 = this.f74323b;
                    str = g.s(context2.getString(R.string.mp_qos_dpi_connect_network_type, new Object[]{context2.getString(clientModel.Q().intValue())}), str);
                }
                context = this.f74323b;
                i11 = R.string.common_online;
            } else {
                context = this.f74323b;
                i11 = R.string.common_offline;
            }
            g.g(eVar.T()).r(new n(this, eVar, clientBean, context.getString(i11), str));
        }
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        return S;
    }

    public void k(a aVar) {
        this.f74324c = aVar;
    }
}
