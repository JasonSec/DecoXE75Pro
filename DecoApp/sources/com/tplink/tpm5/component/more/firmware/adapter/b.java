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

public class b extends RecyclerView.Adapter<C0478b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<gh.a> f62878a;

    /* renamed from: b  reason: collision with root package name */
    private final List<gh.a> f62879b;

    public interface a {
        void a(int i10, int i11);
    }

    /* renamed from: com.tplink.tpm5.component.more.firmware.adapter.b$b  reason: collision with other inner class name */
    public static class C0478b extends RecyclerView.a0 {
        nf I;

        public C0478b(@NonNull nf nfVar) {
            super(nfVar.getRoot());
            this.I = nfVar;
        }
    }

    public b(List<gh.a> list, List<gh.a> list2, @NonNull a aVar) {
        this.f62878a = list;
        this.f62879b = list2;
        aVar.a(e(list), e(list2));
    }

    private int e(@NonNull List<gh.a> list) {
        int i10 = 0;
        for (gh.a e10 : list) {
            i10 += e10.e();
        }
        return i10;
    }

    /* renamed from: f */
    public void onBindViewHolder(@NonNull C0478b bVar, int i10) {
        gh.a aVar;
        int i11;
        TPTwoLineItemView tPTwoLineItemView;
        int i12;
        TPTwoLineItemView tPTwoLineItemView2;
        if (i10 < this.f62878a.size()) {
            aVar = this.f62878a.get(i10);
            tPTwoLineItemView = bVar.I.f83909b;
            i11 = R.drawable.svg_hook;
        } else {
            aVar = this.f62879b.get(i10 - this.f62878a.size());
            tPTwoLineItemView = bVar.I.f83909b;
            i11 = R.drawable.mp_svg_warning_ring_error;
        }
        tPTwoLineItemView.setEndIcon(i11);
        Context context = bVar.f13134a.getContext();
        bVar.I.f83909b.setVisibility(aVar.g() == null ? 8 : 0);
        TPTwoLineItemView tPTwoLineItemView3 = bVar.I.f83909b;
        tPTwoLineItemView3.setTitleText(OnboardingDeviceModel.getDisplayDeviceModel(aVar.g()) + aVar.h());
        bVar.I.f83909b.getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
        bVar.I.f83909b.getLabel().setVisibility(aVar.r() ? 0 : 8);
        bVar.I.f83909b.getLabel().setTextColor(ContextCompat.getColor(context, nk.b.o(context)));
        if (TextUtils.isEmpty(aVar.j())) {
            bVar.I.f83910c.setVisibility(8);
        } else {
            bVar.I.f83910c.setVisibility(0);
            bVar.I.f83910c.setContentText(aVar.j());
        }
        if (aVar.t()) {
            tPTwoLineItemView2 = bVar.I.f83913f;
            i12 = R.string.firmware_update_new_firmware_version;
        } else {
            tPTwoLineItemView2 = bVar.I.f83913f;
            i12 = R.string.Version;
        }
        tPTwoLineItemView2.setTitleText(i12);
        bVar.I.f83913f.setContentText(aVar.p());
        if (!aVar.t() || TextUtils.isEmpty(aVar.m())) {
            bVar.I.f83912e.setVisibility(8);
            bVar.I.f83913f.K(false);
            return;
        }
        bVar.I.f83912e.setVisibility(0);
        bVar.I.f83912e.setContentText(aVar.m());
        bVar.I.f83913f.K(true);
    }

    @NonNull
    /* renamed from: g */
    public C0478b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0478b(nf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return this.f62879b.size() + this.f62878a.size();
    }
}
