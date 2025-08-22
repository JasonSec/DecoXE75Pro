package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.z0;

public class k extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40848a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40849b;

    /* renamed from: c  reason: collision with root package name */
    private a f40850c;

    /* renamed from: d  reason: collision with root package name */
    private c f40851d;

    public interface a {
        void a(View view);

        void b(View view);
    }

    public static class b extends RecyclerView.a0 {
        z0 I;

        public b(z0 z0Var) {
            super(z0Var.getRoot());
            this.I = z0Var;
        }
    }

    public k(Context context, List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40849b = arrayList;
        this.f40848a = context;
        arrayList.clear();
        arrayList.addAll(list);
    }

    private int h(IotClientBean iotClientBean) {
        return iotClientBean == null ? c.h.mp_iot_ill_iotdevice_smart_device : com.tplink.apps.feature.smart.onboarding.view.utils.a.j(this.f40848a, iotClientBean);
    }

    private String i(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        a aVar;
        if (this.f40851d == null) {
            this.f40851d = new sb.c();
        }
        if (!this.f40851d.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceAddedAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f40850c) != null) {
            aVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(b bVar, View view) {
        a aVar;
        if (this.f40851d == null) {
            this.f40851d = new sb.c();
        }
        if (!this.f40851d.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceAddedAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (aVar = this.f40850c) != null) {
            aVar.b(bVar.f13134a);
        }
    }

    public int getItemCount() {
        return this.f40849b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        IotClientBean iotClientBean = this.f40849b.get(i10);
        bVar.f13134a.setTag(iotClientBean);
        bVar.I.f53341f.setText(i(iotClientBean));
        String mac = iotClientBean.getMac();
        if (mac == null) {
            mac = "";
        }
        int i11 = 0;
        bVar.I.f53340e.setText(this.f40848a.getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{mac}));
        TextView textView = bVar.I.f53340e;
        if (mac.isEmpty()) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        bVar.I.f53338c.setImageResource(h(iotClientBean));
        bVar.f13134a.setOnClickListener(new h(this));
        bVar.I.f53342g.setOnClickListener(new i(this, bVar));
        g.g(bVar.I.getRoot()).r(new j(bVar)).b(this.f40848a.getString(c.k.common_edit));
    }

    @NonNull
    /* renamed from: n */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(z0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void o(a aVar) {
        this.f40850c = aVar;
    }

    public void p(List<IotClientBean> list) {
        if (list != null) {
            this.f40849b.clear();
            this.f40849b.addAll(list);
        }
        notifyDataSetChanged();
    }
}
