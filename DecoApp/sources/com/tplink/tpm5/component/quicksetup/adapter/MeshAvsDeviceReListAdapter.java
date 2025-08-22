package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.component.more.avs.bean.AvsDeviceReItem;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.network.device.view.x4;
import gk.le;
import gk.ne;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import sb.d;

public class MeshAvsDeviceReListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f76308a;

    /* renamed from: b  reason: collision with root package name */
    private final List<AvsDeviceReItem> f76309b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f76310c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private a f76311d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f76312e;

    private @interface ItemViewType {
        public static final int DEVICE = 1;
        public static final int EMPTY = 0;
    }

    public interface a {
        void u(View view, boolean z10);
    }

    static class b extends RecyclerView.a0 {
        ne I;

        public b(ne neVar) {
            super(neVar.getRoot());
            this.I = neVar;
        }
    }

    static class c extends RecyclerView.a0 {
        c(@NonNull le leVar) {
            super(leVar.getRoot());
        }
    }

    public MeshAvsDeviceReListAdapter(Context context, List<AvsDeviceReItem> list) {
        this.f76308a = context;
        j(list);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g(AvsDeviceReItem avsDeviceReItem, AvsDeviceReItem avsDeviceReItem2) {
        String displayNickName = avsDeviceReItem.getDisplayNickName();
        String displayNickName2 = avsDeviceReItem2.getDisplayNickName();
        if (displayNickName == null && displayNickName2 == null) {
            return 0;
        }
        if (displayNickName == null) {
            return 1;
        }
        if (displayNickName2 == null) {
            return -1;
        }
        return displayNickName.compareToIgnoreCase(displayNickName2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(b bVar, String str, View view) {
        if (this.f76312e == null) {
            this.f76312e = new sb.c();
        }
        if (!this.f76312e.b(d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshAvsDeviceReListAdapter", "lambda$updateDeviceNotLoggedView$1", new Object[]{view})) && this.f76311d != null) {
            bVar.I.f83906b.setInProgress(true);
            this.f76311d.u(view, true);
            this.f76310c.add(str);
        }
    }

    private void l(b bVar) {
        bVar.I.f83906b.setVisibility(8);
    }

    private void m(b bVar, String str) {
        bVar.I.f83906b.setVisibility(0);
        bVar.I.f83906b.setInProgress(false);
        bVar.I.f83906b.setTag(str);
        bVar.I.f83906b.setOnClickListener(new o(this, bVar, str));
    }

    public int getItemCount() {
        return Math.max(1, this.f76309b.size());
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return this.f76309b.isEmpty() ^ true ? 1 : 0;
    }

    public void i(a aVar) {
        this.f76311d = aVar;
    }

    public void j(List<AvsDeviceReItem> list) {
        this.f76309b.clear();
        for (AvsDeviceReItem next : list) {
            this.f76309b.add(next);
            if (this.f76310c.contains(next.getDeviceId()) && ProductInfoBean.AvsStatus.LOGGED.equals(next.getStatus())) {
                this.f76310c.remove(next.getDeviceId());
            }
        }
        Collections.sort(this.f76309b, new p());
        notifyDataSetChanged();
    }

    public void k(Set<String> set) {
        this.f76310c.clear();
        this.f76310c.addAll(set);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 1) {
            b bVar = (b) a0Var;
            AvsDeviceReItem avsDeviceReItem = this.f76309b.get(i10);
            bVar.I.f83907c.setStartIcon(x4.f(avsDeviceReItem.getDeviceModel(), avsDeviceReItem.getDeviceColor()));
            bVar.I.f83907c.getLabel().setVisibility(8);
            bVar.I.f83907c.getTitle().setText(avsDeviceReItem.getDisplayNickName());
            bVar.I.f83907c.setContentText(avsDeviceReItem.getMac());
            String status = avsDeviceReItem.getStatus();
            if (status == null) {
                return;
            }
            if (ProductInfoBean.AvsStatus.LOGGED.equals(status)) {
                l(bVar);
            } else if (!ProductInfoBean.AvsStatus.NOT_LOGIN.equals(status) || this.f76310c.contains(avsDeviceReItem.getDeviceId())) {
                if (!ProductInfoBean.AvsStatus.ENABLING.equals(status) && !this.f76310c.contains(avsDeviceReItem.getDeviceId())) {
                    bVar.I.f83906b.setVisibility(0);
                }
                bVar.I.f83906b.setInProgress(true);
            } else {
                m(bVar, avsDeviceReItem.getDeviceId());
            }
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new c(le.d(LayoutInflater.from(this.f76308a), viewGroup, false)) : new b(ne.d(LayoutInflater.from(this.f76308a), viewGroup, false));
    }
}
