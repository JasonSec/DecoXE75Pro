package com.tplink.tpm5.component.more.voip.sipinfo.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.FxsBean;
import gk.eh;
import java.util.List;

public class a extends RecyclerView.Adapter<C0507a> {

    /* renamed from: a  reason: collision with root package name */
    private List<FxsBean> f68913a;

    /* renamed from: com.tplink.tpm5.component.more.voip.sipinfo.adapter.a$a  reason: collision with other inner class name */
    public static class C0507a extends RecyclerView.a0 {
        final eh I;

        public C0507a(eh ehVar) {
            super(ehVar.getRoot());
            this.I = ehVar;
        }
    }

    public a(List<FxsBean> list) {
        this.f68913a = list;
    }

    private int h(String str) {
        return "idle".equals(str) ? R.string.call_status_idle : R.string.call_status_calling;
    }

    private int i(String str) {
        str.hashCode();
        return !str.equals("on") ? !str.equals("off") ? R.string.fxs_status_ring : R.string.fxs_status_off : R.string.fxs_status_on;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull C0507a aVar, int i10) {
        FxsBean fxsBean = this.f68913a.get(i10);
        aVar.I.f81665d.getTitle().setText(fxsBean.getName());
        aVar.I.f81663b.setContentText(h(fxsBean.getCallStatus()));
        aVar.I.f81664c.setContentText(i(fxsBean.getFxsStatus()));
    }

    @NonNull
    /* renamed from: f */
    public C0507a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0507a(eh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(List<FxsBean> list) {
        if (list != null) {
            this.f68913a.clear();
            this.f68913a.addAll(list);
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        List<FxsBean> list = this.f68913a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
