package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.util.a;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import pb.b;
import sb.c;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40819a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotLocationBean> f40820b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40821c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f40822d = null;

    /* renamed from: e  reason: collision with root package name */
    private c f40823e;

    public d(Context context, List<IotLocationBean> list) {
        this.f40819a = context;
        this.f40820b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (this.f40823e == null) {
            this.f40823e = new c();
        }
        if (!this.f40823e.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTClientSpaceAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f40821c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean h(View view) {
        View.OnLongClickListener onLongClickListener = this.f40822d;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        return this.f40820b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        IotLocationBean iotLocationBean = this.f40820b.get(i10);
        boolean z10 = false;
        eVar.T().getTitle().setSingleLine(false);
        if (iotLocationBean.isAddLocation() || iotLocationBean.getLocationInfo() == null) {
            eVar.T().getTitle().setText(c.i.mp_iot_location_custom_location);
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Highlight_Subtitle1);
            eVar.T().setStartIcon(c.C0344c.mp_iot_svg_smart_shortcut_add);
            eVar.T().setEndIcon((Drawable) null);
        } else {
            eVar.T().getTitle().setText(a.b(this.f40819a, iotLocationBean.getLocationInfo()));
            eVar.T().setStartIcon(a.f(iotLocationBean.getLocationInfo()));
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Primary_Subtitle1);
            eVar.T().setEndIcon(iotLocationBean.isLocationSelected() ? c.f.mp_svg_hook : 0);
            g.g(eVar.T()).f(new a(iotLocationBean));
        }
        eVar.T().setTag(iotLocationBean);
        eVar.T().setOnClickListener(new b(this));
        eVar.T().setOnLongClickListener(new c(this));
        TPTwoLineItemView T = eVar.T();
        if (i10 != this.f40820b.size() - 1) {
            z10 = true;
        }
        T.K(z10);
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void k(View.OnClickListener onClickListener) {
        this.f40821c = onClickListener;
    }

    public void l(View.OnLongClickListener onLongClickListener) {
        this.f40822d = onLongClickListener;
    }
}
