package tg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;

public class d extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f68085a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f68086b;

    /* renamed from: c  reason: collision with root package name */
    private a f68087c;

    /* renamed from: d  reason: collision with root package name */
    private String f68088d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f68089e;

    public interface a {
        void a(View view);
    }

    public d(Context context, List<String> list) {
        this.f68085a = context;
        this.f68086b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str, View view) {
        if (this.f68089e == null) {
            this.f68089e = new sb.c();
        }
        if (!this.f68089e.b(sb.d.b("com/tplink/tpm5/component/more/datasetting/adapter/SettingCheckAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            j(str);
            this.f68087c.a(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f68086b.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        String str = this.f68086b.get(i10);
        cVar.T().getTitle().setText(str);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getActionRadio().setChecked(str.equals(this.f68088d));
        if (this.f68087c != null) {
            cVar.T().setTag(str);
            cVar.T().setOnClickListener(new c(this, str));
        }
    }

    public int getItemCount() {
        List<String> list = this.f68086b;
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
        this.f68086b = list;
        notifyDataSetChanged();
    }

    public void j(String str) {
        this.f68088d = str;
        notifyDataSetChanged();
    }

    public void k(a aVar) {
        this.f68087c = aVar;
    }
}
