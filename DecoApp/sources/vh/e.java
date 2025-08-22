package vh;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import java.util.List;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<com.tplink.design.list.e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<PortForwardingBean> f68231a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68232b = null;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f68233c = null;

    /* renamed from: d  reason: collision with root package name */
    private c f68234d;

    public e(List<PortForwardingBean> list) {
        this.f68231a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        View.OnClickListener onClickListener;
        if (this.f68234d == null) {
            this.f68234d = new c();
        }
        if (!this.f68234d.b(d.b("com/tplink/tpm5/component/more/portforwarding/adapter/PortForwardingAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f68232b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f68234d == null) {
            this.f68234d = new c();
        }
        if (!this.f68234d.b(d.b("com/tplink/tpm5/component/more/portforwarding/adapter/PortForwardingAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f68232b) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean j(View view) {
        View.OnLongClickListener onLongClickListener = this.f68233c;
        if (onLongClickListener == null) {
            return false;
        }
        onLongClickListener.onLongClick(view);
        return false;
    }

    public int getItemCount() {
        List<PortForwardingBean> list = this.f68231a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull com.tplink.design.list.e eVar, int i10) {
        eVar.T().K(i10 != this.f68231a.size() - 1);
        PortForwardingBean portForwardingBean = this.f68231a.get(i10);
        eVar.T().getTitle().setText(portForwardingBean.getServiceName());
        eVar.T().setContentText(String.format("%s:%s", new Object[]{portForwardingBean.getInternalIp(), portForwardingBean.getExternalPort()}));
        eVar.T().setTag(portForwardingBean);
        eVar.T().setOnClickListener(new b(this));
        eVar.T().setTag(portForwardingBean);
        eVar.T().setOnClickListener(new c(this));
        eVar.T().setOnLongClickListener(new d(this));
    }

    @NonNull
    /* renamed from: l */
    public com.tplink.design.list.e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.e.S(viewGroup);
    }

    public void m(View.OnClickListener onClickListener) {
        this.f68232b = onClickListener;
    }

    public void n(View.OnLongClickListener onLongClickListener) {
        this.f68233c = onLongClickListener;
    }
}
