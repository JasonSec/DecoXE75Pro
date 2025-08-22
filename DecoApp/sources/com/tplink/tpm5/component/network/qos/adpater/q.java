package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import sb.d;

public class q extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f74329a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f74330b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f74331c = null;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f74332d;

    public q() {
        ArrayList arrayList = new ArrayList();
        this.f74329a = arrayList;
        arrayList.add("internet");
        arrayList.add("voip");
        arrayList.add("iptv");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(String str, c cVar, View view) {
        if (this.f74332d == null) {
            this.f74332d = new sb.c();
        }
        if (!this.f74332d.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosAviraServiceAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            view.setTag(str);
            if (this.f74330b.contains(str)) {
                this.f74330b.remove(str);
                cVar.T().setSelected(false);
            } else {
                cVar.T().setSelected(true);
                this.f74330b.add(str);
            }
            View.OnClickListener onClickListener = this.f74331c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public List<String> f() {
        return this.f74330b;
    }

    public int getItemCount() {
        return this.f74329a.size();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c4  */
    /* renamed from: h */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.c r6, int r7) {
        /*
            r5 = this;
            java.util.List<java.lang.String> r0 = r5.f74329a
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131233039(0x7f08090f, float:1.8082204E38)
            r1.setBackgroundResource(r2)
            int r1 = r0.hashCode()
            r2 = 3239401(0x316de9, float:4.539368E-39)
            r3 = 1
            r4 = 0
            if (r1 == r2) goto L_0x003c
            r2 = 3625376(0x3751a0, float:5.080234E-39)
            if (r1 == r2) goto L_0x0032
            r2 = 570410817(0x21ffc741, float:1.7332214E-18)
            if (r1 == r2) goto L_0x0028
            goto L_0x0046
        L_0x0028:
            java.lang.String r1 = "internet"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0046
            r1 = r4
            goto L_0x0047
        L_0x0032:
            java.lang.String r1 = "voip"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0046
            r1 = 2
            goto L_0x0047
        L_0x003c:
            java.lang.String r1 = "iptv"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0046
            r1 = r3
            goto L_0x0047
        L_0x0046:
            r1 = -1
        L_0x0047:
            if (r1 == 0) goto L_0x006f
            if (r1 == r3) goto L_0x005d
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131233944(0x7f080c98, float:1.808404E38)
            r1.setStartIcon((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131955723(0x7f13100b, float:1.9547982E38)
            goto L_0x0080
        L_0x005d:
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131233943(0x7f080c97, float:1.8084038E38)
            r1.setStartIcon((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131957480(0x7f1316e8, float:1.9551545E38)
            goto L_0x0080
        L_0x006f:
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131233942(0x7f080c96, float:1.8084036E38)
            r1.setStartIcon((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            r2 = 2131953134(0x7f1305ee, float:1.954273E38)
        L_0x0080:
            r1.setTitleText((int) r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            java.util.List<java.lang.String> r2 = r5.f74330b
            boolean r2 = r2.contains(r0)
            r1.setSelected(r2)
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            com.tplink.tpm5.component.network.qos.adpater.p r2 = new com.tplink.tpm5.component.network.qos.adpater.p
            r2.<init>(r5, r0, r6)
            r1.setOnClickListener(r2)
            com.tplink.design.list.TPSingleLineItemView r0 = r6.T()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            com.tplink.design.list.TPSingleLineItemView r1 = r6.T()
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166113(0x7f0703a1, float:1.7946462E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            int r2 = r5.getItemCount()
            int r2 = r2 - r3
            if (r7 == r2) goto L_0x00c4
            r0.setMargins(r1, r4, r1, r1)
            goto L_0x00c7
        L_0x00c4:
            r0.setMargins(r1, r4, r1, r4)
        L_0x00c7:
            com.tplink.design.list.TPSingleLineItemView r6 = r6.T()
            r6.setLayoutParams(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.adpater.q.onBindViewHolder(com.tplink.design.list.c, int):void");
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void j(View.OnClickListener onClickListener) {
        this.f74331c = onClickListener;
    }
}
