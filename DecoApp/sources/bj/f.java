package bj;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import java.util.List;
import sb.d;

public class f extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceNumberBean> f68493a;

    /* renamed from: b  reason: collision with root package name */
    private Context f68494b;

    /* renamed from: c  reason: collision with root package name */
    private String f68495c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f68496d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f68497e;

    public f(List<DeviceNumberBean> list, String str) {
        this.f68495c = str;
        this.f68493a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(DeviceNumberBean deviceNumberBean, View view) {
        View.OnClickListener onClickListener;
        if (this.f68497e == null) {
            this.f68497e = new sb.c();
        }
        if (!this.f68497e.b(d.b("com/tplink/tpm5/component/more/voip/telephonydevice/adapter/OutgoingCallAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f68496d) != null) {
            onClickListener.onClick(view);
            j(deviceNumberBean.getNumberId());
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        DeviceNumberBean deviceNumberBean = this.f68493a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68493a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getTitle().setText("auto".equals(deviceNumberBean.getNumber()) ? this.f68494b.getString(R.string.advanced_ipv6_address_type_auto) : deviceNumberBean.getNumber());
        cVar.T().getActionRadio().setChecked(deviceNumberBean.getNumberId().equals(this.f68495c));
        cVar.T().setTag(deviceNumberBean);
        cVar.T().setOnClickListener(new e(this, deviceNumberBean));
    }

    public int getItemCount() {
        List<DeviceNumberBean> list = this.f68493a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        this.f68494b = viewGroup.getContext();
        return S;
    }

    public void i(View.OnClickListener onClickListener) {
        this.f68496d = onClickListener;
    }

    public void j(String str) {
        this.f68495c = str;
        notifyDataSetChanged();
    }

    public void k(List<DeviceNumberBean> list) {
        this.f68493a.clear();
        this.f68493a.addAll(list);
        notifyDataSetChanged();
    }
}
