package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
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

public class x extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CategoryAndAppBean> f36081a;

    /* renamed from: b  reason: collision with root package name */
    protected final ProfileDpiAppLimitRule f36082b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f36083c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f36084d;

    public static class a extends RecyclerView.a0 {
        final a0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = a0.a(view);
        }
    }

    public x(List<CategoryAndAppBean> list, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ArrayList arrayList = new ArrayList();
        this.f36081a = arrayList;
        arrayList.addAll(list);
        this.f36082b = new ProfileDpiAppLimitRule(profileDpiAppLimitRule);
    }

    private String h(Context context, int i10, int i11) {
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
    public /* synthetic */ String k(TPTwoLineItemView tPTwoLineItemView, CategoryAndAppBean categoryAndAppBean) {
        return tPTwoLineItemView.getContext().getString(categoryAndAppBean.isCategorySelect(this.f36082b) ? c.h.mp_hs_parent_control_web_filter_allow_hint : c.h.mp_hs_parent_control_web_filter_block_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 l(TPTwoLineItemView tPTwoLineItemView) {
        this.f36084d.onClick(tPTwoLineItemView);
        return null;
    }

    public int getItemCount() {
        return this.f36081a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* access modifiers changed from: protected */
    public int i(CategoryAndAppBean categoryAndAppBean) {
        if (this.f36082b == null) {
            return 0;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f36082b.getCategoryList() != null && this.f36082b.getCategoryList().contains(categoryId)) {
            return categoryAndAppBean.getAppIdList().size();
        }
        if (this.f36082b.getAppList() == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f36082b.getAppList());
        arrayList.retainAll(categoryAndAppBean.getAppIdList());
        return arrayList.size();
    }

    /* renamed from: m */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPTwoLineItemView b10 = aVar.I.getRoot();
        CategoryAndAppBean categoryAndAppBean = this.f36081a.get(i10);
        o(categoryAndAppBean, b10);
        int i11 = i(categoryAndAppBean);
        b10.setContentText(h(b10.getContext(), i11, categoryAndAppBean.getAppIdList().size()));
        boolean z10 = false;
        b10.getContent().setActivated(i11 > 0);
        b10.setActionMode(1);
        b10.getActionRadio().setChecked(categoryAndAppBean.isCategorySelect(this.f36082b));
        b10.getActionRadio().setTag(categoryAndAppBean);
        b10.setTag(categoryAndAppBean);
        if (g.q(b10.getContext())) {
            b10.setOnClickListener(this.f36083c);
            b10.getActionRadio().setOnClickListener((View.OnClickListener) null);
        } else {
            b10.getActionRadio().setOnClickListener(this.f36083c);
            b10.setOnClickListener(this.f36084d);
        }
        b10.K(i10 != getItemCount() - 1);
        if (i10 == getItemCount() - 1) {
            z10 = true;
        }
        b10.setBackgroundResource(i10 == 0 ? z10 ? c.f.mp_shape_card_background_both_corner : c.f.mp_shape_card_background_top_corner : z10 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner);
        d h10 = g.g(b10).r(new u(b10, categoryAndAppBean)).h(new v(this, b10, categoryAndAppBean));
        int i12 = c.h.mp_hs_parent_control_app_limit_custom_action;
        h10.q(i12, b10.getContext().getString(i12), new w(this, b10)).f(new d(b10));
    }

    @NonNull
    /* renamed from: n */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_dpi_category, viewGroup, false));
    }

    /* access modifiers changed from: protected */
    public void o(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(categoryAndAppBean.getCategoryName());
    }

    public void p(View.OnClickListener onClickListener) {
        this.f36083c = onClickListener;
    }

    public void q(View.OnClickListener onClickListener) {
        this.f36084d = onClickListener;
    }

    public void r(List<CategoryAndAppBean> list) {
        this.f36081a.clear();
        this.f36081a.addAll(list);
        notifyDataSetChanged();
    }

    public void s(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this.f36082b.setCategoryList(profileDpiAppLimitRule.getCategoryList());
        this.f36082b.setAppList(profileDpiAppLimitRule.getAppList());
        notifyDataSetChanged();
    }
}
