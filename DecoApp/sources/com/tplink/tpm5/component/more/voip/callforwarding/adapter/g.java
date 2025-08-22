package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class g extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f68600a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68601b;

    /* renamed from: c  reason: collision with root package name */
    private String f68602c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f68603d;

    public g(List<String> list) {
        this.f68600a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, View view) {
        if (this.f68603d == null) {
            this.f68603d = new sb.c();
        }
        if (!this.f68603d.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/adapter/CallTypeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            j(str);
            this.f68601b.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68600a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        String str = this.f68600a.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().getActionRadio().setClickable(false);
        if (this.f68601b != null) {
            cVar.f13134a.setTag(str);
            cVar.f13134a.setOnClickListener(new f(this, str));
        }
        cVar.T().getActionRadio().setChecked(str.equals(this.f68602c));
    }

    public int getItemCount() {
        List<String> list = this.f68600a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void i(List<String> list) {
        this.f68600a = list;
        notifyDataSetChanged();
    }

    public void j(String str) {
        this.f68602c = str;
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f68601b = onClickListener;
    }
}
