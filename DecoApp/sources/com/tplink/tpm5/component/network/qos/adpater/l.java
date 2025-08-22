package com.tplink.tpm5.component.network.qos.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.qg;
import java.util.List;
import sb.c;
import sb.d;

public class l extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientBean> f74309a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f74310b;

    /* renamed from: c  reason: collision with root package name */
    private a f74311c;

    /* renamed from: d  reason: collision with root package name */
    private c f74312d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    public static class b extends RecyclerView.a0 {
        final qg I;

        public b(qg qgVar) {
            super(qgVar.getRoot());
            this.I = qgVar;
        }
    }

    public l(Context context, List<ClientBean> list) {
        this.f74310b = context;
        this.f74309a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f74312d == null) {
            this.f74312d = new c();
        }
        if (!this.f74312d.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosAviraPriorityListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f74311c.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean h(View view) {
        this.f74311c.a(view);
        return true;
    }

    public int getItemCount() {
        List<ClientBean> list = this.f74309a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        ClientBean clientBean = this.f74309a.get(i10);
        boolean z10 = false;
        bVar.I.getRoot().getTag().setVisibility(0);
        bVar.I.getRoot().getTitle().setText(com.tplink.tpm5.util.extensions.b.n(clientBean, bVar.I.getRoot().getContext()));
        bVar.I.getRoot().getContent().setText(clientBean.getMac());
        bVar.I.getRoot().getStartIcon().setVisibility(0);
        bVar.I.getRoot().getTitle().setEnabled(clientBean.isOnline());
        bVar.I.getRoot().getContent().setEnabled(clientBean.isOnline());
        bVar.I.getRoot().getDetail().setEnabled(clientBean.isOnline());
        bVar.I.getRoot().getStartIcon().setImageResource(clientBean.isOnline() ? com.tplink.tpm5.util.extensions.b.q(clientBean.getClientType()) : com.tplink.tpm5.util.extensions.b.r(clientBean.getClientType()));
        if (ExtensionsKt.C(this.f74310b, clientBean.getMac(), clientBean.getIp())) {
            bVar.I.getRoot().setLabelText((int) R.string.common_me);
        } else {
            bVar.I.getRoot().setLabelText((String) null);
        }
        int intValue = clientBean.getTimePeriod() == null ? 0 : clientBean.getTimePeriod().intValue() / 3600;
        if (intValue > 0) {
            bVar.I.getRoot().getTag().setText(this.f74310b.getString(R.string.homecare_qos_hour, new Object[]{String.valueOf(intValue)}));
            long remainTime = (long) clientBean.getRemainTime();
            if (clientBean.getRemainTime() < 0 || remainTime > ((long) (intValue * 60 * 60))) {
                bVar.I.getRoot().getDetail().setVisibility(8);
            } else {
                bVar.I.getRoot().getDetail().setText(this.f74310b.getString(R.string.client_duration_remain) + ' ' + q7.i(this.f74310b, ((int) remainTime) / 60));
                bVar.I.getRoot().getDetail().setVisibility(0);
            }
        } else {
            bVar.I.getRoot().getDetail().setVisibility(8);
            bVar.I.getRoot().getTag().setText(this.f74310b.getString(R.string.client_duration_always));
        }
        bVar.I.getRoot().getTag().setEnabled(true);
        TPThreeLineItemView b10 = bVar.I.getRoot();
        if (i10 + 1 != getItemCount()) {
            z10 = true;
        }
        b10.K(z10);
        if (this.f74311c != null) {
            bVar.I.getRoot().setTag(clientBean);
            bVar.I.getRoot().setOnClickListener(new j(this));
            bVar.I.getRoot().setOnLongClickListener(new k(this));
        }
    }

    @NonNull
    /* renamed from: j */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(qg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void k(a aVar) {
        this.f74311c = aVar;
    }
}
