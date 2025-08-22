package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.b;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gm.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f75711a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f75712b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f75713c = true;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f75714d;

    /* access modifiers changed from: private */
    public /* synthetic */ void l(c cVar, int i10, View view) {
        if (this.f75714d == null) {
            this.f75714d = new sb.c();
        }
        if (!this.f75714d.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParenControlTMFilterContentAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            w(cVar, i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(c cVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f75714d == null) {
            this.f75714d = new sb.c();
        }
        if (!this.f75714d.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParenControlTMFilterContentAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f75712b) != null) {
            onClickListener.onClick(cVar.T().getStartIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f75714d == null) {
            this.f75714d = new sb.c();
        }
        if (!this.f75714d.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParenControlTMFilterContentAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (onClickListener = this.f75712b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o(Context context) {
        return context.getString(this.f75713c ? R.string.mp_hs_parent_control_web_filter_allow_hint : R.string.mp_hs_parent_control_web_filter_block_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 p(c cVar, int i10) {
        w(cVar, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 q(c cVar, int i10) {
        w(cVar, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int r(b bVar, b bVar2) {
        if (!bVar.g() || !bVar2.g()) {
            if (bVar.g()) {
                return -1;
            }
            if (bVar2.g()) {
                return 1;
            }
        }
        return bVar.c().compareTo(bVar2.c());
    }

    private void w(c cVar, int i10) {
        int i11 = 0;
        boolean z10 = cVar.T().getDescription().getVisibility() == 0;
        TextView description = cVar.T().getDescription();
        if (z10) {
            i11 = 8;
        }
        description.setVisibility(i11);
        if (cVar.T().getDescription().getVisibility() == 0) {
            cVar.T().getDescription().setFocusable(true);
            cVar.T().getDescription().setFocusableInTouchMode(true);
            cVar.T().getDescription().requestFocus();
            cVar.T().getDescription().requestFocusFromTouch();
        }
        if (i10 + 1 == getItemCount()) {
            cVar.T().K(!z10);
        }
    }

    public int getItemCount() {
        return this.f75711a.size();
    }

    /* renamed from: s */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        int i11;
        TPSingleLineItemView tPSingleLineItemView;
        a aVar;
        int i12;
        String str;
        com.tplink.design.util.accessibility.d dVar;
        View.OnClickListener onClickListener;
        View view;
        b bVar = this.f75711a.get(i10);
        Context context = cVar.f13134a.getContext();
        if (this.f75713c) {
            tPSingleLineItemView = cVar.T();
            i11 = nk.b.f(context);
        } else {
            tPSingleLineItemView = cVar.T();
            i11 = nk.b.i(context);
        }
        ExtensionsKt.n0(tPSingleLineItemView, Integer.valueOf(i11), (Integer) null);
        boolean z10 = false;
        if (bVar.g()) {
            cVar.T().getStartIcon().setVisibility(8);
        } else {
            cVar.T().getStartIcon().setVisibility(0);
            cVar.T().getStartIcon().setImageResource(this.f75713c ? R.drawable.svg_remove : R.drawable.svg_add_circle);
        }
        CategoryEnum fromString = CategoryEnum.fromString(bVar.c());
        cVar.T().setTitleText(CategoryEnum.getDisplayName(context, fromString));
        cVar.T().setDescriptionText(CategoryEnum.getExplanation(context, fromString));
        cVar.T().getDescription().setVisibility(8);
        cVar.T().getEndIcon().setVisibility(0);
        cVar.T().getEndIcon().setImageResource(R.drawable.svg_info_ring);
        TPSingleLineItemView T = cVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        if (!g.q(context)) {
            cVar.T().getEndIcon().setOnClickListener(new a(this, cVar, i10));
        }
        if (!bVar.g()) {
            cVar.T().getStartIcon().setTag(bVar);
            if (g.q(context)) {
                view = cVar.T();
                onClickListener = new b(this, cVar);
            } else {
                view = cVar.T().getStartIcon();
                onClickListener = new c(this);
            }
            view.setOnClickListener(onClickListener);
            g.g(cVar.T()).h(new d(this, context));
        }
        if (cVar.T().getDescription().getVisibility() == 0) {
            dVar = g.g(cVar.T());
            i12 = R.string.mp_hs_parent_control_web_filter_hide_category_action;
            str = context.getString(R.string.mp_hs_parent_control_web_filter_hide_category_action);
            aVar = new e(this, cVar, i10);
        } else {
            dVar = g.g(cVar.T());
            i12 = R.string.mp_hs_parent_control_web_filter_show_category_action;
            str = context.getString(R.string.mp_hs_parent_control_web_filter_show_category_action);
            aVar = new f(this, cVar, i10);
        }
        dVar.q(i12, str, aVar);
    }

    @NotNull
    @NonNull
    /* renamed from: t */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void u(List<b> list, boolean z10) {
        this.f75713c = z10;
        this.f75711a.clear();
        this.f75711a.addAll(list);
        Collections.sort(this.f75711a, new g());
        notifyDataSetChanged();
    }

    public void v(View.OnClickListener onClickListener) {
        this.f75712b = onClickListener;
    }
}
