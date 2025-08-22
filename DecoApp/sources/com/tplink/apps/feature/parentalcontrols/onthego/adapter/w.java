package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.util.accessibility.g;
import i8.n;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class w extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<h8.b> f37609a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private a f37610b;

    /* renamed from: c  reason: collision with root package name */
    private c f37611c;

    public interface a {
        void a(List<h8.b> list);
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final n I;

        public b(@NonNull View view) {
            super(view);
            this.I = n.a(view);
        }
    }

    @DrawableRes
    private int h(boolean z10) {
        return z10 ? c.b.svg_unlock : c.b.svg_locked;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(h8.b bVar, b bVar2, Context context, View view) {
        if (this.f37611c == null) {
            this.f37611c = new sb.c();
        }
        if (!this.f37611c.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/adapter/SystemManageAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            bVar.f(!bVar.c());
            bVar2.I.f48103b.setImageResource(h(bVar.c()));
            ConstraintLayout b10 = bVar2.I.getRoot();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bVar.e());
            sb2.append(", ");
            sb2.append(bVar.a());
            sb2.append(", ");
            sb2.append(context.getString(bVar.c() ? c.k.common_enabled : c.k.common_disabled));
            b10.setContentDescription(sb2.toString());
            a aVar = this.f37610b;
            if (aVar != null) {
                aVar.a(this.f37609a);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String j(h8.b bVar, b bVar2, Context context) {
        if (bVar.c()) {
            return g.s(bVar2.I.f48106e.getText().toString(), bVar2.I.f48104c.getText().toString(), context.getString(c.f.parent_control_allowed));
        }
        return g.s(bVar2.I.f48106e.getText().toString(), bVar2.I.f48104c.getText().toString(), context.getString(c.f.kid_shield_system_management_restricted));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(h8.b bVar, Context context) {
        return context.getString(bVar.c() ? c.f.on_the_go_profile_activate_to_restrict_this_setting : c.f.on_the_go_profile_activate_to_allow_this_setting);
    }

    public int getItemCount() {
        return this.f37609a.size();
    }

    /* renamed from: l */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        h8.b bVar2 = this.f37609a.get(i10);
        Context context = bVar.f13134a.getContext();
        bVar.I.f48107f.setImageResource(bVar2.b());
        bVar.I.f48106e.setText(bVar2.e());
        bVar.I.f48104c.setText(bVar2.a());
        bVar.I.f48103b.setImageResource(h(bVar2.c()));
        bVar.I.f48105d.setVisibility(i10 != this.f37609a.size() + -1 ? 0 : 4);
        ConstraintLayout b10 = bVar.I.getRoot();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bVar2.e());
        sb2.append(", ");
        sb2.append(bVar2.a());
        sb2.append(", ");
        sb2.append(context.getString(bVar2.c() ? c.k.common_enabled : c.k.common_disabled));
        b10.setContentDescription(sb2.toString());
        bVar.I.getRoot().setOnClickListener(new t(this, bVar2, bVar, context));
        g.g(bVar.I.getRoot()).g().r(new u(bVar2, bVar, context)).h(new v(bVar2, context));
    }

    @NonNull
    /* renamed from: m */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_system_manage, viewGroup, false));
    }

    public void n(a aVar) {
        this.f37610b = aVar;
    }

    public void o(List<h8.b> list) {
        this.f37609a.clear();
        this.f37609a.addAll(list);
        notifyDataSetChanged();
    }
}
