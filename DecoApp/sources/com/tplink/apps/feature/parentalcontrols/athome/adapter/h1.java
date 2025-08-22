package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import b7.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pb.b;
import sb.c;
import sb.d;
import ub.b;

public class h1 extends b<ParentControlClientModel> {

    /* renamed from: l  reason: collision with root package name */
    public static final int f35830l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f35831m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f35832n = 2;

    /* renamed from: f  reason: collision with root package name */
    private final List<ParentControlClientModel> f35833f;

    /* renamed from: g  reason: collision with root package name */
    private final List<ParentControlClientModel> f35834g;

    /* renamed from: h  reason: collision with root package name */
    private final int f35835h;

    /* renamed from: i  reason: collision with root package name */
    private List<String> f35836i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private View.OnClickListener f35837j;

    /* renamed from: k  reason: collision with root package name */
    private c f35838k;

    public h1(List<ParentControlClientModel> list, int i10) {
        super(list, (b.c) null);
        ArrayList arrayList = new ArrayList();
        this.f35833f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f35834g = arrayList2;
        this.f35835h = i10;
        arrayList.clear();
        arrayList.addAll(list);
        arrayList2.clear();
        arrayList2.addAll(list);
    }

    private void B(@NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull ParentControlClientModel parentControlClientModel) {
        Context context = tPThreeLineItemView.getContext();
        tPThreeLineItemView.getStartIcon().setVisibility(0);
        tPThreeLineItemView.setStartIcon(a.d(parentControlClientModel.getType(), parentControlClientModel.isOnline()));
        if (parentControlClientModel.getIconMarkRes() != null) {
            tPThreeLineItemView.setStartIcon((Drawable) new tb.a(tPThreeLineItemView.getStartIcon().getDrawable(), e.a.b(context, parentControlClientModel.getIconMarkRes().intValue()), com.tplink.libtputility.platform.a.b(context, 24.0f)));
        }
        if (parentControlClientModel.isHost()) {
            tPThreeLineItemView.setLabelText(c.k.common_me);
        } else {
            tPThreeLineItemView.setLabelText((String) null);
        }
        if (!parentControlClientModel.isOnline() || parentControlClientModel.getLinkIconRes() == null) {
            tPThreeLineItemView.setEndIcon((Drawable) null);
            tPThreeLineItemView.getEndIcon().setVisibility(8);
        } else if (parentControlClientModel.getLinkTextRes() != null) {
            tPThreeLineItemView.setEndIcon((Drawable) null);
            tPThreeLineItemView.getEndIcon().setVisibility(8);
            tPThreeLineItemView.getTag().setVisibility(0);
            tPThreeLineItemView.setTagText(parentControlClientModel.getLinkTextRes().intValue());
            tPThreeLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(parentControlClientModel.getLinkIconRes().intValue(), 0, 0, 0);
            return;
        } else {
            tPThreeLineItemView.getEndIcon().setVisibility(0);
            tPThreeLineItemView.getEndIcon().setImageResource(parentControlClientModel.getLinkIconRes().intValue());
        }
        tPThreeLineItemView.setTagText((String) null);
        tPThreeLineItemView.getTag().setVisibility(8);
    }

