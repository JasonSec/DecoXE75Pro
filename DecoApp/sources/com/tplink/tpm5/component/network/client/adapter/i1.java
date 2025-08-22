package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.view.q7;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class i1 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f72276a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f72277b;

    /* renamed from: c  reason: collision with root package name */
    private int f72278c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f72279d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f72280e;

    /* renamed from: f  reason: collision with root package name */
    private c f72281f;

    public i1(Context context, List<Integer> list, int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        this.f72277b = arrayList;
        this.f72276a = context;
        arrayList.clear();
        arrayList.addAll(list);
        this.f72278c = i10;
        this.f72279d = z10;
        this.f72280e = z11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(int i10, View view) {
        if (this.f72281f == null) {
            this.f72281f = new c();
        }
        if (!this.f72281f.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientSortTypeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f72278c = this.f72277b.get(i10).intValue();
            notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(e eVar) {
        return g.s(eVar.T().getTitle().getText().toString(), (TextUtils.isEmpty(eVar.T().getContent().getContentDescription()) ? eVar.T().getContent().getText() : eVar.T().getContent().getContentDescription()).toString());
    }

    public int getItemCount() {
        return this.f72277b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int h() {
        return this.f72278c;
    }

    public String i(int i10) {
        Context context;
        int i11;
        if (i10 == 1) {
            context = this.f72276a;
            i11 = R.string.client_sort_type_network_type;
        } else if (i10 == 2) {
            context = this.f72276a;
            i11 = R.string.client_sort_type_connection_type;
        } else if (i10 == 3) {
            context = this.f72276a;
            i11 = R.string.client_sort_type_client_type;
        } else if (i10 == 4) {
            context = this.f72276a;
            i11 = R.string.client_sort_type_ip_address;
        } else if (i10 != 5) {
            context = this.f72276a;
            i11 = R.string.client_sort_type_device_name;
        } else {
            context = this.f72276a;
            i11 = R.string.client_sort_type_mac_address;
        }
        return context.getString(i11);
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        TextView textView;
        int i11;
        Context context;
        int intValue = this.f72277b.get(i10).intValue();
        eVar.T().setActionChecked(this.f72278c == intValue);
        eVar.T().getActionRadio().setClickable(false);
        eVar.T().getContent().setMaxLines(Integer.MAX_VALUE);
        eVar.T().K(i10 < this.f72277b.size() - 1);
        eVar.T().getTitle().setText(i(intValue));
        if (intValue != 1) {
            if (intValue == 2) {
                eVar.T().setContentText(this.f72276a.getString(R.string.client_sort_type_connection_type_desc));
                textView = eVar.T().getContent();
                str = q7.s(this.f72276a, eVar.T().getContent().getText().toString());
            } else if (intValue != 3) {
                if (intValue != 4) {
                }
                eVar.T().getContent().setVisibility(8);
            } else {
                TPTwoLineItemView T = eVar.T();
                if (this.f72280e) {
                    context = this.f72276a;
                    i11 = R.string.fing_client_sort_type_client_type_desc;
                } else {
                    context = this.f72276a;
                    i11 = R.string.client_sort_type_client_type_desc;
                }
                T.setContentText(context.getString(i11));
                textView = eVar.T().getContent();
                str = eVar.T().getContent().getText().toString().replace(this.f72276a.getString(R.string.client_sort_device_type_pc), this.f72276a.getString(R.string.client_sort_device_type_pc_full_name));
            }
            textView.setContentDescription(str);
        } else {
            Context context2 = this.f72276a;
            Object[] objArr = new Object[1];
            objArr[0] = context2.getString(this.f72279d ? R.string.client_sort_type_network_type_main_iot_guest : R.string.client_sort_type_network_type_main_guest);
            eVar.T().setContentText(context2.getString(R.string.client_sort_type_network_type_desc, objArr));
        }
        eVar.T().setOnClickListener(new f1(this, i10));
        g.g(eVar.T()).r(new g1(eVar)).f(new h1(eVar));
    }

    @NonNull
    /* renamed from: n */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }
}
