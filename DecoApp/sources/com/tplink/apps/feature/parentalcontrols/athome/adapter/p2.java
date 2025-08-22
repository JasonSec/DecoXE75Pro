package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class p2 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientSampleModel> f35969a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35970b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f35971c = false;

    /* renamed from: d  reason: collision with root package name */
    private c f35972d;

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f35972d == null) {
            this.f35972d = new c();
        }
        if (!this.f35972d.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlSelectedClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f35970b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        View.OnClickListener onClickListener;
        if (this.f35972d == null) {
            this.f35972d = new c();
        }
        if (!this.f35972d.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlSelectedClientAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f35970b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(ClientSampleModel clientSampleModel, e eVar) {
        Context context;
        int i10;
        if (clientSampleModel.X()) {
            context = eVar.T().getContext();
            i10 = c.k.common_online;
        } else {
            context = eVar.T().getContext();
            i10 = c.k.common_offline;
        }
        String string = context.getString(i10);
        return g.s(eVar.T().getTitle().getText().toString(), eVar.T().getLabel().getText().toString(), string, eVar.T().getContext().getString(c.h.mp_hs_parent_control_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + eVar.T().getContent().getText().toString().replace("-", ""));
    }

    public int getItemCount() {
        return this.f35969a.size();
    }

    public void h(boolean z10) {
        this.f35971c = z10;
        notifyDataSetChanged();
    }

    /* renamed from: l */
    public void onBindViewHolder(@NotNull @NonNull e eVar, int i10) {
        View view;
        View.OnClickListener onClickListener;
        ClientSampleModel clientSampleModel = this.f35969a.get(i10);
        boolean z10 = false;
        eVar.T().getStartIcon().setVisibility(0);
        eVar.T().setStartIcon(a.d(clientSampleModel.c0(), clientSampleModel.X()));
        if (clientSampleModel.J() != null) {
            eVar.T().setStartIcon((Drawable) new tb.a(eVar.T().getStartIcon().getDrawable(), e.a.b(eVar.T().getContext(), clientSampleModel.J().intValue()), com.tplink.libtputility.platform.a.b(eVar.T().getContext(), 24.0f)));
        }
        if (Boolean.TRUE.equals(clientSampleModel.H())) {
            eVar.T().setLabelText(c.k.common_me);
        } else {
            eVar.T().setLabelText((String) null);
        }
        eVar.T().getTitle().setText(a.b(eVar.T().getContext(), clientSampleModel.V(), clientSampleModel.c0()));
        eVar.T().setContentText(clientSampleModel.T());
        eVar.T().getEndIcon().setVisibility(this.f35971c ? 8 : 0);
        eVar.T().getEndIcon().setImportantForAccessibility(2);
        eVar.T().getEndIcon().setImageResource(c.f.mp_svg_nav_more_secondary);
        TPListItemViewHelper itemViewHelper = eVar.T().getItemViewHelper();
        if (i10 != this.f35969a.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        if (g.q(eVar.T().getContext())) {
            eVar.T().setTag(clientSampleModel);
            view = eVar.T();
            onClickListener = new m2(this);
        } else {
            eVar.T().getEndIcon().setTag(clientSampleModel);
            view = eVar.T().getEndIcon();
            onClickListener = new n2(this);
        }
        view.setOnClickListener(onClickListener);
        g.g(eVar.T()).r(new o2(clientSampleModel, eVar));
    }

    @NotNull
    @NonNull
    /* renamed from: m */
    public e onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void n(View.OnClickListener onClickListener) {
        this.f35970b = onClickListener;
    }

    public void o(List<ClientSampleModel> list) {
        this.f35969a.clear();
        this.f35969a.addAll(list);
        notifyDataSetChanged();
    }
}
