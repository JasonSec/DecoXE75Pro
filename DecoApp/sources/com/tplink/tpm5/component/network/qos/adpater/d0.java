package com.tplink.tpm5.component.network.qos.adpater;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import gk.sg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class d0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f74285a;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final sg I;

        public a(sg sgVar) {
            super(sgVar.getRoot());
            this.I = sgVar;
        }
    }

    public d0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.f74285a = arrayList;
        arrayList.addAll(list);
        Collections.sort(arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004e  */
    /* renamed from: e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.tpm5.component.network.qos.adpater.d0.a r4, int r5) {
        /*
            r3 = this;
            java.util.List<java.lang.String> r0 = r3.f74285a
            java.lang.Object r5 = r0.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            int r0 = r5.hashCode()
            r1 = 3239401(0x316de9, float:4.539368E-39)
            r2 = 1
            if (r0 == r1) goto L_0x0031
            r1 = 3625376(0x3751a0, float:5.080234E-39)
            if (r0 == r1) goto L_0x0027
            r1 = 570410817(0x21ffc741, float:1.7332214E-18)
            if (r0 == r1) goto L_0x001d
            goto L_0x003b
        L_0x001d:
            java.lang.String r0 = "internet"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003b
            r5 = 0
            goto L_0x003c
        L_0x0027:
            java.lang.String r0 = "voip"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003b
            r5 = 2
            goto L_0x003c
        L_0x0031:
            java.lang.String r0 = "iptv"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003b
            r5 = r2
            goto L_0x003c
        L_0x003b:
            r5 = -1
        L_0x003c:
            gk.sg r4 = r4.I
            android.widget.ImageView r4 = r4.f85296b
            if (r5 == 0) goto L_0x004e
            if (r5 == r2) goto L_0x004a
            r5 = 2131233944(0x7f080c98, float:1.808404E38)
            goto L_0x0051
        L_0x004a:
            r5 = 2131233943(0x7f080c97, float:1.8084038E38)
            goto L_0x0051
        L_0x004e:
            r5 = 2131233942(0x7f080c96, float:1.8084036E38)
        L_0x0051:
            r4.setImageResource(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.adpater.d0.onBindViewHolder(com.tplink.tpm5.component.network.qos.adpater.d0$a, int):void");
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(sg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return this.f74285a.size();
    }
}
