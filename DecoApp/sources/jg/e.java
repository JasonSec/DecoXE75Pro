package jg;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<kg.a> f67077a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnLongClickListener f67078b;

    /* renamed from: c  reason: collision with root package name */
    private a f67079c;

    /* renamed from: d  reason: collision with root package name */
    private c f67080d;

    public interface a {
        void a(View view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        if (this.f67080d == null) {
            this.f67080d = new c();
        }
        if (!this.f67080d.b(d.b("com/tplink/tpm5/component/more/clientisolation/adapter/ClientIsolationAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67079c.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean j(View view) {
        this.f67078b.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        return this.f67077a.size();
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        int i11;
        kg.a aVar = this.f67077a.get(i10);
        ClientBean e10 = aVar.e();
        IotClientBean h10 = aVar.h();
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f67077a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        if (h10 != null) {
            i11 = h10.isOnline() ? b.z(h10) : b.B(h10);
            eVar.T().getStartIcon().setImportantForAccessibility(2);
            eVar.T().setTitleText(h10.getName());
            eVar.T().setContentText(ExtensionsKt.o(h10));
        } else if (e10 != null) {
            i11 = e10.isOnline() ? b.q(e10.getClientType()) : b.r(e10.getClientType());
            eVar.T().setTitleText(b.n(e10, eVar.T().getContext()));
            eVar.T().setContentText(e10.getMac());
        } else {
            i11 = R.drawable.svg_fing_client_other;
        }
        ExtensionsKt.h0(aVar.g(), i11, eVar.T());
        if (e10 == null || !e10.isOnline() || !ExtensionsKt.C(eVar.T().getContext(), e10.getMac(), e10.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
        eVar.T().setTag(aVar);
        if (g.q(eVar.T().getContext())) {
            if (this.f67079c != null) {
                eVar.T().setOnClickListener(new a(this));
            }
        } else if (this.f67078b != null) {
            eVar.T().setOnLongClickListener(new b(this));
        }
        g.g(eVar.T()).r(new c(eVar)).h(new d(eVar));
    }

    @NonNull
    /* renamed from: n */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void o(a aVar) {
        this.f67079c = aVar;
    }

    public void p(List<kg.a> list) {
        this.f67077a.clear();
        this.f67077a.addAll(list);
        notifyDataSetChanged();
    }

    public void q(View.OnLongClickListener onLongClickListener) {
        this.f67078b = onLongClickListener;
    }
}
