package com.tplink.tpm5.component.network.qos.adpater;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.util.ArrayList;
import java.util.List;
import k8.y;

public class v extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientBean> f74344a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f74345b;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public y I;

        a(y yVar) {
            super(yVar.getRoot());
            this.I = yVar;
        }
    }

    public v(List<ClientBean> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        this.f74344a = arrayList;
        arrayList.addAll(list);
        this.f74345b = z10;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        String str;
        TextView textView;
        ViewGroup.LayoutParams layoutParams = aVar.I.f48620b.getLayoutParams();
        ClientBean clientBean = this.f74344a.get(i10);
        if (this.f74345b) {
            layoutParams.width = com.tplink.libtputility.platform.a.b(aVar.f13134a.getContext(), 70.0f);
            textView = aVar.I.f48620b;
            str = b7.a.b(aVar.f13134a.getContext(), clientBean.getName(), clientBean.getClientType());
        } else {
            layoutParams.width = com.tplink.libtputility.platform.a.b(aVar.f13134a.getContext(), 44.0f);
            textView = aVar.I.f48620b;
            str = "";
        }
        textView.setText(str);
        aVar.I.f48620b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, b7.a.d(clientBean.getClientType(), clientBean.getOnline().booleanValue()), 0, 0);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(y.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return this.f74344a.size();
    }
}
