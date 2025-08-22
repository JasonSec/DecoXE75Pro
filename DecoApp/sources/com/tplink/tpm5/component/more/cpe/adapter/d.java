package com.tplink.tpm5.component.more.cpe.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import java.util.Objects;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f61967a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f61968b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f61969c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f61970d;

    public d(List<String> list, String str) {
        this.f61967a = list;
        this.f61969c = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, c cVar, View view) {
        if (this.f61970d == null) {
            this.f61970d = new sb.c();
        }
        if (!this.f61970d.b(sb.d.b("com/tplink/tpm5/component/more/cpe/adapter/CellLockSettingAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f61969c = str;
            cVar.T().setTag(str);
            View.OnClickListener onClickListener = this.f61968b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f61967a.get(i10);
        cVar.T().setTitleText(str);
        boolean z10 = true;
        cVar.T().setActionMode(1);
        cVar.T().setActionChecked(Objects.equals(str, this.f61969c));
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setOnClickListener(new c(this, str, cVar));
        TPSingleLineItemView T = cVar.T();
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        ExtensionsKt.X(cVar, i10, getItemCount(), 0);
    }

    public int getItemCount() {
        return this.f61967a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void i(List<String> list) {
        this.f61967a = list;
        notifyDataSetChanged();
    }

    public void j(View.OnClickListener onClickListener) {
        this.f61968b = onClickListener;
    }
}
