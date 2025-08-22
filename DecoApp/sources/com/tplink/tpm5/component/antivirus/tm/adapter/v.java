package com.tplink.tpm5.component.antivirus.tm.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import java.util.List;
import sb.d;

public class v extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f59907a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f59908b = null;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f59909c = null;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f59910d;

    public v(List<String> list) {
        this.f59907a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(c cVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f59910d == null) {
            this.f59910d = new sb.c();
        }
        if (!this.f59910d.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityWhitelistAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f59909c) != null) {
            onClickListener.onClick(cVar.T().getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f59910d == null) {
            this.f59910d = new sb.c();
        }
        if (!this.f59910d.b(d.b("com/tplink/tpm5/component/antivirus/tm/adapter/SecurityWhitelistAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f59908b) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        List<String> list = this.f59907a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        Context context = cVar.T().getRootView().getContext();
        String str = this.f59907a.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().getEndIcon().setVisibility(0);
        cVar.T().getEndIcon().setImageResource(R.drawable.mp_svg_nav_more);
        cVar.T().getEndIcon().setTag(str);
        if (g.q(context)) {
            view = cVar.T();
            onClickListener = new s(this, cVar);
        } else {
            view = cVar.T().getEndIcon();
            onClickListener = new t(this);
        }
        view.setOnClickListener(onClickListener);
        g.g(cVar.T()).r(new u(context, str));
    }

    @NonNull
    /* renamed from: l */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(0);
        return S;
    }

    public void m(View.OnClickListener onClickListener) {
        this.f59909c = onClickListener;
    }

    public void n(View.OnClickListener onClickListener) {
        this.f59908b = onClickListener;
    }

    public void o(List<String> list) {
        this.f59907a.clear();
        this.f59907a.addAll(list);
        notifyDataSetChanged();
    }
}
