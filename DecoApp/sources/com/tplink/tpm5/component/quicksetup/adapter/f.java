package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class f extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private int f76343a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f76344b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76345c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f76346d;

    public f(List<Integer> list, Integer num) {
        this.f76344b = list;
        this.f76343a = num.intValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h(c cVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10 && z11) {
            cVar.T().performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        if (this.f76346d == null) {
            this.f76346d = new sb.c();
        }
        if (!this.f76346d.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/IPv6CommonSelectAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            Integer num = (Integer) view.getTag();
            if (num != null) {
                this.f76343a = num.intValue();
                notifyDataSetChanged();
            }
            View.OnClickListener onClickListener = this.f76345c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int g() {
        return this.f76343a;
    }

    public int getItemCount() {
        List<Integer> list = this.f76344b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        Integer num = this.f76344b.get(i10);
        Context context = cVar.T().getContext();
        cVar.T().setTag(num);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setActionCheckedChangeListener(new d(cVar));
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setOnClickListener(new e(this));
        cVar.T().getTitle().setText(context.getString(num.intValue()));
        cVar.T().setActionChecked(num.equals(Integer.valueOf(this.f76343a)));
    }

    @NonNull
    /* renamed from: k */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f76345c = onClickListener;
    }
}
