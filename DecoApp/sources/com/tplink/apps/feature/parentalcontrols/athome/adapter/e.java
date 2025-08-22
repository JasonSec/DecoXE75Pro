package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import g8.a0;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;

public class e extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CategoryAndAppBean> f35782a;

    /* renamed from: b  reason: collision with root package name */
    protected final ProfileDpiAppAllow f35783b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35784c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f35785d;

    public static class a extends RecyclerView.a0 {
        final a0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = a0.a(view);
        }
    }

    public e(List<CategoryAndAppBean> list, ProfileDpiAppAllow profileDpiAppAllow) {
        ArrayList arrayList = new ArrayList();
        this.f35782a = arrayList;
        arrayList.addAll(list);
        this.f35783b = new ProfileDpiAppAllow(profileDpiAppAllow.getCategoryList(), profileDpiAppAllow.getAppList());
    }

    private String g(Context context, int i10, int i11) {
        if (i10 == i11) {
            return context.getString(c.k.parent_control_all_apps);
        }
        if (i10 > 1) {
            return context.getString(c.k.parent_control_multi_apps, new Object[]{Integer.valueOf(i10)});
        } else if (i10 != 1) {
            return context.getString(c.k.m6_iot_space_detail_display_none);
        } else {
            return context.getString(c.k.parent_control_1_app, new Object[]{1});
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 j(TPTwoLineItemView tPTwoLineItemView) {
        this.f35785d.onClick(tPTwoLineItemView);
        return null;
    }

    public int getItemCount() {
        return this.f35782a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* access modifiers changed from: protected */
    public int h(CategoryAndAppBean categoryAndAppBean) {
        if (this.f35783b == null) {
            return 0;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f35783b.getCategoryList() != null && this.f35783b.getCategoryList().contains(categoryId)) {
            return categoryAndAppBean.getAppIdList().size();
        }
        if (this.f35783b.getAppList() == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f35783b.getAppList());
        arrayList.retainAll(categoryAndAppBean.getAppIdList());
        return arrayList.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPTwoLineItemView b10 = aVar.I.getRoot();
        CategoryAndAppBean categoryAndAppBean = this.f35782a.get(i10);
        m(categoryAndAppBean, b10);
        int h10 = h(categoryAndAppBean);
        b10.setContentText(g(b10.getContext(), h10, categoryAndAppBean.getAppIdList().size()));
        boolean z10 = false;
        b10.getContent().setActivated(h10 > 0);
        b10.setActionMode(1);
        b10.getActionRadio().setChecked(categoryAndAppBean.isCategorySelect(this.f35783b));
        b10.getActionRadio().setTag(categoryAndAppBean);
        b10.setTag(categoryAndAppBean);
        if (g.q(b10.getContext())) {
            b10.setOnClickListener(this.f35784c);
            b10.getActionRadio().setOnClickListener((View.OnClickListener) null);
            b10.getActionRadio().setClickable(false);
        } else {
            b10.getActionRadio().setOnClickListener(this.f35784c);
            b10.setOnClickListener(this.f35785d);
            b10.getActionRadio().setClickable(true);
        }
        b10.K(i10 != getItemCount() - 1);
        if (i10 == getItemCount() - 1) {
            z10 = true;
        }
        b10.setBackgroundResource(i10 == 0 ? z10 ? c.f.mp_shape_card_background_both_corner : c.f.mp_shape_card_background_top_corner : z10 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner);
        d r10 = g.g(b10).r(new b(b10, categoryAndAppBean));
        int i11 = c.h.mp_hs_parent_control_app_limit_custom_action;
        r10.q(i11, b10.getContext().getString(i11), new c(this, b10)).f(new d(b10));
    }

    @NonNull
    /* renamed from: l */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_dpi_category, viewGroup, false));
    }

    /* access modifiers changed from: protected */
    public void m(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(categoryAndAppBean.getCategoryName());
    }

    public void n(View.OnClickListener onClickListener) {
        this.f35784c = onClickListener;
    }

    public void o(View.OnClickListener onClickListener) {
        this.f35785d = onClickListener;
    }

    public void p(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f35783b.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f35783b.setAppList(profileDpiAppAllow.getAppList());
        notifyDataSetChanged();
    }
}