    private void C(@NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ParentControlClientModel parentControlClientModel) {
        Context context = tPTwoLineItemView.getContext();
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        tPTwoLineItemView.setStartIcon(a.d(parentControlClientModel.getType(), parentControlClientModel.isOnline()));
        if (parentControlClientModel.getIconMarkRes() != null) {
            tPTwoLineItemView.setStartIcon((Drawable) new tb.a(tPTwoLineItemView.getStartIcon().getDrawable(), e.a.b(context, parentControlClientModel.getIconMarkRes().intValue()), com.tplink.libtputility.platform.a.b(context, 24.0f)));
        }
        if (parentControlClientModel.isHost()) {
            tPTwoLineItemView.setLabelText(c.k.common_me);
        } else {
            tPTwoLineItemView.setLabelText((String) null);
        }
        if (!parentControlClientModel.isOnline() || parentControlClientModel.getLinkIconRes() == null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
        } else if (parentControlClientModel.getLinkTextRes() != null) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            tPTwoLineItemView.getTag().setVisibility(0);
            tPTwoLineItemView.setTagText(parentControlClientModel.getLinkTextRes().intValue());
            tPTwoLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(parentControlClientModel.getLinkIconRes().intValue(), 0, 0, 0);
            return;
        } else {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(parentControlClientModel.getLinkIconRes().intValue());
        }
        tPTwoLineItemView.setTagText((String) null);
        tPTwoLineItemView.getTag().setVisibility(8);
    }

    private void D(TPListItemView tPListItemView) {
        boolean z10;
        if (this.f35835h == 2) {
            z10 = false;
            tPListItemView.setActionMode(0);
        } else {
            tPListItemView.setActionMode(2);
            z10 = true;
        }
        tPListItemView.setClickable(z10);
    }

    private void q(@NonNull TPThreeLineItemView tPThreeLineItemView, int i10) {
        Context context = tPThreeLineItemView.getContext();
        ParentControlClientModel parentControlClientModel = this.f35833f.get(i10);
        D(tPThreeLineItemView);
        B(tPThreeLineItemView, parentControlClientModel);
        tPThreeLineItemView.getTitle().setText(a.b(context, parentControlClientModel.getName(), parentControlClientModel.getType()));
        tPThreeLineItemView.setContentText(parentControlClientModel.getProfileName());
        tPThreeLineItemView.getDetail().setText(parentControlClientModel.getMac());
        boolean z10 = false;
        tPThreeLineItemView.getActionCheckbox().setClickable(false);
        tPThreeLineItemView.setActionChecked(this.f35836i.contains(parentControlClientModel.getMac()));
        tPThreeLineItemView.setTag(parentControlClientModel);
        if (this.f35835h != 2) {
            tPThreeLineItemView.setOnClickListener(new e1(this, tPThreeLineItemView));
        }
        TPListItemViewHelper itemViewHelper = tPThreeLineItemView.getItemViewHelper();
        if (i10 != this.f35833f.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        g.g(tPThreeLineItemView).r(new f1(parentControlClientModel, context, tPThreeLineItemView)).f(new g1(tPThreeLineItemView));
    }

    private void r(@NonNull TPTwoLineItemView tPTwoLineItemView, int i10) {
        Context context = tPTwoLineItemView.getContext();
        ParentControlClientModel parentControlClientModel = this.f35833f.get(i10);
        D(tPTwoLineItemView);
        C(tPTwoLineItemView, parentControlClientModel);
        tPTwoLineItemView.getTitle().setText(a.b(context, parentControlClientModel.getName(), parentControlClientModel.getType()));
        tPTwoLineItemView.setContentText(parentControlClientModel.getMac());
        boolean z10 = false;
        tPTwoLineItemView.getActionCheckbox().setClickable(false);
        tPTwoLineItemView.setActionChecked(this.f35836i.contains(parentControlClientModel.getMac()));
        tPTwoLineItemView.setTag(parentControlClientModel);
        if (this.f35835h != 2) {
            tPTwoLineItemView.setOnClickListener(new c1(this, tPTwoLineItemView));
        }
        TPListItemViewHelper itemViewHelper = tPTwoLineItemView.getItemViewHelper();
        if (i10 != this.f35833f.size() - 1) {
            z10 = true;
        }
        itemViewHelper.R(z10);
        g.g(tPTwoLineItemView).r(new d1(parentControlClientModel, context, tPTwoLineItemView)).f(new d(tPTwoLineItemView));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r4 = b7.a.b(r4, r6.getName(), r6.getType());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean t(android.content.Context r4, java.lang.String r5, @androidx.annotation.NonNull com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel r6) {
        /*
            r3 = this;
            java.lang.String r0 = r6.getName()
            r1 = 1
            if (r0 == 0) goto L_0x0025
            java.lang.String r0 = r6.getName()
            java.lang.String r2 = r6.getType()
            java.lang.String r4 = b7.a.b(r4, r0, r2)
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r0 = r5.toLowerCase()
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L_0x0025
            r4 = r1
            goto L_0x0026
        L_0x0025:
            r4 = 0
        L_0x0026:
            java.lang.String r0 = r6.getMac()
            if (r0 == 0) goto L_0x003f
            java.lang.String r6 = r6.getMac()
            java.lang.String r6 = r6.toLowerCase()
            java.lang.String r5 = r5.toLowerCase()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = r4
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.adapter.h1.t(android.content.Context, java.lang.String, com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(TPThreeLineItemView tPThreeLineItemView, View view) {
        if (this.f35838k == null) {
            this.f35838k = new sb.c();
        }
        if (!this.f35838k.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlClientSearchAdapter", "lambda$bindThreeLineItemView$2", new Object[]{view}))) {
            tPThreeLineItemView.getItemViewHelper().s(true);
            View.OnClickListener onClickListener = this.f35837j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String v(ParentControlClientModel parentControlClientModel, Context context, TPThreeLineItemView tPThreeLineItemView) {
        String string = context.getString(parentControlClientModel.isOnline() ? c.k.common_online : c.k.common_offline);
        return g.s(tPThreeLineItemView.getTitle().getText().toString(), tPThreeLineItemView.getContent().getText().toString(), tPThreeLineItemView.getLabel().getText().toString(), string, context.getString(c.h.mp_hs_parent_control_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPThreeLineItemView.getDetail().getText().toString().replace("-", ""));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(TPTwoLineItemView tPTwoLineItemView, View view) {
        if (this.f35838k == null) {
            this.f35838k = new sb.c();
        }
        if (!this.f35838k.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/ParentControlClientSearchAdapter", "lambda$bindTwoLineItemView$0", new Object[]{view}))) {
            tPTwoLineItemView.getItemViewHelper().s(true);
            View.OnClickListener onClickListener = this.f35837j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String x(ParentControlClientModel parentControlClientModel, Context context, TPTwoLineItemView tPTwoLineItemView) {
        String string = context.getString(parentControlClientModel.isOnline() ? c.k.common_online : c.k.common_offline);
        String string2 = (parentControlClientModel.getClientModel() == null || parentControlClientModel.getClientModel().S() == null) ? "" : context.getString(c.h.mp_hs_parent_control_connection_signal_strength_label, new Object[]{Integer.valueOf(parentControlClientModel.getClientModel().S().k())});
        return g.s(tPTwoLineItemView.getTitle().getText().toString(), tPTwoLineItemView.getLabel().getText().toString(), string, context.getString(c.h.mp_hs_parent_control_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tPTwoLineItemView.getContent().getText().toString().replace("-", ""), string2);
    }

    public void A(List<String> list) {
        this.f35836i = list;
        notifyDataSetChanged();
    }

    public void E(Context context, String str) {
        this.f35833f.clear();
        if (TextUtils.isEmpty(str)) {
            this.f35833f.addAll(this.f35834g);
            notifyDataSetChanged();
            return;
        }
        for (ParentControlClientModel next : this.f35834g) {
            if (t(context, str, next)) {
                this.f35833f.add(next);
            }
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f35833f.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return TextUtils.isEmpty(this.f35833f.get(i10).getProfileName()) ? 0 : 1;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull @NonNull ub.c cVar, int i10) {
        if (TextUtils.isEmpty(this.f35833f.get(i10).getProfileName())) {
            r((TPTwoLineItemView) cVar.f13134a.findViewById(b.h.item), i10);
        } else {
            q((TPThreeLineItemView) cVar.f13134a.findViewById(b.h.item), i10);
        }
        if (this.f35835h == 0) {
            a.o(cVar, i10, getItemCount(), 0);
        }
    }

    @NotNull
    @NonNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        TPListItemView tPListItemView;
        if (i10 == 0) {
            tPListItemView = (TPTwoLineItemView) LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_layout_list_item_two_line, viewGroup, false);
        } else {
            TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_layout_list_item_three_line, viewGroup, false);
            TextView content = tPThreeLineItemView.getContent();
            ConstraintLayout.b bVar = (ConstraintLayout.b) content.getLayoutParams();
            bVar.width = -2;
            bVar.G = 0.0f;
            bVar.f7582a0 = true;
            content.setIncludeFontPadding(false);
            content.setLayoutParams(bVar);
            int dimensionPixelOffset = tPThreeLineItemView.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_4);
            int dimensionPixelOffset2 = tPThreeLineItemView.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_2);
            content.setPaddingRelative(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
            Drawable b10 = e.a.b(viewGroup.getContext(), c.C0330c.shape_profile_tag_bg);
            if (b10 != null) {
                b10.setAlpha(15);
                content.setBackground(b10);
            }
            tPListItemView = tPThreeLineItemView;
        }
        if (this.f35835h == 0) {
            int dimensionPixelOffset3 = tPListItemView.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tPListItemView.getLayoutParams();
            marginLayoutParams.setMargins(dimensionPixelOffset3, 0, dimensionPixelOffset3, 0);
            tPListItemView.setLayoutParams(marginLayoutParams);
        }
        tPListItemView.setActionMode(2);
        return ub.c.S(tPListItemView);
    }

    public List<ParentControlClientModel> s() {
        return this.f35833f;
    }

    public void y(List<ParentControlClientModel> list) {
        this.f35833f.clear();
        this.f35833f.addAll(list);
        this.f35834g.clear();
        this.f35834g.addAll(list);
        notifyDataSetChanged();
    }

    public void z(View.OnClickListener onClickListener) {
        this.f35837j = onClickListener;
    }
}
