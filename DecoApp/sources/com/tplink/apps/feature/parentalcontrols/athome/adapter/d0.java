package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import java.util.ArrayList;
import java.util.List;

public class d0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f35766a;

    /* renamed from: b  reason: collision with root package name */
    protected final List<String> f35767b;

    /* renamed from: c  reason: collision with root package name */
    protected final List<String> f35768c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f35769d;

    public d0(List<ProfileAppMetadata> list, List<String> list2, List<String> list3) {
        ArrayList arrayList = new ArrayList();
        this.f35766a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f35767b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f35768c = arrayList3;
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        arrayList3.addAll(list3);
    }

    private void l(Context context, ImageView imageView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) imageView.getLayoutParams();
        bVar.width = a.b(context, 44.0f);
        bVar.height = a.b(context, 44.0f);
        imageView.setLayoutParams(bVar);
    }

    /* access modifiers changed from: protected */
    public boolean f(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null) {
            return this.f35767b.contains(profileAppMetadata.getCategoryId()) || this.f35768c.contains(profileAppMetadata.getAppId());
        }
        return false;
    }

    public int getItemCount() {
        return this.f35766a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        View view;
        int i11;
        ProfileAppMetadata profileAppMetadata = this.f35766a.get(i10);
        cVar.T().setTag(profileAppMetadata);
        cVar.T().getTitle().setText(profileAppMetadata.getLocalizeAppName());
        boolean z10 = true;
        cVar.T().setActionMode(1);
        cVar.T().getActionRadio().setTag(profileAppMetadata);
        cVar.T().getActionRadio().setChecked(f(profileAppMetadata));
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setOnClickListener(this.f35769d);
        j(cVar.T(), profileAppMetadata);
        l(cVar.T().getContext(), cVar.T().getStartIcon());
        cVar.T().K(i10 != getItemCount() - 1);
        if (i10 != getItemCount() - 1) {
            z10 = false;
        }
        if (i10 == 0) {
            view = cVar.T();
            if (z10) {
                view = view.getRootView();
                i11 = c.f.mp_shape_card_background_both_corner;
            } else {
                i11 = c.f.mp_shape_card_background_top_corner;
            }
        } else {
            view = cVar.T();
            i11 = z10 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner;
        }
        view.setBackgroundResource(i11);
        g.g(cVar.T()).f(new c0(cVar));
    }

    @NonNull
    /* renamed from: i */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    /* access modifiers changed from: protected */
    public void j(TPSingleLineItemView tPSingleLineItemView, ProfileAppMetadata profileAppMetadata) {
        Context context = tPSingleLineItemView.getContext();
        String appIcon = profileAppMetadata.getAppIcon();
        int i10 = c.g.ic_app_sample;
        tPSingleLineItemView.getStartIcon().setVisibility(0);
        d.u(context, tPSingleLineItemView.getStartIcon(), i10, appIcon);
    }

    public void k(View.OnClickListener onClickListener) {
        this.f35769d = onClickListener;
    }

    public void m(List<ProfileAppMetadata> list, List<String> list2, List<String> list3) {
        this.f35766a.clear();
        this.f35766a.addAll(list);
        this.f35767b.clear();
        this.f35767b.addAll(list2);
        this.f35768c.clear();
        this.f35768c.addAll(list3);
        notifyDataSetChanged();
    }

    public void n(List<ProfileAppMetadata> list) {
        this.f35766a.clear();
        this.f35766a.addAll(list);
        notifyDataSetChanged();
    }

    public void o(List<String> list, List<String> list2) {
        this.f35767b.clear();
        this.f35767b.addAll(list);
        this.f35768c.clear();
        this.f35768c.addAll(list2);
        notifyDataSetChanged();
    }
}
