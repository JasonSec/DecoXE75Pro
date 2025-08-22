package bj;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import java.util.Iterator;
import java.util.List;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f68488a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceNumberBean> f68489b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f68490c;

    public d(List<DeviceNumberBean> list, List<String> list2) {
        this.f68488a = list2;
        this.f68489b = list;
    }

    private void f(DeviceNumberBean deviceNumberBean) {
        if (!this.f68488a.contains(deviceNumberBean.getNumberId())) {
            this.f68488a.add(deviceNumberBean.getNumberId());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(c cVar, DeviceNumberBean deviceNumberBean, View view) {
        if (this.f68490c == null) {
            this.f68490c = new sb.c();
        }
        if (!this.f68490c.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonydevice/adapter/IncomingCallAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            boolean isChecked = cVar.T().getActionCheckbox().isChecked();
            TPCheckbox actionCheckbox = cVar.T().getActionCheckbox();
            if (isChecked) {
                actionCheckbox.setChecked(false);
                k(deviceNumberBean.getNumberId());
                return;
            }
            actionCheckbox.setChecked(true);
            f(deviceNumberBean);
        }
    }

    private void k(String str) {
        Iterator<String> it2 = this.f68488a.iterator();
        while (it2.hasNext()) {
            if (str.equals(it2.next())) {
                it2.remove();
            }
        }
    }

    public List<String> g() {
        return this.f68488a;
    }

    public int getItemCount() {
        List<DeviceNumberBean> list = this.f68489b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        DeviceNumberBean deviceNumberBean = this.f68489b.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68489b.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getActionCheckbox().setClickable(false);
        cVar.T().getTitle().setText(deviceNumberBean.getNumber());
        cVar.T().getActionCheckbox().setChecked(this.f68488a.contains(deviceNumberBean.getNumberId()));
        cVar.T().setTag(deviceNumberBean);
        cVar.T().setOnClickListener(new c(this, cVar, deviceNumberBean));
    }

    @NonNull
    /* renamed from: j */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(2);
        return S;
    }

    public void l(List<DeviceNumberBean> list) {
        this.f68489b.clear();
        this.f68489b.addAll(list);
        notifyDataSetChanged();
    }
}
