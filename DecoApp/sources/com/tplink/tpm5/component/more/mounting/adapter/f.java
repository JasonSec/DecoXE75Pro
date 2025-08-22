package com.tplink.tpm5.component.more.mounting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.bk;
import sb.c;
import sb.d;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private int[] f63979a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f63980b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f63981c;

    /* renamed from: d  reason: collision with root package name */
    private c f63982d;

    public static class a extends RecyclerView.a0 {
        bk I;

        public a(@NonNull View view) {
            super(view);
            this.I = bk.a(view);
        }
    }

    public f() {
        f();
    }

    private void f() {
        this.f63979a = new int[]{R.string.outdoor_mounting_outdoor_model, R.string.outdoor_mounting_poe_model};
        this.f63980b = new int[]{R.mipmap.ill_mounting_outdoor_x50, R.mipmap.ill_mounting_poe_x50};
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        if (this.f63982d == null) {
            this.f63982d = new c();
        }
        if (!this.f63982d.b(d.b("com/tplink/tpm5/component/more/mounting/adapter/MultiMountingAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f63981c.onClick(view);
        }
    }

    public int getItemCount() {
        return this.f63979a.length;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        String string = aVar.f13134a.getContext().getString(this.f63979a[i10]);
        int i11 = this.f63980b[i10];
        aVar.I.f80791c.setEnabled(false);
        aVar.I.f80791c.setClickable(false);
        aVar.I.f80791c.setTitleText(string);
        aVar.I.f80790b.setImageResource(i11);
        if (this.f63981c != null) {
            aVar.f13134a.setTag(Integer.valueOf(i10));
            aVar.f13134a.setOnClickListener(new e(this));
        }
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_poe_mounting_guide, viewGroup, false));
    }

    public void j(View.OnClickListener onClickListener) {
        this.f63981c = onClickListener;
    }
}
