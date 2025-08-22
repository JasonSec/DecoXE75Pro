package com.tplink.apps.feature.report.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.data.report.model.FlowBean;
import com.tplink.apps.data.report.model.SpentTimeBean;
import com.tplink.apps.design.resource.FlowUnitUtils;
import com.tplink.apps.feature.report.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import m8.i;

public class f extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SpentTimeBean> f38777a;

    /* renamed from: b  reason: collision with root package name */
    private final List<FlowBean> f38778b;

    /* renamed from: c  reason: collision with root package name */
    private final a.e f38779c;

    /* renamed from: d  reason: collision with root package name */
    private Context f38780d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f38781e;

    /* renamed from: f  reason: collision with root package name */
    private a f38782f;

    public interface a {
        Bitmap a(String str);
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final i I;

        public b(@NonNull i iVar) {
            super(iVar.getRoot());
            this.I = iVar;
        }
    }

    public f(boolean z10, List list, a.e eVar) {
        ArrayList arrayList = new ArrayList();
        this.f38777a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f38778b = arrayList2;
        this.f38781e = z10;
        this.f38779c = eVar;
        if (z10) {
            arrayList.addAll(list);
        } else {
            arrayList2.addAll(list);
        }
    }

    private void k(i iVar, Context context, String str) {
        if (g.E(context)) {
            iVar.f48722d.setProgressText("");
            iVar.f48723e.setVisibility(0);
            iVar.f48723e.setText(str);
            return;
        }
        iVar.f48722d.setProgressText(str);
        iVar.f48723e.setVisibility(8);
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        String str;
        String str2;
        String str3;
        Bitmap bitmap = null;
        if (this.f38781e) {
            int spendTime = this.f38777a.get(0).getSpendTime() == 0 ? 1 : this.f38777a.get(0).getSpendTime();
            SpentTimeBean spentTimeBean = this.f38777a.get(i10);
            bVar.I.f48722d.setProgressStartColor(this.f38779c.b(this.f38780d, c.C0338c.color_report_barchart_progress_start));
            bVar.I.f48722d.setProgressEndColor(this.f38779c.b(this.f38780d, c.C0338c.color_report_barchart_progress_end));
            a aVar = this.f38782f;
            if (aVar != null) {
                bitmap = aVar.a(spentTimeBean.getProfileId());
            }
            if (bitmap != null) {
                bVar.I.f48721c.setImageBitmap(bitmap);
            }
            bVar.I.f48720b.setText(spentTimeBean.getProfileName());
            String q10 = b7.b.q(this.f38780d, spentTimeBean.getSpendTime());
            bVar.I.f48722d.setMax((float) spendTime);
            k(bVar.I, this.f38780d, q10);
            bVar.I.f48722d.setProgress((float) spentTimeBean.getSpendTime());
            str = this.f38780d.getString(c.h.mp_report_ranked_number, new Object[]{Integer.valueOf(i10 + 1)});
            str3 = spentTimeBean.getProfileName();
            str2 = b7.b.p(this.f38780d, spentTimeBean.getSpendTime());
        } else {
            int flow = this.f38778b.get(0).getFlow() == 0 ? 1 : this.f38778b.get(0).getFlow();
            FlowBean flowBean = this.f38778b.get(i10);
            bVar.I.f48722d.setProgressStartColor(ContextCompat.getColor(this.f38780d, c.C0338c.color_report_orange));
            bVar.I.f48722d.setProgressEndColor(ContextCompat.getColor(this.f38780d, c.C0338c.color_report_yellow));
            a aVar2 = this.f38782f;
            if (aVar2 != null) {
                bitmap = aVar2.a(flowBean.getProfileId());
            }
            if (bitmap != null) {
                bVar.I.f48721c.setImageBitmap(bitmap);
            }
            bVar.I.f48720b.setText(flowBean.getProfileName());
            String string = this.f38780d.getString(FlowUnitUtils.f((double) flowBean.getFlow()), new Object[]{FlowUnitUtils.q((double) flowBean.getFlow())});
            bVar.I.f48722d.setMax((float) flow);
            k(bVar.I, this.f38780d, string);
            bVar.I.f48722d.setProgress((float) flowBean.getFlow());
            str = this.f38780d.getString(c.h.mp_report_ranked_number, new Object[]{Integer.valueOf(i10 + 1)});
            str3 = flowBean.getProfileName();
            str2 = this.f38780d.getString(FlowUnitUtils.a((double) flowBean.getFlow()), new Object[]{FlowUnitUtils.q((double) flowBean.getFlow())});
        }
        g.g(bVar.I.getRoot()).r(new e(str, str3, str2));
    }

    public int getItemCount() {
        return Math.min((this.f38781e ? this.f38777a : this.f38778b).size(), 5);
    }

    @NonNull
    /* renamed from: h */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f38780d = viewGroup.getContext();
        return new b(i.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void i(List list, boolean z10) {
        List list2;
        if (z10) {
            this.f38777a.clear();
            list2 = this.f38777a;
        } else {
            this.f38778b.clear();
            list2 = this.f38778b;
        }
        list2.addAll(list);
        this.f38781e = z10;
        notifyDataSetChanged();
    }

    public void j(a aVar) {
        this.f38782f = aVar;
    }
}
