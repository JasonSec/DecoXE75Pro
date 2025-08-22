package com.tplink.tpm5.component.dashboard.adapter;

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
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.hg;
import java.util.ArrayList;
import java.util.List;

public class f extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private GenericNetwork f60690a;

    /* renamed from: b  reason: collision with root package name */
    private final List<GenericNetwork> f60691b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f60692c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f60693d;

    public static class a extends j.b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f60694c = "network_name";

        /* renamed from: d  reason: collision with root package name */
        private static final String f60695d = "device_model";

        /* renamed from: e  reason: collision with root package name */
        private static final String f60696e = "device_mac";

        /* renamed from: f  reason: collision with root package name */
        private static final String f60697f = "device_color";

        /* renamed from: a  reason: collision with root package name */
        private final List<GenericNetwork> f60698a;

        /* renamed from: b  reason: collision with root package name */
        private final List<GenericNetwork> f60699b;

        public a(List<GenericNetwork> list, List<GenericNetwork> list2) {
            this.f60698a = list;
            this.f60699b = list2;
        }

        public boolean a(int i10, int i11) {
            GenericNetwork genericNetwork = this.f60698a.get(i10);
            GenericNetwork genericNetwork2 = this.f60699b.get(i11);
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
            return this.f60698a.get(i10).W(this.f60699b.get(i11));
        }

        @Nullable
        public Object c(int i10, int i11) {
            GenericNetwork genericNetwork = this.f60698a.get(i10);
            GenericNetwork genericNetwork2 = this.f60699b.get(i11);
            Bundle bundle = new Bundle();
            if (!genericNetwork.L().equals(genericNetwork2.L())) {
                bundle.putString(f60694c, genericNetwork2.L());
            }
            if (!(genericNetwork.p() == null || genericNetwork2.p() == null)) {
                if (genericNetwork.p().getDeviceMac() != null && !genericNetwork.p().getDeviceMac().equals(genericNetwork2.p().getDeviceMac())) {
                    bundle.putString(f60696e, genericNetwork2.p().getDeviceMac());
                }
                if (!genericNetwork.p().getDeviceModel().equals(genericNetwork2.p().getDeviceModel())) {
                    bundle.putString("device_model", genericNetwork2.p().getDeviceModel());
                }
                String d10 = ld.b.d(genericNetwork.p());
                if (d10 != null && !d10.equals(ld.b.d(genericNetwork2.p()))) {
                    bundle.putString(f60697f, ld.b.d(genericNetwork2.p()));
                }
            }
            return bundle;
        }

        public int d() {
            return this.f60699b.size();
        }

        public int e() {
            return this.f60698a.size();
        }
    }

    public static class b extends RecyclerView.a0 {
        hg I;

        public b(hg hgVar) {
            super(hgVar.getRoot());
            this.I = hgVar;
        }
    }

    public f(List<GenericNetwork> list, GenericNetwork genericNetwork, boolean z10) {
        this.f60691b = list;
        this.f60690a = genericNetwork;
        this.f60693d = z10;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g(com.tplink.tpm5.component.dashboard.adapter.f.b r4, android.os.Bundle r5, com.tplink.apps.network.manager.model.GenericNetwork r6) {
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
            gk.hg r1 = r4.I
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f82440b
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r0 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromCloudModelOrDefault(r0)
            java.lang.String r2 = ld.b.v(r6)
            int r0 = r0.getDeviceLargeImageResource(r2)
            r1.setStartIcon((int) r0)
            goto L_0x0008
        L_0x0062:
            gk.hg r0 = r4.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82440b
            java.lang.String r1 = r6.A()
            r0.setContentText((java.lang.String) r1)
            goto L_0x0008
        L_0x006e:
            gk.hg r0 = r4.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f82440b
            android.widget.TextView r0 = r0.getTitle()
            java.lang.String r1 = r6.L()
            r0.setText(r1)
            goto L_0x0008
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.dashboard.adapter.f.g(com.tplink.tpm5.component.dashboard.adapter.f$b, android.os.Bundle, com.tplink.apps.network.manager.model.GenericNetwork):void");
    }

    private void j(TPTwoLineItemView tPTwoLineItemView, GenericNetwork genericNetwork) {
        g.g(tPTwoLineItemView).r(new d(this, genericNetwork, tPTwoLineItemView)).h(new e(tPTwoLineItemView));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k(GenericNetwork genericNetwork, TPTwoLineItemView tPTwoLineItemView) {
        String L = genericNetwork.L();
        if (genericNetwork.W(this.f60690a) && this.f60693d) {
            L = g.s(L, tPTwoLineItemView.getContext().getString(R.string.m6_automation_add_new_task_trigger_complete_connected));
        }
        if (genericNetwork.p() == null) {
            return L;
        }
        return g.s(L, tPTwoLineItemView.getContext().getString(R.string.address_detail_mac_address), genericNetwork.p().getDeviceMac());
    }

    public int getItemCount() {
        List<GenericNetwork> list = this.f60691b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public GenericNetwork h() {
        return this.f60690a;
    }

    public List<GenericNetwork> i() {
        return this.f60691b;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        GenericNetwork genericNetwork = this.f60691b.get(i10);
        bVar.I.f82440b.getTitle().setText(genericNetwork.L());
        if (genericNetwork.p() != null) {
            bVar.I.f82440b.setContentText(genericNetwork.A());
            bVar.I.f82440b.setStartIcon(OnboardingDeviceModel.fromCloudModelOrDefault(genericNetwork.B()).getDeviceLargeImageResource(ld.b.v(genericNetwork)));
        }
        if (!genericNetwork.W(this.f60690a) || !this.f60693d) {
            bVar.I.f82440b.setLabelText((String) null);
        } else {
            bVar.I.f82440b.setLabelText((int) R.string.m6_automation_add_new_task_trigger_complete_connected);
        }
        bVar.I.f82440b.setTag(genericNetwork);
        bVar.I.f82440b.setOnClickListener(this.f60692c);
        j(bVar.I.f82440b, genericNetwork);
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull b bVar, int i10, @NonNull List<Object> list) {
        GenericNetwork genericNetwork = this.f60691b.get(i10);
        if (list.isEmpty()) {
            bVar.I.f82440b.getTitle().setText(genericNetwork.L());
            if (genericNetwork.p() != null) {
                bVar.I.f82440b.setContentText(genericNetwork.p().getDeviceMac());
                bVar.I.f82440b.setStartIcon(OnboardingDeviceModel.fromCloudModelOrDefault(genericNetwork.B()).getDeviceLargeImageResource(ld.b.v(genericNetwork)));
            }
        } else {
            g(bVar, (Bundle) list.get(0), genericNetwork);
        }
        if (!genericNetwork.W(this.f60690a) || !this.f60693d) {
            bVar.I.f82440b.setLabelText((String) null);
        } else {
            bVar.I.f82440b.setLabelText((int) R.string.m6_automation_add_new_task_trigger_complete_connected);
        }
        bVar.I.f82440b.setTag(genericNetwork);
        bVar.I.f82440b.setOnClickListener(this.f60692c);
        j(bVar.I.f82440b, genericNetwork);
    }

    @NonNull
    /* renamed from: o */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(hg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void p(View.OnClickListener onClickListener) {
        this.f60692c = onClickListener;
    }

    public void q(List<GenericNetwork> list, GenericNetwork genericNetwork, boolean z10) {
        this.f60690a = genericNetwork;
        this.f60693d = z10;
        ArrayList arrayList = new ArrayList(list);
        j.c(new a(this.f60691b, arrayList), false).e(this);
        this.f60691b.clear();
        this.f60691b.addAll(arrayList);
    }
}
