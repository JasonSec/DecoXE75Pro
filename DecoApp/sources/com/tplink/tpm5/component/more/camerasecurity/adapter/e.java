package com.tplink.tpm5.component.more.camerasecurity.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.b;
import gk.re;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<ig.a> f61455a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private ig.a f61456b = null;

    /* renamed from: c  reason: collision with root package name */
    private Context f61457c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f61458d;

    /* renamed from: e  reason: collision with root package name */
    private c f61459e;

    static class a extends RecyclerView.a0 {
        re I;

        public a(@NonNull View view) {
            super(view);
            this.I = re.a(view);
        }
    }

    public e(Context context) {
        this.f61457c = context;
    }

    private int i(ig.a aVar) {
        if (aVar.a() == null) {
            return b.q(aVar.c());
        }
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setCategory(x.v(aVar.a()));
        iotClientBean.setSubcategory(aVar.g());
        return b.z(iotClientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(ig.a aVar, View view) {
        if (this.f61459e == null) {
            this.f61459e = new c();
        }
        if (!this.f61459e.b(d.b("com/tplink/tpm5/component/more/camerasecurity/adapter/CameraListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f61456b = aVar;
            View.OnClickListener onClickListener = this.f61458d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k(a aVar, int i10) {
        return g.s(aVar.I.f85022d.getText().toString(), this.f61457c.getString(R.string.camera_security_number_of_total, new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(getItemCount())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean l(ig.a aVar) {
        return Boolean.valueOf(Objects.equals(aVar.e(), this.f61456b.e()));
    }

    public int getItemCount() {
        return this.f61455a.size();
    }

    public ig.a h() {
        return this.f61456b;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ig.a aVar2 = this.f61455a.get(i10);
        aVar.I.f85020b.setImageResource(i(aVar2));
        aVar.I.f85020b.setAlpha(aVar2.h() ? 1.0f : 0.5f);
        aVar.I.f85022d.setText(b.n(new ClientBean(aVar2.f(), aVar2.c()), aVar.f13134a.getContext()));
        aVar.I.f85021c.setSelected(Objects.equals(aVar2.e(), this.f61456b.e()));
        aVar.I.f85022d.setSelected(Objects.equals(aVar2.e(), this.f61456b.e()));
        aVar.I.f85021c.setTag(aVar2);
        aVar.I.f85021c.setOnClickListener(new b(this, aVar2));
        g.g(aVar.I.getRoot()).r(new c(this, aVar, i10)).f(new d(this, aVar2));
    }

    @NonNull
    /* renamed from: n */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(re.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void o(View.OnClickListener onClickListener) {
        this.f61458d = onClickListener;
    }

    public void p(List<ig.a> list) {
        this.f61455a.clear();
        if (list != null) {
            this.f61455a.addAll(list);
        }
        boolean z10 = true;
        for (ig.a next : this.f61455a) {
            ig.a aVar = this.f61456b;
            if (aVar != null && Objects.equals(aVar.e(), next.e())) {
                z10 = false;
            }
        }
        if ((this.f61456b == null || z10) && !this.f61455a.isEmpty()) {
            this.f61456b = this.f61455a.get(0);
        }
        notifyDataSetChanged();
    }
}
