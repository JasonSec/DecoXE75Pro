package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.e;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.SignalLevelListResult;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

public class w extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private Context f73275a;

    /* renamed from: b  reason: collision with root package name */
    private List<lj.e> f73276b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f73277c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f73278d;

    /* renamed from: e  reason: collision with root package name */
    private c f73279e;

    public interface a {
        void a(View view);
    }

    public w(Context context, List<lj.e> list) {
        this.f73275a = context;
        o(list);
    }

    private int h(int i10) {
        return i10 >= 3 ? R.drawable.svg_network_wifi_strong : i10 >= 2 ? R.drawable.svg_network_wifi_medium : R.drawable.svg_network_wifi_weak;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(GenericDevice genericDevice, View view) {
        if (this.f73279e == null) {
            this.f73279e = new c();
        }
        if (!this.f73279e.b(d.b("com/tplink/tpm5/component/network/device/adapter/DeviceSignalSourceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            m(genericDevice.getDeviceId());
            a aVar = this.f73277c;
            if (aVar != null) {
                aVar.a(view);
            }
        }
    }

    public String f() {
        return this.f73278d;
    }

    public List<lj.e> g() {
        return this.f73276b;
    }

    public int getItemCount() {
        List<lj.e> list = this.f73276b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0066, code lost:
        if (ld.b.F0(r1) == false) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x022b  */
    /* renamed from: j */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.e r8, int r9) {
        /*
            r7 = this;
            java.util.List<lj.e> r0 = r7.f73276b
            java.lang.Object r0 = r0.get(r9)
            lj.e r0 = (lj.e) r0
            com.tplink.apps.network.manager.model.GenericDevice r1 = r0.c()
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L_0x0069
            boolean r4 = r1.isMasterDevice()
            if (r4 == 0) goto L_0x0069
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getLabel()
            boolean r5 = ld.b.d0(r1)
            if (r5 == 0) goto L_0x0027
            r5 = r2
            goto L_0x0028
        L_0x0027:
            r5 = r3
        L_0x0028:
            r4.setVisibility(r5)
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getLabel()
            r5 = 2131953164(0x7f13060c, float:1.9542791E38)
            r4.setText(r5)
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getLabel()
            android.content.Context r5 = r7.f73275a
            int r6 = nk.b.o(r5)
            int r5 = androidx.core.content.ContextCompat.getColor(r5, r6)
            r4.setTextColor(r5)
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getLabel()
            r5 = 2131233106(0x7f080952, float:1.808234E38)
            r4.setBackgroundResource(r5)
            boolean r4 = ld.b.s0(r1)
            if (r4 == 0) goto L_0x007c
            boolean r4 = ld.b.F0(r1)
            if (r4 != 0) goto L_0x007c
            goto L_0x00a5
        L_0x0069:
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.TextView r4 = r4.getLabel()
            r4.setVisibility(r2)
            if (r1 == 0) goto L_0x0094
            boolean r4 = ld.b.F0(r1)
            if (r4 == 0) goto L_0x0094
        L_0x007c:
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.ImageView r4 = r4.getStartIcon()
            java.lang.String r5 = r1.getDeviceModel()
            java.lang.String r6 = ld.b.d(r1)
            int r5 = com.tplink.tpm5.component.network.device.view.x4.g(r5, r6)
        L_0x0090:
            r4.setImageResource(r5)
            goto L_0x00d6
        L_0x0094:
            if (r1 == 0) goto L_0x009d
            boolean r4 = ld.b.q0(r1)
            if (r4 != 0) goto L_0x009d
            goto L_0x007c
        L_0x009d:
            if (r1 == 0) goto L_0x00ba
            boolean r4 = ld.b.s0(r1)
            if (r4 == 0) goto L_0x00ba
        L_0x00a5:
            com.tplink.design.list.TPTwoLineItemView r4 = r8.T()
            android.widget.ImageView r4 = r4.getStartIcon()
            java.lang.String r5 = r1.getDeviceModel()
            java.lang.String r6 = ld.b.d(r1)
            int r5 = com.tplink.tpm5.component.network.device.view.x4.f(r5, r6)
            goto L_0x0090
        L_0x00ba:
            if (r1 == 0) goto L_0x00c5
            java.lang.String r4 = r1.getDeviceModel()
            java.lang.String r5 = ld.b.d(r1)
            goto L_0x00c7
        L_0x00c5:
            r4 = 0
            r5 = r4
        L_0x00c7:
            com.tplink.design.list.TPTwoLineItemView r6 = r8.T()
            android.widget.ImageView r6 = r6.getStartIcon()
            int r4 = com.tplink.tpm5.component.network.device.view.x4.g(r4, r5)
            r6.setImageResource(r4)
        L_0x00d6:
            java.lang.Integer r0 = r0.e()
            if (r0 != 0) goto L_0x00e9
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r2)
            goto L_0x0170
        L_0x00e9:
            if (r1 == 0) goto L_0x010c
            boolean r4 = ld.b.q0(r1)
            if (r4 == 0) goto L_0x010c
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            android.widget.ImageView r2 = r2.getEndIcon()
            int r0 = r0.intValue()
            r2.setImageResource(r0)
        L_0x0100:
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r3)
            goto L_0x0170
        L_0x010c:
            if (r1 == 0) goto L_0x0129
            boolean r0 = r1.isMasterDevice()
            if (r0 == 0) goto L_0x0129
            boolean r0 = ld.b.s0(r1)
            if (r0 != 0) goto L_0x0129
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.ImageView r0 = r0.getEndIcon()
            r2 = 2131233310(0x7f080a1e, float:1.8082754E38)
            r0.setImageResource(r2)
            goto L_0x0100
        L_0x0129:
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r2)
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.TextView r0 = r0.getLabel()
            r0.setVisibility(r3)
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.TextView r0 = r0.getLabel()
            r2 = 2131953197(0x7f13062d, float:1.9542858E38)
            r0.setText(r2)
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.TextView r0 = r0.getLabel()
            android.content.Context r2 = r7.f73275a
            int r4 = nk.b.p(r2)
            int r2 = androidx.core.content.ContextCompat.getColor(r2, r4)
            r0.setTextColor(r2)
            com.tplink.design.list.TPTwoLineItemView r0 = r8.T()
            android.widget.TextView r0 = r0.getLabel()
            r2 = 2131232876(0x7f08086c, float:1.8081874E38)
            r0.setBackgroundResource(r2)
        L_0x0170:
            r0 = 1
            if (r1 == 0) goto L_0x0220
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            r2.setTag(r1)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            com.tplink.design.radio.TPRadioButton r2 = r2.getActionRadio()
            r2.setClickable(r3)
            boolean r2 = ld.b.q0(r1)
            if (r2 == 0) goto L_0x01bb
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            r2.setClickable(r0)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            r2.setEnabled(r0)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            com.tplink.design.radio.TPRadioButton r2 = r2.getActionRadio()
            r2.setEnabled(r0)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            android.widget.TextView r2 = r2.getTitle()
            r2.setEnabled(r0)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            android.widget.TextView r2 = r2.getContent()
            r2.setEnabled(r0)
            goto L_0x01e3
        L_0x01bb:
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            r2.setEnabled(r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            android.widget.TextView r2 = r2.getTitle()
            r2.setEnabled(r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            android.widget.TextView r2 = r2.getContent()
            r2.setEnabled(r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            com.tplink.design.radio.TPRadioButton r2 = r2.getActionRadio()
            r2.setEnabled(r3)
        L_0x01e3:
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            com.tplink.tpm5.component.network.device.adapter.v r4 = new com.tplink.tpm5.component.network.device.adapter.v
            r4.<init>(r7, r1)
            r2.setOnClickListener(r4)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            java.lang.String r4 = r1.getDeviceNickname()
            r2.setTitleText((java.lang.String) r4)
            com.tplink.design.list.TPTwoLineItemView r2 = r8.T()
            java.lang.String r4 = r1.getDeviceMac()
            r2.setContentText((java.lang.String) r4)
            java.lang.String r1 = r1.getDeviceId()
            java.lang.String r2 = r7.f73278d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0219
            com.tplink.design.list.TPTwoLineItemView r1 = r8.T()
            r1.setActionChecked(r0)
            goto L_0x0220
        L_0x0219:
            com.tplink.design.list.TPTwoLineItemView r1 = r8.T()
            r1.setActionChecked(r3)
        L_0x0220:
            com.tplink.design.list.TPTwoLineItemView r8 = r8.T()
            int r1 = r7.getItemCount()
            int r1 = r1 - r0
            if (r9 >= r1) goto L_0x022c
            r3 = r0
        L_0x022c:
            r8.K(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.w.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void l(a aVar) {
        this.f73277c = aVar;
    }

    public void m(String str) {
        lj.e eVar = !this.f73276b.isEmpty() ? this.f73276b.get(0) : null;
        if (!((str != null && !str.isEmpty()) || eVar == null || eVar.c() == null)) {
            str = eVar.c().getDeviceId();
        }
        this.f73278d = str;
        notifyDataSetChanged();
    }

    public void n(List<GenericDevice> list, boolean z10) {
        if (list != null) {
            td.a.d("updateData", Integer.valueOf(list.size()));
            this.f73276b.clear();
            for (GenericDevice eVar : list) {
                this.f73276b.add(new lj.e(eVar));
            }
            Collections.sort(this.f73276b);
            notifyDataSetChanged();
        }
    }

    public void o(List<lj.e> list) {
        if (list != null) {
            this.f73276b.clear();
            this.f73276b.addAll(list);
            Collections.sort(this.f73276b);
            notifyDataSetChanged();
        }
    }

    public void p(List<SignalLevelListResult.SignalLevelBean> list) {
        for (SignalLevelListResult.SignalLevelBean next : list) {
            for (lj.e next2 : this.f73276b) {
                if (next.getDeviceId().equals(next2.c().getDeviceId())) {
                    next2.h(Integer.valueOf(h(next.getSignalLevel())));
                }
            }
        }
        notifyDataSetChanged();
    }
}
