package ug;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f68138a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68139b;

    /* renamed from: c  reason: collision with root package name */
    private String f68140c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f68141d;

    public b(List<String> list) {
        this.f68138a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(c cVar, View view) {
        if (this.f68141d == null) {
            this.f68141d = new sb.c();
        }
        if (!this.f68141d.b(d.b("com/tplink/tpm5/component/more/ddns/adapter/DDNSSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            cVar.T().getActionRadio().toggle();
            this.f68140c = (String) cVar.f13134a.getTag();
            View.OnClickListener onClickListener = this.f68139b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f68138a.get(i10);
        cVar.T().setActionMode(1);
        cVar.T().getTitle().setText(str);
        cVar.f13134a.setOnClickListener((View.OnClickListener) null);
        cVar.T().setActionChecked(str.equals(this.f68140c));
        cVar.f13134a.setTag(str);
        cVar.T().getActionRadio().setClickable(false);
        cVar.f13134a.setOnClickListener(new a(this, cVar));
        if (i10 == getItemCount() - 1) {
            cVar.T().K(false);
        }
    }

    public int getItemCount() {
        List<String> list = this.f68138a;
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
        this.f68139b = onClickListener;
    }

    public void j(String str) {
        this.f68140c = str;
        notifyDataSetChanged();
    }
}
