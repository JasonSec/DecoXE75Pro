package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.view.q7;
import java.util.List;
import sb.d;

public class k extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private Context f72297a;

    /* renamed from: b  reason: collision with root package name */
    private List<Integer> f72298b;

    /* renamed from: c  reason: collision with root package name */
    private a f72299c;

    /* renamed from: d  reason: collision with root package name */
    private int f72300d = R.string.advanced_ipv6_address_type_auto;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f72301e;

    public interface a {
        void a(int i10, int i11);
    }

    public k(Context context, List<Integer> list) {
        this.f72297a = context;
        this.f72298b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(int i10, View view) {
        if (this.f72301e == null) {
            this.f72301e = new sb.c();
        }
        if (!this.f72301e.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientBandPriorityAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            int i11 = this.f72300d;
            k(i10);
            this.f72299c.a(i11, i10);
        }
    }

    public int f() {
        return this.f72300d;
    }

    public int getItemCount() {
        List<Integer> list = this.f72298b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        int intValue = this.f72298b.get(i10).intValue();
        TextView title = cVar.T().getTitle();
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f72297a.getString(intValue));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            Context context = this.f72297a;
            sb2.append(context.getString(R.string.common_str_with_parenthesis, new Object[]{context.getString(R.string.common_recommended)}));
            title.setText(sb2.toString());
        } else {
            title.setText(intValue);
        }
        cVar.T().getActionRadio().setClickable(false);
        if (this.f72299c != null) {
            cVar.T().setOnClickListener(new j(this, intValue));
        }
        if (intValue == this.f72300d) {
            cVar.T().setActionChecked(true);
        } else {
            cVar.T().setActionChecked(false);
        }
        if (i10 == getItemCount() - 1) {
            cVar.T().K(false);
        } else {
            cVar.T().K(true);
        }
        cVar.T().getTitle().setContentDescription(q7.s(this.f72297a, cVar.T().getTitle().getText().toString()));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(List<Integer> list) {
        this.f72298b = list;
        notifyDataSetChanged();
    }

    public void k(int i10) {
        this.f72300d = i10;
        notifyDataSetChanged();
    }

    public void l(a aVar) {
        this.f72299c = aVar;
    }
}
