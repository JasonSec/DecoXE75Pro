package com.tplink.apps.feature.smart.smartaction.shortcut.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.bean.AnimatorSceneBean;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import p9.m;
import sb.c;
import sb.d;

public class j extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<AnimatorSceneBean> f42725a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f42726b = null;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f42727c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f42728d = false;

    /* renamed from: e  reason: collision with root package name */
    private c f42729e;

    static class a extends RecyclerView.a0 {
        m I;

        public a(View view) {
            super(view);
            this.I = m.a(view);
        }
    }

    public j(List<AnimatorSceneBean> list) {
        this.f42725a = list;
    }

    private boolean j() {
        for (AnimatorSceneBean state : this.f42725a) {
            if (state.getState() != 1) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(AnimatorSceneBean animatorSceneBean, a aVar, View view) {
        if (this.f42729e == null) {
            this.f42729e = new c();
        }
        if (!this.f42729e.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/adapter/SmartShortcutMainAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && animatorSceneBean.getState() == 1 && this.f42726b != null) {
            animatorSceneBean.setState(2);
            this.f42726b.onClick(view);
            aVar.I.f51492c.setVisibility(4);
            aVar.I.f51493d.setVisibility(0);
            aVar.I.f51494e.setEnabled(false);
            this.f42728d = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(AnimatorSceneBean animatorSceneBean, View view) {
        View.OnClickListener onClickListener;
        if (this.f42729e == null) {
            this.f42729e = new c();
        }
        if (!this.f42729e.b(d.b("com/tplink/apps/feature/smart/smartaction/shortcut/adapter/SmartShortcutMainAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && animatorSceneBean.getState() == 1 && (onClickListener = this.f42727c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n(a aVar) {
        String str;
        if (!aVar.I.f51494e.isEnabled()) {
            str = ", " + aVar.f13134a.getContext().getString(c.f.mp_iot_shortcut_disable);
        } else {
            str = "";
        }
        return aVar.I.f51494e.getText().toString() + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(a aVar, AnimatorSceneBean animatorSceneBean) {
        aVar.I.f51492c.setImageResource(com.tplink.apps.feature.smart.smartaction.utils.c.a(animatorSceneBean.getSceneBean().getAvatar()));
        animatorSceneBean.setState(1);
        aVar.I.f51494e.setEnabled(true);
        this.f42728d = !j();
    }

    private void u(a aVar, AnimatorSceneBean animatorSceneBean) {
        aVar.I.f51493d.setVisibility(8);
        aVar.I.f51492c.setVisibility(0);
        aVar.I.getRoot().postDelayed(new i(this, aVar, animatorSceneBean), 2000);
    }

    public int getItemCount() {
        List<AnimatorSceneBean> list = this.f42725a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public boolean k() {
        return this.f42728d;
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11;
        ImageView imageView;
        AnimatorSceneBean animatorSceneBean = this.f42725a.get(i10);
        aVar.I.f51492c.setImageResource(com.tplink.apps.feature.smart.smartaction.utils.c.a(animatorSceneBean.getSceneBean().getAvatar()));
        aVar.I.f51494e.setText(animatorSceneBean.getSceneBean().getScene_name());
        aVar.I.f51492c.setVisibility(0);
        aVar.I.f51493d.setVisibility(8);
        aVar.I.f51494e.setEnabled(true);
        aVar.I.getRoot().setTag(animatorSceneBean);
        aVar.I.getRoot().setOnClickListener(new e(this, animatorSceneBean, aVar));
        aVar.I.f51491b.setTag(animatorSceneBean);
        aVar.I.f51491b.setOnClickListener(new f(this, animatorSceneBean));
        int state = animatorSceneBean.getState();
        if (state != 4) {
            if (state == 6) {
                imageView = aVar.I.f51492c;
                i11 = c.f.mp_iot_ic_circle_info_fail;
            }
            com.tplink.design.util.accessibility.d r10 = g.g(aVar.f13134a).g().r(new g(aVar));
            int i12 = c.f.mp_iot_shortcut_edit_action;
            r10.q(i12, aVar.f13134a.getContext().getString(i12), new h(aVar));
        }
        imageView = aVar.I.f51492c;
        i11 = c.f.mp_iot_ic_circle_info_sucess;
        imageView.setImageResource(i11);
        u(aVar, animatorSceneBean);
        com.tplink.design.util.accessibility.d r102 = g.g(aVar.f13134a).g().r(new g(aVar));
        int i122 = c.f.mp_iot_shortcut_edit_action;
        r102.q(i122, aVar.f13134a.getContext().getString(i122), new h(aVar));
    }

    @NonNull
    /* renamed from: r */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        TextView textView;
        int i11;
        m d10 = m.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        if (g.E(viewGroup.getContext())) {
            textView = d10.f51494e;
            i11 = 2;
        } else {
            textView = d10.f51494e;
            i11 = 1;
        }
        textView.setMaxLines(i11);
        return new a(d10.getRoot());
    }

    public void s(View.OnClickListener onClickListener) {
        this.f42727c = onClickListener;
    }

    public void t(View.OnClickListener onClickListener) {
        this.f42726b = onClickListener;
    }
}
