package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import g8.i0;
import java.util.ArrayList;
import java.util.List;
import ub.b;
import ub.c;

public class b0 extends b<ProfileAppMetadata> {

    /* renamed from: f  reason: collision with root package name */
    private final List<ProfileAppMetadata> f35722f;

    /* renamed from: g  reason: collision with root package name */
    protected final List<String> f35723g;

    /* renamed from: h  reason: collision with root package name */
    protected final List<String> f35724h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f35725i;

    /* renamed from: j  reason: collision with root package name */
    private View.OnClickListener f35726j;

    public b0(List<ProfileAppMetadata> list, List<String> list2, List<String> list3, boolean z10) {
        super(list, (b.c) null);
        ArrayList arrayList = new ArrayList();
        this.f35722f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f35723g = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f35724h = arrayList3;
        arrayList.addAll(list);
        arrayList2.addAll(list2);
        arrayList3.addAll(list3);
        this.f35725i = z10;
    }

    private void t(Context context, ImageView imageView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) imageView.getLayoutParams();
        bVar.width = a.b(context, 44.0f);
        bVar.height = a.b(context, 44.0f);
        imageView.setLayoutParams(bVar);
    }

    public int getItemCount() {
        return this.f35722f.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        i0 a10 = i0.a(cVar.f13134a);
        ProfileAppMetadata profileAppMetadata = this.f35722f.get(i10);
        a10.getRoot().getTitle().setText(profileAppMetadata.getLocalizeAppName());
        a10.getRoot().setContentText(this.f35725i ? profileAppMetadata.getCategoryName() : "");
        a10.getRoot().setTag(profileAppMetadata);
        a10.getRoot().setActionMode(2);
        boolean z10 = false;
        a10.getRoot().getActionCheckbox().setClickable(false);
        a10.getRoot().getActionCheckbox().setChecked(o(profileAppMetadata));
        a10.getRoot().setOnClickListener(this.f35726j);
        r(a10.getRoot(), profileAppMetadata);
        TPTwoLineItemView b10 = a10.getRoot();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        b10.K(z10);
        t(a10.getRoot().getContext(), a10.getRoot().getStartIcon());
        g.g(a10.getRoot()).g().r(new z(a10)).f(new a0(a10));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_search_app, viewGroup, false));
    }

    /* access modifiers changed from: protected */
    public boolean o(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null) {
            return this.f35723g.contains(profileAppMetadata.getCategoryId()) || this.f35724h.contains(profileAppMetadata.getAppId());
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void r(TPTwoLineItemView tPTwoLineItemView, ProfileAppMetadata profileAppMetadata) {
        Context context = tPTwoLineItemView.getContext();
        String appIcon = profileAppMetadata.getAppIcon();
        int i10 = c.g.ic_app_sample;
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        d.u(context, tPTwoLineItemView.getStartIcon(), i10, appIcon);
    }

    public void s(View.OnClickListener onClickListener) {
        this.f35726j = onClickListener;
    }

    public void u(List<ProfileAppMetadata> list, List<String> list2, List<String> list3) {
        this.f35722f.clear();
        this.f35722f.addAll(list);
        this.f35723g.clear();
        this.f35723g.addAll(list2);
        this.f35724h.clear();
        this.f35724h.addAll(list3);
        notifyDataSetChanged();
    }

    public void v(List<ProfileAppMetadata> list) {
        this.f35722f.clear();
        this.f35722f.addAll(list);
        notifyDataSetChanged();
    }

    public void w(List<String> list, List<String> list2) {
        this.f35723g.clear();
        this.f35723g.addAll(list);
        this.f35724h.clear();
        this.f35724h.addAll(list2);
        notifyDataSetChanged();
    }
}
