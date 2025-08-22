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
import java.util.List;
import pb.b;
import sb.c;
import sb.d;

public class n0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40861a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotLocationBean> f40862b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40863c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f40864d = null;

    /* renamed from: e  reason: collision with root package name */
    private c f40865e;

    public n0(Context context, List<IotLocationBean> list) {
        this.f40861a = context;
        this.f40862b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (this.f40865e == null) {
            this.f40865e = new c();
        }
        if (!this.f40865e.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTTssClientSpaceAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f40863c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean h(View view) {
        View.OnLongClickListener onLongClickListener = this.f40864d;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        return this.f40862b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        IotLocationBean iotLocationBean = this.f40862b.get(i10);
        boolean z10 = false;
        eVar.T().getTitle().setSingleLine(false);
        if (iotLocationBean.isAddLocation() || iotLocationBean.getLocationInfo() == null) {
            eVar.T().getTitle().setText(c.i.mp_iot_location_custom_location);
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Highlight_Subtitle1);
            eVar.T().setStartIcon(c.C0344c.mp_iot_svg_smart_shortcut_add);
            eVar.T().setEndIcon((Drawable) null);
        } else {
            eVar.T().getTitle().setText(a.b(this.f40861a, iotLocationBean.getLocationInfo()));
            eVar.T().setStartIcon(a.f(iotLocationBean.getLocationInfo()));
            TextViewCompat.E(eVar.T().getTitle(), b.p.Widget_TPDesign_TextView_Primary_Subtitle1);
            eVar.T().setEndIcon(iotLocationBean.isLocationSelected() ? c.f.mp_svg_hook : 0);
        }
        eVar.T().setTag(iotLocationBean);
        eVar.T().setOnClickListener(new l0(this));
        eVar.T().setOnLongClickListener(new m0(this));
        TPTwoLineItemView T = eVar.T();
        if (i10 != this.f40862b.size() - 1) {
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
        this.f40863c = onClickListener;
    }

    public void l(View.OnLongClickListener onLongClickListener) {
        this.f40864d = onLongClickListener;
    }
}
