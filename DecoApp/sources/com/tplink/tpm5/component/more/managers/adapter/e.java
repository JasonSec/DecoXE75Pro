package com.tplink.tpm5.component.more.managers.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: g  reason: collision with root package name */
    private static final int f63819g = 40;

    /* renamed from: a  reason: collision with root package name */
    private final List<ManagerListItem> f63820a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f63821b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f63822c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f63823d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f63824e;

    /* renamed from: f  reason: collision with root package name */
    private c f63825f;

    public e(Context context, List<ManagerListItem> list, boolean z10) {
        this.f63822c = context;
        this.f63820a = list;
        this.f63821b = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i() {
        return this.f63822c.getString(R.string.manager_activate_to_edit_manager_privileges);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j(com.tplink.design.list.e eVar) {
        View.OnLongClickListener onLongClickListener = this.f63823d;
        if (onLongClickListener == null) {
            return null;
        }
        onLongClickListener.onLongClick(eVar.T());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(com.tplink.design.list.e eVar, View view) {
        View.OnLongClickListener onLongClickListener;
        if (this.f63825f == null) {
            this.f63825f = new c();
        }
        if (!this.f63825f.b(d.b("com/tplink/tpm5/component/more/managers/adapter/ManagerListAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (onLongClickListener = this.f63823d) != null) {
            onLongClickListener.onLongClick(eVar.T());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l() {
        return this.f63822c.getString(R.string.manager_activate_to_remove_this_manager);
    }

    private void q(@NonNull com.tplink.design.list.e eVar, String str) {
        eVar.T().getStartIcon().setVisibility(0);
        ((k) ((k) com.bumptech.glide.c.E(this.f63822c).r(str).B0(R.drawable.svg_user_icon_default)).j1(com.bumptech.glide.c.E(this.f63822c).p(Integer.valueOf(R.drawable.svg_user_icon_default))).k()).u1(eVar.T().getStartIcon());
    }

    public int getItemCount() {
        List<ManagerListItem> list = this.f63820a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        ManagerListItem managerListItem = this.f63820a.get(i10);
        int b10 = a.b(this.f63822c, 40.0f);
        eVar.T().getStartIcon().setMaxHeight(b10);
        eVar.T().getStartIcon().setMaxWidth(b10);
        boolean z10 = true;
        eVar.T().getTitle().setText(String.format("%s%s", new Object[]{"‎", managerListItem.getName()}));
        eVar.T().setContentText(managerListItem.getDetail());
        q(eVar, managerListItem.getAvatarUrl());
        eVar.T().setTag(managerListItem);
        eVar.T().setOnLongClickListener(this.f63823d);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        b7.a.o(eVar, i10, getItemCount(), 0);
        if (this.f63821b) {
            eVar.T().setOnClickListener(this.f63824e);
            eVar.T().setEndIcon((int) R.drawable.svg_manger_edit);
            g.g(eVar.T()).h(new a(this)).q(R.string.manager_remove_this_manager, this.f63822c.getString(R.string.manager_remove_this_manager), new b(this, eVar));
        } else if (g.q(this.f63822c)) {
            eVar.T().setOnClickListener(new c(this, eVar));
            g.g(eVar.T()).h(new d(this));
        }
        boolean isOwner = managerListItem.isOwner();
        TPTwoLineItemView T2 = eVar.T();
        if (isOwner) {
            T2.setLabelText((int) R.string.common_owner);
        } else {
            T2.setLabelText((String) null);
        }
    }

    @NonNull
    /* renamed from: n */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void o(View.OnClickListener onClickListener) {
        this.f63824e = onClickListener;
    }

    public void p(View.OnLongClickListener onLongClickListener) {
        this.f63823d = onLongClickListener;
    }
}
