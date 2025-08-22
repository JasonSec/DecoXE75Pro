package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.bean.e;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import g8.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import pb.b;
import sb.c;
import sb.d;

public class p1 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<e> f35963a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private List<String> f35964b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35965c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f35966d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f35967e;

    /* renamed from: f  reason: collision with root package name */
    private c f35968f;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final b0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = b0.a(view);
        }
    }

    public p1(Context context, boolean z10) {
        this.f35967e = context;
        i(z10);
    }

    private void i(boolean z10) {
        this.f35963a = new ArrayList();
        if (z10) {
            for (String k10 : com.tplink.apps.feature.parentalcontrols.athome.utils.e.f()) {
                this.f35963a.add(com.tplink.apps.feature.parentalcontrols.athome.utils.e.k(this.f35967e, k10, true));
            }
            return;
        }
        for (String k11 : com.tplink.apps.feature.parentalcontrols.athome.utils.e.j()) {
            this.f35963a.add(com.tplink.apps.feature.parentalcontrols.athome.utils.e.k(this.f35967e, k11, false));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(e eVar, TextView textView, int i10, View view) {
        if (this.f35968f == null) {
            this.f35968f = new c();
        }
        if (!this.f35968f.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlFilterContentAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            t(eVar, textView, i10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(boolean z10, TPTwoLineItemView tPTwoLineItemView) {
        Context context;
        int i10;
        if (z10) {
            context = tPTwoLineItemView.getContext();
            i10 = c.h.mp_hs_parent_control_web_filter_allow_hint;
        } else {
            context = tPTwoLineItemView.getContext();
            i10 = c.h.mp_hs_parent_control_web_filter_block_hint;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 m(e eVar, TextView textView, int i10) {
        t(eVar, textView, i10);
        return null;
    }

    private void p(TPTwoLineItemView tPTwoLineItemView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) tPTwoLineItemView.getStartIcon().getLayoutParams();
        int i10 = b.h.title_group;
        bVar.f7597i = i10;
        int i11 = b.h.content;
        bVar.f7603l = i11;
        tPTwoLineItemView.getStartIcon().setLayoutParams(bVar);
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) tPTwoLineItemView.getEndIcon().getLayoutParams();
        bVar2.f7597i = i10;
        bVar2.f7603l = i11;
        tPTwoLineItemView.getEndIcon().setLayoutParams(bVar2);
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) tPTwoLineItemView.getContent().getLayoutParams();
        bVar3.f7599j = i10;
        bVar3.f7601k = c.d.describe_tv;
        tPTwoLineItemView.getContent().setLayoutParams(bVar3);
    }

    private void t(@NonNull e eVar, @NonNull TextView textView, int i10) {
        if (eVar.e()) {
            eVar.i(false);
            textView.setVisibility(8);
        } else {
            eVar.i(true);
            textView.setVisibility(0);
            textView.requestFocus();
            textView.sendAccessibilityEvent(8);
        }
        notifyItemChanged(i10);
    }

    public int getItemCount() {
        List<e> list = this.f35963a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        e eVar = this.f35963a.get(i10);
        TPTwoLineItemView tPTwoLineItemView = aVar.I.f47147c;
        TextView textView = aVar.I.f47146b;
        tPTwoLineItemView.getTitle().setText(eVar.d());
        tPTwoLineItemView.K(i10 + 1 < getItemCount());
        textView.setText(eVar.b());
        textView.setVisibility(eVar.e() ? 0 : 8);
        boolean contains = this.f35964b.contains(eVar.a());
        tPTwoLineItemView.setStartIcon(c.C0330c.svg_parental_ctrl_block);
        tPTwoLineItemView.setEndIcon(c.C0330c.svg_info_ring);
        tPTwoLineItemView.getStartIcon().setVisibility(contains ? 0 : 4);
        tPTwoLineItemView.getContent().setText(contains ? c.h.family_care_owner_blocked : c.h.parent_control_allowed);
        tPTwoLineItemView.getContent().setVisibility(0);
        tPTwoLineItemView.getContent().setActivated(contains);
        tPTwoLineItemView.getStartIcon().setClickable(false);
        tPTwoLineItemView.setTag(eVar.a());
        tPTwoLineItemView.setOnClickListener(this.f35965c);
        tPTwoLineItemView.setEnabled(!this.f35966d);
        tPTwoLineItemView.setClickable(!this.f35966d);
        tPTwoLineItemView.getEndIcon().setClickable(true ^ this.f35966d);
        if (g.q(tPTwoLineItemView.getContext())) {
            tPTwoLineItemView.getEndIcon().setClickable(false);
            tPTwoLineItemView.getEndIcon().setImportantForAccessibility(2);
        } else {
            tPTwoLineItemView.getEndIcon().setOnClickListener(new l1(this, eVar, textView, i10));
        }
        int i11 = eVar.e() ? c.h.mp_hs_parent_control_web_filter_hide_category_action : c.h.mp_hs_parent_control_web_filter_show_category_action;
        g.g(tPTwoLineItemView).r(new m1(tPTwoLineItemView)).h(new n1(contains, tPTwoLineItemView)).q(i11, tPTwoLineItemView.getContext().getString(i11), new o1(this, eVar, textView, i10));
    }

    @NonNull
    /* renamed from: o */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_list_with_description, viewGroup, false));
        p(aVar.I.f47147c);
        return aVar;
    }

    public void q(boolean z10) {
        this.f35966d = z10;
        notifyDataSetChanged();
    }

    public void r(View.OnClickListener onClickListener) {
        this.f35965c = onClickListener;
    }

    public void s(List<String> list) {
        this.f35964b = list;
        notifyDataSetChanged();
    }
}
