package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.google.android.material.shape.n;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import g8.c0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import pb.b;
import sb.c;
import sb.d;

public class y0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<CategoryAndAppBean> f36104a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.apps.data.parentalcontrols.athome.model.b f36105b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f36106c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f36107d;

    /* renamed from: e  reason: collision with root package name */
    private n f36108e;

    /* renamed from: f  reason: collision with root package name */
    private n f36109f;

    /* renamed from: g  reason: collision with root package name */
    private n f36110g;

    /* renamed from: h  reason: collision with root package name */
    private n f36111h;

    /* renamed from: i  reason: collision with root package name */
    private c f36112i;

    public static class a extends j.b {

        /* renamed from: a  reason: collision with root package name */
        private final List<CategoryAndAppBean> f36113a;

        /* renamed from: b  reason: collision with root package name */
        private final List<CategoryAndAppBean> f36114b;

        public a(List<CategoryAndAppBean> list, List<CategoryAndAppBean> list2) {
            this.f36113a = list;
            this.f36114b = list2;
        }

        public boolean a(int i10, int i11) {
            CategoryAndAppBean categoryAndAppBean = this.f36113a.get(i10);
            return (!categoryAndAppBean.isCategory() || categoryAndAppBean.isFolded() == this.f36114b.get(i11).isFolded()) && i10 == i11;
        }

        public boolean b(int i10, int i11) {
            String appId;
            String appId2;
            CategoryAndAppBean categoryAndAppBean = this.f36113a.get(i10);
            CategoryAndAppBean categoryAndAppBean2 = this.f36114b.get(i11);
            if (categoryAndAppBean.isCategory() && categoryAndAppBean2.isCategory()) {
                appId = categoryAndAppBean.getCategoryId();
                appId2 = categoryAndAppBean2.getCategoryId();
            } else if (categoryAndAppBean.isCategory() || categoryAndAppBean2.isCategory()) {
                return false;
            } else {
                appId = categoryAndAppBean.getAppId();
                appId2 = categoryAndAppBean2.getAppId();
            }
            return Objects.equals(appId, appId2);
        }

        public int d() {
            return this.f36114b.size();
        }

        public int e() {
            return this.f36113a.size();
        }
    }

    static class b extends RecyclerView.a0 {
        c0 I;

        public b(c0 c0Var) {
            super(c0Var.getRoot());
            this.I = c0Var;
        }
    }

    public y0(com.tplink.apps.data.parentalcontrols.athome.model.b bVar) {
        this.f36105b = bVar;
    }

    private void f(CategoryAndAppBean categoryAndAppBean) {
        if (categoryAndAppBean.isCategory()) {
            ArrayList arrayList = new ArrayList();
            for (CategoryAndAppBean next : this.f36104a) {
                if (next.isCategory()) {
                    next.setFolded(!next.isFolded() || !Objects.equals(next.getCategoryId(), categoryAndAppBean.getCategoryId()));
                    arrayList.add(next);
                }
                if (next.isCategory() && !next.isFolded()) {
                    for (ProfileAppMetadata categoryAndAppBean2 : categoryAndAppBean.getAppList()) {
                        arrayList.add(new CategoryAndAppBean(categoryAndAppBean2));
                    }
                }
            }
            j.b(new a(this.f36104a, arrayList)).e(this);
            this.f36104a.clear();
            this.f36104a.addAll(arrayList);
            notifyDataSetChanged();
        }
    }

    private String g(Context context, CategoryAndAppBean categoryAndAppBean) {
        if (this.f36105b == null || !categoryAndAppBean.isCategory()) {
            return null;
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.f36105b.f() != null && this.f36105b.f().contains(categoryId)) {
            return context.getString(c.h.parent_control_all_apps_blocked);
        }
        if (this.f36105b.e() != null) {
            ArrayList arrayList = new ArrayList(this.f36105b.e());
            arrayList.retainAll(categoryAndAppBean.getAppIdList());
            if (arrayList.size() > 1) {
                return context.getString(c.h.parent_control_apps_blocked, new Object[]{Integer.valueOf(arrayList.size())});
            } else if (arrayList.size() == 1) {
                return context.getString(c.h.parent_control_1_app_blocked, new Object[]{1});
            }
        }
        return null;
    }

    private boolean h(String str, String str2) {
        com.tplink.apps.data.parentalcontrols.athome.model.b bVar = this.f36105b;
        boolean z10 = false;
        if (bVar == null) {
            return false;
        }
        if (bVar.f() != null) {
            z10 = this.f36105b.f().contains(str);
        }
        return this.f36105b.e() != null ? z10 | this.f36105b.e().contains(str2) : z10;
    }

    private boolean i(CategoryAndAppBean categoryAndAppBean) {
        com.tplink.apps.data.parentalcontrols.athome.model.b bVar = this.f36105b;
        return (bVar == null || bVar.f() == null || !this.f36105b.f().contains(categoryAndAppBean.getCategoryId())) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f36112i == null) {
            this.f36112i = new sb.c();
        }
        if (!this.f36112i.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlAppBlockAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            f((CategoryAndAppBean) view.getTag());
        }
    }

    private n m(Resources resources) {
        if (this.f36108e == null) {
            this.f36108e = n.a().q(0, resources.getDimension(b.f.tpds_card_view_corner_radius)).m();
        }
        return this.f36108e;
    }

    private n n(Resources resources) {
        if (this.f36110g == null) {
            n.b a10 = n.a();
            int i10 = b.f.tpds_card_view_corner_radius;
            this.f36110g = a10.u(0, resources.getDimension(i10)).z(0, resources.getDimension(i10)).m();
        }
        return this.f36110g;
    }

    private n o() {
        if (this.f36111h == null) {
            this.f36111h = n.a().m();
        }
        return this.f36111h;
    }

    private n p(Resources resources) {
        if (this.f36109f == null) {
            n.b a10 = n.a();
            int i10 = b.f.tpds_card_view_corner_radius;
            this.f36109f = a10.H(0, resources.getDimension(i10)).M(0, resources.getDimension(i10)).m();
        }
        return this.f36109f;
    }

    private void q(b bVar, String str) {
        Context context = bVar.I.f47187c.getContext();
        if (str != null) {
            h Y0 = h.Y0(new h0(30));
            k<Drawable> M = com.bumptech.glide.c.E(context).r(str);
            int i10 = c.g.ic_app_sample;
            ((k) ((k) ((k) M.B0(i10)).z(i10)).z0(com.tplink.libtputility.platform.a.b(context, 50.0f))).a(Y0).u1(bVar.I.f47187c.getStartIcon());
        }
    }

    public int getItemCount() {
        return this.f36104a.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        TPConstraintCardView tPConstraintCardView;
        n nVar;
        View.OnClickListener onClickListener;
        TPTwoLineItemView tPTwoLineItemView;
        CategoryAndAppBean categoryAndAppBean = this.f36104a.get(i10);
        RecyclerView.m mVar = (RecyclerView.m) bVar.I.f47186b.getLayoutParams();
        int i11 = i10 + 1;
        if (i11 >= getItemCount() || this.f36104a.get(i11).isCategory()) {
            mVar.bottomMargin = bVar.f13134a.getResources().getDimensionPixelSize(b.f.tpds_card_view_spacing);
            bVar.I.f47187c.K(false);
            if (categoryAndAppBean.isCategory()) {
                tPConstraintCardView = bVar.I.f47186b;
                nVar = m(bVar.f13134a.getResources());
            } else {
                tPConstraintCardView = bVar.I.f47186b;
                nVar = n(bVar.f13134a.getResources());
            }
        } else {
            mVar.bottomMargin = 0;
            bVar.I.f47187c.K(true);
            if (categoryAndAppBean.isCategory()) {
                tPConstraintCardView = bVar.I.f47186b;
                nVar = p(bVar.f13134a.getResources());
            } else {
                tPConstraintCardView = bVar.I.f47186b;
                nVar = o();
            }
        }
        tPConstraintCardView.setShapeAppearanceModel(nVar);
        bVar.f13134a.setLayoutParams(mVar);
        bVar.I.f47187c.getTitle().setSingleLine(false);
        bVar.I.f47187c.getContent().setSingleLine(false);
        bVar.I.f47187c.getStartIcon().setImportantForAccessibility(2);
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) bVar.I.f47187c.getLayoutParams();
        if (categoryAndAppBean.isCategory()) {
            bVar2.setMarginStart(0);
            bVar.I.f47187c.setLayoutParams(bVar2);
            bVar.I.f47187c.getTitle().setText(categoryAndAppBean.getCategoryName());
            TPTwoLineItemView tPTwoLineItemView2 = bVar.I.f47187c;
            tPTwoLineItemView2.setContentText(g(tPTwoLineItemView2.getContext(), categoryAndAppBean));
            bVar.I.f47187c.setActionMode(1);
            bVar.I.f47187c.getActionRadio().setChecked(i(categoryAndAppBean));
            bVar.I.f47187c.getActionRadio().setClickable(true);
            bVar.I.f47187c.getActionRadio().setTag(categoryAndAppBean.getCategoryId());
            bVar.I.f47187c.getActionRadio().setOnClickListener(this.f36106c);
            bVar.I.f47187c.setEndIcon(categoryAndAppBean.isFolded() ? c.f.mp_svg_arrow_end : c.f.mp_svg_arrow_down);
            bVar.I.f47187c.getEndIcon().setContentDescription(bVar.I.f47187c.getResources().getString(categoryAndAppBean.isFolded() ? c.k.talkback_unfold_btn : c.k.talkback_fold_btn));
            bVar.I.f47187c.getStartIcon().setVisibility(8);
            bVar.I.f47187c.setStartIcon((Drawable) null);
            bVar.I.f47187c.setTag(categoryAndAppBean);
            tPTwoLineItemView = bVar.I.f47187c;
            onClickListener = new x0(this);
        } else {
            bVar2.setMarginStart(bVar.I.f47187c.getResources().getDimensionPixelSize(b.f.tpds_list_item_icon_max_size));
            bVar.I.f47187c.setLayoutParams(bVar2);
            bVar.I.f47187c.getTitle().setText(categoryAndAppBean.getAppName());
            bVar.I.f47187c.setContentText((String) null);
            bVar.I.f47187c.setActionMode(1);
            bVar.I.f47187c.getActionRadio().setChecked(h(categoryAndAppBean.getCategoryId(), categoryAndAppBean.getAppId()));
            bVar.I.f47187c.getActionRadio().setClickable(false);
            bVar.I.f47187c.getStartIcon().setVisibility(0);
            bVar.I.f47187c.setEndIcon((Drawable) null);
            q(bVar, categoryAndAppBean.getAppIcon());
            bVar.I.f47187c.setTag(categoryAndAppBean);
            tPTwoLineItemView = bVar.I.f47187c;
            onClickListener = this.f36107d;
        }
        tPTwoLineItemView.setOnClickListener(onClickListener);
    }

    @NonNull
    /* renamed from: l */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(c0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void r(View.OnClickListener onClickListener) {
        this.f36107d = onClickListener;
    }

    public void s(View.OnClickListener onClickListener) {
        this.f36106c = onClickListener;
    }

    public void t(com.tplink.apps.data.parentalcontrols.athome.model.b bVar) {
        this.f36105b = bVar;
        notifyDataSetChanged();
    }

    public void u(List<CategoryAndAppBean> list) {
        this.f36104a.clear();
        this.f36104a.addAll(list);
        notifyDataSetChanged();
    }
}
