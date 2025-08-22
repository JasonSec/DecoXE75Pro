package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import n8.b;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f39132a = true;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f39133b;

    /* renamed from: c  reason: collision with root package name */
    private List<b> f39134c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b> f39135d = new ArrayList();

    public c(List<b> list) {
        this.f39134c = list;
    }

    private int f(b bVar) {
        AntivirusWhitelistClient c10 = bVar.c();
        boolean iot = c10.getIot();
        String type = c10.getType();
        boolean m10 = bVar.m();
        return iot ? a.f(type, m10) : a.d(type, m10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String i(AntivirusWhitelistClient antivirusWhitelistClient, TPTwoLineItemView tPTwoLineItemView, Context context, String str, String str2) {
        String str3;
        if (xd.b.i(antivirusWhitelistClient.getName())) {
            str3 = g.s(tPTwoLineItemView.getLabel().getText().toString(), context.getString(c.k.common_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPTwoLineItemView.getTitle().getText().toString().replace("-", ""));
        } else {
            str3 = g.s(tPTwoLineItemView.getTitle().getText().toString(), tPTwoLineItemView.getLabel().getText().toString(), context.getString(c.k.common_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPTwoLineItemView.getContent().getText().toString().replace("-", ""));
        }
        return g.s(str3, str, str2);
    }

    private void l(TPTwoLineItemView tPTwoLineItemView, b bVar) {
        if (bVar.l()) {
            tPTwoLineItemView.setLabelText(c.k.common_me);
        } else {
            tPTwoLineItemView.setLabelText((String) null);
        }
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        tPTwoLineItemView.getStartIcon().setImportantForAccessibility(2);
        tPTwoLineItemView.setStartIcon(f(bVar));
        if (bVar.g() != null) {
            tPTwoLineItemView.setStartIcon((Drawable) new tb.a(tPTwoLineItemView.getStartIcon().getDrawable(), e.a.b(tPTwoLineItemView.getContext(), bVar.g().intValue()), com.tplink.libtputility.platform.a.b(tPTwoLineItemView.getContext(), 24.0f)));
        }
        if (!bVar.m() || bVar.h() == null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
        } else if (bVar.j() != null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            tPTwoLineItemView.getTag().setVisibility(0);
            tPTwoLineItemView.setTagText(bVar.j().intValue());
            tPTwoLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(bVar.h().intValue(), 0, 0, 0);
            return;
        } else {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(bVar.h().intValue());
        }
        tPTwoLineItemView.setTagText((String) null);
        tPTwoLineItemView.getTag().setVisibility(8);
    }

    public List<b> g() {
        return this.f39134c;
    }

    public int getItemCount() {
        List<b> list = this.f39134c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<b> h() {
        return this.f39135d;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str;
        Context context;
        int i11;
        ClientSampleModel e10;
        Context context2 = eVar.T().getContext();
        a.o(eVar, i10, getItemCount(), 0);
        b bVar = this.f39134c.get(i10);
        AntivirusWhitelistClient c10 = bVar.c();
        TPTwoLineItemView T = eVar.T();
        T.K(i10 + 1 < getItemCount());
        if (xd.b.i(c10.getName())) {
            T.setTitleText(c10.getMac());
            str = null;
        } else {
            T.setTitleText(c10.getName());
            str = c10.getMac();
        }
        T.setContentText(str);
        l(T, bVar);
        T.setActionMode(2);
        T.getActionCheckbox().setClickable(false);
        T.setActionChecked(this.f39135d.contains(bVar));
        T.setTag(Integer.valueOf(i10));
        T.setOnClickListener(this.f39133b);
        T.setEnabled(this.f39132a);
        if (bVar.m()) {
            context = T.getContext();
            i11 = c.k.common_online;
        } else {
            context = T.getContext();
            i11 = c.k.common_offline;
        }
        String string = context.getString(i11);
        String str2 = "";
        if (bVar.m() && (e10 = bVar.e()) != null) {
            LinkedDeviceSampleModel S = e10.S();
            if (S != null) {
                str2 = context2.getString(c.f.mp_security_signal_strength, new Object[]{Integer.valueOf(S.k())});
            }
            if (e10.Q() != null) {
                str2 = g.s(context2.getString(c.f.mp_security_connect_network_type, new Object[]{context2.getString(e10.Q().intValue())}), str2);
            }
        }
        g.g(T).r(new b(c10, T, context2, string, str2)).f(new d(T));
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void m(boolean z10) {
        this.f39132a = z10;
        notifyDataSetChanged();
    }

    public void n(View.OnClickListener onClickListener) {
        this.f39133b = onClickListener;
    }

    public void o(List<b> list) {
        this.f39134c = list;
        notifyDataSetChanged();
    }

    public void p(boolean z10) {
        this.f39135d.clear();
        if (z10) {
            this.f39135d.addAll(this.f39134c);
        }
        notifyDataSetChanged();
    }
}
