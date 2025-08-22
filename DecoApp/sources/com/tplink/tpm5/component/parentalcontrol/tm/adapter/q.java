package com.tplink.tpm5.component.parentalcontrol.tm.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import b7.a;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import ub.b;

public class q extends b<ClientBean> {

    /* renamed from: m  reason: collision with root package name */
    public static final int f75732m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f75733n = 1;

    /* renamed from: f  reason: collision with root package name */
    private final List<ClientBean> f75734f;

    /* renamed from: g  reason: collision with root package name */
    private final List<ClientBean> f75735g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, ClientSampleModel> f75736h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private List<String> f75737i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final int f75738j;

    /* renamed from: k  reason: collision with root package name */
    private View.OnClickListener f75739k;

    /* renamed from: l  reason: collision with root package name */
    private c f75740l;

    public q(List<ClientBean> list, int i10) {
        super(list, (b.c) null);
        ArrayList arrayList = new ArrayList();
        this.f75734f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f75735g = arrayList2;
        z(list);
        this.f75738j = i10;
        arrayList.clear();
        arrayList.addAll(list);
        arrayList2.clear();
        arrayList2.addAll(list);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r4 = b7.a.b(r4, r6.getName(), r6.getClientType());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean q(android.content.Context r4, java.lang.String r5, com.tplink.tpm5.component.network.client.repository.bo.ClientBean r6) {
        /*
            r3 = this;
            java.lang.String r0 = r6.getName()
            r1 = 1
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r6.getName()
            java.lang.String r2 = r6.getClientType()
            java.lang.String r4 = b7.a.b(r4, r0, r2)
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r0 = r5.toLowerCase()
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L_0x0025
            r4 = r1
            goto L_0x0026
        L_0x0025:
            r4 = 0
        L_0x0026:
            java.lang.String r0 = r6.getMac()
            if (r0 == 0) goto L_0x003f
            java.lang.String r6 = r6.getMac()
            java.lang.String r6 = r6.toLowerCase()
            java.lang.String r5 = r5.toLowerCase()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = r4
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.adapter.q.q(android.content.Context, java.lang.String, com.tplink.tpm5.component.network.client.repository.bo.ClientBean):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (this.f75740l == null) {
            this.f75740l = new c();
        }
        if (!this.f75740l.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/adapter/ParentControlTMClientSearchAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            tPTwoLineItemView.getItemViewHelper().s(true);
            View.OnClickListener onClickListener = this.f75739k;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int t(ClientBean clientBean, ClientBean clientBean2) {
        String name = clientBean.getName();
        String name2 = clientBean2.getName();
        return q7.g(name, clientBean.isOnline(), clientBean.getMac(), name2, clientBean2.isOnline(), clientBean2.getMac());
    }

    private void x(TPTwoLineItemView tPTwoLineItemView, ClientBean clientBean) {
        ClientSampleModel clientSampleModel = this.f75736h.get(clientBean.getMac());
        int q10 = clientBean.isOnline() ? com.tplink.tpm5.util.extensions.b.q(clientBean.getClientType()) : com.tplink.tpm5.util.extensions.b.r(clientBean.getClientType());
        LinkedDeviceBean linkedDeviceInfo = clientBean.isOnline() ? clientBean.getLinkedDeviceInfo() : null;
        ExtensionsKt.h0(clientSampleModel, q10, tPTwoLineItemView);
        ExtensionsKt.l0(linkedDeviceInfo, tPTwoLineItemView);
        if (!clientBean.isOnline() || !ExtensionsKt.C(tPTwoLineItemView.getContext(), clientBean.getMac(), clientBean.getIp())) {
            tPTwoLineItemView.setLabelText((String) null);
        } else {
            tPTwoLineItemView.setLabelText((int) R.string.common_me);
        }
    }

    private void z(List<ClientBean> list) {
        Collections.sort(list, new n());
    }

    public void A(Context context, String str) {
        this.f75734f.clear();
        if (TextUtils.isEmpty(str)) {
            this.f75734f.addAll(this.f75735g);
            notifyDataSetChanged();
            return;
        }
        for (ClientBean next : this.f75735g) {
            if (q(context, str, next)) {
                this.f75734f.add(next);
            }
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f75734f.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull ub.c cVar, int i10) {
        int i11;
        Context context = cVar.f13134a.getContext();
        ClientBean clientBean = this.f75734f.get(i10);
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.f13134a.findViewById(R.id.item);
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        x(tPTwoLineItemView, clientBean);
        tPTwoLineItemView.getTitle().setText(com.tplink.tpm5.util.extensions.b.n(clientBean, tPTwoLineItemView.getContext()));
        tPTwoLineItemView.setContentText(clientBean.getMac());
        tPTwoLineItemView.setActionChecked(this.f75737i.contains(clientBean.getMac()));
        tPTwoLineItemView.getActionCheckbox().setClickable(false);
        cVar.f13134a.setTag(clientBean);
        cVar.f13134a.setOnClickListener(new o(this, tPTwoLineItemView));
        tPTwoLineItemView.getItemViewHelper().R(i10 != this.f75734f.size() - 1);
        if (this.f75738j == 0) {
            a.o(cVar, i10, getItemCount(), 0);
        }
        String charSequence = tPTwoLineItemView.getTitle().getText().toString();
        if (clientBean.isOnline()) {
            if (ExtensionsKt.C(tPTwoLineItemView.getContext(), clientBean.getMac(), clientBean.getIp())) {
                charSequence = g.s(tPTwoLineItemView.getTitle().getText().toString(), context.getString(R.string.common_me));
            }
            i11 = R.string.common_online;
        } else {
            i11 = R.string.common_offline;
        }
        String string = context.getString(i11);
        LinkedDeviceBean linkedDeviceInfo = clientBean.getLinkedDeviceInfo();
        g.g(tPTwoLineItemView).r(new p(charSequence, context, clientBean, string, (!clientBean.isOnline() || linkedDeviceInfo == null) ? "" : context.getString(R.string.mp_qos_dpi_signal_strength, new Object[]{Integer.valueOf(linkedDeviceInfo.getPrioritySignal())}))).f(new com.tplink.apps.feature.parentalcontrols.athome.adapter.d(tPTwoLineItemView));
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tpds_layout_list_item_two_line, viewGroup, false);
        tPTwoLineItemView.setActionMode(2);
        if (this.f75738j == 0) {
            int dimensionPixelOffset = tPTwoLineItemView.getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tPTwoLineItemView.getLayoutParams();
            marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            tPTwoLineItemView.setLayoutParams(marginLayoutParams);
        }
        return ub.c.S(tPTwoLineItemView);
    }

    public List<ClientBean> p() {
        return this.f75734f;
    }

    public void u(Map<String, ClientSampleModel> map) {
        if (map != null && !map.isEmpty()) {
            this.f75736h.clear();
            this.f75736h.putAll(map);
        }
    }

    public void v(List<ClientBean> list) {
        z(list);
        this.f75734f.clear();
        this.f75734f.addAll(list);
        this.f75735g.clear();
        this.f75735g.addAll(list);
        notifyDataSetChanged();
    }

    public void w(View.OnClickListener onClickListener) {
        this.f75739k = onClickListener;
    }

    public void y(List<String> list) {
        this.f75737i = list;
        notifyDataSetChanged();
    }
}
