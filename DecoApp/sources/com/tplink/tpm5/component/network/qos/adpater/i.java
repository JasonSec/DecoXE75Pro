package com.tplink.tpm5.component.network.qos.adpater;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import gk.pg;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class i extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f74303a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f74304b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f74305c = null;

    /* renamed from: d  reason: collision with root package name */
    private c f74306d;

    static class a extends RecyclerView.a0 {
        pg I;

        public a(pg pgVar) {
            super(pgVar.getRoot());
            this.I = pgVar;
        }
    }

    public i() {
        ArrayList arrayList = new ArrayList();
        this.f74303a = arrayList;
        arrayList.add("network");
        arrayList.add("client");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(String str, a aVar, View view) {
        if (this.f74306d == null) {
            this.f74306d = new c();
        }
        if (!this.f74306d.b(d.b("com/tplink/tpm5/component/network/qos/adpater/QosAviraModeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            view.setTag(str);
            if (this.f74304b.contains(str)) {
                this.f74304b.remove(str);
                aVar.I.getRoot().setSelected(false);
            } else {
                aVar.I.getRoot().setSelected(true);
                this.f74304b.add(str);
            }
            View.OnClickListener onClickListener = this.f74305c;
            if (onClickListener != null) {
                onClickListener.onClick(aVar.f13134a);
            }
        }
    }

    public List<String> f() {
        return this.f74304b;
    }

    public int getItemCount() {
        return this.f74303a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int i11;
        ImageView imageView;
        String str = this.f74303a.get(i10);
        if ("network".equals(str)) {
            aVar.I.f84449d.setText(R.string.qos_avira_mode_network_title);
            aVar.I.f84447b.setText(R.string.qos_avira_mode_network_tip);
            imageView = aVar.I.f84448c;
            i11 = R.drawable.svg_qos_network_acceleration;
        } else {
            aVar.I.f84449d.setText(R.string.qos_client_acceleration_subtitle);
            aVar.I.f84447b.setText(R.string.qos_client_acceleration_content);
            imageView = aVar.I.f84448c;
            i11 = R.drawable.svg_qos_client_acceleration;
        }
        imageView.setImageResource(i11);
        aVar.I.getRoot().setSelected(this.f74304b.contains(str));
        aVar.f13134a.setOnClickListener(new h(this, str, aVar));
        if (i10 != getItemCount() - 1) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar.f13134a.getLayoutParams();
            int dimensionPixelOffset = aVar.f13134a.getContext().getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
            marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, dimensionPixelOffset);
            aVar.f13134a.setLayoutParams(marginLayoutParams);
        }
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(pg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void j(View.OnClickListener onClickListener) {
        this.f74305c = onClickListener;
    }
}
