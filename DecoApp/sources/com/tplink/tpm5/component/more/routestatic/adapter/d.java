package com.tplink.tpm5.component.more.routestatic.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import di.a;
import java.util.List;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f64632a;

    /* renamed from: b  reason: collision with root package name */
    private String f64633b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f64634c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f64635d;

    public d(List<String> list, String str) {
        this.f64632a = list;
        this.f64633b = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(String str, View view) {
        if (this.f64635d == null) {
            this.f64635d = new sb.c();
        }
        if (!this.f64635d.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/adapter/RouteStaticInterfaceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            k(str);
            View.OnClickListener onClickListener = this.f64634c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public String f() {
        return this.f64633b;
    }

    public int getItemCount() {
        List<String> list = this.f64632a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f64632a.get(i10);
        cVar.T().setTitleText(a.a(str));
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setTag(str);
        cVar.T().setOnClickListener(new c(this, str));
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setActionChecked(str.equals(this.f64633b));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(List<String> list) {
        this.f64632a = list;
        notifyDataSetChanged();
    }

    public void k(String str) {
        this.f64633b = str;
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f64634c = onClickListener;
    }
}
