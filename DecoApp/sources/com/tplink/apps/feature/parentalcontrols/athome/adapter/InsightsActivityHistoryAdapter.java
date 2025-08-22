package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import a7.d;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.n;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.h;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import g8.l0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;

public class InsightsActivityHistoryAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<h> f35685a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35686b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f35687c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f35688d = true;

    /* renamed from: e  reason: collision with root package name */
    private c f35689e;

    private @interface ItemViewType {
        public static final int CONTENT = 1;
        public static final int TITLE = 0;
    }

    static class a extends RecyclerView.a0 {
        l0 I;

        public a(View view) {
            super(view);
            this.I = l0.a(view);
        }
    }

    static class b extends RecyclerView.a0 {
        d I;

        public b(View view) {
            super(view);
            this.I = d.a(view);
        }
    }

    public InsightsActivityHistoryAdapter(List<h> list) {
        this.f35685a = list;
    }

    private void i(a aVar, int i10) {
        int i11;
        ConstraintLayout constraintLayout;
        h hVar = this.f35685a.get(i10);
        n b10 = hVar.b();
        String f10 = b10.f() == null ? "" : b10.f();
        Context context = aVar.I.getRoot().getContext();
        aVar.I.f47395g.setTextColor(e.a.a(context, b.e.tpds_color_text_color_secondary));
        aVar.I.f47395g.setText(com.tplink.apps.feature.parentalcontrols.athome.utils.d.t(context, b10.e() == null ? 0 : b10.e().longValue()));
        aVar.I.f47390b.setTextColor(e.a.a(context, b.e.tpds_color_text_color_primary));
        aVar.I.f47390b.setText(hVar.b().f());
        int i12 = 8;
        aVar.I.f47393e.setVisibility(8);
        aVar.I.f47392d.setVisibility(0);
        if (this.f35687c.contains(f10)) {
            aVar.I.f47394f.setVisibility(0);
            aVar.I.f47394f.setText(c.h.family_care_owner_blocked);
        } else {
            aVar.I.f47394f.setVisibility(8);
        }
        aVar.I.f47392d.setVisibility(0);
        aVar.I.f47392d.setImageResource(c.f.mp_svg_edit_highlight);
        aVar.I.f47392d.setTag(f10);
        if (hVar.d() && hVar.c()) {
            constraintLayout = aVar.I.getRoot();
            i11 = c.f.mp_shape_card_background_both_corner;
        } else if (hVar.c()) {
            constraintLayout = aVar.I.getRoot();
            i11 = c.f.mp_shape_card_background_bottom_corner;
        } else if (hVar.d()) {
            constraintLayout = aVar.I.getRoot();
            i11 = c.f.mp_shape_card_background_top_corner;
        } else {
            constraintLayout = aVar.I.getRoot();
            i11 = c.f.mp_shape_card_background_no_corner;
        }
        constraintLayout.setBackgroundResource(i11);
        MaterialDivider materialDivider = aVar.I.f47391c;
        if (!hVar.c()) {
            i12 = 0;
        }
        materialDivider.setVisibility(i12);
        aVar.I.getRoot().setClickable(this.f35688d);
        aVar.I.f47392d.setClickable(this.f35688d);
        aVar.I.getRoot().setEnabled(this.f35688d);
        if (g.q(context)) {
            aVar.I.getRoot().setOnClickListener(new t0(this, aVar));
            g.g(aVar.I.getRoot()).g().r(new u0(aVar)).h(new v0(context));
            aVar.I.f47392d.setClickable(false);
            return;
        }
        aVar.I.f47392d.setOnClickListener(new w0(this));
        aVar.I.f47392d.setClickable(true);
    }

    private void j(b bVar, int i10) {
        bVar.I.getRoot().getTitle().setText(this.f35685a.get(i10).a());
        g.g(bVar.I.getRoot()).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f35689e == null) {
            this.f35689e = new sb.c();
        }
        if (!this.f35689e.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/InsightsActivityHistoryAdapter", "lambda$handleContentViewHolder$0", new Object[]{view})) && (onClickListener = this.f35686b) != null) {
            onClickListener.onClick(aVar.I.f47392d);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(a aVar) {
        return g.s(aVar.I.f47395g.getText().toString(), aVar.I.f47394f.getVisibility() == 0 ? aVar.I.f47394f.getText().toString() : "", aVar.I.f47390b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f35689e == null) {
            this.f35689e = new sb.c();
        }
        if (!this.f35689e.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/InsightsActivityHistoryAdapter", "lambda$handleContentViewHolder$3", new Object[]{view})) && (onClickListener = this.f35686b) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        return this.f35685a.size();
    }

    public int getItemViewType(int i10) {
        return this.f35685a.get(i10).e() ? 0 : 1;
    }

    public void o(List<String> list) {
        this.f35687c.clear();
        List<String> list2 = this.f35687c;
        if (list == null) {
            list = new ArrayList<>();
        }
        list2.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            i((a) a0Var, i10);
        } else {
            j((b) a0Var, i10);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new a(l0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot()) : new b(d.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void p(boolean z10) {
        this.f35688d = z10;
        notifyDataSetChanged();
    }

    public void q(View.OnClickListener onClickListener) {
        this.f35686b = onClickListener;
    }
}
