package com.tplink.apps.feature.smart.management.client.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private Context f40136a;

    /* renamed from: b  reason: collision with root package name */
    private List<Integer> f40137b;

    /* renamed from: c  reason: collision with root package name */
    private a f40138c;

    /* renamed from: d  reason: collision with root package name */
    private int f40139d = c.h.mp_iot_advanced_ipv6_address_type_auto;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f40140e;

    public interface a {
        void a(int i10, int i11);
    }

    public b(Context context, List<Integer> list) {
        this.f40136a = context;
        this.f40137b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(int i10, View view) {
        if (this.f40140e == null) {
            this.f40140e = new sb.c();
        }
        if (!this.f40140e.b(d.b("com/tplink/apps/feature/smart/management/client/adapter/SmartClientBandPriorityAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            int i11 = this.f40139d;
            k(i10);
            this.f40138c.a(i11, i10);
        }
    }

    public int f() {
        return this.f40139d;
    }

    public int getItemCount() {
        List<Integer> list = this.f40137b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        int intValue = this.f40137b.get(i10).intValue();
        TextView title = cVar.T().getTitle();
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f40136a.getString(intValue));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            Context context = this.f40136a;
            sb2.append(context.getString(c.h.mp_iot_common_str_with_parenthesis, new Object[]{context.getString(c.h.mp_iot_common_recommended)}));
            title.setText(sb2.toString());
        } else {
            title.setText(intValue);
        }
        cVar.T().getActionRadio().setClickable(false);
        if (this.f40138c != null) {
            cVar.T().setOnClickListener(new a(this, intValue));
        }
        if (intValue == this.f40139d) {
            cVar.T().setActionChecked(true);
        } else {
            cVar.T().setActionChecked(false);
        }
        int itemCount = getItemCount() - 1;
        TPSingleLineItemView T = cVar.T();
        if (i10 == itemCount) {
            T.K(false);
        } else {
            T.K(true);
        }
    }

    @NonNull
    /* renamed from: i */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        com.tplink.design.list.c S = com.tplink.design.list.c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(List<Integer> list) {
        this.f40137b = list;
        notifyDataSetChanged();
    }

    public void k(int i10) {
        this.f40139d = i10;
        notifyDataSetChanged();
    }

    public void l(a aVar) {
        this.f40138c = aVar;
    }
}
