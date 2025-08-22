package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.List;

public class e1 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f76342a;

    public static class a extends RecyclerView.a0 {
        final ImageView I;
        final TextView J;

        public a(View view) {
            super(view);
            this.I = (ImageView) view.findViewById(R.id.image_device);
            this.J = (TextView) view.findViewById(R.id.tv_device);
        }
    }

    public e1(List<String> list) {
        this.f76342a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(this.f76342a.get(i10));
        aVar.J.setText(fromModelOrDefault.getPriorityCategoryText());
        aVar.I.setImageResource(fromModelOrDefault.getPriorityCategoryImageResource());
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_deco_introduce, viewGroup, false));
    }

    public int getItemCount() {
        return this.f76342a.size();
    }
}
