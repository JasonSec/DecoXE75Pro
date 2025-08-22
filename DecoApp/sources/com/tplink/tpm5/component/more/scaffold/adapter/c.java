package com.tplink.tpm5.component.more.scaffold.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.cg;
import gk.dg;
import java.util.ArrayList;
import java.util.Collections;
import ub.b;

public class c extends b<MoreFunctionComponent> {

    /* renamed from: f  reason: collision with root package name */
    private com.tplink.tpm5.component.more.scaffold.bean.a f64737f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnClickListener f64738g;

    static class a implements b.c<MoreFunctionComponent> {
        a() {
        }

        public int a(int i10) {
            return 0;
        }

        public int c(int i10) {
            return R.layout.tpds_layout_list_item_two_line;
        }

        /* renamed from: f */
        public void b(MoreFunctionComponent moreFunctionComponent, ub.c cVar, int i10, int i11) {
            int i12;
            ImageView imageView;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.f13134a;
            ExtensionsKt.n0(tPTwoLineItemView, Integer.valueOf(nk.b.i(tPTwoLineItemView.getContext())), (Integer) null);
            String searchTitle = moreFunctionComponent.getSearchTitle(tPTwoLineItemView.getContext());
            String searchContent = moreFunctionComponent.getSearchContent(tPTwoLineItemView.getContext());
            tPTwoLineItemView.setTitleText(searchTitle);
            tPTwoLineItemView.setContentText(searchContent);
            if (moreFunctionComponent.getIconResource() == -1) {
                tPTwoLineItemView.setStartIcon((int) R.drawable.svg_more_advanced);
                imageView = tPTwoLineItemView.getStartIcon();
                i12 = 4;
            } else {
                tPTwoLineItemView.setStartIcon(moreFunctionComponent.getIconResource());
                imageView = tPTwoLineItemView.getStartIcon();
                i12 = 0;
            }
            imageView.setVisibility(i12);
            int dimensionPixelOffset = tPTwoLineItemView.getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tPTwoLineItemView.getLayoutParams();
            marginLayoutParams.setMarginStart(dimensionPixelOffset);
            marginLayoutParams.setMarginEnd(dimensionPixelOffset);
            tPTwoLineItemView.setLayoutParams(marginLayoutParams);
            tPTwoLineItemView.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            boolean booleanValue = ((Boolean) cVar.f13134a.getTag(R.id.more_search_last_position)).booleanValue();
            tPTwoLineItemView.K(!booleanValue);
            tPTwoLineItemView.setBackgroundResource(i11 == 0 ? booleanValue ? R.drawable.mp_shape_card_background_both_corner : R.drawable.mp_shape_card_background_top_corner : booleanValue ? R.drawable.mp_shape_card_background_bottom_corner : R.drawable.mp_shape_card_background_no_corner);
            g.g(tPTwoLineItemView).r(new b(moreFunctionComponent, tPTwoLineItemView));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(com.tplink.tpm5.component.more.scaffold.bean.a aVar) {
        super(aVar == null ? Collections.emptyList() : new ArrayList(aVar.a().keySet()), new a());
        this.f64737f = aVar;
    }

    private void o(@NonNull ub.c cVar, int i10) {
        ArrayList arrayList = new ArrayList(this.f64737f.a().keySet());
        cg a10 = cg.a(cVar.f13134a);
        int i11 = i10 - 1;
        a10.getRoot().setTitleText(((MoreFunctionComponent) arrayList.get(i11)).getSearchTitle(a10.getRoot().getContext()));
        a10.getRoot().setBackgroundResource(17170443);
        a10.getRoot().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        a10.getRoot().K(i10 != getItemCount() - 1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a10.getRoot().getLayoutParams();
        int dimensionPixelOffset = a10.getRoot().getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
        marginLayoutParams.setMarginStart(dimensionPixelOffset);
        marginLayoutParams.setMarginEnd(dimensionPixelOffset);
        a10.getRoot().setLayoutParams(marginLayoutParams);
        a10.getRoot().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        ExtensionsKt.U(cVar, i10, getItemCount(), 1);
        cVar.f13134a.setTag(arrayList.get(i11));
        cVar.f13134a.setOnClickListener(this.f64738g);
    }

    public int getItemCount() {
        com.tplink.tpm5.component.more.scaffold.bean.a aVar = this.f64737f;
        if (aVar == null || aVar.a().isEmpty()) {
            return 0;
        }
        return this.f64737f.a().size() + 1;
    }

    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (this.f64737f.b()) {
            return 2;
        }
        return super.getItemViewType(i10);
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull ub.c cVar, int i10) {
        if (i10 == 0) {
            dg.a(cVar.f13134a).f81335b.setText(this.f64737f.b() ? R.string.more_app_search_result_title_rencent : R.string.more_app_search_result_title);
            g.g(cVar.f13134a).t();
        } else if (this.f64737f.b()) {
            o(cVar, i10);
        } else {
            cVar.f13134a.setTag(R.id.more_search_last_position, Boolean.valueOf(i10 == getItemCount() - 1));
            super.onBindViewHolder(cVar, i10 - 1);
        }
    }

    @NonNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View b10;
        if (i10 == 1) {
            b10 = dg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
        } else if (i10 != 2) {
            return super.onCreateViewHolder(viewGroup, i10);
        } else {
            b10 = cg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot();
        }
        return ub.c.S(b10);
    }

    public SearchModule m(MoreFunctionComponent moreFunctionComponent) {
        com.tplink.tpm5.component.more.scaffold.bean.a aVar = this.f64737f;
        if (aVar == null) {
            return null;
        }
        return aVar.a().get(moreFunctionComponent);
    }

    public void n(View.OnClickListener onClickListener) {
        this.f64738g = onClickListener;
    }

    public void p(com.tplink.tpm5.component.more.scaffold.bean.a aVar) {
        this.f64737f = aVar;
        l(new ArrayList(this.f64737f.a().keySet()));
    }
}
