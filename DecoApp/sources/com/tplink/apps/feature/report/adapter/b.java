package com.tplink.apps.feature.report.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.report.model.Type;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import m8.j;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Integer> f38768a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<Type> f38769b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private int f38770c = 0;

    static class a extends RecyclerView.a0 {
        j I;

        a(View view) {
            super(view);
            this.I = j.a(view);
        }
    }

    private GradientDrawable f(int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g(int i10, a aVar) {
        Context context;
        int b10;
        String str;
        if ("Audio & Video".equals(this.f38769b.get(i10).getType())) {
            context = aVar.f13134a.getContext();
            b10 = c.h.mp_report_scanner_type_audio_video;
        } else if ("Home & Office".equals(this.f38769b.get(i10).getType())) {
            context = aVar.f13134a.getContext();
            b10 = c.h.mp_report_scanner_type_home_office;
        } else {
            context = aVar.f13134a.getContext();
            b10 = com.tplink.apps.feature.report.widget.a.b(this.f38769b.get(i10).getType());
        }
        String string = context.getString(b10);
        String valueOf = String.valueOf(this.f38769b.get(i10).getCount());
        if (this.f38770c != 0) {
            str = aVar.f13134a.getContext().getString(c.h.mp_report_type_percent, new Object[]{Integer.valueOf((this.f38769b.get(i10).getCount() * 100) / this.f38770c)});
        } else {
            str = aVar.f13134a.getContext().getString(c.h.mp_report_type_percent, new Object[]{0});
        }
        return g.s(string, valueOf, str);
    }

    public int getItemCount() {
        return this.f38769b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f48725b.setBackground(f(this.f38768a.get(i10).intValue()));
        aVar.I.f48727d.setText(com.tplink.apps.feature.report.widget.a.b(this.f38769b.get(i10).getType()));
        String string = aVar.f13134a.getContext().getString(c.k.common_num_with_parenthesis);
        aVar.I.f48726c.setText(String.format(string, new Object[]{Integer.valueOf(this.f38769b.get(i10).getCount())}));
        g.g(aVar.I.getRoot()).r(new a(this, i10, aVar));
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_homecare_avira_reprot_connected_device_legend, viewGroup, false));
    }

    public void j(List<Integer> list, List<Type> list2) {
        this.f38768a.clear();
        this.f38768a.addAll(list);
        this.f38769b.clear();
        this.f38769b.addAll(list2);
        this.f38770c = 0;
        for (Type count : list2) {
            this.f38770c += count.getCount();
        }
        notifyDataSetChanged();
    }
}
