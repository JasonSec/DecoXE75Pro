package com.tplink.apps.feature.smart.smartaction.base.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p9.n;
import sb.c;
import sb.d;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o9.a> f42486a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f42487b = null;

    /* renamed from: c  reason: collision with root package name */
    private c f42488c;

    static class a extends RecyclerView.a0 {
        n I;

        public a(View view) {
            super(view);
            this.I = n.a(view);
        }
    }

    public b(List<o9.a> list) {
        this.f42486a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f42488c == null) {
            this.f42488c = new c();
        }
        if (!this.f42488c.b(d.b("com/tplink/apps/feature/smart/smartaction/base/adapter/SmartCategoryAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f42487b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull @NonNull a aVar, int i10) {
        o9.a aVar2 = this.f42486a.get(i10);
        if (aVar2.b().isEmpty()) {
            aVar.I.f51497c.setVisibility(8);
        } else {
            aVar.I.f51497c.setVisibility(0);
            aVar.I.f51497c.getTitle().setText(aVar2.b());
        }
        d dVar = new d(aVar.I.f51496b.getContext(), aVar2.a());
        aVar.I.f51496b.setAdapter(dVar);
        dVar.i(new a(this));
    }

    public int getItemCount() {
        List<o9.a> list = this.f42486a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NotNull
    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return new a(n.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void i(View.OnClickListener onClickListener) {
        this.f42487b = onClickListener;
    }
}
