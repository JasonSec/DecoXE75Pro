package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class m extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientBean> f75720a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, ClientSampleModel> f75721b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f75722c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f75723d = false;

    /* renamed from: e  reason: collision with root package name */
    private c f75724e;

    /* access modifiers changed from: private */
    public /* synthetic */ void j(e eVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f75724e == null) {
            this.f75724e = new c();
        }
        if (!this.f75724e.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlSelectedClientAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f75722c) != null) {
            onClickListener.onClick(eVar.T().getEndIcon());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        View.OnClickListener onClickListener;
        if (this.f75724e == null) {
            this.f75724e = new c();
        }
        if (!this.f75724e.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlSelectedClientAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f75722c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int m(ClientBean clientBean, ClientBean clientBean2) {
        String name = clientBean.getName();
        String name2 = clientBean2.getName();
        return q7.g(name, clientBean.isOnline(), clientBean.getMac(), name2, clientBean2.isOnline(), clientBean2.getMac());
    }

    private void r(e eVar, ClientBean clientBean) {
        ExtensionsKt.h0(this.f75721b.get(clientBean.getMac()), clientBean.isOnline() ? b.q(clientBean.getClientType()) : b.r(clientBean.getClientType()), eVar.T());
        if (!clientBean.isOnline() || !ExtensionsKt.C(eVar.T().getContext(), clientBean.getMac(), clientBean.getIp())) {
            eVar.T().setLabelText((String) null);
        } else {
            eVar.T().setLabelText((int) R.string.common_me);
        }
    }

    public int getItemCount() {
        return this.f75720a.size();
    }

    public void i(boolean z10) {
        this.f75723d = z10;
        notifyDataSetChanged();
    }

    /* renamed from: n */
    public void onBindViewHolder(@NotNull @NonNull e eVar, int i10) {
        View view;
        View.OnClickListener onClickListener;
        ClientBean clientBean = this.f75720a.get(i10);
        boolean z10 = false;
        eVar.T().getStartIcon().setVisibility(0);
        r(eVar, clientBean);
        eVar.T().getTitle().setText(b.n(clientBean, eVar.T().getContext()));
        eVar.T().setContentText(clientBean.getMac());
        eVar.T().getEndIcon().setVisibility(this.f75723d ? 8 : 0);
        eVar.T().getEndIcon().setImageResource(R.drawable.mp_svg_nav_more_secondary);
        eVar.T().getEndIcon().setContentDescription(eVar.T().getContext().getString(R.string.m6_setting_more_title));
        TPListItemViewHelper itemViewHelper = eVar.T().getItemViewHelper();
        if (i10 != this.f75720a.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        eVar.T().getEndIcon().setTag(clientBean);
        if (g.q(eVar.T().getContext())) {
            view = eVar.T();
            onClickListener = new i(this, eVar);
        } else {
            view = eVar.T().getEndIcon();
            onClickListener = new j(this);
        }
        view.setOnClickListener(onClickListener);
        g.g(eVar.T()).r(new k(eVar, clientBean));
    }

    @NotNull
    @NonNull
    /* renamed from: o */
    public e onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void p(Map<String, ClientSampleModel> map) {
        if (map != null && !map.isEmpty()) {
            this.f75721b.clear();
            this.f75721b.putAll(map);
        }
    }

    public void q(View.OnClickListener onClickListener) {
        this.f75722c = onClickListener;
    }

    public void s(List<ClientBean> list) {
        Collections.sort(list, new l());
        this.f75720a.clear();
        this.f75720a.addAll(list);
        notifyDataSetChanged();
    }
}
