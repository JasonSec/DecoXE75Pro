package com.tplink.tpm5.component.more.firmware.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.nf;
import java.util.List;
import nk.b;

public class a extends RecyclerView.Adapter<C0477a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<gh.a> f62876a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f62877b;

    /* renamed from: com.tplink.tpm5.component.more.firmware.adapter.a$a  reason: collision with other inner class name */
    public static class C0477a extends RecyclerView.a0 {
        nf I;

        public C0477a(@NonNull nf nfVar) {
            super(nfVar.getRoot());
            this.I = nfVar;
        }
    }

    public a(List<gh.a> list, boolean z10) {
        this.f62876a = list;
        this.f62877b = z10;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull C0477a aVar, int i10) {
        int i11;
        TPTwoLineItemView tPTwoLineItemView;
        gh.a aVar2 = this.f62876a.get(i10);
        aVar.I.f83909b.setVisibility(aVar2.g() == null ? 8 : 0);
        TPTwoLineItemView tPTwoLineItemView2 = aVar.I.f83909b;
        tPTwoLineItemView2.setTitleText(OnboardingDeviceModel.getDisplayDeviceModel(aVar2.g()) + aVar2.h());
        if (aVar2.r()) {
            Context context = aVar.f13134a.getContext();
            aVar.I.f83909b.getLabel().setVisibility(0);
            aVar.I.f83909b.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
            aVar.I.f83909b.getLabel().setTextColor(ContextCompat.getColor(context, b.o(context)));
            aVar.I.f83909b.getLabel().setText(R.string.common_main_deco);
        } else {
            aVar.I.f83909b.getLabel().setVisibility(8);
            aVar.I.f83909b.getLabel().setText("");
        }
        if (TextUtils.isEmpty(aVar2.j())) {
            aVar.I.f83910c.setVisibility(8);
        } else {
            aVar.I.f83910c.setVisibility(0);
            aVar.I.f83910c.setContentText(aVar2.j());
        }
        if (aVar2.t()) {
            tPTwoLineItemView = aVar.I.f83913f;
            i11 = R.string.firmware_update_new_firmware_version;
        } else {
            tPTwoLineItemView = aVar.I.f83913f;
            i11 = R.string.Version;
        }
        tPTwoLineItemView.setTitleText(i11);
        aVar.I.f83913f.setContentText(aVar2.p());
        if (!aVar2.t() || TextUtils.isEmpty(aVar2.m())) {
            aVar.I.f83912e.setVisibility(8);
            aVar.I.f83911d.setVisibility(8);
            aVar.I.f83913f.K(false);
        } else {
            aVar.I.f83912e.setVisibility(0);
            aVar.I.f83912e.setContentText(aVar2.m());
            aVar.I.f83913f.K(true);
        }
        aVar.I.getRoot().setCardBackgroundColor(ContextCompat.getColor(aVar.f13134a.getContext(), this.f62877b ? R.color.tpds_color_card_sheet_background : R.color.tpds_color_surface));
    }

    @NonNull
    /* renamed from: f */
    public C0477a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0477a(nf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        List<gh.a> list = this.f62876a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
