package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import g8.p0;
import sb.c;
import sb.d;

public class y3 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f36122a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f36123b;

    /* renamed from: c  reason: collision with root package name */
    private c f36124c;

    static class a extends RecyclerView.a0 {
        p0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = p0.a(view);
        }
    }

    public y3(String str) {
        this.f36122a = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (this.f36124c == null) {
            this.f36124c = new c();
        }
        if (!this.f36124c.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ProfileUpdateTitleAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f36123b) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        Context context = aVar.f13134a.getContext();
        if (TextUtils.isEmpty(this.f36122a)) {
            aVar.I.f47497c.setText(c.h.parent_control_profiles_update_title);
            aVar.I.f47496b.setText(c.h.parent_control_profiles_update_content);
        } else {
            aVar.I.f47497c.setText(context.getString(c.h.parent_control_profile_update_title, new Object[]{this.f36122a}));
            TextView textView = aVar.I.f47496b;
            int i11 = c.h.parent_control_profile_update_content;
            String str = this.f36122a;
            textView.setText(context.getString(i11, new Object[]{str, str}));
        }
        aVar.I.f47498d.setOnClickListener(new w3(this));
        g.g(aVar.I.f47498d).g().r(new x3(aVar));
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_profile_update_title, viewGroup, false));
    }

    public void k(View.OnClickListener onClickListener) {
        this.f36123b = onClickListener;
    }

    public void l(String str) {
        this.f36122a = str;
        notifyDataSetChanged();
    }
}
