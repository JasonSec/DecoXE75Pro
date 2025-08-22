package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.d;

public class u extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f74339a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f74340b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f74341c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f74342d = false;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f74343e;

    public u(List<String> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        this.f74339a = arrayList;
        this.f74340b = z10;
        arrayList.addAll(list);
        Collections.sort(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(String str, View view) {
        if (this.f74343e == null) {
            this.f74343e = new sb.c();
        }
        if (!this.f74343e.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosAvriaServiceEditAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            view.setTag(str);
            this.f74339a.remove(str);
            View.OnClickListener onClickListener = this.f74341c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f74339a.size();
    }

    public void h(String str) {
        this.f74339a.add(str);
        Collections.sort(this.f74339a);
        notifyDataSetChanged();
    }

    public List<String> i() {
        return this.f74339a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00dc  */
    /* renamed from: m */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.c r7, int r8) {
        /*
            r6 = this;
            java.util.List<java.lang.String> r0 = r6.f74339a
            java.lang.Object r0 = r0.get(r8)
            java.lang.String r0 = (java.lang.String) r0
            com.tplink.design.list.TPSingleLineItemView r1 = r7.T()
            android.content.Context r1 = r1.getContext()
            boolean r2 = r6.f74340b
            if (r2 == 0) goto L_0x001c
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r3 = 2131232951(0x7f0808b7, float:1.8082026E38)
            goto L_0x0023
        L_0x001c:
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r3 = 2131233159(0x7f080987, float:1.8082448E38)
        L_0x0023:
            r2.setStartIcon((int) r3)
            int r2 = r0.hashCode()
            r3 = 3239401(0x316de9, float:4.539368E-39)
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L_0x0050
            r3 = 3625376(0x3751a0, float:5.080234E-39)
            if (r2 == r3) goto L_0x0046
            r3 = 570410817(0x21ffc741, float:1.7332214E-18)
            if (r2 == r3) goto L_0x003c
            goto L_0x005a
        L_0x003c:
            java.lang.String r2 = "internet"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x005a
            r2 = r4
            goto L_0x005b
        L_0x0046:
            java.lang.String r2 = "voip"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x005a
            r2 = r5
            goto L_0x005b
        L_0x0050:
            java.lang.String r2 = "iptv"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x005a
            r2 = 2
            goto L_0x005b
        L_0x005a:
            r2 = -1
        L_0x005b:
            if (r2 == 0) goto L_0x006f
            if (r2 == r5) goto L_0x0067
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r3 = 2131957480(0x7f1316e8, float:1.9551545E38)
            goto L_0x0076
        L_0x0067:
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r3 = 2131955723(0x7f13100b, float:1.9547982E38)
            goto L_0x0076
        L_0x006f:
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r3 = 2131953134(0x7f1305ee, float:1.954273E38)
        L_0x0076:
            r2.setTitleText((int) r3)
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            int r3 = r6.getItemCount()
            int r3 = r3 - r5
            if (r8 == r3) goto L_0x0086
            r3 = r5
            goto L_0x0087
        L_0x0086:
            r3 = r4
        L_0x0087:
            r2.K(r3)
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            com.tplink.tpm5.component.network.qos.adpater.r r3 = new com.tplink.tpm5.component.network.qos.adpater.r
            r3.<init>(r6, r0)
            r2.setOnClickListener(r3)
            com.tplink.design.list.TPSingleLineItemView r0 = r7.T()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166113(0x7f0703a1, float:1.7946462E38)
            int r2 = r2.getDimensionPixelOffset(r3)
            r0.setMargins(r2, r4, r2, r4)
            com.tplink.design.list.TPSingleLineItemView r2 = r7.T()
            r2.setLayoutParams(r0)
            int r0 = r6.getItemCount()
            com.tplink.tpm5.util.extensions.ExtensionsKt.X(r7, r8, r0, r4)
            boolean r8 = r6.f74342d
            r8 = r8 ^ r5
            com.tplink.tpm5.util.extensions.ExtensionsKt.g0(r7, r8)
            boolean r8 = r6.f74340b
            if (r8 == 0) goto L_0x00dc
            com.tplink.design.list.TPSingleLineItemView r8 = r7.T()
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r8)
            com.tplink.tpm5.component.network.qos.adpater.s r0 = new com.tplink.tpm5.component.network.qos.adpater.s
            r0.<init>(r1, r7)
            goto L_0x00e9
        L_0x00dc:
            com.tplink.design.list.TPSingleLineItemView r8 = r7.T()
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r8)
            com.tplink.tpm5.component.network.qos.adpater.t r0 = new com.tplink.tpm5.component.network.qos.adpater.t
            r0.<init>(r1, r7)
        L_0x00e9:
            r8.r(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.adpater.u.onBindViewHolder(com.tplink.design.list.c, int):void");
    }

    @NonNull
    /* renamed from: n */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void o(String str) {
        this.f74339a.remove(str);
        Collections.sort(this.f74339a);
        notifyDataSetChanged();
    }

    public void p(boolean z10) {
        if (this.f74342d != z10) {
            this.f74342d = z10;
            notifyDataSetChanged();
        }
    }

    public void q(View.OnClickListener onClickListener) {
        this.f74341c = onClickListener;
    }
}
