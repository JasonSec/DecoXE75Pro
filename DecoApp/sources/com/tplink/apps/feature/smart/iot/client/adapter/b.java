package com.tplink.apps.feature.smart.iot.client.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import java.util.List;
import sb.c;
import sb.d;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<LightingEffectBean> f40028a;

    /* renamed from: b  reason: collision with root package name */
    private LightingEffectBean f40029b;

    /* renamed from: c  reason: collision with root package name */
    private LightingEffectBean f40030c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f40031d;

    /* renamed from: e  reason: collision with root package name */
    private Context f40032e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40033f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f40034g;

    /* renamed from: h  reason: collision with root package name */
    private c f40035h;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public t8.a I;

        public a(@NonNull t8.a aVar) {
            super(aVar.getRoot());
            this.I = aVar;
        }
    }

    public b(@NonNull List<LightingEffectBean> list) {
        this.f40033f = false;
        this.f40034g = false;
        this.f40028a = list;
    }

    public b(@NonNull List<LightingEffectBean> list, boolean z10) {
        this(list);
        this.f40033f = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f40035h == null) {
            this.f40035h = new c();
        }
        if (!this.f40035h.b(d.b("com/tplink/apps/feature/smart/iot/client/adapter/SmartLightEffectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (!this.f40033f || !this.f40034g) {
                this.f40030c = this.f40029b;
                this.f40029b = (LightingEffectBean) view.getTag();
                this.f40034g = true;
                notifyDataSetChanged();
                View.OnClickListener onClickListener = this.f40031d;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }
    }

    public LightingEffectBean f() {
        return this.f40030c;
    }

    public LightingEffectBean g() {
        return this.f40029b;
    }

    public int getItemCount() {
        return this.f40028a.size();
    }

    public boolean h() {
        return this.f40034g;
    }

    public boolean i(LightingEffectBean lightingEffectBean) {
        for (LightingEffectBean isSameName : this.f40028a) {
            if (isSameName.isSameName(lightingEffectBean)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        LightingEffectBean lightingEffectBean = this.f40028a.get(i10);
        aVar.I.f51922d.setText(s8.a.b(this.f40032e, lightingEffectBean));
        ((k) ((k) com.bumptech.glide.c.E(aVar.f13134a.getContext()).p(Integer.valueOf(s8.a.c(lightingEffectBean))).z0(com.tplink.libtputility.platform.a.b(aVar.f13134a.getContext(), 56.0f))).k()).u1(aVar.I.f51920b);
        ImageView imageView = aVar.I.f51921c;
        int i11 = c.C0344c.mp_iot_shape_ring_color_primary;
        imageView.setImageResource(i11);
        LightingEffectBean lightingEffectBean2 = this.f40029b;
        int i12 = 0;
        boolean z10 = lightingEffectBean2 != null && lightingEffectBean2.isSameName(lightingEffectBean);
        ImageView imageView2 = aVar.I.f51921c;
        if (!z10) {
            i12 = 8;
        }
        imageView2.setVisibility(i12);
        if (z10 && this.f40033f) {
            aVar.I.f51921c.clearAnimation();
            if (this.f40034g) {
                aVar.I.f51921c.setImageResource(c.C0344c.mp_iot_shape_selected_loading);
                aVar.I.f51921c.startAnimation(AnimationUtils.loadAnimation(this.f40032e, c.a.mp_anim_rotate_loading));
            } else {
                aVar.I.f51921c.setImageResource(i11);
            }
        }
        if (this.f40031d != null) {
            aVar.f13134a.setTag(lightingEffectBean);
            aVar.f13134a.setOnClickListener(new a(this));
        }
    }

    @NonNull
    /* renamed from: l */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f40032e = viewGroup.getContext();
        return new a(t8.a.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void m(View.OnClickListener onClickListener) {
        this.f40031d = onClickListener;
    }

    public void n() {
        this.f40034g = false;
        notifyDataSetChanged();
    }

    public void o(LightingEffectBean lightingEffectBean) {
        this.f40029b = lightingEffectBean;
        notifyDataSetChanged();
    }
}
