package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import a7.e;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.d;
import com.tplink.design.list.TPTwoLineItemView;
import g8.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class ParentControlFamilyProfileAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f35690a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f35691b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private b f35692c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f35693d;

    private @interface ItemViewType {
        public static final int CONTENT = 1;
        public static final int TITLE = 0;
    }

    static class a extends RecyclerView.a0 {
        e I;

        public a(View view) {
            super(view);
            this.I = e.a(view);
        }
    }

    public interface b {
        void a(List<String> list);
    }

    static class c extends RecyclerView.a0 {
        h0 I;

        public c(View view) {
            super(view);
            this.I = h0.a(view);
        }
    }

    private void g(a aVar, int i10) {
        d dVar = this.f35690a.get(i10);
        TPTwoLineItemView b10 = aVar.I.getRoot();
        b10.setActionMode(2);
        ClientSampleModel a10 = dVar.a();
        if (a10 != null) {
            n(b10, a10);
            b10.getTitle().setText(b7.a.b(b10.getContext(), a10.V(), a10.c0()));
            b10.setContentText(a10.T());
            b10.setActionChecked(this.f35691b.contains(a10.T()));
            b10.getActionCheckbox().setClickable(false);
            b10.setTag(dVar);
            b10.setOnClickListener(new i1(this, b10, a10));
            b10.setBackgroundResource((!dVar.f() || !dVar.e()) ? dVar.e() ? c.f.mp_shape_card_background_bottom_corner : dVar.f() ? c.f.mp_shape_card_background_top_corner : c.f.mp_shape_card_background_no_corner : c.f.mp_shape_card_background_both_corner);
            b10.K(!dVar.e());
        }
    }

    private void h(d dVar) {
        boolean j10 = j(dVar.b());
        Iterator<String> it2 = dVar.b().iterator();
        if (j10) {
            while (it2.hasNext()) {
                this.f35691b.remove(it2.next());
            }
            return;
        }
        while (it2.hasNext()) {
            String next = it2.next();
            if (!this.f35691b.contains(next)) {
                this.f35691b.add(next);
            }
        }
    }

    private void i(c cVar, int i10) {
        d dVar = this.f35690a.get(i10);
        cVar.I.f47294b.setText(dVar.d());
        cVar.I.f47295c.setText(j(dVar.b()) ? c.k.m6_automation_add_new_task_trigger_deselect_all : c.k.m6_automation_add_new_task_trigger_select_all);
        cVar.I.f47295c.setOnClickListener(new j1(this, dVar, cVar));
    }

    private boolean j(List<String> list) {
        if (this.f35691b.isEmpty()) {
            return false;
        }
        for (String contains : list) {
            if (!this.f35691b.contains(contains)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(TPTwoLineItemView tPTwoLineItemView, ClientSampleModel clientSampleModel, View view) {
        if (this.f35693d == null) {
            this.f35693d = new sb.c();
        }
        if (!this.f35693d.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlFamilyProfileAdapter", "lambda$handleContentViewHolder$1", new Object[]{view}))) {
            tPTwoLineItemView.getItemViewHelper().s(true);
            if (this.f35691b.contains(clientSampleModel.T())) {
                this.f35691b.remove(clientSampleModel.T());
            } else {
                this.f35691b.add(clientSampleModel.T());
            }
            notifyDataSetChanged();
            b bVar = this.f35692c;
            if (bVar != null) {
                bVar.a(this.f35691b);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(d dVar, c cVar, View view) {
        if (this.f35693d == null) {
            this.f35693d = new sb.c();
        }
        if (!this.f35693d.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlFamilyProfileAdapter", "lambda$handleTitleViewHolder$0", new Object[]{view}))) {
            h(dVar);
            cVar.I.f47295c.setText(j(dVar.b()) ? c.k.m6_automation_add_new_task_trigger_deselect_all : c.k.m6_automation_add_new_task_trigger_select_all);
            notifyDataSetChanged();
            b bVar = this.f35692c;
            if (bVar != null) {
                bVar.a(this.f35691b);
            }
        }
    }

    private void n(TPTwoLineItemView tPTwoLineItemView, ClientSampleModel clientSampleModel) {
        if (Boolean.TRUE.equals(clientSampleModel.H())) {
            tPTwoLineItemView.setLabelText(c.k.common_me);
        } else {
            tPTwoLineItemView.setLabelText((String) null);
        }
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        tPTwoLineItemView.setStartIcon(b7.a.d(clientSampleModel.c0(), clientSampleModel.X()));
        if (clientSampleModel.J() != null) {
            tPTwoLineItemView.setStartIcon((Drawable) new tb.a(tPTwoLineItemView.getStartIcon().getDrawable(), e.a.b(tPTwoLineItemView.getContext(), clientSampleModel.J().intValue()), com.tplink.libtputility.platform.a.b(tPTwoLineItemView.getContext(), 24.0f)));
        }
        if (!clientSampleModel.X() || clientSampleModel.L() == null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
        } else if (clientSampleModel.Q() != null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            tPTwoLineItemView.getTag().setVisibility(0);
            tPTwoLineItemView.setTagText(clientSampleModel.Q().intValue());
            tPTwoLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(clientSampleModel.L().intValue(), 0, 0, 0);
            return;
        } else {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(clientSampleModel.L().intValue());
        }
        tPTwoLineItemView.setTagText((String) null);
        tPTwoLineItemView.getTag().setVisibility(8);
    }

    public int getItemCount() {
        return this.f35690a.size();
    }

    public int getItemViewType(int i10) {
        return this.f35690a.get(i10).g() ? 0 : 1;
    }

    public void m(b bVar) {
        this.f35692c = bVar;
    }

    public void o(List<d> list, List<String> list2) {
        if (list2 != null) {
            this.f35691b.clear();
            this.f35691b.addAll(list2);
        }
        this.f35690a.clear();
        this.f35690a.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull @NonNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            g((a) a0Var, i10);
        } else {
            i((c) a0Var, i10);
        }
    }

    @NotNull
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new a(e.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot()) : new c(h0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }
}
