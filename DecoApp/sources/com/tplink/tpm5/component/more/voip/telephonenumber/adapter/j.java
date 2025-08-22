package com.tplink.tpm5.component.more.voip.telephonenumber.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoipIspBean;
import java.util.List;
import sb.d;

public class j extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<VoipIspBean> f68982a;

    /* renamed from: b  reason: collision with root package name */
    private VoipIspBean f68983b;

    /* renamed from: c  reason: collision with root package name */
    private a f68984c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f68985d;

    public interface a {
        void a(View view);
    }

    public j(List<VoipIspBean> list, VoipIspBean voipIspBean) {
        this.f68982a = list;
        this.f68983b = voipIspBean;
    }

    private boolean g(VoipIspBean voipIspBean) {
        if (voipIspBean == null || this.f68983b == null) {
            return false;
        }
        if (!"custom".equals(voipIspBean.getType()) || !"custom".equals(this.f68983b.getType())) {
            return "isp".equals(voipIspBean.getType()) && voipIspBean.getName().equals(this.f68983b.getName());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f68985d == null) {
            this.f68985d = new sb.c();
        }
        if (!this.f68985d.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/adapter/VoipIspAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f68984c.a(view);
        }
    }

    public VoipIspBean f() {
        return this.f68983b;
    }

    public int getItemCount() {
        List<VoipIspBean> list = this.f68982a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        VoipIspBean voipIspBean = this.f68982a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68982a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText("isp".equals(voipIspBean.getType()) ? voipIspBean.getName() : cVar.f13134a.getContext().getString(R.string.client_type_other));
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getActionRadio().setChecked(g(voipIspBean));
        if (this.f68984c != null) {
            cVar.f13134a.setTag(voipIspBean);
            cVar.f13134a.setOnClickListener(new i(this));
        }
    }

    @NonNull
    /* renamed from: j */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void k(a aVar) {
        this.f68984c = aVar;
    }

    public void l(VoipIspBean voipIspBean) {
        this.f68983b = voipIspBean;
        notifyDataSetChanged();
    }
}
