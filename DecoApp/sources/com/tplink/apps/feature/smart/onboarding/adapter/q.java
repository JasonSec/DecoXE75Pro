package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.a1;

public class q extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40872a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40873b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f40874c;

    /* renamed from: d  reason: collision with root package name */
    private a f40875d;

    /* renamed from: e  reason: collision with root package name */
    private c f40876e;

    public interface a {
        void a(View view);

        void b(View view);
    }

    public static class b extends RecyclerView.a0 {
        a1 I;

        public b(a1 a1Var) {
            super(a1Var.getRoot());
            this.I = a1Var;
        }
    }

    public q(Context context, List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40873b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f40874c = arrayList2;
        this.f40872a = context;
        arrayList.clear();
        arrayList.addAll(list);
        arrayList2.clear();
        for (IotClientBean iot_client_id : list) {
            this.f40874c.add(iot_client_id.getIot_client_id());
        }
    }

    private int j(IotClientBean iotClientBean) {
        return iotClientBean == null ? c.h.mp_iot_ill_iotdevice_smart_device : com.tplink.apps.feature.smart.onboarding.view.utils.a.j(this.f40872a, iotClientBean);
    }

    private String k(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l(b bVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            bVar.f13134a.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        a aVar;
        if (this.f40876e == null) {
            this.f40876e = new sb.c();
        }
        if (!this.f40876e.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceFoundAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (aVar = this.f40875d) != null) {
            aVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar, View view) {
        a aVar;
        if (this.f40876e == null) {
            this.f40876e = new sb.c();
        }
        if (!this.f40876e.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceFoundAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (aVar = this.f40875d) != null) {
            aVar.b(bVar.f13134a);
        }
    }

    public int getItemCount() {
        return this.f40873b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        IotClientBean iotClientBean = this.f40873b.get(i10);
        bVar.f13134a.setTag(iotClientBean);
        int i11 = 0;
        bVar.I.f52711g.setVisibility(i10 + 1 != getItemCount() ? 0 : 4);
        bVar.I.f52709e.setText(k(iotClientBean));
        String mac = iotClientBean.getMac();
        if (mac == null) {
            mac = "";
        }
        bVar.I.f52708d.setText(this.f40872a.getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{mac}));
        TextView textView = bVar.I.f52708d;
        if (mac.isEmpty()) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        bVar.I.f52707c.setImageResource(j(iotClientBean));
        bVar.I.f52706b.setChecked(this.f40874c.contains(iotClientBean.getIot_client_id()));
        bVar.I.f52706b.setOnUserCheckedChangeListener(new l(bVar));
        bVar.f13134a.setOnClickListener(new m(this));
        bVar.I.f52710f.setOnClickListener(new n(this, bVar));
        g.g(bVar.I.f52710f).g();
        g.g(bVar.I.getRoot()).i(new o(bVar)).r(new p(bVar));
    }

    @NonNull
    /* renamed from: r */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(a1.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void s(a aVar) {
        this.f40875d = aVar;
    }

    public void t(List<String> list) {
        this.f40874c.clear();
        this.f40874c.addAll(list);
        notifyDataSetChanged();
    }
}
