package bj;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import java.util.Collections;
import java.util.List;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<TelephonyDeviceBean> f68482a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnLongClickListener f68483b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f68484c;

    public b(List<TelephonyDeviceBean> list) {
        this.f68482a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        TelephonyDeviceBean telephonyDeviceBean = this.f68482a.get(i10);
        cVar.T().getTitle().setText(telephonyDeviceBean.getName());
        cVar.T().setTag(telephonyDeviceBean.getDectId());
        cVar.T().setOnClickListener(this.f68484c);
        cVar.T().setOnLongClickListener(this.f68483b);
    }

    public int getItemCount() {
        List<TelephonyDeviceBean> list = this.f68482a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f68484c = onClickListener;
    }

    public void j(View.OnLongClickListener onLongClickListener) {
        this.f68483b = onLongClickListener;
    }

    public void k(List<TelephonyDeviceBean> list) {
        this.f68482a.clear();
        if (list != null) {
            this.f68482a.addAll(list);
        }
        Collections.sort(this.f68482a, new a());
        notifyDataSetChanged();
    }
}
