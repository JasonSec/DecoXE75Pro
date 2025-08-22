package kh;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f67187a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f67188b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f67189c = "";

    /* renamed from: d  reason: collision with root package name */
    private sb.c f67190d;

    private void f() {
        boolean z10;
        if (!this.f67187a.isEmpty()) {
            Iterator<String> it2 = this.f67187a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                if (Objects.equals(this.f67189c, it2.next())) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                this.f67189c = this.f67187a.get(0);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(String str, View view) {
        if (this.f67190d == null) {
            this.f67190d = new sb.c();
        }
        if (!this.f67190d.b(d.b("com/tplink/tpm5/component/more/iptv/adapter/IPTVModeSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            View.OnClickListener onClickListener = this.f67188b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this.f67189c = str;
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        if (this.f67187a.isEmpty()) {
            return 0;
        }
        return this.f67187a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f67187a.get(i10);
        cVar.T().getTitle().setText(str);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f67187a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setActionChecked(Objects.equals(str, this.f67189c));
        cVar.T().setTag(str);
        cVar.T().setOnClickListener(new a(this, str));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void j(View.OnClickListener onClickListener) {
        this.f67188b = onClickListener;
    }

    public void k(List<String> list, String str) {
        this.f67187a = new ArrayList(list);
        this.f67189c = str;
        f();
    }
}
