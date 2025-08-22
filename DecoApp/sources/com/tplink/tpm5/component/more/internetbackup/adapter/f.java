package com.tplink.tpm5.component.more.internetbackup.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotScanInfoBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import gk.qf;
import java.util.List;
import java.util.Objects;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f63181a;

    /* renamed from: b  reason: collision with root package name */
    private List<HotspotScanInfoBean> f63182b;

    /* renamed from: c  reason: collision with root package name */
    private HotspotScanInfoBean f63183c;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final qf I;

        public a(@NonNull qf qfVar) {
            super(qfVar.getRoot());
            this.I = qfVar;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(a aVar, HotspotScanInfoBean hotspotScanInfoBean) {
        Context context = aVar.f13134a.getContext();
        return g.s(hotspotScanInfoBean.getSsid(), context.getString(hotspotScanInfoBean.isEncrypted() ? R.string.ada_backup_nearby_hotspots_secure : R.string.ada_backup_nearby_hotspots_unsecure), context.getString(R.string.ada_backup_nearby_hotspots_signal, new Object[]{Integer.valueOf(hotspotScanInfoBean.getSignalLevel())}));
    }

    public HotspotScanInfoBean f() {
        return this.f63183c;
    }

    public boolean g() {
        List<HotspotScanInfoBean> list = this.f63182b;
        if (!(list == null || this.f63183c == null)) {
            for (HotspotScanInfoBean ssid : list) {
                if (ssid.getSsid().equals(this.f63183c.getSsid())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getItemCount() {
        List<HotspotScanInfoBean> list = this.f63182b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11 = 0;
        ExtensionsKt.U(aVar, i10, getItemCount(), 0);
        HotspotScanInfoBean hotspotScanInfoBean = this.f63182b.get(i10);
        boolean z10 = true;
        aVar.I.f84737b.setVisibility(i10 + 1 < getItemCount() ? 0 : 8);
        aVar.I.f84741f.setText(hotspotScanInfoBean.getSsid());
        TPRadioButton tPRadioButton = aVar.I.f84739d;
        if (this.f63183c == null || !hotspotScanInfoBean.getSsid().equals(this.f63183c.getSsid())) {
            z10 = false;
        }
        tPRadioButton.setChecked(z10);
        ImageView imageView = aVar.I.f84738c;
        if (!hotspotScanInfoBean.isEncrypted()) {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        aVar.I.f84740e.setImageResource(b.E(hotspotScanInfoBean.getSignalLevel()));
        aVar.I.getRoot().setTag(hotspotScanInfoBean);
        aVar.I.getRoot().setOnClickListener(this.f63181a);
        d g10 = g.g(aVar.I.getRoot());
        TPRadioButton tPRadioButton2 = aVar.I.f84739d;
        Objects.requireNonNull(tPRadioButton2);
        g10.f(new d(tPRadioButton2)).r(new e(aVar, hotspotScanInfoBean)).g();
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        qf d10 = qf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.f84739d.setClickable(false);
        return new a(d10);
    }

    public void k(List<HotspotScanInfoBean> list) {
        this.f63182b = list;
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f63181a = onClickListener;
    }

    public void m(HotspotScanInfoBean hotspotScanInfoBean) {
        this.f63183c = hotspotScanInfoBean;
        notifyDataSetChanged();
    }
}
