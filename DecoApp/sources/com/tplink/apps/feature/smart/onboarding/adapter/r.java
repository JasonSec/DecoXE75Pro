package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.utils.a;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;

public class r extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40881a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40882b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40883c;

    public r(Context context, List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40882b = arrayList;
        this.f40881a = context;
        arrayList.clear();
        arrayList.addAll(list);
    }

    private String e(IotClientBean iotClientBean) {
        String mac = iotClientBean.getMac();
        if (mac == null) {
            mac = "";
        }
        return this.f40881a.getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{mac});
    }

    private String f(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? a.k(iotClientBean) : name;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        IotClientBean iotClientBean = this.f40882b.get(i10);
        eVar.f13134a.setTag(iotClientBean);
        eVar.T().setStartIcon(c.h.mp_iot_ic_hue_bridge_pair);
        eVar.T().setTitleText(f(iotClientBean));
        eVar.T().setContentText(e(iotClientBean));
        eVar.T().setEndIcon(c.f.mp_svg_arrow_end);
        eVar.f13134a.setOnClickListener(this.f40883c);
    }

    public int getItemCount() {
        return this.f40882b.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40883c = onClickListener;
    }
}
