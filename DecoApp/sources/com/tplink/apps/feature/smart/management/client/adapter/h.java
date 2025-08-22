package com.tplink.apps.feature.smart.management.client.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.widget.LightBrightnessController;
import java.util.ArrayList;
import java.util.List;
import sb.d;

public class h extends RecyclerView.Adapter<c> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Context f40153a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40154b = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public b f40155c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f40156d = false;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f40157e;

    class a implements LightBrightnessController.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f40158a;

        a(c cVar) {
            this.f40158a = cVar;
        }

        public void a() {
            boolean unused = h.this.f40156d = false;
        }

        public void b() {
            boolean unused = h.this.f40156d = true;
        }

        public void c(int i10) {
            this.f40158a.K.setText(h.this.f40153a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(i10)}));
            if (h.this.f40155c != null) {
                h.this.f40155c.a(i10);
            }
        }
    }

    public interface b {
        void a(int i10);

        void b();
    }

    static class c extends RecyclerView.a0 {
        ImageView I;
        ConstraintLayout J;
        TextView K;
        TextView L;
        LightBrightnessController M;

        c(View view) {
            super(view);
            this.I = (ImageView) view.findViewById(c.e.smart_client_icon_iv);
            this.J = (ConstraintLayout) view.findViewById(c.e.smart_client_brightness_cl);
            this.K = (TextView) view.findViewById(c.e.smart_client_brightness_tv);
            this.L = (TextView) view.findViewById(c.e.smart_client_brightness_tip_tv);
            this.M = (LightBrightnessController) view.findViewById(c.e.smart_client_brightness_controller);
        }
    }

    public h(Context context) {
        this.f40153a = context;
    }

    private int j(IotClientBean iotClientBean) {
        if (!(iotClientBean instanceof IotSwitchBean)) {
            return c.g.mp_iot_ill_smart_switch_off;
        }
        IotSwitchBean iotSwitchBean = (IotSwitchBean) iotClientBean;
        if (!iotSwitchBean.isOnline()) {
            return iotSwitchBean.isPlug() ? c.g.mp_iot_ill_smart_plug_off : c.g.mp_iot_ill_smart_switch_off;
        }
        boolean isPlug = iotSwitchBean.isPlug();
        boolean is_on = iotSwitchBean.is_on();
        return isPlug ? is_on ? c.g.mp_iot_ill_smart_plug_on : c.g.mp_iot_ill_smart_plug_off : is_on ? c.g.mp_iot_ill_smart_switch_on : c.g.mp_iot_ill_smart_switch_off;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        b bVar;
        if (this.f40157e == null) {
            this.f40157e = new sb.c();
        }
        if (!this.f40157e.b(d.b("com/tplink/apps/feature/smart/management/client/adapter/SmartGroupDeviceAdapter", "lambda$setOnChangeListener$0", new Object[]{view})) && (bVar = this.f40155c) != null) {
            bVar.b();
        }
    }

    private void n(c cVar, IotClientBean iotClientBean) {
        ImageView imageView;
        g gVar;
        if (iotClientBean instanceof IotSwitchBean) {
            IotSwitchBean iotSwitchBean = (IotSwitchBean) iotClientBean;
            if (!iotSwitchBean.isOnline() || iotSwitchBean.isPlug()) {
                imageView = cVar.I;
                gVar = null;
            } else {
                imageView = cVar.I;
                gVar = new g(this);
            }
            imageView.setOnClickListener(gVar);
        }
        cVar.M.setOnBrightnessChangeListener(new a(cVar));
    }

    private void p(c cVar, IotClientBean iotClientBean) {
        if (iotClientBean instanceof IotSwitchBean) {
            IotSwitchBean iotSwitchBean = (IotSwitchBean) iotClientBean;
            if (iotSwitchBean.isLevelControlSupport() && iotSwitchBean.isOnline()) {
                if (iotSwitchBean.isLevelControlSupport()) {
                    cVar.K.setText(this.f40153a.getString(c.k.common_percent_format, new Object[]{Integer.valueOf(iotSwitchBean.getPower_level())}));
                }
                cVar.I.setVisibility(8);
                cVar.J.setVisibility(0);
                cVar.K.setVisibility(0);
                if (!iotSwitchBean.is_on() || iotSwitchBean.getPower_level() <= 0) {
                    cVar.K.setVisibility(4);
                    cVar.M.setEnabled(false);
                    cVar.M.h(true);
                    return;
                }
                cVar.M.o(iotSwitchBean.getPower_level(), true);
                return;
            }
        }
        cVar.I.setVisibility(0);
        cVar.J.setVisibility(8);
    }

    public int getItemCount() {
        return this.f40154b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public List<IotClientBean> i() {
        return this.f40154b;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        IotClientBean iotClientBean = this.f40154b.get(i10);
        cVar.I.setImageResource(j(iotClientBean));
        n(cVar, iotClientBean);
        p(cVar, iotClientBean);
    }

    @NonNull
    /* renamed from: m */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_smart_group_device_icon, viewGroup, false));
    }

    public void o(b bVar) {
        this.f40155c = bVar;
    }

    public void q(List<IotClientBean> list) {
        if (!this.f40156d) {
            this.f40154b.clear();
            this.f40154b.addAll(list);
            notifyDataSetChanged();
        }
    }
}
