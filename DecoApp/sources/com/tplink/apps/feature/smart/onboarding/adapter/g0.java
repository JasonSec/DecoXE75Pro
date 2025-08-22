package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import y8.f1;

public class g0 extends RecyclerView.Adapter<a> {

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final f1 I;

        public a(@NonNull View view) {
            super(view);
            this.I = f1.a(view);
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ImageView imageView;
        int i11;
        if (i10 == 0) {
            imageView = aVar.I.f52873b;
            i11 = c.h.mp_iot_ill_onboarding_ocr_tip_1;
        } else {
            imageView = aVar.I.f52873b;
            i11 = i10 == 1 ? c.h.mp_iot_ill_onboarding_ocr_tip_2 : c.h.mp_iot_ill_onboarding_ocr_tip_3;
        }
        imageView.setImageResource(i11);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_onboarding_ocr_tip, viewGroup, false));
    }

    public int getItemCount() {
        return 3;
    }
}
