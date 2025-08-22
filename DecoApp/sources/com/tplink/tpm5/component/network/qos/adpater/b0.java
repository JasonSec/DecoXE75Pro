package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.rg;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class b0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientBean> f74277a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f74278b;

    /* renamed from: c  reason: collision with root package name */
    private a f74279c;

    /* renamed from: d  reason: collision with root package name */
    private c f74280d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    public static class b extends RecyclerView.a0 {
        final rg I;

        public b(rg rgVar) {
            super(rgVar.getRoot());
            this.I = rgVar;
        }
    }

    public b0(Context context, List<ClientBean> list) {
        this.f74278b = context;
        this.f74277a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f74280d == null) {
            this.f74280d = new c();
        }
        if (!this.f74280d.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosPriorityListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f74279c.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean k(View view) {
        this.f74279c.a(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l(b bVar, ClientBean clientBean, String str) {
        return g.s(bVar.I.getRoot().getTitle().getText().toString(), this.f74278b.getString(R.string.easy_mesh_device_mac, new Object[]{clientBean.getMac().replace("-", "")}), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 n(b bVar) {
        this.f74279c.a(bVar.I.getRoot());
        return null;
    }

    public int getItemCount() {
        List<ClientBean> list = this.f74277a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        String str;
        ClientBean clientBean = this.f74277a.get(i10);
        bVar.I.getRoot().getTitle().setText(com.tplink.tpm5.util.extensions.b.n(clientBean, bVar.I.getRoot().getContext()));
        bVar.I.getRoot().setContentText(clientBean.getMac());
        bVar.I.getRoot().getStartIcon().setVisibility(0);
        bVar.I.getRoot().getTitle().setEnabled(clientBean.isOnline());
        bVar.I.getRoot().getContent().setEnabled(clientBean.isOnline());
        bVar.I.getRoot().getStartIcon().setImageResource(clientBean.isOnline() ? com.tplink.tpm5.util.extensions.b.q(clientBean.getClientType()) : com.tplink.tpm5.util.extensions.b.r(clientBean.getClientType()));
        bVar.I.getRoot().getTag().setVisibility(0);
        bVar.I.getRoot().getTag().setText(q7.A(this.f74278b, clientBean.getRemainTime()));
        if (ExtensionsKt.C(this.f74278b, clientBean.getMac(), clientBean.getIp())) {
            bVar.I.getRoot().setLabelText((int) R.string.common_me);
        } else {
            bVar.I.getRoot().setLabelText((String) null);
        }
        bVar.I.getRoot().K(i10 + 1 != getItemCount());
        if (this.f74279c != null) {
            bVar.I.getRoot().setTag(clientBean);
            bVar.I.getRoot().setOnClickListener(new w(this));
            bVar.I.getRoot().setOnLongClickListener(new x(this));
        }
        if (clientBean.getRemainTime() == -1) {
            str = this.f74278b.getString(R.string.mp_qos_dpi_always_high_priority);
        } else {
            Context context = this.f74278b;
            str = context.getString(R.string.mp_qos_dpi_high_priority_remain_time, new Object[]{q7.B(context, clientBean.getRemainTime())});
        }
        g.g(bVar.I.getRoot()).g().r(new y(this, bVar, clientBean, str)).h(new z(bVar)).q(R.string.common_delete, this.f74278b.getString(R.string.common_delete), new a0(this, bVar));
    }

    @NonNull
    /* renamed from: p */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(rg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void q(a aVar) {
        this.f74279c = aVar;
    }
}
