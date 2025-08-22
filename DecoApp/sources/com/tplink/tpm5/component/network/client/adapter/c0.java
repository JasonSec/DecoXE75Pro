package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.j;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean;
import com.tplink.tpm5.component.network.client.repository.bo.FingClientTypeGroup;
import gk.xe;
import gk.ye;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class c0 extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: k  reason: collision with root package name */
    private static final int f72209k = 0;

    /* renamed from: l  reason: collision with root package name */
    private static final int f72210l = 1;

    /* renamed from: m  reason: collision with root package name */
    private static final int f72211m = 2;

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientFingTypeCategoryBean> f72212a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<ClientFingTypeCategoryBean> f72213b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Boolean> f72214c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private String f72215d;

    /* renamed from: e  reason: collision with root package name */
    private final Context f72216e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f72217f;

    /* renamed from: g  reason: collision with root package name */
    private int f72218g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f72219h = -1;

    /* renamed from: i  reason: collision with root package name */
    private d f72220i = null;

    /* renamed from: j  reason: collision with root package name */
    private sb.c f72221j;

    public static class a extends j.b {

        /* renamed from: c  reason: collision with root package name */
        private static final String f72222c = "title";

        /* renamed from: d  reason: collision with root package name */
        private static final String f72223d = "title_orientation";

        /* renamed from: e  reason: collision with root package name */
        private static final String f72224e = "view_style_empty";

        /* renamed from: f  reason: collision with root package name */
        private static final String f72225f = "view_style_type";

        /* renamed from: g  reason: collision with root package name */
        private static final String f72226g = "type_name";

        /* renamed from: a  reason: collision with root package name */
        private final List<ClientFingTypeCategoryBean> f72227a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ClientFingTypeCategoryBean> f72228b;

        public a(List<ClientFingTypeCategoryBean> list, List<ClientFingTypeCategoryBean> list2) {
            this.f72227a = list;
            this.f72228b = list2;
        }

        public boolean a(int i10, int i11) {
            ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72227a.get(i10);
            ClientFingTypeCategoryBean clientFingTypeCategoryBean2 = this.f72228b.get(i11);
            if (clientFingTypeCategoryBean.i()) {
                return Objects.equals(clientFingTypeCategoryBean.f(), clientFingTypeCategoryBean2.f()) && clientFingTypeCategoryBean.d().size() == clientFingTypeCategoryBean2.d().size() && Objects.equals(clientFingTypeCategoryBean.e(), clientFingTypeCategoryBean2.e());
            }
            if (clientFingTypeCategoryBean.h()) {
                return clientFingTypeCategoryBean.g() == clientFingTypeCategoryBean2.g();
            }
            ClientFingTypeBean c10 = clientFingTypeCategoryBean.c();
            ClientFingTypeBean c11 = clientFingTypeCategoryBean2.c();
            return clientFingTypeCategoryBean.g() == clientFingTypeCategoryBean2.g() && Objects.equals(c10.getTypeName(), c11.getTypeName()) && Objects.equals(c10.getTypeCategory(), c11.getTypeCategory());
        }

        public boolean b(int i10, int i11) {
            ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72227a.get(i10);
            ClientFingTypeCategoryBean clientFingTypeCategoryBean2 = this.f72228b.get(i11);
            if (clientFingTypeCategoryBean.i()) {
                return clientFingTypeCategoryBean2.i();
            }
            if (clientFingTypeCategoryBean.h()) {
                return clientFingTypeCategoryBean2.h();
            }
            if (!clientFingTypeCategoryBean2.i() && !clientFingTypeCategoryBean2.h()) {
                ClientFingTypeBean c10 = clientFingTypeCategoryBean.c();
                ClientFingTypeBean c11 = clientFingTypeCategoryBean2.c();
                if (!(c10 == null || c11 == null)) {
                    return Objects.equals(c10.getTypeName(), c11.getTypeName());
                }
            }
            return false;
        }

        @Nullable
        public Object c(int i10, int i11) {
            ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72227a.get(i10);
            ClientFingTypeCategoryBean clientFingTypeCategoryBean2 = this.f72228b.get(i11);
            Bundle bundle = new Bundle();
            if (clientFingTypeCategoryBean.i()) {
                if (!Objects.equals(clientFingTypeCategoryBean.f(), clientFingTypeCategoryBean2.f())) {
                    bundle.putString("title", clientFingTypeCategoryBean2.f());
                }
                if (!Objects.equals(clientFingTypeCategoryBean.e(), clientFingTypeCategoryBean2.e())) {
                    bundle.putBoolean(f72223d, clientFingTypeCategoryBean2.e().booleanValue());
                }
            } else if (!clientFingTypeCategoryBean.h()) {
                if (clientFingTypeCategoryBean.g() != clientFingTypeCategoryBean2.g()) {
                    bundle.putInt(f72225f, clientFingTypeCategoryBean2.g());
                }
                ClientFingTypeBean c10 = clientFingTypeCategoryBean.c();
                ClientFingTypeBean c11 = clientFingTypeCategoryBean2.c();
                if (!(c10 == null || c11 == null || (Objects.equals(c10.getTypeName(), c11.getTypeName()) && Objects.equals(c10.getTypeCategory(), c11.getTypeCategory())))) {
                    bundle.putString(f72226g, c11.getTypeName());
                }
            } else if (clientFingTypeCategoryBean.g() != clientFingTypeCategoryBean2.g()) {
                bundle.putInt(f72224e, clientFingTypeCategoryBean2.g());
            }
            return bundle;
        }

        public int d() {
            return this.f72228b.size();
        }

        public int e() {
            return this.f72227a.size();
        }
    }

    static class b extends RecyclerView.a0 {
        ye I;

        public b(ye yeVar) {
            super(yeVar.getRoot());
            this.I = yeVar;
        }
    }

    static class c extends RecyclerView.a0 {
        xe I;

        public c(xe xeVar) {
            super(xeVar.getRoot());
            this.I = xeVar;
        }
    }

    public interface d {
        void a(int i10);

        void b(int i10);
    }

    public c0(Context context, List<ClientFingTypeCategoryBean> list, String str, boolean z10) {
        this.f72216e = context;
        this.f72215d = str;
        this.f72217f = z10;
        u(list, true);
    }

    private int l(String str) {
        for (ClientFingTypeCategoryBean next : this.f72212a) {
            if (!next.i() && !next.h() && next.c() != null && Objects.equals(next.c().getTypeName(), str)) {
                return this.f72212a.indexOf(next);
            }
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(ClientFingTypeCategoryBean clientFingTypeCategoryBean, int i10, View view) {
        if (this.f72221j == null) {
            this.f72221j = new sb.c();
        }
        if (!this.f72221j.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientFingTypeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            Map<String, Boolean> map = this.f72214c;
            String f10 = clientFingTypeCategoryBean.f();
            Boolean bool = Boolean.TRUE;
            map.put(f10, Boolean.valueOf(true ^ bool.equals(clientFingTypeCategoryBean.e())));
            u(new ArrayList(this.f72213b), false);
            if (this.f72220i != null && FingClientTypeGroup.FING_GROUP_MORE.equals(clientFingTypeCategoryBean.f()) && bool.equals(clientFingTypeCategoryBean.e())) {
                this.f72220i.a(i10);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n(b bVar, ClientFingTypeCategoryBean clientFingTypeCategoryBean) {
        int i10;
        Context context;
        String[] strArr = new String[2];
        strArr[0] = bVar.I.f86703c.getText().toString();
        if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
            context = this.f72216e;
            i10 = R.string.client_list_title_collapse_value;
        } else {
            context = this.f72216e;
            i10 = R.string.client_list_title_expanded_value;
        }
        strArr[1] = context.getString(i10);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o(ClientFingTypeCategoryBean clientFingTypeCategoryBean) {
        Context context;
        int i10;
        if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
            context = this.f72216e;
            i10 = R.string.mp_hs_parent_control_insights_age_collapsed_hint;
        } else {
            context = this.f72216e;
            i10 = R.string.mp_hs_parent_control_insights_age_expanded_hint;
        }
        return context.getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(c cVar, View view) {
        if (this.f72221j == null) {
            this.f72221j = new sb.c();
        }
        if (!this.f72221j.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientFingTypeAdapter", "lambda$onBindViewHolder$3", new Object[]{view}))) {
            this.f72215d = ((ClientFingTypeBean) view.getTag()).getTypeName();
            this.f72218g = this.f72219h;
            this.f72219h = cVar.j();
            int i10 = this.f72218g;
            if (i10 != -1) {
                notifyItemChanged(i10);
            }
            int i11 = this.f72219h;
            if (i11 != -1) {
                notifyItemChanged(i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean r(ClientFingTypeBean clientFingTypeBean) {
        return Boolean.valueOf(Objects.equals(this.f72215d, clientFingTypeBean.getTypeName()));
    }

    private void w(c cVar, int i10) {
        Drawable drawable;
        Context context;
        int i11;
        switch (i10) {
            case 0:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_no_corner;
                break;
            case 1:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_left_top_corner;
                break;
            case 2:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_right_top_corner;
                break;
            case 3:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_left_bottom_corner;
                break;
            case 4:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_right_bottom_corner;
                break;
            case 5:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_left_all_corner;
                break;
            case 6:
                context = this.f72216e;
                i11 = R.drawable.shape_fing_type_background_right_all_corner;
                break;
            default:
                drawable = null;
                break;
        }
        drawable = e.a.b(context, i11);
        if (drawable != null) {
            drawable.setTint(this.f72216e.getResources().getColor(nk.b.c(this.f72216e.getTheme(), R.attr.colorCardBackground)));
            cVar.f13134a.setBackground(drawable);
        }
    }

    private boolean x(List<ClientFingTypeCategoryBean> list) {
        for (ClientFingTypeCategoryBean next : list) {
            if (next.c() != null && this.f72215d.equals(next.c().getTypeName())) {
                return false;
            }
        }
        return true;
    }

    public int getItemCount() {
        return this.f72212a.size();
    }

    public int getItemViewType(int i10) {
        ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72212a.get(i10);
        if (clientFingTypeCategoryBean.i()) {
            return 0;
        }
        return clientFingTypeCategoryBean.h() ? 2 : 1;
    }

    public String k() {
        return this.f72215d;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        int i11;
        TextView textView;
        ClientFingTypeCategoryBean clientFingTypeCategoryBean = this.f72212a.get(i10);
        if (a0Var.o() == 0) {
            b bVar = (b) a0Var;
            StaggeredGridLayoutManager.c cVar = new StaggeredGridLayoutManager.c(-1, -2);
            cVar.t(true);
            bVar.f13134a.setLayoutParams(cVar);
            this.f72214c.put(clientFingTypeCategoryBean.f(), clientFingTypeCategoryBean.e());
            if (FingClientTypeGroup.FING_GROUP_MORE.equals(clientFingTypeCategoryBean.f())) {
                bVar.I.f86704d.setVisibility(8);
                TextView textView2 = bVar.I.f86703c;
                Context context = this.f72216e;
                textView2.setTextColor(ContextCompat.getColor(context, nk.b.i(context)));
                if (Boolean.TRUE.equals(clientFingTypeCategoryBean.e())) {
                    textView = bVar.I.f86703c;
                    i11 = R.string.fing_client_show_more;
                } else {
                    textView = bVar.I.f86703c;
                    i11 = R.string.fing_client_show_less;
                }
                textView.setText(i11);
            } else {
                bVar.I.f86704d.setVisibility(0);
                TextView textView3 = bVar.I.f86703c;
                Context context2 = this.f72216e;
                textView3.setTextColor(ContextCompat.getColor(context2, nk.b.q(context2)));
                bVar.I.f86703c.setText(String.format(Locale.getDefault(), "%s(%d)", new Object[]{clientFingTypeCategoryBean.f(), Integer.valueOf(clientFingTypeCategoryBean.b())}));
                bVar.I.f86704d.setImageResource(Boolean.TRUE.equals(clientFingTypeCategoryBean.e()) ? R.drawable.mp_svg_arrow_end : R.drawable.mp_svg_arrow_down);
            }
            bVar.f13134a.setOnClickListener(new w(this, clientFingTypeCategoryBean, i10));
            g.g(bVar.I.f86702b).g().r(new x(this, bVar, clientFingTypeCategoryBean)).h(new y(this, clientFingTypeCategoryBean));
            return;
        }
        int o10 = a0Var.o();
        c cVar2 = (c) a0Var;
        if (o10 == 2) {
            w(cVar2, clientFingTypeCategoryBean.g());
            cVar2.I.f86428d.setText((CharSequence) null);
            cVar2.I.f86427c.setImageDrawable((Drawable) null);
            if (!g.E(this.f72216e)) {
                return;
            }
        } else {
            ClientFingTypeBean c10 = clientFingTypeCategoryBean.c();
            if (c10 != null) {
                w(cVar2, clientFingTypeCategoryBean.g());
                cVar2.f13134a.setTag(c10);
                cVar2.I.f86428d.setText(this.f72217f ? com.tplink.tpm5.util.extensions.b.s(c10.getTypeName()) : com.tplink.tpm5.util.extensions.b.p(com.tplink.tpm5.util.extensions.b.R(c10.getTypeName())));
                cVar2.I.f86427c.setImageResource(com.tplink.tpm5.util.extensions.b.q(c10.getTypeName()));
                if (Objects.equals(this.f72215d, c10.getTypeName())) {
                    cVar2.I.f86429e.setBackgroundResource(R.drawable.shape_fing_type_selected_card);
                    cVar2.I.f86428d.setSelected(true);
                    this.f72219h = cVar2.j();
                } else {
                    cVar2.I.f86429e.setBackground((Drawable) null);
                    cVar2.I.f86428d.setSelected(false);
                }
                cVar2.f13134a.setOnClickListener(new z(this, cVar2));
                g.g(cVar2.I.f86426b).g().r(new a0(cVar2)).f(new b0(this, c10));
                if (!g.E(this.f72216e)) {
                    return;
                }
            } else {
                return;
            }
        }
        cVar2.I.f86426b.setMinHeight(this.f72216e.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_160));
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10, @NonNull List<Object> list) {
        onBindViewHolder(a0Var, i10);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new b(ye.d(LayoutInflater.from(this.f72216e), viewGroup, false)) : new c(xe.d(LayoutInflater.from(this.f72216e), viewGroup, false));
    }

    public void s() {
        d dVar;
        if (this.f72219h == -1) {
            this.f72219h = l(this.f72215d);
        }
        int i10 = this.f72219h;
        if (i10 != -1 && (dVar = this.f72220i) != null) {
            dVar.b(i10);
        }
    }

    public void t(String str) {
        this.f72215d = str;
        this.f72218g = this.f72219h;
        this.f72219h = l(str);
        int i10 = this.f72218g;
        if (i10 != -1) {
            notifyItemChanged(i10);
        }
        int i11 = this.f72219h;
        if (i11 != -1) {
            notifyItemChanged(i11);
        }
        s();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0059, code lost:
        if (r2 != null) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r5, boolean r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x0007
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r4.f72214c
            r0.clear()
        L_0x0007:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r1 = r4.f72213b
            r1.clear()
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r1 = r4.f72213b
            r1.addAll(r5)
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r5 = r4.f72213b
            java.util.Iterator r5 = r5.iterator()
        L_0x001c:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x007b
            java.lang.Object r1 = r5.next()
            com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean r1 = (com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean) r1
            com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean r1 = r1.a()
            boolean r2 = r1.i()
            if (r2 == 0) goto L_0x005e
            if (r6 == 0) goto L_0x004d
            java.lang.String r2 = "More"
            java.lang.String r3 = r1.f()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x004d
            java.util.List r2 = r1.d()
            boolean r2 = r4.x(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x005b
        L_0x004d:
            java.util.Map<java.lang.String, java.lang.Boolean> r2 = r4.f72214c
            java.lang.String r3 = r1.f()
            java.lang.Object r2 = r2.get(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L_0x005e
        L_0x005b:
            r1.m(r2)
        L_0x005e:
            r0.add(r1)
            boolean r2 = r1.i()
            if (r2 == 0) goto L_0x001c
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Boolean r3 = r1.e()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001c
            java.util.List r1 = r1.d()
            r0.addAll(r1)
            goto L_0x001c
        L_0x007b:
            com.tplink.tpm5.component.network.client.adapter.c0$a r5 = new com.tplink.tpm5.component.network.client.adapter.c0$a
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r6 = r4.f72212a
            r5.<init>(r6, r0)
            r6 = 1
            androidx.recyclerview.widget.j$e r5 = androidx.recyclerview.widget.j.c(r5, r6)
            r5.e(r4)
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r5 = r4.f72212a
            r5.clear()
            java.util.List<com.tplink.tpm5.component.network.client.bean.ClientFingTypeCategoryBean> r5 = r4.f72212a
            r5.addAll(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.adapter.c0.u(java.util.List, boolean):void");
    }

    public void v(d dVar) {
        this.f72220i = dVar;
    }
}
