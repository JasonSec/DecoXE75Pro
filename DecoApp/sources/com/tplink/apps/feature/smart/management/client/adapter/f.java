package com.tplink.apps.feature.smart.management.client.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.extentions.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.switchmaterial.TPSwitch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static final int f40144g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f40145h = 1;

    /* renamed from: a  reason: collision with root package name */
    private Context f40146a;

    /* renamed from: b  reason: collision with root package name */
    private List<i5.a> f40147b;

    /* renamed from: c  reason: collision with root package name */
    private a f40148c;

    /* renamed from: d  reason: collision with root package name */
    private String f40149d = "";

    /* renamed from: e  reason: collision with root package name */
    private boolean f40150e = false;

    /* renamed from: f  reason: collision with root package name */
    private c f40151f;

    public interface a {
        void a(View view);
    }

    public f(Context context, List<i5.a> list) {
        this.f40146a = context;
        this.f40147b = list;
    }

    private void j(com.tplink.design.list.c cVar, int i10) {
        TPSwitch tPSwitch;
        float f10;
        i5.a aVar = this.f40147b.get(i10);
        TextView title = cVar.T().getTitle();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40146a.getString(c.h.mp_iot_advanced_ipv6_address_type_auto));
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        Context context = this.f40146a;
        sb2.append(context.getString(c.h.mp_iot_common_str_with_parenthesis, new Object[]{context.getString(c.h.mp_iot_common_recommended)}));
        title.setText(sb2.toString());
        cVar.T().getActionRadio().setClickable(false);
        if (this.f40148c != null) {
            cVar.T().setTag(aVar);
            cVar.T().setOnClickListener(new d(this));
        }
        if (this.f40150e) {
            tPSwitch = cVar.T().getActionSwitch();
            f10 = 0.5f;
        } else {
            tPSwitch = cVar.T().getActionSwitch();
            f10 = 1.0f;
        }
        tPSwitch.setAlpha(f10);
        boolean equals = "".equals(this.f40149d);
        TPSingleLineItemView T = cVar.T();
        if (equals) {
            T.setActionChecked(true);
        } else {
            T.setActionChecked(false);
        }
    }

    private void k(e eVar, int i10) {
        i5.a aVar = this.f40147b.get(i10);
        boolean z10 = false;
        eVar.T().getActionRadio().setClickable(false);
        if (aVar.i()) {
            if (this.f40148c != null) {
                eVar.T().setTag(aVar);
                eVar.T().setOnClickListener(new e(this, aVar));
            }
            eVar.T().getTag().setVisibility(8);
            eVar.T().getTitle().setText(w8.a.k(aVar, this.f40146a));
            eVar.T().setContentText(aVar.g());
            eVar.T().setActionChecked(aVar.a().equals(this.f40149d));
            eVar.T().getTitle().setAlpha(1.0f);
            eVar.T().getContent().setAlpha(1.0f);
            eVar.T().getActionRadio().setEnabled(true);
            eVar.T().setEnabled(true);
        } else {
            eVar.T().getTitle().setText(w8.a.k(aVar, this.f40146a));
            eVar.T().setContentText(aVar.g());
            eVar.T().getTag().setVisibility(0);
            eVar.T().setEnabled(false);
            eVar.T().getActionRadio().setEnabled(false);
            eVar.T().getTitle().setAlpha(0.5f);
            eVar.T().getContent().setAlpha(0.5f);
            eVar.T().setActionCheckedChangeListener((b) null);
            eVar.T().setOnClickListener((View.OnClickListener) null);
        }
        TPTwoLineItemView T = eVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T.K(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        if (this.f40151f == null) {
            this.f40151f = new sb.c();
        }
        if (!this.f40151f.b(d.b("com/tplink/apps/feature/smart/management/client/adapter/SmartClientLinkPriorityAdapter", "lambda$handleAutoViewHolder$1", new Object[]{view}))) {
            q("", false);
            this.f40148c.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(i5.a aVar, View view) {
        if (this.f40151f == null) {
            this.f40151f = new sb.c();
        }
        if (!this.f40151f.b(d.b("com/tplink/apps/feature/smart/management/client/adapter/SmartClientLinkPriorityAdapter", "lambda$handleDeviceViewHolder$0", new Object[]{view}))) {
            p(aVar.a());
            this.f40148c.a(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int n(i5.a aVar, i5.a aVar2) {
        if (aVar == null || aVar2 == null) {
            return 0;
        }
        if (aVar.h()) {
            return -1;
        }
        if (aVar2.h()) {
            return 1;
        }
        if (aVar.i()) {
            return -1;
        }
        if (aVar2.i()) {
            return 1;
        }
        return aVar.c().compareToIgnoreCase(aVar2.c());
    }

    public int getItemCount() {
        List<i5.a> list = this.f40147b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    public boolean h() {
        return this.f40150e;
    }

    public String i() {
        return this.f40149d;
    }

    public void o(List<i5.a> list) {
        if (list != null) {
            if (this.f40147b == null) {
                this.f40147b = new ArrayList();
            }
            this.f40147b.clear();
            this.f40147b.addAll(list);
            Collections.sort(this.f40147b, new c());
            this.f40147b.add(0, new i5.a("", "", -1, true, "", true, "", "", ""));
            notifyDataSetChanged();
        }
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (i10 == 0) {
            j((com.tplink.design.list.c) a0Var, i10);
        } else {
            k((e) a0Var, i10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.tplink.design.list.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.tplink.design.list.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.tplink.design.list.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: com.tplink.design.list.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.recyclerview.widget.RecyclerView.a0 onCreateViewHolder(@androidx.annotation.NonNull android.view.ViewGroup r2, int r3) {
        /*
            r1 = this;
            r0 = 1
            if (r3 != 0) goto L_0x000f
            com.tplink.design.list.c r2 = com.tplink.design.list.c.S(r2)
            com.tplink.design.list.TPSingleLineItemView r3 = r2.T()
        L_0x000b:
            r3.setActionMode(r0)
            return r2
        L_0x000f:
            com.tplink.design.list.e r2 = com.tplink.design.list.e.S(r2)
            com.tplink.design.list.TPTwoLineItemView r3 = r2.T()
            goto L_0x000b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.adapter.f.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$a0");
    }

    public void p(String str) {
        List<i5.a> list = this.f40147b;
        i5.a aVar = (list == null || list.isEmpty()) ? null : this.f40147b.get(0);
        if ((str == null || str.isEmpty()) && aVar != null) {
            str = aVar.a();
        }
        this.f40149d = str;
        notifyDataSetChanged();
    }

    public void q(String str, boolean z10) {
        this.f40150e = z10;
        p(str);
    }

    public void r(a aVar) {
        this.f40148c = aVar;
    }
}
