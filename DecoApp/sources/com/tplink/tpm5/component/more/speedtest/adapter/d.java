package com.tplink.tpm5.component.more.speedtest.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.view.q7;
import gk.lh;
import java.util.ArrayList;
import java.util.List;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ki.a> f65234a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Context f65235b;

    static class a extends RecyclerView.a0 {
        lh I;

        a(lh lhVar) {
            super(lhVar.getRoot());
            this.I = lhVar;
        }
    }

    private void g(lh lhVar) {
        c cVar = new c();
        cVar.H(lhVar.getRoot());
        cVar.L(lhVar.f83510n.getId(), 6, lhVar.f83498b.getId(), 6, 0);
        cVar.K(lhVar.f83511o.getId(), 3, lhVar.f83499c.getId(), 4);
        cVar.K(lhVar.f83500d.getId(), 7, lhVar.getRoot().getId(), 7);
        cVar.r(lhVar.getRoot());
        c cVar2 = new c();
        cVar2.H(lhVar.f83505i);
        cVar2.K(lhVar.f83507k.getId(), 3, lhVar.f83506j.getId(), 4);
        cVar2.K(lhVar.f83507k.getId(), 6, lhVar.f83506j.getId(), 6);
        cVar2.K(lhVar.f83506j.getId(), 7, lhVar.f83505i.getId(), 7);
        cVar2.L(lhVar.f83506j.getId(), 3, lhVar.f83505i.getId(), 3, 0);
        cVar2.r(lhVar.f83505i);
        c cVar3 = new c();
        cVar3.H(lhVar.f83502f);
        cVar3.K(lhVar.f83504h.getId(), 3, lhVar.f83503g.getId(), 4);
        cVar3.K(lhVar.f83504h.getId(), 6, lhVar.f83503g.getId(), 6);
        cVar3.K(lhVar.f83503g.getId(), 7, lhVar.f83502f.getId(), 7);
        cVar3.L(lhVar.f83503g.getId(), 3, lhVar.f83502f.getId(), 3, 0);
        cVar3.r(lhVar.f83502f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h(a aVar) {
        Context context = this.f65235b;
        Object[] objArr = {aVar.I.f83499c.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this.f65235b, aVar.I.f83500d.getText().toString())};
        Context context2 = this.f65235b;
        String s10 = g.s(aVar.I.f83509m.getText().toString(), context.getString(R.string.client_list_connection_download_speed_label, objArr), context2.getString(R.string.client_list_connection_upload_speed_label, new Object[]{aVar.I.f83511o.getText().toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this.f65235b, aVar.I.f83512p.getText().toString())}));
        String[] strArr = {aVar.I.f83506j.getText().toString(), l(aVar.I.f83507k.getText().toString())};
        Boolean bool = Boolean.TRUE;
        String t10 = g.t(strArr, bool);
        String t11 = g.t(new String[]{aVar.I.f83503g.getText().toString(), l(aVar.I.f83504h.getText().toString())}, bool);
        if (aVar.I.f83505i.getVisibility() == 0 && aVar.I.f83502f.getVisibility() == 0) {
            return g.s(s10, t10, t11);
        } else if (aVar.I.f83505i.getVisibility() == 0 && aVar.I.f83502f.getVisibility() == 8) {
            return g.s(s10, t10);
        } else if (aVar.I.f83505i.getVisibility() != 8 || aVar.I.f83502f.getVisibility() != 0) {
            return s10;
        } else {
            return g.s(s10, t11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i() {
        return this.f65235b.getString(R.string.speed_test_activate_to_share);
    }

    private String l(String str) {
        return str.replace(this.f65235b.getString(R.string.common_simple_unit_ms), this.f65235b.getString(R.string.common_full_unit_ms));
    }

    public int getItemCount() {
        return this.f65234a.size();
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        String str;
        ki.a aVar2 = this.f65234a.get(i10);
        if (i10 == 0) {
            textView = aVar.I.f83509m;
            str = jk.a.h(this.f65235b, aVar2.f());
        } else {
            textView = aVar.I.f83509m;
            str = jk.a.j(this.f65235b, aVar2.f());
        }
        textView.setText(str);
        aVar.I.f83499c.setText(aVar2.c());
        aVar.I.f83500d.setText(aVar2.b());
        aVar.I.f83511o.setText(aVar2.i());
        aVar.I.f83512p.setText(aVar2.h());
        if (aVar2.e() != null && aVar2.d() == null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) aVar.I.f83505i.getLayoutParams();
            bVar.height = aVar.I.getRoot().getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_30);
            aVar.I.f83505i.setLayoutParams(bVar);
        }
        if (aVar2.e() != null) {
            aVar.I.f83505i.setVisibility(0);
            aVar.I.f83507k.setText(this.f65235b.getString(R.string.common_unit_ms, new Object[]{Integer.toString(aVar2.e().intValue())}));
        } else {
            aVar.I.f83505i.setVisibility(8);
        }
        if (aVar2.d() != null) {
            aVar.I.f83502f.setVisibility(0);
            aVar.I.f83504h.setText(this.f65235b.getString(R.string.common_unit_ms, new Object[]{Integer.toString(aVar2.d().intValue())}));
        } else {
            aVar.I.f83502f.setVisibility(8);
        }
        if (g.E(this.f65235b)) {
            g(aVar.I);
        }
        g.g(aVar.I.getRoot()).g().r(new b(this, aVar)).h(new c(this));
    }

    @NonNull
    /* renamed from: k */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        lh d10 = lh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        this.f65235b = viewGroup.getContext();
        return new a(d10);
    }

    public void m(List<ki.a> list) {
        this.f65234a.clear();
        this.f65234a.addAll(list);
        notifyDataSetChanged();
    }
}
