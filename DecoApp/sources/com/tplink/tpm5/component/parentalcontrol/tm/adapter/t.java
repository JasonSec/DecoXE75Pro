package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.c;
import g8.l0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class t extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<c> f75744a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f75745b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f75746c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f75747d = false;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f75748e;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final l0 I;

        public a(@NotNull @NonNull View view) {
            super(view);
            this.I = l0.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f75748e == null) {
            this.f75748e = new sb.c();
        }
        if (!this.f75748e.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlTMInsightsHistoryAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f75745b) != null) {
            onClickListener.onClick(aVar.I.f47392d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        View.OnClickListener onClickListener;
        if (this.f75748e == null) {
            this.f75748e = new sb.c();
        }
        if (!this.f75748e.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlTMInsightsHistoryAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f75745b) != null) {
            onClickListener.onClick(view);
        }
    }

    private void i(@NotNull @NonNull a aVar, int i10) {
        c cVar = this.f75744a.get(i10);
        Context context = aVar.I.getRoot().getContext();
        aVar.I.f47395g.setTextColor(e.a.a(context, R.color.tpds_color_text_color_secondary));
        aVar.I.f47395g.setTextColorResourceHighContrast(e.a.a(context, R.color.tpds_color_text_color_hint_highconstrast));
        aVar.I.f47390b.setTextColor(e.a.a(context, R.color.tpds_color_text_color_primary));
        aVar.I.f47393e.setVisibility(8);
        aVar.I.f47392d.setVisibility(8);
        aVar.I.f47395g.setText(cVar.a());
        aVar.I.f47391c.setVisibility(i10 == this.f75744a.size() + -1 ? 8 : 0);
        aVar.I.f47390b.setText(cVar.c());
        if (!this.f75747d || !this.f75746c.contains(cVar.c())) {
            aVar.I.f47394f.setVisibility(8);
        } else {
            aVar.I.f47394f.setVisibility(0);
            aVar.I.f47394f.setText(R.string.family_care_owner_blocked);
        }
        aVar.I.f47392d.setVisibility(0);
        aVar.I.f47392d.setTag(cVar.c());
        if (g.q(context)) {
            aVar.I.getRoot().setOnClickListener(new r(this, aVar));
            g.g(aVar.I.getRoot()).g();
            return;
        }
        aVar.I.f47392d.setOnClickListener(new s(this));
    }

    public int getItemCount() {
        return this.f75744a.size();
    }

    public void j(List<String> list) {
        this.f75747d = true;
        this.f75746c.clear();
        this.f75746c.addAll(list);
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f75745b = onClickListener;
    }

    public void l(List<c> list) {
        if (list != null) {
            this.f75744a.clear();
            this.f75744a.addAll(list);
        } else {
            this.f75744a = new ArrayList();
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull @NonNull RecyclerView.a0 a0Var, int i10) {
        i((a) a0Var, i10);
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_parent_control_websites, viewGroup, false));
    }
}
