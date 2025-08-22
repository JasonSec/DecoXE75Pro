package bg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ConnectionAlertBean> f53681a;

    /* renamed from: b  reason: collision with root package name */
    private final List<NotificationClientBean> f53682b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f53683c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f53684d;

    public e(List<ConnectionAlertBean> list) {
        this.f53681a = list;
    }

    private String h(String str) {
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
    public static /* synthetic */ String j(String str) {
        return str;
    }

    private void n(com.tplink.design.list.e eVar, ConnectionAlertBean connectionAlertBean) {
        ExtensionsKt.h0(connectionAlertBean.m(), connectionAlertBean.w() ? a.f(connectionAlertBean.u(), connectionAlertBean.E()) : a.d(connectionAlertBean.u(), connectionAlertBean.E()), eVar.T());
        if (connectionAlertBean.w() || !connectionAlertBean.E() || !ExtensionsKt.C(eVar.T().getContext(), h(connectionAlertBean.t()), connectionAlertBean.s())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
    }

    public void f(NotificationClientBean notificationClientBean) {
        for (NotificationClientBean clientId : this.f53682b) {
            if (Objects.equals(clientId.getClientId(), notificationClientBean.getClientId())) {
                return;
            }
        }
        this.f53682b.add(notificationClientBean);
        notifyDataSetChanged();
    }

    public List<ConnectionAlertBean> g() {
        return this.f53681a;
    }

    public int getItemCount() {
        List<ConnectionAlertBean> list = this.f53681a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<NotificationClientBean> i() {
        return this.f53682b;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        ConnectionAlertBean connectionAlertBean = this.f53681a.get(i10);
        Context context = eVar.T().getContext();
        eVar.T().getTitle().setText(connectionAlertBean.getName() == null ? connectionAlertBean.p() == null ? context.getString(R.string.common_unknown_device) : connectionAlertBean.p() : connectionAlertBean.getName());
        eVar.T().K(i10 < getItemCount() - 1);
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        NotificationClientBean k10 = connectionAlertBean.k();
        eVar.T().getActionLoading().setVisibility(this.f53682b.contains(k10) ? 0 : 8);
        eVar.T().setEnabled(!this.f53682b.contains(k10));
        List<Integer> clientStatusList = k10.getClientStatusList();
        boolean contains = clientStatusList.contains(0);
        int i11 = R.string.common_online;
        String string = contains ? clientStatusList.contains(1) ? context.getString(R.string.device_status_online_and_offline) : context.getString(R.string.common_online) : clientStatusList.contains(1) ? context.getString(R.string.common_offline) : null;
        Integer alertMethod = k10.getAlertMethod();
        int i12 = R.string.alert_action_push_notifications;
        String string2 = context.getString((alertMethod == null || k10.getAlertMethod().intValue() == 1) ? R.string.alert_action_push_notifications : R.string.common_email);
        if (!(k10.getAlertMethod() == null || k10.getAlertMethod().intValue() == 1)) {
            i12 = R.string.alert_action_email_alerts;
        }
        String string3 = context.getString(i12);
        TPTwoLineItemView T = eVar.T();
        if (string != null) {
            string2 = context.getString(R.string.two_placeholder_format, new Object[]{string, string2});
        }
        T.setContentText(string2);
        eVar.T().getStartIcon().setVisibility(0);
        n(eVar, connectionAlertBean);
        eVar.T().setTag(connectionAlertBean);
        eVar.T().setOnClickListener(this.f53683c);
        eVar.T().setOnLongClickListener(this.f53684d);
        String charSequence = eVar.T().getTitle().getText().toString();
        if (string != null) {
            charSequence = g.s(charSequence, context.getString(R.string.more_connection_alerts_known_device_item_label, new Object[]{string}));
        }
        if (!connectionAlertBean.E()) {
            i11 = R.string.common_offline;
        }
        g.g(eVar.T()).r(new d(g.s(charSequence, string3, context.getString(i11))));
    }

    @NonNull
    /* renamed from: l */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void m(ConnectionAlertBean connectionAlertBean) {
        this.f53681a.remove(connectionAlertBean);
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f53683c = onClickListener;
    }

    public void p(View.OnLongClickListener onLongClickListener) {
        this.f53684d = onLongClickListener;
    }

    public void q(List<ConnectionAlertBean> list) {
        this.f53681a.clear();
        this.f53681a.addAll(list);
        notifyDataSetChanged();
    }
}
