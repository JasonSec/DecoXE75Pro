package com.tplink.tpm5.component.network.device.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import lj.g;
import sb.d;

public class i0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<g> f73231a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f73232b = null;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f73233c;

    public i0(List<g> list) {
        this.f73231a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f73233c == null) {
            this.f73233c = new sb.c();
        }
        if (!this.f73233c.b(d.b("com/tplink/tpm5/component/network/device/adapter/LocationNewVIAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f73232b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        g gVar = this.f73231a.get(i10);
        cVar.T().setTag(gVar);
        cVar.T().setOnClickListener(new h0(this));
        boolean z10 = false;
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getTitle().setText(gVar.b());
        cVar.T().setActionChecked(gVar.c());
        TPSingleLineItemView T = cVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
    }

    public int getItemCount() {
        List<g> list = this.f73231a;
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

    public void i(View.OnClickListener onClickListener) {
        this.f73232b = onClickListener;
    }
}
