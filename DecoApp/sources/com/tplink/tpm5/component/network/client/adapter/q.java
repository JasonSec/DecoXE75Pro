package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.Iterator;
import java.util.List;
import kj.a;
import sb.c;
import sb.d;

public class q extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f72343a;

    /* renamed from: b  reason: collision with root package name */
    private List<a> f72344b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f72345c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f72346d;

    /* renamed from: e  reason: collision with root package name */
    private c f72347e;

    public q(List<a> list, boolean z10) {
        this.f72344b = list;
        this.f72343a = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(e eVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f72347e == null) {
            this.f72347e = new c();
        }
        if (!this.f72347e.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientBlockListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72346d) != null) {
            onClickListener.onClick(eVar.T().getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        View.OnClickListener onClickListener;
        if (this.f72347e == null) {
            this.f72347e = new c();
        }
        if (!this.f72347e.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientBlockListAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f72346d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m(View view) {
        View.OnLongClickListener onLongClickListener = this.f72345c;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n(a aVar, Context context, e eVar) {
        if (aVar.f() == null || aVar.f().equals("")) {
            return context.getString(R.string.mp_qos_dpi_mac_address, new Object[]{aVar.e().replace("-", "")});
        }
        return g.s(eVar.T().getTitle().getText().toString(), context.getString(R.string.mp_qos_dpi_mac_address, new Object[]{aVar.e().replace("-", "")}));
    }

    public int getItemCount() {
        List<a> list = this.f72344b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<a> j() {
        return this.f72344b;
    }

    /* renamed from: p */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        View view;
        View.OnClickListener onClickListener;
        a aVar = this.f72344b.get(i10);
        Context context = eVar.T().getContext();
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f72344b.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().setStartIcon(aVar.c() != null ? b.C(aVar.c()) : b.r(aVar.b()));
        eVar.T().getEndIcon().setImageResource(R.drawable.svg_unblock);
        if (aVar.f() == null || aVar.f().equals("")) {
            eVar.T().getTitle().setText(aVar.e());
            eVar.T().getContent().setVisibility(8);
        } else {
            eVar.T().getTitle().setText(aVar.f());
            eVar.T().setContentText(aVar.e());
            eVar.T().getContent().setVisibility(0);
        }
        if (this.f72343a) {
            eVar.T().getEndIcon().setVisibility(8);
        } else {
            eVar.T().getEndIcon().setVisibility(0);
            eVar.f13134a.setTag(aVar);
            eVar.T().getEndIcon().setTag(aVar);
            if (g.q(context)) {
                view = eVar.T();
                onClickListener = new l(this, eVar);
            } else {
                view = eVar.T().getEndIcon();
                onClickListener = new m(this);
            }
            view.setOnClickListener(onClickListener);
            eVar.f13134a.setOnLongClickListener(new n(this));
        }
        g.g(eVar.T()).r(new o(aVar, context, eVar)).h(new p(context));
    }

    @NonNull
    /* renamed from: q */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        ExtensionsKt.n0(S.T(), (Integer) null, Integer.valueOf(nk.b.i(viewGroup.getContext())));
        return S;
    }

    public void r(String str) {
        Iterator<a> it2 = this.f72344b.iterator();
        while (true) {
            if (it2.hasNext()) {
                a next = it2.next();
                if (next != null && next.e() != null && next.e().equalsIgnoreCase(str)) {
                    it2.remove();
                    break;
                }
            } else {
                break;
            }
        }
        notifyDataSetChanged();
    }

    public void s(List<a> list) {
        this.f72344b = list;
        notifyDataSetChanged();
    }

    public void t(View.OnClickListener onClickListener) {
        this.f72346d = onClickListener;
    }

    public void u(View.OnLongClickListener onLongClickListener) {
        this.f72345c = onLongClickListener;
    }
}
