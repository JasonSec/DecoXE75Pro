package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;

public class t extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<SelectClientBean> f72364a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f72365b = null;

    /* renamed from: c  reason: collision with root package name */
    private final Context f72366c;

    public t(Context context, List<SelectClientBean> list) {
        this.f72366c = context;
        this.f72364a = list;
    }

    private boolean h(ClientBean clientBean) {
        return ExtensionsKt.C(this.f72366c, clientBean.getMac(), clientBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i(e eVar, String str, ClientBean clientBean, IotClientBean iotClientBean) {
        String[] strArr = new String[6];
        strArr[0] = eVar.T().getTitle().getText().toString();
        strArr[1] = eVar.T().getLabel().getText().toString();
        strArr[2] = this.f72366c.getString(R.string.address_detail_mac_address);
        strArr[3] = eVar.T().getContent().getText().toString().replace("-", "");
        strArr[4] = str;
        strArr[5] = this.f72366c.getString(((clientBean == null || !clientBean.isOnline()) && (iotClientBean == null || !iotClientBean.isOnline())) ? R.string.common_offline : R.string.common_online);
        return g.s(strArr);
    }

    public List<SelectClientBean> g() {
        return this.f72364a;
    }

    public int getItemCount() {
        List<SelectClientBean> list = this.f72364a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x011e  */
    /* renamed from: k */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.e r10, int r11) {
        /*
            r9 = this;
            java.util.List<com.tplink.tpm5.component.network.client.bean.SelectClientBean> r0 = r9.f72364a
            java.lang.Object r0 = r0.get(r11)
            com.tplink.tpm5.component.network.client.bean.SelectClientBean r0 = (com.tplink.tpm5.component.network.client.bean.SelectClientBean) r0
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            boolean r2 = r0.isSelected()
            r1.setActionChecked(r2)
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r7 = r0.getClientBean()
            com.tplink.apps.data.iot.client.model.base.IotClientBean r8 = r0.getIotDeviceBean()
            r1 = 0
            if (r8 == 0) goto L_0x005c
            boolean r2 = r0.isIotClient()
            if (r2 == 0) goto L_0x005c
            com.tplink.design.list.TPTwoLineItemView r2 = r10.T()
            android.widget.TextView r2 = r2.getTitle()
            java.lang.String r3 = r8.getName()
            r2.setText(r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r10.T()
            java.lang.String r3 = com.tplink.tpm5.util.extensions.ExtensionsKt.o(r8)
            r2.setContentText((java.lang.String) r3)
            boolean r2 = r8.isOnline()
            if (r2 == 0) goto L_0x0049
            int r2 = com.tplink.tpm5.util.extensions.b.z(r8)
            goto L_0x004d
        L_0x0049:
            int r2 = com.tplink.tpm5.util.extensions.b.B(r8)
        L_0x004d:
            boolean r3 = r8.isOnline()
            if (r3 == 0) goto L_0x00a0
            com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean r3 = r8.getLinked_device_info()
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r3 = com.tplink.tpm5.component.smart.repository.x.n(r3)
            goto L_0x00a1
        L_0x005c:
            com.tplink.design.list.TPTwoLineItemView r2 = r10.T()
            android.widget.TextView r2 = r2.getTitle()
            com.tplink.design.list.TPTwoLineItemView r3 = r10.T()
            android.content.Context r3 = r3.getContext()
            java.lang.String r3 = com.tplink.tpm5.util.extensions.b.n(r7, r3)
            r2.setText(r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r10.T()
            java.lang.String r3 = r7.getMac()
            r2.setContentText((java.lang.String) r3)
            boolean r2 = r7.isOnline()
            if (r2 == 0) goto L_0x008d
            java.lang.String r2 = r7.getClientType()
            int r2 = com.tplink.tpm5.util.extensions.b.q(r2)
            goto L_0x0095
        L_0x008d:
            java.lang.String r2 = r7.getClientType()
            int r2 = com.tplink.tpm5.util.extensions.b.r(r2)
        L_0x0095:
            boolean r3 = r7.isOnline()
            if (r3 == 0) goto L_0x00a0
            com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean r3 = r7.getLinkedDeviceInfo()
            goto L_0x00a1
        L_0x00a0:
            r3 = r1
        L_0x00a1:
            com.tplink.apps.data.client.model.ClientSampleModel r4 = r0.getClientModel()
            com.tplink.design.list.TPTwoLineItemView r5 = r10.T()
            com.tplink.tpm5.util.extensions.ExtensionsKt.h0(r4, r2, r5)
            com.tplink.tpm5.util.extensions.ExtensionsKt.m0(r3, r10)
            if (r7 == 0) goto L_0x00c8
            boolean r2 = r9.h(r7)
            if (r2 == 0) goto L_0x00c8
            boolean r2 = r7.isOnline()
            if (r2 == 0) goto L_0x00c8
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r2 = 2131953168(0x7f130610, float:1.95428E38)
            r1.setLabelText((int) r2)
            goto L_0x00cf
        L_0x00c8:
            com.tplink.design.list.TPTwoLineItemView r2 = r10.T()
            r2.setLabelText((java.lang.String) r1)
        L_0x00cf:
            com.tplink.design.list.TPTwoLineItemView r1 = r10.T()
            r2 = 1
            int r11 = r11 + r2
            int r4 = r9.getItemCount()
            r5 = 0
            if (r11 == r4) goto L_0x00de
            r11 = r2
            goto L_0x00df
        L_0x00de:
            r11 = r5
        L_0x00df:
            r1.K(r11)
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            r11.setTag(r0)
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            android.view.View$OnClickListener r1 = r9.f72365b
            r11.setOnClickListener(r1)
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            com.tplink.design.checkbox.TPCheckbox r11 = r11.getActionCheckbox()
            r11.setClickable(r5)
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            com.tplink.design.checkbox.TPCheckbox r11 = r11.getActionCheckbox()
            boolean r1 = r0.isDisabled()
            r1 = r1 ^ r2
            r11.setEnabled(r1)
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            boolean r0 = r0.isDisabled()
            r0 = r0 ^ r2
            r11.setEnabled(r0)
            if (r3 != 0) goto L_0x011e
            java.lang.String r11 = ""
            goto L_0x0133
        L_0x011e:
            android.content.Context r11 = r9.f72366c
            java.lang.Object[] r0 = new java.lang.Object[r2]
            int r1 = r3.getPrioritySignal()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r5] = r1
            r1 = 2131952675(0x7f130423, float:1.95418E38)
            java.lang.String r11 = r11.getString(r1, r0)
        L_0x0133:
            r6 = r11
            com.tplink.design.list.TPTwoLineItemView r11 = r10.T()
            com.tplink.design.util.accessibility.d r11 = com.tplink.design.util.accessibility.g.g(r11)
            com.tplink.tpm5.component.network.client.adapter.r r0 = new com.tplink.tpm5.component.network.client.adapter.r
            r3 = r0
            r4 = r9
            r5 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            com.tplink.design.util.accessibility.d r11 = r11.r(r0)
            com.tplink.tpm5.component.network.client.adapter.s r0 = new com.tplink.tpm5.component.network.client.adapter.s
            r0.<init>(r10)
            r11.f(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.t.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NonNull
    /* renamed from: l */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(2);
        S.T().getContent().setMaxLines(Integer.MAX_VALUE);
        return S;
    }

    public void m(View.OnClickListener onClickListener) {
        this.f72365b = onClickListener;
    }

    public void n(List<SelectClientBean> list) {
        this.f72364a = list;
        notifyDataSetChanged();
    }
}
