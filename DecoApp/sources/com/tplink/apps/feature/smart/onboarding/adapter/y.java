package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.feature.smart.onboarding.bean.LocalDeviceIotTssBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import y8.d1;
import z8.b;

public class y extends RecyclerView.Adapter<a> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f40902e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static final int f40903f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f40904g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f40905h = 3;

    /* renamed from: i  reason: collision with root package name */
    private static final int f40906i = 4;

    /* renamed from: a  reason: collision with root package name */
    private final List<x8.a> f40907a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final b f40908b;

    /* renamed from: c  reason: collision with root package name */
    private final View.OnClickListener f40909c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f40910d;

    public static class a extends RecyclerView.a0 {
        d1 I;

        public a(@NonNull View view) {
            super(view);
            this.I = d1.a(view);
        }
    }

    public y(b bVar, boolean z10, View.OnClickListener onClickListener) {
        this.f40908b = bVar;
        this.f40910d = z10;
        this.f40909c = onClickListener;
    }

    private String i(DeviceIotTssBean deviceIotTssBean) {
        return deviceIotTssBean instanceof LocalDeviceIotTssBean ? deviceIotTssBean.getDisplayName() : com.tplink.apps.feature.smart.onboarding.view.utils.a.h(deviceIotTssBean.getDeviceModel(), z8.a.e(deviceIotTssBean));
    }

    private void p(ImageView imageView, DeviceIotTssBean deviceIotTssBean) {
        int b10;
        if (deviceIotTssBean instanceof LocalDeviceIotTssBean) {
            b10 = ((LocalDeviceIotTssBean) deviceIotTssBean).getImageRes();
        } else if (this.f40910d) {
            this.f40908b.a(imageView, z8.a.a(deviceIotTssBean));
            imageView.setVisibility(0);
        } else {
            b10 = z8.a.b(deviceIotTssBean);
        }
        imageView.setImageResource(b10);
        imageView.setVisibility(0);
    }

    public int getItemCount() {
        if (this.f40907a.isEmpty()) {
            return 0;
        }
        return (this.f40907a.size() + 3) / 4;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        int i11 = i10 * 4;
        int i12 = 8;
        if (i11 < this.f40907a.size()) {
            aVar.I.f52825u.setVisibility(0);
            x8.a aVar2 = this.f40907a.get(i11);
            DeviceIotTssBean deviceIotTssBean = aVar2.b().get(0);
            p(aVar.I.f52815k, deviceIotTssBean);
            aVar.I.f52823s.setText(i(deviceIotTssBean));
            aVar.I.f52825u.setOnClickListener(this.f40909c);
            aVar.I.f52825u.setTag(aVar2);
            aVar.I.f52809e.setText(String.valueOf(aVar2.b().size()));
            if (aVar2.b().size() == 1) {
                aVar.I.f52809e.setVisibility(8);
                aVar.I.f52819o.setText(deviceIotTssBean.getDeviceMac());
                charSequence4 = aVar.f13134a.getContext().getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{deviceIotTssBean.getDeviceMac()});
            } else {
                aVar.I.f52809e.setVisibility(0);
                aVar.I.f52819o.setText(aVar.f13134a.getContext().getString(c.i.mp_iot_tss_v2_iot_devices_count, new Object[]{Integer.valueOf(aVar2.b().size())}));
                charSequence4 = aVar.I.f52819o.getText();
            }
            g.g(aVar.I.f52825u).r(new u(aVar, charSequence4));
        } else {
            aVar.I.f52825u.setVisibility(4);
            aVar.I.f52825u.setOnClickListener((View.OnClickListener) null);
        }
        int i13 = i11 + 1;
        if (i13 < this.f40907a.size()) {
            aVar.I.f52811g.setVisibility(0);
            aVar.I.f52811g.setVisibility(0);
            x8.a aVar3 = this.f40907a.get(i13);
            DeviceIotTssBean deviceIotTssBean2 = aVar3.b().get(0);
            p(aVar.I.f52813i, deviceIotTssBean2);
            aVar.I.f52821q.setText(i(deviceIotTssBean2));
            aVar.I.f52811g.setOnClickListener(this.f40909c);
            aVar.I.f52811g.setTag(aVar3);
            aVar.I.f52807c.setText(String.valueOf(aVar3.b().size()));
            if (aVar3.b().size() == 1) {
                aVar.I.f52807c.setVisibility(8);
                aVar.I.f52817m.setText(deviceIotTssBean2.getDeviceMac());
                charSequence3 = aVar.f13134a.getContext().getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{deviceIotTssBean2.getDeviceMac()});
            } else {
                aVar.I.f52807c.setVisibility(0);
                aVar.I.f52817m.setText(aVar.f13134a.getContext().getString(c.i.mp_iot_tss_v2_iot_devices_count, new Object[]{Integer.valueOf(aVar3.b().size())}));
                charSequence3 = aVar.I.f52817m.getText();
            }
            g.g(aVar.I.f52811g).r(new v(aVar, charSequence3));
        } else {
            aVar.I.f52811g.setVisibility(4);
            aVar.I.f52811g.setOnClickListener((View.OnClickListener) null);
        }
        int i14 = i11 + 2;
        if (i14 < this.f40907a.size()) {
            aVar.I.f52824t.setVisibility(0);
            x8.a aVar4 = this.f40907a.get(i14);
            DeviceIotTssBean deviceIotTssBean3 = aVar4.b().get(0);
            p(aVar.I.f52814j, deviceIotTssBean3);
            aVar.I.f52822r.setText(i(deviceIotTssBean3));
            aVar.I.f52824t.setOnClickListener(this.f40909c);
            aVar.I.f52824t.setTag(aVar4);
            aVar.I.f52808d.setText(String.valueOf(aVar4.b().size()));
            if (aVar4.b().size() == 1) {
                aVar.I.f52808d.setVisibility(8);
                aVar.I.f52818n.setText(deviceIotTssBean3.getDeviceMac());
                charSequence2 = aVar.f13134a.getContext().getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{deviceIotTssBean3.getDeviceMac()});
            } else {
                aVar.I.f52808d.setVisibility(0);
                aVar.I.f52818n.setText(aVar.f13134a.getContext().getString(c.i.mp_iot_tss_v2_iot_devices_count, new Object[]{Integer.valueOf(aVar4.b().size())}));
                charSequence2 = aVar.I.f52818n.getText();
            }
            g.g(aVar.I.f52824t).r(new w(aVar, charSequence2));
        } else {
            aVar.I.f52824t.setVisibility(i10 == 0 ? 8 : 4);
            aVar.I.f52824t.setOnClickListener((View.OnClickListener) null);
        }
        int i15 = i11 + 3;
        if (i15 < this.f40907a.size()) {
            aVar.I.f52810f.setVisibility(0);
            x8.a aVar5 = this.f40907a.get(i15);
            DeviceIotTssBean deviceIotTssBean4 = aVar5.b().get(0);
            p(aVar.I.f52812h, deviceIotTssBean4);
            aVar.I.f52820p.setText(i(deviceIotTssBean4));
            aVar.I.f52810f.setOnClickListener(this.f40909c);
            aVar.I.f52810f.setTag(aVar5);
            aVar.I.f52806b.setText(String.valueOf(aVar5.b().size()));
            if (aVar5.b().size() == 1) {
                aVar.I.f52806b.setVisibility(8);
                aVar.I.f52816l.setText(deviceIotTssBean4.getDeviceMac());
                charSequence = aVar.f13134a.getContext().getString(c.i.mp_iot_message_new_device_content_mac, new Object[]{deviceIotTssBean4.getDeviceMac()});
            } else {
                aVar.I.f52806b.setVisibility(0);
                aVar.I.f52816l.setText(aVar.f13134a.getContext().getString(c.i.mp_iot_tss_v2_iot_devices_count, new Object[]{Integer.valueOf(aVar5.b().size())}));
                charSequence = aVar.I.f52816l.getText();
            }
            g.g(aVar.I.f52810f).r(new x(aVar, charSequence));
            return;
        }
        d1 d1Var = aVar.I;
        TPConstraintCardView tPConstraintCardView = d1Var.f52810f;
        if (d1Var.f52824t.getVisibility() == 0) {
            i12 = 4;
        }
        tPConstraintCardView.setVisibility(i12);
        aVar.I.f52810f.setOnClickListener((View.OnClickListener) null);
    }

    @NonNull
    /* renamed from: o */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_iot_tss_devices, viewGroup, false));
    }

    public void q(List<x8.a> list) {
        this.f40907a.clear();
        this.f40907a.addAll(list);
        notifyDataSetChanged();
    }
}
