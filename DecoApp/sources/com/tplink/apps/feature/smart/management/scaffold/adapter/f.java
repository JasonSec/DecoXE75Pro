package com.tplink.apps.feature.smart.management.scaffold.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.bean.AnimatorSceneBean;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import v8.w;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<AnimatorSceneBean> f40447a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40448b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40449c = false;

    /* renamed from: d  reason: collision with root package name */
    private c f40450d;

    static class a extends RecyclerView.a0 {
        w I;

        public a(@NonNull View view) {
            super(view);
            this.I = w.a(view);
        }
    }

    public f(List<AnimatorSceneBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40447a = arrayList;
        if (list != null) {
            Collections.sort(list, new a());
            arrayList.clear();
            arrayList.addAll(list);
        }
    }

    private boolean j() {
        for (AnimatorSceneBean state : this.f40447a) {
            if (state.getState() != 1) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(AnimatorSceneBean animatorSceneBean, a aVar, View view) {
        if (this.f40450d == null) {
            this.f40450d = new c();
        }
        if (!this.f40450d.b(d.b("com/tplink/apps/feature/smart/management/scaffold/adapter/SmartActionMainAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && animatorSceneBean.getState() == 1 && this.f40448b != null) {
            animatorSceneBean.setState(2);
            this.f40448b.onClick(view);
            aVar.I.f52540b.setVisibility(0);
            aVar.I.f52541c.setVisibility(0);
            Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), c.a.mp_anim_rotate_loading);
            if (aVar.I.f52541c.getAnimation() == null) {
                aVar.I.f52541c.startAnimation(loadAnimation);
            }
            this.f40449c = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(AnimatorSceneBean animatorSceneBean, a aVar) {
        animatorSceneBean.setState(1);
        aVar.I.f52540b.setImageResource(w8.a.e(animatorSceneBean.getSceneBean().getAvatar()));
        this.f40449c = !j();
    }

    private void t(a aVar, AnimatorSceneBean animatorSceneBean) {
        aVar.I.f52540b.setVisibility(0);
        aVar.I.f52541c.setVisibility(8);
        aVar.I.f52541c.clearAnimation();
        aVar.I.getRoot().postDelayed(new d(this, animatorSceneBean, aVar), 2000);
    }

    public int getItemCount() {
        return this.f40447a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public boolean k() {
        return this.f40449c;
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11;
        ImageView imageView;
        AnimatorSceneBean animatorSceneBean = this.f40447a.get(i10);
        aVar.I.f52540b.setImageResource(w8.a.e(animatorSceneBean.getSceneBean().getAvatar()));
        aVar.I.f52542d.setText(animatorSceneBean.getSceneBean().getScene_name());
        aVar.I.f52540b.setVisibility(0);
        aVar.I.f52541c.setVisibility(4);
        aVar.f13134a.setTag(animatorSceneBean.getSceneBean());
        aVar.f13134a.setOnClickListener(new b(this, animatorSceneBean, aVar));
        int state = animatorSceneBean.getState();
        if (state != 4) {
            if (state == 6) {
                imageView = aVar.I.f52540b;
                i11 = c.f.mp_iot_ic_circle_info_fail;
            }
            g.g(aVar.f13134a).g().r(new c(aVar));
        }
        imageView = aVar.I.f52540b;
        i11 = c.f.mp_iot_ic_circle_info_sucess;
        imageView.setImageResource(i11);
        t(aVar, animatorSceneBean);
        g.g(aVar.f13134a).g().r(new c(aVar));
    }

    @NonNull
    /* renamed from: r */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_smart_action_main, viewGroup, false));
    }

    public void s(View.OnClickListener onClickListener) {
        this.f40448b = onClickListener;
    }

    public void u(List<AnimatorSceneBean> list) {
        if (list != null) {
            Collections.sort(list, new e());
            this.f40447a.clear();
            this.f40447a.addAll(list);
        }
        notifyDataSetChanged();
    }
}
