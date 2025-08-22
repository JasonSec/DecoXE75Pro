package bj;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import java.util.Collections;
import java.util.List;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<TelephonyDeviceBean> f68498a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68499b;

    public h(List<TelephonyDeviceBean> list) {
        this.f68498a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        TelephonyDeviceBean telephonyDeviceBean = this.f68498a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68498a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(telephonyDeviceBean.getName());
        cVar.T().setTag(telephonyDeviceBean.getPhoneId());
        cVar.T().setOnClickListener(this.f68499b);
    }

    public int getItemCount() {
        List<TelephonyDeviceBean> list = this.f68498a;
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
        this.f68499b = onClickListener;
    }

    public void j(List<TelephonyDeviceBean> list) {
        this.f68498a.clear();
        this.f68498a.addAll(list);
        Collections.sort(this.f68498a, new g());
        notifyDataSetChanged();
    }
}
