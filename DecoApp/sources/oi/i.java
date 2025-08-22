package oi;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.d;

public class i extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f67532a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f67533b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f67534c = "";

    /* renamed from: d  reason: collision with root package name */
    private sb.c f67535d;

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, View view) {
        if (this.f67535d == null) {
            this.f67535d = new sb.c();
        }
        if (!this.f67535d.b(d.b("com/tplink/tpm5/component/more/vlan/adapter/VlanModeSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            View.OnClickListener onClickListener = this.f67533b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this.f67534c = str;
            notifyDataSetChanged();
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f67532a.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().setActionChecked(Objects.equals(str, this.f67534c));
        cVar.T().setTag(str);
        if (i10 == this.f67532a.size() - 1) {
            cVar.T().K(false);
        } else {
            cVar.T().K(true);
        }
        cVar.T().setOnClickListener(new h(this, str));
    }

    public int getItemCount() {
        if (this.f67532a.isEmpty()) {
            return 0;
        }
        return this.f67532a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void i(View.OnClickListener onClickListener) {
        this.f67533b = onClickListener;
    }

    public void j(List<String> list, String str) {
        this.f67532a = new ArrayList(list);
        this.f67534c = str;
    }
}
