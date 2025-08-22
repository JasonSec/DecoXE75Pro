package com.tplink.apps.feature.report.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.tplink.apps.data.report.model.DpiReportAppInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.design.widget.NumberProgressView;
import com.tplink.apps.feature.report.c;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import m8.g;
import m8.m;
import pb.b;

public class h extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DpiReportAppInfo> f38786a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private boolean f38787b;

    /* renamed from: c  reason: collision with root package name */
    private Map<Integer, String> f38788c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private Map<Integer, Map<String, String>> f38789d = new HashMap();

    public static class a extends RecyclerView.a0 {
        g I;

        a(@NonNull View view) {
            super(view);
            this.I = g.a(view);
        }
    }

    public static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final m I;

        public b(@NonNull View view) {
            super(view);
            this.I = m.a(view);
        }
    }

    private String f(Integer num, String str) {
        Map map;
        Map<Integer, Map<String, String>> map2 = this.f38789d;
        if (map2 == null || (map = map2.get(num)) == null) {
            return str;
        }
        String locale = Locale.getDefault().toString();
        if (locale.length() >= 5) {
            locale = locale.substring(0, 5);
        }
        String str2 = (String) map.get(locale);
        return str2 == null ? str : str2;
    }

    private int g() {
        Iterator it2 = new ArrayList(this.f38786a).iterator();
        int i10 = 1;
        int i11 = 1;
        while (it2.hasNext()) {
            DpiReportAppInfo dpiReportAppInfo = (DpiReportAppInfo) it2.next();
            if (dpiReportAppInfo.getElapsedTime() > i10) {
                i10 = dpiReportAppInfo.getElapsedTime();
            }
            if (dpiReportAppInfo.getTraffic() > i11) {
                i11 = dpiReportAppInfo.getTraffic();
            }
        }
        return this.f38787b ? i10 : i11;
    }

    private void i(b bVar, int i10) {
        Context context = bVar.f13134a.getContext();
        String str = this.f38788c.get(Integer.valueOf(i10));
        int i11 = c.g.ic_app_sample;
        if (i10 == 0) {
            bVar.I.f48740f.setText(com.tplink.apps.feature.report.widget.a.d(0));
            ((k) ((k) com.bumptech.glide.c.E(context).p(Integer.valueOf(c.d.svg_category_generic)).B0(i11)).z(i11)).u1(bVar.I.f48737c);
            return;
        }
        k(context, bVar.I.f48737c, i11, str);
    }

    private void j(m mVar, Context context, String str) {
        if (com.tplink.design.util.accessibility.g.E(context)) {
            mVar.f48739e.setProgressText("");
            mVar.f48741g.setVisibility(0);
            mVar.f48741g.setText(str);
            return;
        }
        mVar.f48739e.setProgressText(str);
        mVar.f48741g.setVisibility(8);
    }

    private void k(Context context, ImageView imageView, int i10, String str) {
        ((k) ((k) com.bumptech.glide.c.E(context).r(str).B0(i10)).z(i10)).a(com.bumptech.glide.request.h.Y0(new h0(context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)))).u1(imageView);
    }

    private void l(Context context, ImageView imageView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) imageView.getLayoutParams();
        bVar.width = com.tplink.libtputility.platform.a.b(context, 32.0f);
        bVar.height = com.tplink.libtputility.platform.a.b(context, 32.0f);
        imageView.setLayoutParams(bVar);
    }

    public int getItemCount() {
        if (this.f38786a.isEmpty()) {
            return 1;
        }
        return Math.min(this.f38786a.size(), 5);
    }

    public int getItemViewType(int i10) {
        return this.f38786a.isEmpty() ? 0 : 1;
    }

    public void m(List<DpiReportAppInfo> list, Map<Integer, String> map, Map<Integer, Map<String, String>> map2, boolean z10) {
        this.f38787b = z10;
        this.f38788c = map;
        this.f38789d = map2;
        this.f38786a.clear();
        this.f38786a.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        String str;
        TextView textView;
        if (a0Var.o() != 0) {
            b bVar = (b) a0Var;
            Context context = bVar.f13134a.getContext();
            l(context, bVar.I.f48737c);
            DpiReportAppInfo dpiReportAppInfo = this.f38786a.get(i10);
            bVar.I.f48736b.setVisibility(i10 != getItemCount() - 1 ? 0 : 4);
            int i11 = i10 + 1;
            bVar.I.f48738d.setText(String.valueOf(i11));
            if (this.f38789d.get(Integer.valueOf(dpiReportAppInfo.getAppId())) != null) {
                textView = bVar.I.f48740f;
                str = f(Integer.valueOf(dpiReportAppInfo.getAppId()), dpiReportAppInfo.getAppName());
            } else {
                textView = bVar.I.f48740f;
                str = dpiReportAppInfo.getAppName();
            }
            textView.setText(str);
            bVar.I.f48739e.setProgressHeight(com.tplink.libtputility.platform.a.b(context, 8.0f));
            bVar.I.f48739e.setCornerRadius((float) com.tplink.libtputility.platform.a.b(context, 2.0f));
            NumberProgressView numberProgressView = bVar.I.f48739e;
            int i12 = c.C0338c.home_care_report_app_progress_bg;
            numberProgressView.setProgressStartColor(ContextCompat.getColor(context, i12));
            bVar.I.f48739e.setProgressEndColor(ContextCompat.getColor(context, i12));
            bVar.I.f48739e.setProgressTextColor(ContextCompat.getColor(context, b.e.tpds_color_text_color_secondary));
            bVar.I.f48739e.setMax((float) g());
            bVar.I.f48739e.setProgress((float) (this.f38787b ? dpiReportAppInfo.getElapsedTime() : dpiReportAppInfo.getTraffic()));
            j(bVar.I, context, this.f38787b ? b7.b.q(context, dpiReportAppInfo.getElapsedTime()) : context.getString(FlowUnitUtils.f((double) dpiReportAppInfo.getTraffic()), new Object[]{FlowUnitUtils.q((double) dpiReportAppInfo.getTraffic())}));
            i(bVar, dpiReportAppInfo.getAppId());
            com.tplink.design.util.accessibility.g.g(bVar.I.getRoot()).r(new g(context.getString(c.h.mp_report_ranked_number, new Object[]{Integer.valueOf(i11)}), bVar.I.f48740f.getText().toString().replace(l.f58374u, context.getString(c.h.mp_report_and)), this.f38787b ? b7.b.p(context, dpiReportAppInfo.getElapsedTime()) : context.getString(FlowUnitUtils.a((double) dpiReportAppInfo.getTraffic()), new Object[]{FlowUnitUtils.q((double) dpiReportAppInfo.getTraffic())})));
            return;
        }
        ((a) a0Var).I.f48710b.setBlankImage(c.j.mp_ill_list_empty_small);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_family_care_empty_view, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.item_report_used_app, viewGroup, false));
    }
}
