package com.tplink.tpm5.component.more.camerasecurity.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import gk.wf;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class o extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<ig.a> f61486a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Context f61487b;

    /* renamed from: c  reason: collision with root package name */
    private String f61488c = "";

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f61489d;

    /* renamed from: e  reason: collision with root package name */
    private c f61490e;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final wf I;

        public a(@NonNull View view) {
            super(view);
            this.I = wf.a(view);
        }
    }

    public o(Context context) {
        this.f61487b = context;
    }

    private int i(ig.a aVar) {
        if (aVar.a() != null) {
            IotClientBean iotClientBean = new IotClientBean();
            iotClientBean.setCategory(x.v(aVar.a()));
            iotClientBean.setSubcategory(aVar.g());
            return aVar.h() ? b.z(iotClientBean) : b.B(iotClientBean);
        }
        boolean h10 = aVar.h();
        String c10 = aVar.c();
        return h10 ? b.q(c10) : b.r(c10);
    }

    private boolean j(ig.a aVar) {
        return aVar.a() == null && aVar.h() && ExtensionsKt.C(this.f61487b, aVar.e(), aVar.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(a aVar, View view) {
        if (this.f61490e == null) {
            this.f61490e = new c();
        }
        if (!this.f61490e.b(d.b("com/tplink/tpm5/component/more/camerasecurity/adapter/LocalOnlyListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f61489d.onClick(aVar.I.f86177d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(a aVar, View view) {
        if (this.f61490e == null) {
            this.f61490e = new c();
        }
        if (!this.f61490e.b(d.b("com/tplink/tpm5/component/more/camerasecurity/adapter/LocalOnlyListAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f61489d.onClick(aVar.I.f86177d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m() {
        return this.f61487b.getString(R.string.camera_security_remove_client);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n(String str, ig.a aVar, String str2) {
        return g.s(str, this.f61487b.getString(R.string.easy_mesh_device_mac, new Object[]{aVar.e().replace("-", "")}), str2);
    }

    public int getItemCount() {
        return this.f61486a.size();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f61489d = onClickListener;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        String str;
        View.OnClickListener onClickListener;
        View view;
        Context context;
        int i11;
        a aVar = (a) a0Var;
        ig.a aVar2 = this.f61486a.get(i10);
        int i12 = 8;
        if (!this.f61488c.equals(aVar2.e())) {
            aVar.I.f86175b.setVisibility(0);
            aVar.I.f86176c.setVisibility(8);
        } else {
            aVar.I.f86175b.setVisibility(4);
            aVar.I.f86176c.setVisibility(0);
        }
        aVar.I.f86177d.setStartIcon(i(aVar2));
        aVar.I.f86177d.getTitle().setText(b.n(new ClientBean(aVar2.f(), aVar2.c()), aVar.I.f86177d.getContext()));
        if (j(aVar2)) {
            aVar.I.f86177d.setLabelText((int) R.string.common_me);
            str = g.s(aVar.I.f86177d.getTitle().getText().toString(), this.f61487b.getString(R.string.common_me));
        } else {
            aVar.I.f86177d.setLabelText((String) null);
            str = aVar.I.f86177d.getTitle().getText().toString();
        }
        aVar.I.f86177d.setContentText(aVar2.e());
        aVar.I.f86177d.setTag(aVar2.e());
        if (g.q(this.f61487b)) {
            view = aVar.I.getRoot();
            onClickListener = new k(this, aVar);
        } else {
            view = aVar.I.f86175b;
            onClickListener = new l(this, aVar);
        }
        view.setOnClickListener(onClickListener);
        MaterialDivider divider = aVar.I.f86177d.getDivider();
        if (i10 != getItemCount() - 1) {
            i12 = 0;
        }
        divider.setVisibility(i12);
        if (aVar2.h()) {
            context = this.f61487b;
            i11 = R.string.common_online;
        } else {
            context = this.f61487b;
            i11 = R.string.common_offline;
        }
        g.g(aVar.I.getRoot()).g().h(new m(this)).r(new n(this, str, aVar2, context.getString(i11)));
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_local_only_phone, viewGroup, false));
    }

    public void p(String str) {
        this.f61488c = str;
        notifyDataSetChanged();
    }

    public void q(List<ig.a> list) {
        if (list != null) {
            this.f61486a.clear();
            this.f61486a.addAll(list);
            notifyDataSetChanged();
        }
    }
}
