package com.tplink.tpm5.component.network.scaffold.adapter;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.x4;
import gk.gg;
import java.util.ArrayList;
import java.util.List;
import sb.d;

public class i extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private GenericNetwork f74754a;

    /* renamed from: b  reason: collision with root package name */
    private final List<GenericNetwork> f74755b;

    /* renamed from: c  reason: collision with root package name */
    private c f74756c = null;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f74757d;

    public static class a extends RecyclerView.a0 {
        gg I;

        a(gg ggVar) {
            super(ggVar.getRoot());
            this.I = ggVar;
        }
    }

    public static class b extends j.b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f74758c = "network_name";

        /* renamed from: d  reason: collision with root package name */
        private static final String f74759d = "device_model";

        /* renamed from: e  reason: collision with root package name */
        private static final String f74760e = "device_mac";

        /* renamed from: f  reason: collision with root package name */
        private static final String f74761f = "device_color";

        /* renamed from: a  reason: collision with root package name */
        private final List<GenericNetwork> f74762a;

        /* renamed from: b  reason: collision with root package name */
        private final List<GenericNetwork> f74763b;

        public b(List<GenericNetwork> list, List<GenericNetwork> list2) {
            this.f74762a = list;
            this.f74763b = list2;
        }

        public boolean a(int i10, int i11) {
            GenericNetwork genericNetwork = this.f74762a.get(i10);
            GenericNetwork genericNetwork2 = this.f74763b.get(i11);
            if (!genericNetwork.L().equals(genericNetwork2.L())) {
                return false;
            }
            if (!(genericNetwork.p() == null || genericNetwork2.p() == null)) {
                if ((genericNetwork.p().getDeviceMac() != null && !genericNetwork.p().getDeviceMac().equals(genericNetwork2.p().getDeviceMac())) || !genericNetwork.p().getDeviceModel().equals(genericNetwork2.p().getDeviceModel())) {
                    return false;
                }
                String d10 = ld.b.d(genericNetwork.p());
                if (d10 != null && !d10.equals(ld.b.d(genericNetwork2.p()))) {
                    return false;
                }
            }
            return i10 == i11;
        }

        public boolean b(int i10, int i11) {
            return this.f74762a.get(i10).W(this.f74763b.get(i11));
        }

        @Nullable
        public Object c(int i10, int i11) {
            GenericNetwork genericNetwork = this.f74762a.get(i10);
            GenericNetwork genericNetwork2 = this.f74763b.get(i11);
            Bundle bundle = new Bundle();
            if (!genericNetwork.L().equals(genericNetwork2.L())) {
                bundle.putString(f74758c, genericNetwork2.L());
            }
            if (!(genericNetwork.p() == null || genericNetwork2.p() == null)) {
                if (genericNetwork.p().getDeviceMac() != null && !genericNetwork.p().getDeviceMac().equals(genericNetwork2.p().getDeviceMac())) {
                    bundle.putString(f74760e, genericNetwork2.p().getDeviceMac());
                }
                if (!genericNetwork.p().getDeviceModel().equals(genericNetwork2.p().getDeviceModel())) {
                    bundle.putString("device_model", genericNetwork2.p().getDeviceModel());
                }
                String d10 = ld.b.d(genericNetwork.p());
                if (d10 != null && !d10.equals(ld.b.d(genericNetwork2.p()))) {
                    bundle.putString(f74761f, ld.b.d(genericNetwork2.p()));
                }
            }
            return bundle;
        }

        public int d() {
            return this.f74763b.size();
        }

        public int e() {
            return this.f74762a.size();
        }
    }

    public interface c {
        void a(GenericNetwork genericNetwork, boolean z10);
    }

    public i(List<GenericNetwork> list, GenericNetwork genericNetwork) {
        this.f74755b = list;
        this.f74754a = genericNetwork;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j(com.tplink.tpm5.component.network.scaffold.adapter.i.a r4, android.os.Bundle r5, com.tplink.apps.network.manager.model.GenericNetwork r6) {
        /*
            r3 = this;
            java.util.Set r5 = r5.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0008:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x007e
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r0.hashCode()
            r2 = 1
            switch(r1) {
                case -600303558: goto L_0x003b;
                case -591076352: goto L_0x0031;
                case -19659268: goto L_0x0027;
                case 781506534: goto L_0x001d;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0045
        L_0x001d:
            java.lang.String r1 = "device_mac"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = r2
            goto L_0x0046
        L_0x0027:
            java.lang.String r1 = "network_name"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = 0
            goto L_0x0046
        L_0x0031:
            java.lang.String r1 = "device_model"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = 2
            goto L_0x0046
        L_0x003b:
            java.lang.String r1 = "device_color"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0045
            r0 = 3
            goto L_0x0046
        L_0x0045:
            r0 = -1
        L_0x0046:
            if (r0 == 0) goto L_0x006e
            if (r0 == r2) goto L_0x0062
            java.lang.String r0 = r6.B()
            gk.gg r1 = r4.I
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82156b
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromCloudModelOrDefault(r0)
            java.lang.String r2 = ld.b.v(r6)
            int r0 = r0.getDeviceLargeImageResource(r2)
            r1.setStartIcon((int) r0)
            goto L_0x0008
        L_0x0062:
            gk.gg r0 = r4.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82156b
            java.lang.String r1 = r6.A()
            r0.setContentText((java.lang.String) r1)
            goto L_0x0008
        L_0x006e:
            gk.gg r0 = r4.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82156b
            android.widget.TextView r0 = r0.getTitle()
            java.lang.String r1 = r6.L()
            r0.setText(r1)
            goto L_0x0008
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.scaffold.adapter.i.j(com.tplink.tpm5.component.network.scaffold.adapter.i$a, android.os.Bundle, com.tplink.apps.network.manager.model.GenericNetwork):void");
    }

    private void l(TPTwoLineItemView tPTwoLineItemView, GenericNetwork genericNetwork) {
        g.g(tPTwoLineItemView).f(new f(this, genericNetwork)).r(new g(genericNetwork, tPTwoLineItemView)).h(new h(tPTwoLineItemView));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean m(GenericNetwork genericNetwork) {
        return Boolean.valueOf(genericNetwork.W(this.f74754a));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n(GenericNetwork genericNetwork, TPTwoLineItemView tPTwoLineItemView) {
        String L = genericNetwork.L();
        if (genericNetwork.p() == null) {
            return L;
        }
        return g.s(L, tPTwoLineItemView.getContext().getString(R.string.address_detail_mac_address), genericNetwork.p().getDeviceMac());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(View view) {
        if (this.f74757d == null) {
            this.f74757d = new sb.c();
        }
        boolean z10 = true;
        if (!this.f74757d.b(d.b("com/tplink/tpm5/component/network/scaffold/adapter/DropDownNetworkListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && this.f74756c != null) {
            GenericNetwork genericNetwork = (GenericNetwork) view.getTag();
            if (genericNetwork == null || !genericNetwork.W(this.f74754a)) {
                z10 = false;
            }
            this.f74756c.a(genericNetwork, z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(View view) {
        if (this.f74757d == null) {
            this.f74757d = new sb.c();
        }
        boolean z10 = true;
        if (!this.f74757d.b(d.b("com/tplink/tpm5/component/network/scaffold/adapter/DropDownNetworkListAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && this.f74756c != null) {
            GenericNetwork genericNetwork = (GenericNetwork) view.getTag();
            if (genericNetwork == null || !genericNetwork.W(this.f74754a)) {
                z10 = false;
            }
            this.f74756c.a(genericNetwork, z10);
        }
    }

    public int getItemCount() {
        List<GenericNetwork> list = this.f74755b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<GenericNetwork> k() {
        return this.f74755b;
    }

    /* renamed from: r */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        GenericNetwork genericNetwork = this.f74755b.get(i10);
        aVar.I.f82156b.setTag(genericNetwork);
        aVar.I.f82156b.setOnClickListener(new d(this));
        aVar.I.f82156b.getTitle().setText(genericNetwork.L());
        if (genericNetwork.p() != null) {
            aVar.I.f82156b.getContent().setText(genericNetwork.p().getDeviceMac());
            aVar.I.f82156b.setStartIcon(x4.e(genericNetwork.B(), ld.b.v(genericNetwork)));
        }
        if (genericNetwork.W(this.f74754a)) {
            aVar.I.f82156b.setEndIcon((int) R.drawable.svg_hook);
        } else {
            aVar.I.f82156b.setEndIcon((Drawable) null);
        }
        l(aVar.I.f82156b, genericNetwork);
    }

    /* renamed from: s */
    public void onBindViewHolder(@NonNull a aVar, int i10, @NonNull List<Object> list) {
        GenericNetwork genericNetwork = this.f74755b.get(i10);
        aVar.I.f82156b.setTag(genericNetwork);
        aVar.I.f82156b.setOnClickListener(new e(this));
        if (list.isEmpty()) {
            aVar.I.f82156b.getTitle().setText(genericNetwork.L());
            if (genericNetwork.p() != null) {
                aVar.I.f82156b.getContent().setText(genericNetwork.p().getDeviceMac());
                aVar.I.f82156b.setStartIcon(x4.e(genericNetwork.B(), ld.b.d(genericNetwork.p())));
            }
        } else {
            j(aVar, (Bundle) list.get(0), genericNetwork);
        }
        if (genericNetwork.W(this.f74754a)) {
            aVar.I.f82156b.setEndIcon((int) R.drawable.svg_hook);
        } else {
            aVar.I.f82156b.setEndIcon((Drawable) null);
        }
        l(aVar.I.f82156b, genericNetwork);
    }

    @NonNull
    /* renamed from: t */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(gg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void u(c cVar) {
        this.f74756c = cVar;
    }

    public void v(GenericNetwork genericNetwork, List<GenericNetwork> list) {
        this.f74754a = genericNetwork;
        ArrayList arrayList = new ArrayList(list);
        j.c(new b(this.f74755b, arrayList), false).e(this);
        this.f74755b.clear();
        this.f74755b.addAll(arrayList);
    }
}
