package wg;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f68279a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f68280b;

    /* renamed from: c  reason: collision with root package name */
    private String f68281c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f68282d;

    public b(List<String> list) {
        this.f68279a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, View view) {
        if (this.f68282d == null) {
            this.f68282d = new sb.c();
        }
        if (!this.f68282d.b(d.b("com/tplink/tpm5/component/more/dslsetting/adapter/SettingCheckAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            j(str);
            this.f68280b.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f68279a.get(i10);
        cVar.T().getTitle().setText(str);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        if (this.f68280b != null) {
            cVar.T().setTag(str);
            cVar.T().setOnClickListener(new a(this, str));
        }
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().setActionChecked(str.equals(this.f68281c));
    }

    public int getItemCount() {
        List<String> list = this.f68279a;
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
        return S;
    }

    public void i(List<String> list) {
        this.f68279a = list;
        notifyDataSetChanged();
    }

    public void j(String str) {
        this.f68281c = str;
        notifyDataSetChanged();
    }

    public void k(View.OnClickListener onClickListener) {
        this.f68280b = onClickListener;
    }
}
