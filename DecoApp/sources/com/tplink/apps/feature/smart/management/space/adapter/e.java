package com.tplink.apps.feature.smart.management.space.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import com.tplink.apps.feature.smart.management.space.bean.a;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import pb.b;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40714a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotLocationBean> f40715b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40716c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f40717d = null;

    /* renamed from: e  reason: collision with root package name */
    private c f40718e;

    public e(Context context, List<IotLocationBean> list) {
        this.f40714a = context;
        this.f40715b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f40718e == null) {
            this.f40718e = new c();
        }
        if (!this.f40718e.b(d.b("com/tplink/apps/feature/smart/management/space/adapter/ClientSpaceAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f40716c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean j(View view) {
        View.OnLongClickListener onLongClickListener = this.f40717d;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        return this.f40715b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        IotLocationBean iotLocationBean = this.f40715b.get(i10);
        boolean z10 = false;
        eVar.T().getTitle().setSingleLine(false);
        if (iotLocationBean.isAddLocation() || iotLocationBean.getLocationInfo() == null) {
            eVar.T().getTitle().setText(c.h.mp_iot_location_custom_location);
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Highlight_Subtitle1);
            eVar.T().setStartIcon(c.C0344c.mp_iot_svg_smart_shortcut_add);
            eVar.T().setEndIcon((Drawable) null);
        } else {
            eVar.T().getTitle().setText(a.b(this.f40714a, iotLocationBean.getLocationInfo()));
            eVar.T().setStartIcon(a.f(iotLocationBean.getLocationInfo()));
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Primary_Subtitle1);
            eVar.T().setEndIcon(iotLocationBean.isLocationSelected() ? c.f.mp_svg_hook : 0);
            g.g(eVar.T()).g().r(new a(eVar)).f(new b(iotLocationBean));
        }
        eVar.T().setTag(iotLocationBean);
        eVar.T().setOnClickListener(new c(this));
        eVar.T().setOnLongClickListener(new d(this));
        TPTwoLineItemView T = eVar.T();
        if (i10 != this.f40715b.size() - 1) {
            z10 = true;
        }
        T.K(z10);
    }

    @NonNull
    /* renamed from: l */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void m(View.OnClickListener onClickListener) {
        this.f40716c = onClickListener;
    }

    public void n(View.OnLongClickListener onLongClickListener) {
        this.f40717d = onLongClickListener;
    }
}
