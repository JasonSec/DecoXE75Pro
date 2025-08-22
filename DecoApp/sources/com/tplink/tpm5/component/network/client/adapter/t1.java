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

public class t1 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<a> f72369a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnLongClickListener f72370b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f72371c;

    /* renamed from: d  reason: collision with root package name */
    private Context f72372d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f72373e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f72374f;

    /* renamed from: g  reason: collision with root package name */
    private c f72375g;

    public t1(Context context, List<a> list, boolean z10) {
        this.f72372d = context;
        this.f72369a = list;
        this.f72374f = z10;
    }

    private boolean m(a aVar) {
        return ExtensionsKt.C(this.f72372d, aVar.e(), aVar.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(e eVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f72375g == null) {
            this.f72375g = new c();
        }
        if (!this.f72375g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientWhiteListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72371c) != null) {
            onClickListener.onClick(eVar.T().getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(View view) {
        View.OnClickListener onClickListener;
        if (this.f72375g == null) {
            this.f72375g = new c();
        }
        if (!this.f72375g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientWhiteListAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f72371c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p(a aVar, View view) {
        if (this.f72370b == null || m(aVar)) {
            return true;
        }
        this.f72370b.onLongClick(view);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(e eVar) {
        return this.f72372d.getString(R.string.mp_qos_dpi_mac_address, new Object[]{eVar.T().getContent().getText().toString().replace("-", "")});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String r(e eVar) {
        return g.s(eVar.T().getTitle().getText().toString(), this.f72372d.getString(R.string.mp_qos_dpi_mac_address, new Object[]{eVar.T().getContent().getText().toString().replace("-", "")}), eVar.T().getLabel().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        View.OnClickListener onClickListener;
        if (this.f72375g == null) {
            this.f72375g = new c();
        }
        if (!this.f72375g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientWhiteListAdapter", "lambda$onBindViewHolder$5", new Object[]{view})) && (onClickListener = this.f72371c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t() {
        return this.f72372d.getString(this.f72374f ? R.string.client_access_control_block_item_hint : R.string.client_access_control_white_item_hint);
    }

    public void A(View.OnLongClickListener onLongClickListener) {
        this.f72370b = onLongClickListener;
    }

    public int getItemCount() {
        List<a> list = this.f72369a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<a> l() {
        return this.f72369a;
    }

    /* renamed from: u */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        com.tplink.design.util.accessibility.d dVar;
        gm.a aVar;
        boolean z10 = true;
        ExtensionsKt.g0(eVar, !this.f72373e);
        a aVar2 = this.f72369a.get(i10);
        TPTwoLineItemView T = eVar.T();
        if (i10 == this.f72369a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        int A = aVar2.c() != null ? (!this.f72374f && aVar2.g()) ? b.A(aVar2.c()) : b.C(aVar2.c()) : (!this.f72374f && aVar2.g()) ? b.q(aVar2.b()) : b.r(aVar2.b());
        if (this.f72374f) {
            eVar.T().setStartIcon(A);
        } else {
            ExtensionsKt.h0(aVar2.a(), A, eVar.T());
        }
        eVar.T().getEndIcon().setImageResource(R.drawable.mp_svg_nav_more_secondary);
        if (aVar2.f() == null || aVar2.f().equals("")) {
            eVar.T().getTitle().setText(aVar2.e());
            eVar.T().getContent().setVisibility(8);
        } else {
            eVar.T().getTitle().setText(aVar2.f());
            eVar.T().setContentText(aVar2.e());
            eVar.T().getContent().setVisibility(0);
        }
        eVar.T().setTag(aVar2);
        if (!m(aVar2) || !aVar2.g()) {
            eVar.T().setLabelText((String) null);
            eVar.T().getEndIcon().setVisibility(0);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
            eVar.T().getEndIcon().setVisibility(8);
        }
        eVar.T().getEndIcon().setTag(aVar2);
        if (g.q(this.f72372d)) {
            view = eVar.T();
            onClickListener = new m1(this, eVar);
        } else {
            view = eVar.T().getEndIcon();
            onClickListener = new n1(this);
        }
        view.setOnClickListener(onClickListener);
        eVar.T().setOnLongClickListener(new o1(this, aVar2));
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        if (aVar2.f() == null || aVar2.f().equals("")) {
            dVar = g.g(eVar.T());
            aVar = new p1(this, eVar);
        } else {
            dVar = g.g(eVar.T());
            aVar = new q1(this, eVar);
        }
        dVar.r(aVar);
        if (g.q(this.f72372d)) {
            eVar.T().getEndIcon().setEnabled(false);
            eVar.T().setOnClickListener(new r1(this));
            g.g(eVar.T()).h(new s1(this));
        }
    }

    @NonNull
    /* renamed from: v */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) S.T().getLayoutParams();
        int dimensionPixelOffset = this.f72372d.getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_20);
        marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        S.T().setLayoutParams(marginLayoutParams);
        return S;
    }

    public void w(String str) {
        Iterator<a> it2 = this.f72369a.iterator();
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

    public void x(List<a> list) {
        this.f72369a = list;
        notifyDataSetChanged();
    }

    public void y(boolean z10) {
        if (this.f72373e != z10) {
            this.f72373e = z10;
            notifyDataSetChanged();
        }
    }

    public void z(View.OnClickListener onClickListener) {
        this.f72371c = onClickListener;
    }
}
