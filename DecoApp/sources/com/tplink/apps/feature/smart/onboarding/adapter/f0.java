package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.design.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.b1;

public class f0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<IotClientBean> f40831a;

    /* renamed from: b  reason: collision with root package name */
    private final List<SpaceBean> f40832b;

    /* renamed from: c  reason: collision with root package name */
    private a f40833c;

    /* renamed from: d  reason: collision with root package name */
    private c f40834d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    public static class b extends RecyclerView.a0 {
        b1 I;

        public b(@NonNull b1 b1Var) {
            super(b1Var.getRoot());
            this.I = b1Var;
        }
    }

    public f0(List<IotClientBean> list, List<SpaceBean> list2) {
        ArrayList arrayList = new ArrayList();
        this.f40831a = arrayList;
        this.f40832b = list2;
        arrayList.clear();
        arrayList.addAll(list);
    }

    private int h(@NonNull IotClientBean iotClientBean, Context context) {
        return com.tplink.apps.feature.smart.onboarding.view.utils.a.j(context, iotClientBean);
    }

    private String i(@NonNull IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    private String j(@NonNull IotClientBean iotClientBean, Context context) {
        return com.tplink.apps.feature.smart.onboarding.util.a.d(context, iotClientBean.getSpace_id(), this.f40832b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        a aVar;
        if (this.f40834d == null) {
            this.f40834d = new c();
        }
        if (!this.f40834d.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceTssSettingAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f40833c) != null) {
            aVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar, View view) {
        a aVar;
        if (this.f40834d == null) {
            this.f40834d = new c();
        }
        if (!this.f40834d.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceTssSettingAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (aVar = this.f40833c) != null) {
            aVar.b(bVar.f13134a);
        }
    }

    public int getItemCount() {
        return this.f40831a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        IotClientBean iotClientBean = this.f40831a.get(i10);
        bVar.f13134a.setTag(iotClientBean);
        bVar.I.f52748b.setImageResource(h(iotClientBean, bVar.f13134a.getContext()));
        bVar.I.f52749c.setText(i(iotClientBean));
        bVar.I.f52752f.setText(j(iotClientBean, bVar.f13134a.getContext()));
        bVar.I.f52750d.setVisibility(i10 + 1 < getItemCount() ? 0 : 8);
        bVar.f13134a.setOnClickListener(new c0(this));
        bVar.I.f52753g.setOnClickListener(new d0(this, bVar));
        g.g(bVar.I.getRoot()).r(new e0(bVar)).b(bVar.f13134a.getContext().getString(c.k.common_edit));
    }

    @NonNull
    /* renamed from: o */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(b1.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void p(a aVar) {
        this.f40833c = aVar;
    }

    public void q(List<IotClientBean> list) {
        if (list != null) {
            this.f40831a.clear();
            this.f40831a.addAll(list);
        }
        notifyDataSetChanged();
    }
}
