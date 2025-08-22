package com.tplink.tpm5.component.more.hybridmesh.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.x4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ld.b;
import sb.c;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<GenericDevice> f63103a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f63104b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f63105c;

    /* renamed from: d  reason: collision with root package name */
    private c f63106d;

    /* access modifiers changed from: private */
    public /* synthetic */ void h(GenericDevice genericDevice, View view) {
        if (this.f63106d == null) {
            this.f63106d = new c();
        }
        if (!this.f63106d.b(sb.d.b("com/tplink/tpm5/component/more/hybridmesh/adapter/SetBackupDecoAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            l(genericDevice.getDeviceId());
            View.OnClickListener onClickListener = this.f63104b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean i(GenericDevice genericDevice) {
        return Boolean.valueOf(genericDevice.getDeviceId().equals(this.f63105c));
    }

    public String g() {
        return this.f63105c;
    }

    public int getItemCount() {
        return this.f63103a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        GenericDevice genericDevice = this.f63103a.get(i10);
        eVar.T().setTag(genericDevice);
        eVar.T().setOnClickListener(new b(this, genericDevice));
        eVar.T().getDivider().setVisibility(i10 == getItemCount() + -1 ? 8 : 0);
        eVar.T().setStartIcon(x4.f(genericDevice.getDeviceModel(), b.d(genericDevice)));
        eVar.T().setTitleText(genericDevice.getDeviceNickname());
        eVar.T().setContentText(genericDevice.getDeviceMac());
        eVar.T().setEndIcon((int) R.drawable.svg_hook);
        if (genericDevice.getDeviceId().equals(this.f63105c)) {
            eVar.T().getEndIcon().setVisibility(0);
        } else {
            eVar.T().getEndIcon().setVisibility(4);
        }
        g.g(eVar.T()).f(new c(this, genericDevice));
    }

    @NonNull
    /* renamed from: k */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void l(String str) {
        this.f63105c = str;
        notifyDataSetChanged();
    }

    public void m(View.OnClickListener onClickListener) {
        this.f63104b = onClickListener;
    }

    public void n(List<GenericDevice> list) {
        this.f63103a.clear();
        if (list != null) {
            this.f63103a.addAll(list);
            Collections.sort(this.f63103a);
        }
        notifyDataSetChanged();
    }
}
