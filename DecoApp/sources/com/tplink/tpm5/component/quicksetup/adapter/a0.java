package com.tplink.tpm5.component.quicksetup.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.c;
import gm.a;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.d;

public class a0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f76314a;

    /* renamed from: b  reason: collision with root package name */
    private String f76315b = "dynamic_ip";

    /* renamed from: c  reason: collision with root package name */
    private sb.c f76316c;

    public a0(List<c> list) {
        ArrayList arrayList = new ArrayList();
        this.f76314a = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int i(@androidx.annotation.NonNull java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -2081758056: goto L_0x00b9;
                case -1322525251: goto L_0x00af;
                case -1011595271: goto L_0x00a5;
                case -520995594: goto L_0x009a;
                case -285428441: goto L_0x008f;
                case 109850: goto L_0x0084;
                case 3239225: goto L_0x007a;
                case 3269186: goto L_0x0070;
                case 3447932: goto L_0x0066;
                case 106882114: goto L_0x005c;
                case 106882118: goto L_0x0051;
                case 313284348: goto L_0x0045;
                case 1238769324: goto L_0x0039;
                case 1242019229: goto L_0x002d;
                case 1496580591: goto L_0x0021;
                case 1504766824: goto L_0x0015;
                case 2125908816: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00c3
        L_0x0009:
            java.lang.String r0 = "map_e_ipv6_option"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 10
            goto L_0x00c4
        L_0x0015:
            java.lang.String r0 = "ds_lite_xpass"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 13
            goto L_0x00c4
        L_0x0021:
            java.lang.String r0 = "ds_lite_other"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 15
            goto L_0x00c4
        L_0x002d:
            java.lang.String r0 = "map_e_ocn"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 11
            goto L_0x00c4
        L_0x0039:
            java.lang.String r0 = "ds_lite_v6_connect"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 14
            goto L_0x00c4
        L_0x0045:
            java.lang.String r0 = "map_e_v6_plus"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 9
            goto L_0x00c4
        L_0x0051:
            java.lang.String r0 = "pppoe"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 2
            goto L_0x00c4
        L_0x005c:
            java.lang.String r0 = "pppoa"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 1
            goto L_0x00c4
        L_0x0066:
            java.lang.String r0 = "pptp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 5
            goto L_0x00c4
        L_0x0070:
            java.lang.String r0 = "l2tp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 4
            goto L_0x00c4
        L_0x007a:
            java.lang.String r0 = "ipoa"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 0
            goto L_0x00c4
        L_0x0084:
            java.lang.String r0 = "ocn"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 8
            goto L_0x00c4
        L_0x008f:
            java.lang.String r0 = "dynamic_ip"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 16
            goto L_0x00c4
        L_0x009a:
            java.lang.String r0 = "ds_lite_transix"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 12
            goto L_0x00c4
        L_0x00a5:
            java.lang.String r0 = "v6_plus"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 7
            goto L_0x00c4
        L_0x00af:
            java.lang.String r0 = "dslite"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 6
            goto L_0x00c4
        L_0x00b9:
            java.lang.String r0 = "static_ip"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00c3
            r2 = 3
            goto L_0x00c4
        L_0x00c3:
            r2 = -1
        L_0x00c4:
            switch(r2) {
                case 0: goto L_0x0107;
                case 1: goto L_0x0103;
                case 2: goto L_0x00ff;
                case 3: goto L_0x00fb;
                case 4: goto L_0x00f7;
                case 5: goto L_0x00f3;
                case 6: goto L_0x00ef;
                case 7: goto L_0x00eb;
                case 8: goto L_0x00e7;
                case 9: goto L_0x00e3;
                case 10: goto L_0x00df;
                case 11: goto L_0x00db;
                case 12: goto L_0x00d7;
                case 13: goto L_0x00d3;
                case 14: goto L_0x00cf;
                case 15: goto L_0x00cb;
                default: goto L_0x00c7;
            }
        L_0x00c7:
            r2 = 2131951933(0x7f13013d, float:1.9540294E38)
            return r2
        L_0x00cb:
            r2 = 2131953409(0x7f130701, float:1.9543288E38)
            return r2
        L_0x00cf:
            r2 = 2131953403(0x7f1306fb, float:1.9543276E38)
            return r2
        L_0x00d3:
            r2 = 2131953404(0x7f1306fc, float:1.9543278E38)
            return r2
        L_0x00d7:
            r2 = 2131953402(0x7f1306fa, float:1.9543274E38)
            return r2
        L_0x00db:
            r2 = 2131953408(0x7f130700, float:1.9543286E38)
            return r2
        L_0x00df:
            r2 = 2131953407(0x7f1306ff, float:1.9543284E38)
            return r2
        L_0x00e3:
            r2 = 2131953410(0x7f130702, float:1.954329E38)
            return r2
        L_0x00e7:
            r2 = 2131952013(0x7f13018d, float:1.9540457E38)
            return r2
        L_0x00eb:
            r2 = 2131952020(0x7f130194, float:1.954047E38)
            return r2
        L_0x00ef:
            r2 = 2131952006(0x7f130186, float:1.9540443E38)
            return r2
        L_0x00f3:
            r2 = 2131958793(0x7f131c09, float:1.9554208E38)
            return r2
        L_0x00f7:
            r2 = 2131952011(0x7f13018b, float:1.9540453E38)
            return r2
        L_0x00fb:
            r2 = 2131952131(0x7f130203, float:1.9540696E38)
            return r2
        L_0x00ff:
            r2 = 2131952117(0x7f1301f5, float:1.9540668E38)
            return r2
        L_0x0103:
            r2 = 2131959097(0x7f131d39, float:1.9554825E38)
            return r2
        L_0x0107:
            r2 = 2131959092(0x7f131d34, float:1.9554815E38)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.adapter.a0.i(java.lang.String):int");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(e eVar, int i10, c cVar, View view) {
        if (this.f76316c == null) {
            this.f76316c = new sb.c();
        }
        int i11 = 0;
        if (!this.f76316c.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshDialTypeAdapter", "lambda$onBindViewHolder$2", new Object[]{view}))) {
            boolean z10 = eVar.T().getContent().getVisibility() == 0;
            TextView content = eVar.T().getContent();
            if (z10) {
                i11 = 8;
            }
            content.setVisibility(i11);
            int i12 = i10 + 1;
            int itemCount = getItemCount();
            TPTwoLineItemView T = eVar.T();
            if (i12 == itemCount) {
                T.K(z10);
            } else {
                T.K(true);
            }
            this.f76315b = cVar.b();
            notifyDataSetChanged();
        }
    }

    private void o(@NonNull TPTwoLineItemView tPTwoLineItemView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) tPTwoLineItemView.getEndIcon().getLayoutParams();
        bVar.f7597i = R.id.title;
        bVar.f7603l = R.id.title;
        tPTwoLineItemView.getEndIcon().setLayoutParams(bVar);
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) tPTwoLineItemView.getContent().getLayoutParams();
        bVar2.f7623v = 0;
        tPTwoLineItemView.getContent().setLayoutParams(bVar2);
    }

    public int getItemCount() {
        return this.f76314a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public String h() {
        return this.f76315b;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NotNull @NonNull e eVar, int i10) {
        a aVar;
        com.tplink.design.util.accessibility.d dVar;
        c cVar = this.f76314a.get(i10);
        eVar.T().setTitleText(i(cVar.b()));
        boolean z10 = false;
        eVar.T().getContent().setSingleLine(false);
        o(eVar.T());
        eVar.T().setContentText(cVar.a());
        eVar.T().getContent().setVisibility(cVar.b().equals(this.f76315b) ? 0 : 8);
        eVar.T().getEndIcon().setImageResource(R.drawable.svg_hook);
        if (cVar.b().equals(this.f76315b)) {
            eVar.T().getEndIcon().setVisibility(0);
            dVar = g.g(eVar.T());
            aVar = new x(eVar);
        } else {
            eVar.T().getEndIcon().setVisibility(8);
            dVar = g.g(eVar.T());
            aVar = new y(eVar);
        }
        dVar.r(aVar);
        if (i10 == getItemCount() - 1) {
            TPTwoLineItemView T = eVar.T();
            if (eVar.T().getContent().getVisibility() == 0) {
                z10 = true;
            }
            T.K(z10);
        } else {
            eVar.T().K(true);
        }
        eVar.T().setTag(cVar.b());
        eVar.T().setOnClickListener(new z(this, eVar, i10, cVar));
    }

    @NotNull
    @NonNull
    /* renamed from: n */
    public e onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void p(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f76315b = str;
        }
    }
}
