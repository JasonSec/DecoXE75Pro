package jg;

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
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;
import kg.a;
import sb.c;
import sb.d;

public class h extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f67087a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f67088b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f67089c;

    /* renamed from: d  reason: collision with root package name */
    private c f67090d;

    /* access modifiers changed from: private */
    public /* synthetic */ void i(e eVar, View view) {
        if (this.f67090d == null) {
            this.f67090d = new c();
        }
        if (!this.f67090d.b(d.b("com/tplink/tpm5/component/more/clientisolation/adapter/ClientIsolationSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().getActionCheckbox().toggle();
            a aVar = (a) view.getTag();
            if (this.f67088b.contains(aVar)) {
                this.f67088b.remove(aVar);
            } else {
                this.f67088b.add(aVar);
            }
            View.OnClickListener onClickListener = this.f67089c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public void g() {
        this.f67088b.clear();
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f67087a.size();
    }

    public List<a> h() {
        return this.f67088b;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        LinkedDeviceBean linkedDeviceBean;
        int i11;
        int i12;
        Context context = eVar.T().getContext();
        a aVar = this.f67087a.get(i10);
        ClientBean e10 = aVar.e();
        IotClientBean h10 = aVar.h();
        eVar.T().K(i10 != this.f67087a.size() - 1);
        if (h10 != null) {
            i11 = h10.isOnline() ? b.z(h10) : b.B(h10);
            linkedDeviceBean = h10.isOnline() ? x.n(h10.getLinked_device_info()) : null;
            eVar.T().getStartIcon().setImportantForAccessibility(2);
            eVar.T().setTitleText(h10.getName());
            eVar.T().setContentText(ExtensionsKt.o(h10));
            eVar.T().setActionChecked(h10.isEnableIsolation());
        } else if (e10 != null) {
            i11 = e10.isOnline() ? b.q(e10.getClientType()) : b.r(e10.getClientType());
            linkedDeviceBean = e10.isOnline() ? e10.getLinkedDeviceInfo() : null;
            eVar.T().setTitleText(b.n(e10, eVar.T().getContext()));
            eVar.T().setContentText(e10.getMac());
            eVar.T().setActionChecked(e10.isEnableIsolation());
        } else {
            i11 = R.drawable.svg_fing_client_other;
            linkedDeviceBean = null;
        }
        ClientSampleModel g10 = aVar.g();
        ExtensionsKt.h0(g10, i11, eVar.T());
        ExtensionsKt.m0(linkedDeviceBean, eVar);
        if (e10 == null || !e10.isOnline() || !ExtensionsKt.C(eVar.T().getContext(), e10.getMac(), e10.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
        eVar.T().setTag(aVar);
        eVar.T().setActionChecked(this.f67088b.contains(aVar));
        eVar.T().getActionCheckbox().setClickable(false);
        eVar.T().setOnClickListener(new f(this, eVar));
        String str = "";
        if (g10.X()) {
            LinkedDeviceSampleModel S = g10.S();
            if (S != null) {
                str = context.getString(R.string.mp_qos_dpi_signal_strength, new Object[]{Integer.valueOf(S.k())});
            }
            if (g10.Q() != null) {
                str = g.s(context.getString(R.string.mp_qos_dpi_connect_network_type, new Object[]{context.getString(g10.Q().intValue())}), str);
            }
            i12 = R.string.common_online;
        } else {
            i12 = R.string.common_offline;
        }
        g.g(eVar.T()).r(new g(eVar, context, context.getString(i12), str));
    }

    @NonNull
    /* renamed from: l */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        return S;
    }

    public void m() {
        this.f67088b.clear();
        this.f67088b.addAll(this.f67087a);
        notifyDataSetChanged();
    }

    public void n(List<a> list) {
        this.f67088b.clear();
        this.f67087a.clear();
        this.f67087a.addAll(list);
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f67089c = onClickListener;
    }
}
