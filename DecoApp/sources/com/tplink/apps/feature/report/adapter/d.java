package com.tplink.apps.feature.report.adapter;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.tplink.apps.data.report.model.NewConnectClient;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.List;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<NewConnectClient> f38773a;

    public d(List<NewConnectClient> list) {
        this.f38773a = list;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String f(e eVar, NewConnectClient newConnectClient) {
        return g.s(eVar.T().getTitle().getText().toString(), eVar.T().getContext().getString(c.h.mp_report_mac_address, new Object[]{newConnectClient.getMac().replace("-", "")}), eVar.T().getContext().getString(Boolean.TRUE.equals(newConnectClient.getOnline()) ? c.k.common_online : c.k.common_offline));
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        NewConnectClient newConnectClient = this.f38773a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f38773a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        String type = newConnectClient.getType();
        Boolean bool = Boolean.TRUE;
        eVar.T().setStartIcon(a.d(type, bool.equals(newConnectClient.getOnline())));
        if (newConnectClient.getIconMarkRes() != null) {
            eVar.T().setStartIcon((Drawable) new tb.a(eVar.T().getStartIcon().getDrawable(), e.a.b(eVar.T().getContext(), newConnectClient.getIconMarkRes().intValue()), com.tplink.libtputility.platform.a.b(eVar.T().getContext(), 24.0f)));
        }
        if (bool.equals(newConnectClient.getHost())) {
            eVar.T().setLabelText(c.k.common_me);
        } else {
            eVar.T().setLabelText((String) null);
        }
        eVar.T().setTitleText(TextUtils.isEmpty(newConnectClient.getName()) ? eVar.T().getContext().getString(c.k.common_unknown) : newConnectClient.getName());
        eVar.T().setContentText(newConnectClient.getMac());
        g.g(eVar.T()).r(new c(eVar, newConnectClient));
    }

    public int getItemCount() {
        return this.f38773a.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
