package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.List;
import n8.c;
import o8.j;

public class z extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f39225a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f39226b;

    /* renamed from: c  reason: collision with root package name */
    private String f39227c;

    public static class a extends RecyclerView.a0 {
        final j I;

        public a(@NonNull View view) {
            super(view);
            this.I = j.a(view);
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPTwoLineItemView b10 = aVar.I.getRoot();
        Context context = b10.getContext();
        boolean z10 = false;
        b10.getContent().setSingleLine(false);
        c cVar = this.f39225a.get(i10);
        boolean z11 = cVar.i() != null && !"normal".equals(cVar.i());
        boolean z12 = "scanning".equals(this.f39227c) || "waiting".equals(this.f39227c);
        b10.getStartIcon().setVisibility(0);
        b10.getStartIcon().setImageResource(cVar.e());
        b10.getStartIcon().setImportantForAccessibility(2);
        b10.setTitleText(cVar.c());
        int i11 = 8;
        b10.getContent().setVisibility(z11 ? 0 : 8);
        b10.setContentText(cVar.j(context));
        TPLoadingIndicator actionLoading = b10.getActionLoading();
        if (z12) {
            actionLoading.setVisibility(0);
            b10.getEndIcon().setVisibility(8);
            b10.getContent().setActivated(false);
        } else {
            actionLoading.setVisibility(8);
            ImageView endIcon = b10.getEndIcon();
            if (cVar.i() != null) {
                i11 = 0;
            }
            endIcon.setVisibility(i11);
            b10.getEndIcon().setImageResource(z11 ? c.f.mp_svg_warning_ring_error : c.b.svg_security_check_safe);
            b10.getEndIcon().setImportantForAccessibility(2);
            b10.getContent().setActivated(z11);
        }
        if (i10 != this.f39225a.size() - 1) {
            z10 = true;
        }
        b10.K(z10);
        if (this.f39226b != null) {
            b10.setTag(cVar);
            b10.setOnClickListener(this.f39226b);
        }
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_security_detail_device, viewGroup, false));
    }

    public void g(List<n8.c> list) {
        this.f39225a.clear();
        if (list != null) {
            this.f39225a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f39225a.size();
    }

    public void h(View.OnClickListener onClickListener) {
        this.f39226b = onClickListener;
    }

    public void i(String str) {
        this.f39227c = str;
        notifyDataSetChanged();
    }
}
