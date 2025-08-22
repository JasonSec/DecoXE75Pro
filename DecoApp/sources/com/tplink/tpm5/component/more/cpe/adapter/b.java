package com.tplink.tpm5.component.more.cpe.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.BandSearchResult;
import java.util.List;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f61957a = true;

    /* renamed from: b  reason: collision with root package name */
    private Context f61958b;

    /* renamed from: c  reason: collision with root package name */
    private String f61959c;

    /* renamed from: d  reason: collision with root package name */
    private List<BandSearchResult.SearchedBean> f61960d;

    /* renamed from: e  reason: collision with root package name */
    private List<String> f61961e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f61962f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f61963g;

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f61963g == null) {
            this.f61963g = new sb.c();
        }
        if (!this.f61963g.b(d.b("com/tplink/tpm5/component/more/cpe/adapter/BandSearchAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f61962f) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        cVar.T().getActionCheckbox().setClickable(false);
        if (this.f61957a) {
            cVar.T().K(i10 != this.f61960d.size() - 1);
            cVar.T().setActionMode(2);
            String band = this.f61960d.get(i10).getBand();
            if (this.f61960d.get(i10).isBelongToIsp()) {
                cVar.T().getTitle().setText(this.f61958b.getString(R.string.advanced_internet_band_search_name, new Object[]{band, this.f61959c}));
            } else {
                cVar.T().getTitle().setText(band);
            }
            cVar.T().getActionCheckbox().setChecked(this.f61961e.contains(band));
            cVar.f13134a.setEnabled(true);
            cVar.f13134a.setTag(band);
            cVar.f13134a.setOnClickListener(new a(this));
            return;
        }
        cVar.T().K(i10 != this.f61961e.size() - 1);
        cVar.T().setActionMode(0);
        cVar.T().getTitle().setText(this.f61961e.get(i10));
        cVar.T().getActionCheckbox().setChecked(true);
        cVar.f13134a.setEnabled(false);
    }

    public int getItemCount() {
        if (this.f61957a) {
            List<BandSearchResult.SearchedBean> list = this.f61960d;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
        List<String> list2 = this.f61961e;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        this.f61958b = viewGroup.getContext();
        return S;
    }

    public void i(String str, List<BandSearchResult.SearchedBean> list, List<String> list2) {
        this.f61957a = true;
        this.f61959c = str;
        this.f61960d = list;
        this.f61961e = list2;
        notifyDataSetChanged();
    }

    public void j(List<String> list) {
        this.f61957a = false;
        this.f61961e = list;
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f61962f = onClickListener;
    }

    public void l(List<String> list) {
        this.f61961e = list;
        notifyDataSetChanged();
    }
}
