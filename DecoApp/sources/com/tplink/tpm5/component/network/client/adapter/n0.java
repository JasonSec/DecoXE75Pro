package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ld.b;
import lj.e;
import sb.c;
import sb.d;

public class n0 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: g  reason: collision with root package name */
    private static final int f72322g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f72323h = 1;

    /* renamed from: a  reason: collision with root package name */
    private Context f72324a;

    /* renamed from: b  reason: collision with root package name */
    private List<e> f72325b;

    /* renamed from: c  reason: collision with root package name */
    private a f72326c;

    /* renamed from: d  reason: collision with root package name */
    private String f72327d = "";

    /* renamed from: e  reason: collision with root package name */
    private boolean f72328e = false;

    /* renamed from: f  reason: collision with root package name */
    private c f72329f;

    public interface a {
        void a(View view);
    }

    public n0(Context context, List<e> list) {
        this.f72324a = context;
        this.f72325b = list;
    }

    private void j(com.tplink.design.list.c cVar, int i10) {
        TPSwitch tPSwitch;
        float f10;
        e eVar = this.f72325b.get(i10);
        TextView title = cVar.T().getTitle();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f72324a.getString(R.string.advanced_ipv6_address_type_auto));
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        Context context = this.f72324a;
        sb2.append(context.getString(R.string.common_str_with_parenthesis, new Object[]{context.getString(R.string.common_recommended)}));
        title.setText(sb2.toString());
        cVar.T().getActionRadio().setClickable(false);
        if (this.f72326c != null) {
            cVar.T().setTag(eVar);
            cVar.T().setOnClickListener(new l0(this));
        }
        if (this.f72328e) {
            tPSwitch = cVar.T().getActionSwitch();
            f10 = 0.5f;
        } else {
            tPSwitch = cVar.T().getActionSwitch();
            f10 = 1.0f;
        }
        tPSwitch.setAlpha(f10);
        boolean equals = "".equals(this.f72327d);
        TPSingleLineItemView T = cVar.T();
        if (equals) {
            T.setActionChecked(true);
        } else {
            T.setActionChecked(false);
        }
    }

    private void k(com.tplink.design.list.e eVar, int i10) {
        GenericDevice c10 = this.f72325b.get(i10).c();
        eVar.T().getActionRadio().setClickable(false);
        if (b.q0(c10)) {
            if (this.f72326c != null) {
                eVar.T().setTag(c10);
                eVar.T().setOnClickListener(new m0(this, c10));
            }
            eVar.T().getTag().setVisibility(8);
            eVar.T().getTitle().setText(c10.getDeviceNickname());
            eVar.T().setContentText(c10.getDeviceMac());
            eVar.T().setActionChecked(c10.getDeviceId().equals(this.f72327d));
            eVar.T().getTitle().setAlpha(1.0f);
            eVar.T().getContent().setAlpha(1.0f);
            eVar.T().getActionRadio().setEnabled(true);
            eVar.T().setEnabled(true);
        } else {
            eVar.T().getTitle().setText(c10.getDeviceNickname());
            eVar.T().setContentText(c10.getDeviceMac());
            eVar.T().getTag().setVisibility(0);
            eVar.T().setEnabled(false);
            eVar.T().getActionRadio().setEnabled(false);
            eVar.T().getTitle().setAlpha(0.5f);
            eVar.T().getContent().setAlpha(0.5f);
            eVar.T().setOnClickListener((View.OnClickListener) null);
        }
        eVar.T().K(i10 != getItemCount() - 1);
        eVar.T().getContent().setContentDescription(g.s(this.f72324a.getString(R.string.address_detail_mac_address), c10.getDeviceMac()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        if (this.f72329f == null) {
            this.f72329f = new c();
        }
        if (!this.f72329f.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientLinkPriorityAdapter", "lambda$handleAutoViewHolder$1", new Object[]{view}))) {
            q("", false);
            this.f72326c.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(GenericDevice genericDevice, View view) {
        if (this.f72329f == null) {
            this.f72329f = new c();
        }
        if (!this.f72329f.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientLinkPriorityAdapter", "lambda$handleDeviceViewHolder$0", new Object[]{view}))) {
            p(genericDevice.getDeviceId());
            this.f72326c.a(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int n(e eVar, e eVar2) {
        if (eVar.c() == null || eVar2.c() == null) {
            return 0;
        }
        if (eVar.c().isMasterDevice()) {
            return -1;
        }
        if (eVar2.c().isMasterDevice()) {
            return 1;
        }
        if (b.s0(eVar.c())) {
            return -1;
        }
        if (b.s0(eVar2.c())) {
            return 1;
        }
        String deviceNickname = eVar.c().getDeviceNickname();
        String deviceNickname2 = eVar2.c().getDeviceNickname();
        if (deviceNickname == null && deviceNickname2 == null) {
            return 0;
        }
        if (deviceNickname == null) {
            return -1;
        }
        if (deviceNickname2 == null) {
            return 1;
        }
        return deviceNickname.compareToIgnoreCase(deviceNickname2);
    }

    public int getItemCount() {
        List<e> list = this.f72325b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    public boolean h() {
        return this.f72328e;
    }

    public String i() {
        return this.f72327d;
    }

    public void o(List<GenericDevice> list) {
        if (list != null) {
            if (this.f72325b == null) {
                this.f72325b = new ArrayList();
            }
            this.f72325b.clear();
            for (GenericDevice eVar : list) {
                this.f72325b.add(new e(eVar));
            }
            Collections.sort(this.f72325b, new k0());
            this.f72325b.add(0, new e());
            notifyDataSetChanged();
        }
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (i10 == 0) {
            j((com.tplink.design.list.c) a0Var, i10);
        } else {
            k((com.tplink.design.list.e) a0Var, i10);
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.n0.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$a0");
    }

    public void p(String str) {
        List<e> list = this.f72325b;
        e eVar = (list == null || list.isEmpty()) ? null : this.f72325b.get(0);
        if (!((str != null && !str.isEmpty()) || eVar == null || eVar.c() == null)) {
            str = eVar.c().getDeviceId();
        }
        this.f72327d = str;
        notifyDataSetChanged();
    }

    public void q(String str, boolean z10) {
        this.f72328e = z10;
        p(str);
    }

    public void r(a aVar) {
        this.f72326c = aVar;
    }
}
