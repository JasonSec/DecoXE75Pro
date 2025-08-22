package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import g8.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.d1;

public class m extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    protected final List<CategoryAndAppBean> f35915a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    protected ProfileDpiFilterCategory f35916b;

    /* renamed from: c  reason: collision with root package name */
    protected View.OnClickListener f35917c;

    /* renamed from: d  reason: collision with root package name */
    protected View.OnClickListener f35918d;

    public static class a extends RecyclerView.a0 {
        final a0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = a0.a(view);
        }
    }

    public m(ProfileDpiFilterCategory profileDpiFilterCategory) {
        this.f35916b = new ProfileDpiFilterCategory(profileDpiFilterCategory.getCategoryList(), profileDpiFilterCategory.getAppList());
    }

    private String h(Context context, int i10, CategoryAndAppBean categoryAndAppBean) {
        if (i10 == categoryAndAppBean.getAppIdList().size()) {
            return context.getString(c.h.parent_control_all_apps_blocked);
        }
        if (i10 == 1) {
            return context.getString(c.h.parent_control_1_app_blocked, new Object[]{1});
        } else if (i10 <= 1) {
            return context.getString(c.h.parent_control_allowed);
        } else {
            return context.getString(c.h.parent_control_apps_blocked, new Object[]{Integer.valueOf(i10)});
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView, Context context) {
        return g.s(tPTwoLineItemView.getTitle().getText().toString().replaceAll("\\(.*?\\)", ""), context.getString(c.h.mp_hs_parent_control_apps_in_total, new Object[]{Integer.valueOf(categoryAndAppBean.getAppIdList().size())}), j(categoryAndAppBean) ? tPTwoLineItemView.getContent().getText().toString() : context.getString(c.h.parent_control_allowed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l(CategoryAndAppBean categoryAndAppBean, Context context) {
        return context.getString(j(categoryAndAppBean) ? c.h.mp_hs_parent_control_activate_to_allow_this_category : c.h.mp_hs_parent_control_activate_to_block_this_category);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 m(TPTwoLineItemView tPTwoLineItemView) {
        View.OnClickListener onClickListener = this.f35918d;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(tPTwoLineItemView);
        return null;
    }

    public int getItemCount() {
        return this.f35915a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* access modifiers changed from: protected */
    public int i(CategoryAndAppBean categoryAndAppBean) {
        if (this.f35916b == null) {
            return 0;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f35916b.getCategoryList() != null && this.f35916b.getCategoryList().contains(categoryId)) {
            return categoryAndAppBean.getAppIdList().size();
        }
        if (this.f35916b.getAppList() == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(this.f35916b.getAppList());
        arrayList.retainAll(categoryAndAppBean.getAppIdList());
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    public boolean j(CategoryAndAppBean categoryAndAppBean) {
        ProfileDpiFilterCategory profileDpiFilterCategory = this.f35916b;
        boolean z10 = false;
        if (profileDpiFilterCategory == null) {
            return false;
        }
        if (profileDpiFilterCategory.getCategoryList() != null) {
            z10 = this.f35916b.getCategoryList().contains(categoryAndAppBean.getCategoryId());
        }
        return this.f35916b.getAppList() != null ? z10 | (!Collections.disjoint(this.f35916b.getAppList(), categoryAndAppBean.getAppIdList())) : z10;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPTwoLineItemView b10 = aVar.I.getRoot();
        CategoryAndAppBean categoryAndAppBean = this.f35915a.get(i10);
        Context context = b10.getContext();
        p(categoryAndAppBean, b10);
        int i11 = i(categoryAndAppBean);
        b10.setContentText(h(context, i11, categoryAndAppBean));
        boolean z10 = true;
        b10.getContent().setActivated(i11 > 0);
        b10.setStartIcon(j(categoryAndAppBean) ? c.C0330c.svg_parental_ctrl_locked : c.C0330c.svg_parental_ctrl_unlocked);
        b10.getStartIcon().setTag(categoryAndAppBean);
        b10.setTag(categoryAndAppBean);
        if (g.q(context)) {
            b10.setOnClickListener(this.f35917c);
            b10.getStartIcon().setOnClickListener((View.OnClickListener) null);
            b10.getStartIcon().setClickable(false);
        } else {
            b10.getStartIcon().setOnClickListener(this.f35917c);
            b10.setOnClickListener(this.f35918d);
            b10.getStartIcon().setClickable(true);
        }
        d h10 = g.g(b10).r(new j(this, categoryAndAppBean, b10, context)).h(new k(this, categoryAndAppBean, context));
        int i12 = c.h.mp_hs_parent_control_independently_select_apps;
        h10.q(i12, context.getString(i12), new l(this, b10));
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        b10.K(z10);
        b7.a.o(aVar, i10, getItemCount(), 0);
    }

    @NonNull
    /* renamed from: o */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_dpi_category, viewGroup, false));
    }

    /* access modifiers changed from: protected */
    public void p(CategoryAndAppBean categoryAndAppBean, TPTwoLineItemView tPTwoLineItemView) {
        tPTwoLineItemView.getTitle().setText(categoryAndAppBean.getCategoryName());
    }

    public void q(View.OnClickListener onClickListener) {
        this.f35918d = onClickListener;
    }

    public void r(View.OnClickListener onClickListener) {
        this.f35917c = onClickListener;
    }

    public void s(List<CategoryAndAppBean> list) {
        this.f35915a.clear();
        this.f35915a.addAll(list);
        notifyDataSetChanged();
    }

    public void t(ProfileDpiFilterCategory profileDpiFilterCategory) {
        this.f35916b.setCategoryList(profileDpiFilterCategory.getCategoryList());
        this.f35916b.setAppList(profileDpiFilterCategory.getAppList());
        notifyDataSetChanged();
    }
}
