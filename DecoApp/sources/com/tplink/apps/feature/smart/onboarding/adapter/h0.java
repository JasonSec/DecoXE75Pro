package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.List;

public class h0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<HueBridgeBean> f40838a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40839b = null;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f40840c = null;

    public h0(List<HueBridgeBean> list) {
        this.f40838a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        HueBridgeBean hueBridgeBean = this.f40838a.get(i10);
        eVar.f13134a.setTag(hueBridgeBean);
        eVar.T().setStartIcon(c.h.mp_iot_ic_hue_bridge);
        eVar.T().setTitleText(hueBridgeBean.getName());
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f40838a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        eVar.T().setContentText(hueBridgeBean.getMac().replace("-", ":"));
        if (hueBridgeBean.getInet_status() != EnumIotInetStatus.ONLINE) {
            eVar.T().setTagText(c.k.common_offline);
        } else {
            eVar.T().setTagText((String) null);
        }
        eVar.f13134a.setOnClickListener(this.f40839b);
        eVar.f13134a.setOnLongClickListener(this.f40840c);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f40839b = onClickListener;
    }

    public int getItemCount() {
        List<HueBridgeBean> list = this.f40838a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(View.OnLongClickListener onLongClickListener) {
        this.f40840c = onLongClickListener;
    }
}
