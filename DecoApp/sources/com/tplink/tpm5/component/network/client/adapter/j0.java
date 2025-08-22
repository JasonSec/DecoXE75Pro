package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean;
import com.tplink.tpm5.component.network.client.repository.bo.FingClientTypeGroup;
import e.a;
import gk.xe;
import gk.ye;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import sb.c;
import sb.d;
import ub.b;

public class j0 extends b<ClientFingTypeCategoryBean> {

    /* renamed from: n  reason: collision with root package name */
    private static final int f72284n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static final int f72285o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f72286p = 2;

    /* renamed from: f  reason: collision with root package name */
    private final List<ClientFingTypeCategoryBean> f72287f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<ClientFingTypeCategoryBean> f72288g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, Boolean> f72289h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private String f72290i;

    /* renamed from: j  reason: collision with root package name */
    private final Context f72291j;

    /* renamed from: k  reason: collision with root package name */
    private int f72292k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f72293l = -1;

    /* renamed from: m  reason: collision with root package name */
    private c f72294m;

    public j0(List<ClientFingTypeCategoryBean> list, Context context) {
        super(list, (b.c) null);
        this.f72291j = context;
        B(list, true);
    }

    private void C(ub.c cVar, int i10) {
        Drawable drawable;
        Context context;
        int i11;
        switch (i10) {
            case 0:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_no_corner;
                break;
            case 1:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_left_top_corner;
                break;
            case 2:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_right_top_corner;
                break;
            case 3:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_left_bottom_corner;
                break;
            case 4:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_right_bottom_corner;
                break;
            case 5:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_left_all_corner;
                break;
            case 6:
                context = this.f72291j;
                i11 = R.drawable.shape_fing_type_background_right_all_corner;
                break;
            default:
                drawable = null;
                break;
        }
        drawable = a.b(context, i11);
        if (drawable != null) {
            drawable.setTint(this.f72291j.getResources().getColor(nk.b.c(this.f72291j.getTheme(), R.attr.colorBottomSheetCardBackground)));
            cVar.f13134a.setBackground(drawable);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(ClientFingTypeCategoryBean clientFingTypeCategoryBean, View view) {
        if (this.f72294m == null) {
            this.f72294m = new c();
        }
        if (!this.f72294m.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientFingTypeSearchAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f72289h.put(clientFingTypeCategoryBean.f(), Boolean.valueOf(!Boolean.TRUE.equals(clientFingTypeCategoryBean.e())));
            B(new ArrayList(this.f72288g), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u(ye yeVar, ClientFingTypeCategoryBean clientFingTypeCategoryBean) {
        int i10;
        Context context;
        String[] strArr = new String[2];
        strArr[0] = yeVar.f86703c.getText().toString();
        if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
            context = this.f72291j;
            i10 = R.string.client_list_title_collapse_value;
        } else {
            context = this.f72291j;
            i10 = R.string.client_list_title_expanded_value;
        }
        strArr[1] = context.getString(i10);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v(ClientFingTypeCategoryBean clientFingTypeCategoryBean) {
        Context context;
        int i10;
        if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
            context = this.f72291j;
            i10 = R.string.mp_hs_parent_control_insights_age_collapsed_hint;
        } else {
            context = this.f72291j;
            i10 = R.string.mp_hs_parent_control_insights_age_expanded_hint;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(ub.c cVar, View view) {
        if (this.f72294m == null) {
            this.f72294m = new c();
        }
        if (!this.f72294m.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientFingTypeSearchAdapter", "lambda$onBindViewHolder$3", new Object[]{view}))) {
            this.f72290i = ((ClientFingTypeBean) view.getTag()).getTypeName();
            this.f72292k = this.f72293l;
            this.f72293l = cVar.j();
            int i10 = this.f72292k;
            if (i10 != -1) {
                notifyItemChanged(i10);
            }
            int i11 = this.f72293l;
            if (i11 != -1) {
                notifyItemChanged(i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean y(ClientFingTypeBean clientFingTypeBean) {
        return Boolean.valueOf(Objects.equals(this.f72290i, clientFingTypeBean.getTypeName()));
    }

    public void A(String str) {
        this.f72290i = str;
    }

    public void B(List<ClientFingTypeCategoryBean> list, boolean z10) {
        Boolean bool;
        if (z10) {
            this.f72289h.clear();
        }
        this.f72288g.clear();
        this.f72288g.addAll(list);
        if (list.isEmpty()) {
            int size = this.f72287f.size();
            this.f72287f.clear();
            notifyItemRangeRemoved(0, size);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ClientFingTypeCategoryBean a10 : this.f72288g) {
            ClientFingTypeCategoryBean a11 = a10.a();
            if (a11.i() && (bool = this.f72289h.get(a11.f())) != null) {
                a11.m(bool);
            }
            arrayList.add(a11);
            if (a11.i() && !Boolean.TRUE.equals(a11.e())) {
                arrayList.addAll(a11.d());
            }
        }
        this.f72287f.clear();
        this.f72287f.addAll(arrayList);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f72287f.size();
    }

    public int getItemViewType(int i10) {
        ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72287f.get(i10);
        if (clientFingTypeCategoryBean.i()) {
            return 0;
        }
        return clientFingTypeCategoryBean.h() ? 2 : 1;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull ub.c cVar, int i10) {
        xe xeVar;
        TextView textView;
        int i11;
        ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72287f.get(i10);
        if (cVar.o() == 0) {
            ye a10 = ye.a(cVar.f13134a);
            StaggeredGridLayoutManager.c cVar2 = new StaggeredGridLayoutManager.c(-1, -2);
            cVar2.t(true);
            cVar.f13134a.setLayoutParams(cVar2);
            int dimensionPixelSize = this.f72291j.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_16);
            int dimensionPixelSize2 = this.f72291j.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_4);
            if (i10 == 0) {
                cVar.f13134a.setPaddingRelative(0, 0, 0, dimensionPixelSize2);
            } else {
                cVar.f13134a.setPaddingRelative(0, dimensionPixelSize, 0, dimensionPixelSize2);
            }
            this.f72289h.put(clientFingTypeCategoryBean.f(), clientFingTypeCategoryBean.e());
            if (FingClientTypeGroup.FING_GROUP_MORE.equals(clientFingTypeCategoryBean.f())) {
                a10.f86704d.setVisibility(8);
                TextView textView2 = a10.f86703c;
                Context context = this.f72291j;
                textView2.setTextColor(ContextCompat.getColor(context, nk.b.i(context)));
                if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
                    textView = a10.f86703c;
                    i11 = R.string.fing_client_show_more;
                } else {
                    textView = a10.f86703c;
                    i11 = R.string.fing_client_show_less;
                }
                textView.setText(i11);
            } else {
                a10.f86704d.setVisibility(0);
                TextView textView3 = a10.f86703c;
                Context context2 = this.f72291j;
                textView3.setTextColor(ContextCompat.getColor(context2, nk.b.q(context2)));
                a10.f86703c.setText(clientFingTypeCategoryBean.f());
                a10.f86703c.setText(String.format(Locale.getDefault(), "%s(%d)", new Object[]{clientFingTypeCategoryBean.f(), Integer.valueOf(clientFingTypeCategoryBean.b())}));
                a10.f86704d.setImageResource(Boolean.TRUE.equals(clientFingTypeCategoryBean.e()) ? R.drawable.mp_svg_arrow_end : R.drawable.mp_svg_arrow_down);
            }
            cVar.f13134a.setOnClickListener(new d0(this, clientFingTypeCategoryBean));
            g.g(a10.f86702b).g().r(new e0(this, a10, clientFingTypeCategoryBean)).h(new f0(this, clientFingTypeCategoryBean));
            return;
        }
        if (cVar.o() == 2) {
            xeVar = xe.a(cVar.f13134a);
            C(cVar, clientFingTypeCategoryBean.g());
            xeVar.f86428d.setText((CharSequence) null);
            xeVar.f86427c.setImageDrawable((Drawable) null);
            if (!g.E(this.f72291j)) {
                return;
            }
        } else {
            xeVar = xe.a(cVar.f13134a);
            ClientFingTypeBean c10 = clientFingTypeCategoryBean.c();
            if (c10 != null) {
                C(cVar, clientFingTypeCategoryBean.g());
                cVar.f13134a.setTag(c10);
                xeVar.f86428d.setText(com.tplink.tpm5.util.extensions.b.s(c10.getTypeName()));
                xeVar.f86427c.setImageResource(com.tplink.tpm5.util.extensions.b.q(c10.getTypeName()));
                if (Objects.equals(this.f72290i, c10.getTypeName())) {
                    xeVar.f86429e.setBackgroundResource(R.drawable.shape_fing_type_selected_card);
                    xeVar.f86428d.setSelected(true);
                    this.f72293l = cVar.j();
                } else {
                    xeVar.f86429e.setBackground((Drawable) null);
                    xeVar.f86428d.setSelected(false);
                }
                cVar.f13134a.setOnClickListener(new g0(this, cVar));
                g.g(xeVar.f86426b).g().r(new h0(xeVar)).f(new i0(this, c10));
                if (!g.E(this.f72291j)) {
                    return;
                }
            } else {
                return;
            }
        }
        xeVar.f86426b.setMinHeight(this.f72291j.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_160));
    }

    @NonNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return ub.c.S(i10 == 0 ? ye.d(LayoutInflater.from(this.f72291j), viewGroup, false).getRoot() : xe.d(LayoutInflater.from(this.f72291j), viewGroup, false).getRoot());
    }

    public String s() {
        return this.f72290i;
    }

    /* renamed from: z */
    public void onBindViewHolder(@NonNull ub.c cVar, int i10, @NonNull List<Object> list) {
        onBindViewHolder(cVar, i10);
    }
}
