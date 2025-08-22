package com.tplink.apps.feature.smart.smartaction.base.adapter;

import a7.d;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.BaseHistoryBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p9.k;
import pb.b;

public class SmartHistoryAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<o9.b> f42484a;

    private @interface ItemViewType {
        public static final int CONTENT = 1;
        public static final int TITLE = 0;
    }

    static class a extends RecyclerView.a0 {
        k I;

        public a(View view) {
            super(view);
            this.I = k.a(view);
        }
    }

    static class b extends RecyclerView.a0 {
        d I;

        public b(View view) {
            super(view);
            this.I = d.a(view);
        }
    }

    public SmartHistoryAdapter(List<o9.b> list) {
        this.f42484a = list;
    }

    private void f(a aVar, int i10) {
        o9.b bVar = this.f42484a.get(i10);
        TPTwoLineItemView b10 = aVar.I.getRoot();
        BaseHistoryBean a10 = bVar.a();
        TextViewCompat.E(b10.getTag(), b.p.Widget_TPDesign_TextView_Error_Subtitle1);
        b10.getTitle().setText(a10.getName());
        b10.setContentText(com.tplink.apps.feature.smart.smartaction.utils.b.n(a10.getTime()));
        int i11 = a10.is_success() ? c.f.mp_svg_hook_circle_green : c.b.mp_iot_svg_smart_shortcut_fail;
        b10.getStartIcon().setVisibility(0);
        b10.getStartIcon().setImageResource(i11);
        if (a10.is_success()) {
            b10.getTag().setVisibility(8);
        } else {
            b10.getTag().setText(c.k.common_failed);
            b10.getTag().setVisibility(0);
        }
        b10.setBackgroundResource((!bVar.d() || !bVar.c()) ? bVar.c() ? c.f.mp_shape_card_background_bottom_corner : bVar.d() ? c.f.mp_shape_card_background_top_corner : c.f.mp_shape_card_background_no_corner : c.f.mp_shape_card_background_both_corner);
        b10.K(!bVar.c());
        g.g(b10).r(new i(b10));
    }

    private void g(b bVar, int i10) {
        TPListSectionView b10 = bVar.I.getRoot();
        b10.getTitle().setText(com.tplink.apps.feature.smart.smartaction.utils.b.m(b10.getContext(), this.f42484a.get(i10).b()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(TPTwoLineItemView tPTwoLineItemView) {
        int i10;
        Context context;
        if (tPTwoLineItemView.getTag().getVisibility() == 0) {
            context = tPTwoLineItemView.getContext();
            i10 = c.k.common_failed;
        } else {
            context = tPTwoLineItemView.getContext();
            i10 = c.k.common_succeeded;
        }
        return g.s(tPTwoLineItemView.getContent().getText().toString(), tPTwoLineItemView.getTitle().getText().toString(), context.getString(i10));
    }

    public int getItemCount() {
        return this.f42484a.size();
    }

    public int getItemViewType(int i10) {
        return this.f42484a.get(i10).e() ? 0 : 1;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            f((a) a0Var, i10);
        } else {
            g((b) a0Var, i10);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new a(k.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot()) : new b(d.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }
}
