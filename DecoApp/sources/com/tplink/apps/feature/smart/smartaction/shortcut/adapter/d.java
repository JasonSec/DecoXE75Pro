package com.tplink.apps.feature.smart.smartaction.shortcut.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<q9.a> f42712a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f42713b = null;

    /* renamed from: c  reason: collision with root package name */
    private c f42714c;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final ImageView I;
        /* access modifiers changed from: private */
        public final View J;

        public a(View view) {
            super(view);
            this.I = (ImageView) view.findViewById(c.C0358c.icon);
            this.J = view.findViewById(c.C0358c.select);
        }
    }

    public d(List<q9.a> list) {
        this.f42712a = list;
    }

    private void i(int i10, View view) {
        for (int i11 = 0; i11 < this.f42712a.size(); i11++) {
            this.f42712a.get(i11).d(false);
        }
        this.f42712a.get(i10).d(true);
        notifyDataSetChanged();
        View.OnClickListener onClickListener = this.f42713b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(q9.a aVar, int i10, View view) {
        if (this.f42714c == null) {
            this.f42714c = new sb.c();
        }
        if (!this.f42714c.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/shortcut/adapter/SmartShortcutIconAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && !aVar.b()) {
            i(i10, view);
        }
    }

    public int getItemCount() {
        List<q9.a> list = this.f42712a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public EnumSceneAvatar h() {
        List<q9.a> list = this.f42712a;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f42712a.size(); i10++) {
                if (this.f42712a.get(i10).b()) {
                    return this.f42712a.get(i10).a();
                }
            }
        }
        return EnumSceneAvatar.DEFAULT;
    }

    /* renamed from: m */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        q9.a aVar2 = this.f42712a.get(i10);
        if (aVar2 != null) {
            aVar.J.setVisibility(aVar2.b() ? 0 : 8);
            aVar.I.setImageResource(com.tplink.apps.feature.smart.smartaction.utils.c.a(aVar2.a()));
            aVar.f13134a.setTag(aVar2);
            aVar.f13134a.setOnClickListener(new a(this, aVar2, i10));
            g.g(aVar.f13134a).g().r(new b(aVar, aVar2)).f(new c(aVar));
        }
    }

    @NotNull
    /* renamed from: n */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.d.mp_iot_item_smart_shortcut_icon, viewGroup, false));
    }

    public void o(View.OnClickListener onClickListener) {
        this.f42713b = onClickListener;
    }
}
