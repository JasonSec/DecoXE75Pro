package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.zf;
import java.util.ArrayList;
import java.util.List;
import org.libpag.PAGFile;
import org.libpag.PAGImage;

public class w extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f76442a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f76443b;

    /* renamed from: c  reason: collision with root package name */
    private final int f76444c;

    static class a extends RecyclerView.a0 {
        zf I;

        public a(@NonNull View view) {
            super(view);
            this.I = zf.a(view);
        }
    }

    public w(List<String> list, int i10, Context context) {
        ArrayList arrayList = new ArrayList();
        this.f76443b = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
        this.f76444c = i10;
        this.f76442a = context;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        PAGFile R = ExtensionsKt.R(this.f76442a, this.f76443b.get(i10));
        R.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(this.f76442a.getResources(), this.f76444c)));
        aVar.I.f86903b.setComposition(R);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_mesh_onbaording_device_place, viewGroup, false));
    }

    public int getItemCount() {
        return this.f76443b.size();
    }
}
