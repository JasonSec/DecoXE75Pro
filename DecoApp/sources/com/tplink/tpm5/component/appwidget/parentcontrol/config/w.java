package com.tplink.tpm5.component.appwidget.parentcontrol.config;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class w extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f60221a = null;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f60222b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f60223c;

    /* renamed from: d  reason: collision with root package name */
    private c f60224d;

    /* access modifiers changed from: private */
    public /* synthetic */ void f(a aVar, e eVar, View view) {
        if (this.f60224d == null) {
            this.f60224d = new c();
        }
        if (!this.f60224d.b(d.b("com/tplink/tpm5/component/appwidget/parentcontrol/config/ProfileSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f60223c = aVar;
            notifyDataSetChanged();
            eVar.T().getActionRadio().toggle();
            View.OnClickListener onClickListener = this.f60221a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        a aVar = this.f60222b.get(i10);
        boolean z10 = true;
        eVar.T().setActionMode(1);
        eVar.T().getStartIcon().setImageBitmap(aVar.d());
        eVar.T().getStartIcon().setVisibility(0);
        eVar.T().getTitle().setText(aVar.c());
        eVar.T().setContentText(aVar.a());
        eVar.T().getActionRadio().setChecked(aVar.equals(this.f60223c));
        eVar.T().getActionRadio().setClickable(false);
        eVar.T().setTag(aVar);
        eVar.T().setOnClickListener(new v(this, aVar, eVar));
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
    }

    public int getItemCount() {
        return this.f60222b.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i(List<a> list) {
        if (list != null && !list.isEmpty()) {
            this.f60222b.clear();
            this.f60222b.addAll(list);
            notifyDataSetChanged();
        }
    }

    public void j(View.OnClickListener onClickListener) {
        this.f60221a = onClickListener;
    }
}
