package vg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gm.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class k extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f68215a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f68216b;

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f68217c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f68218d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f68219e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f68220f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f68221g = false;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f68222h;

    /* renamed from: i  reason: collision with root package name */
    private n f68223i;

    /* renamed from: j  reason: collision with root package name */
    private View.OnClickListener f68224j;

    /* renamed from: k  reason: collision with root package name */
    private c f68225k;

    public k(boolean z10, boolean z11) {
        this.f68215a = z10;
        this.f68216b = z11;
        this.f68217c = new ArrayList();
        this.f68218d = new ArrayList();
        this.f68219e = new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 D(e eVar, Context context, int i10) {
        q(eVar, context, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 E(e eVar, Context context, int i10) {
        r(eVar, context, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 F(e eVar, Context context, int i10) {
        r(eVar, context, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 G(e eVar, Context context, int i10) {
        q(eVar, context, i10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean H(e eVar, View view, MotionEvent motionEvent) {
        if (!this.f68220f) {
            return true;
        }
        if (motionEvent.getAction() != 0) {
            return false;
        }
        this.f68223i.F(eVar);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(String str, View view) {
        if (this.f68225k == null) {
            this.f68225k = new c();
        }
        if (!this.f68225k.b(d.b("com/tplink/tpm5/component/more/doh/adapter/DnsServerAdapter", "lambda$handleStartIconView$0", new Object[]{view}))) {
            Q(view, str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(String str, View view) {
        if (this.f68225k == null) {
            this.f68225k = new c();
        }
        if (!this.f68225k.b(d.b("com/tplink/tpm5/component/more/doh/adapter/DnsServerAdapter", "lambda$handleStartIconView$1", new Object[]{view}))) {
            Q(view, str);
        }
    }

    private void Q(View view, String str) {
        if (this.f68220f) {
            int indexOf = this.f68217c.indexOf(str);
            this.f68217c.remove(indexOf);
            notifyItemRemoved(indexOf);
            notifyDataSetChanged();
            View.OnClickListener onClickListener = this.f68224j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void o(@NonNull e eVar, int i10, View view) {
        com.tplink.design.util.accessibility.d q10;
        String string;
        a iVar;
        Context context = eVar.T().getContext();
        g.g(view).p();
        if (t().size() != 1) {
            if (i10 == 0) {
                q10 = g.g(view);
                string = context.getString(R.string.ada_doh_move_down);
                iVar = new f(this, eVar, context, i10);
            } else {
                int size = t().size() - 1;
                com.tplink.design.util.accessibility.d g10 = g.g(view);
                if (i10 == size) {
                    g10.q(R.string.ada_doh_move_up, context.getString(R.string.ada_doh_move_up), new g(this, eVar, context, i10));
                    return;
                }
                q10 = g10.q(R.string.ada_doh_move_up, context.getString(R.string.ada_doh_move_up), new h(this, eVar, context, i10));
                string = context.getString(R.string.ada_doh_move_down);
                iVar = new i(this, eVar, context, i10);
            }
            q10.q(R.string.ada_doh_move_down, string, iVar);
        }
    }

    private void q(e eVar, Context context, int i10) {
        if (getItemCount() - i10 > 2) {
            int i11 = i10 + 1;
            eVar.T().announceForAccessibility(context.getString(R.string.doh_drag_move_below_the_domain, new Object[]{this.f68217c.get(i11)}));
            N(eVar.T(), i10, i11);
            notifyItemChanged(i10);
            notifyItemChanged(i11);
        }
    }

    private void r(e eVar, Context context, int i10) {
        if (i10 > 0) {
            int i11 = i10 - 1;
            eVar.T().announceForAccessibility(context.getString(R.string.doh_drag_move_above_the_domain, new Object[]{this.f68217c.get(i11)}));
            N(eVar.T(), i10, i11);
            notifyItemChanged(i10);
            notifyItemChanged(i11);
        }
    }

    private void v(@NonNull e eVar, int i10) {
        Context context = eVar.T().getContext();
        int i11 = 0;
        if (this.f68217c.get(i10).isEmpty()) {
            eVar.T().getTitle().setTextColor(ContextCompat.getColor(context, e7.c.c(context, R.attr.colorPrimary)));
            eVar.T().setStartIcon((int) R.drawable.mp_svg_add);
            eVar.T().setTitleText(context.getString(R.string.vpn_client_add_vpn, new Object[]{context.getString(R.string.advanced_dns_server)}));
            eVar.T().setContentText((String) null);
            eVar.T().setEndIcon((Drawable) null);
            eVar.T().setOnClickListener(this.f68222h);
            g.g(eVar.T()).p();
            return;
        }
        eVar.T().getTitle().setTextColor(ContextCompat.getColor(context, e7.c.c(context, R.attr.colorPrimary)));
        eVar.T().getContent().setTextColor(ContextCompat.getColor(context, e7.c.c(context, R.attr.colorError)));
        String str = this.f68217c.get(i10);
        eVar.T().setTitleText(str);
        if (this.f68219e.contains(str)) {
            eVar.T().setContentText((int) R.string.advanced_dns_server_not_available);
        } else {
            eVar.T().setContentText((String) null);
        }
        eVar.T().setOnClickListener((View.OnClickListener) null);
        TPLoadingIndicator actionLoading = eVar.T().getActionLoading();
        if (!this.f68221g) {
            i11 = 8;
        }
        actionLoading.setVisibility(i11);
        x(eVar, str);
        w(eVar);
        y(eVar, i10);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void w(@NonNull e eVar) {
        if (getItemCount() <= 2 || this.f68221g) {
            eVar.T().setEndIcon((Drawable) null);
        } else {
            eVar.T().setEndIcon((int) R.drawable.mp_svg_nav_drawer);
        }
        Context context = eVar.T().getContext();
        eVar.T().setEndIconTintMode(PorterDuff.Mode.SRC_IN);
        eVar.T().setEndIconTint(e.a.a(context, e7.c.c(context, 16842808)));
        eVar.T().getEndIcon().setOnClickListener((View.OnClickListener) null);
        eVar.T().getEndIcon().setOnTouchListener(new j(this, eVar));
    }

    private void x(@NonNull e eVar, String str) {
        if (this.f68221g) {
            eVar.T().setStartIcon((Drawable) null);
        } else {
            eVar.T().setStartIcon((int) R.drawable.svg_remove);
        }
        ImageView startIcon = eVar.T().getStartIcon();
        if (g.q(eVar.T().getContext())) {
            startIcon.setClickable(false);
            eVar.T().setOnClickListener(new d(this, str));
            return;
        }
        startIcon.setOnClickListener(new e(this, str));
    }

    private void y(@NonNull e eVar, int i10) {
        Context context = eVar.T().getContext();
        g.g(eVar.T()).h(new a(context)).p();
        g.g(eVar.T().getEndIcon()).h(new b(context)).r(new c(context, eVar));
        o(eVar, i10, eVar.T());
        o(eVar, i10, eVar.T().getEndIcon());
    }

    public boolean A() {
        return this.f68221g;
    }

    public boolean B() {
        return !this.f68219e.isEmpty() && this.f68217c.size() == this.f68219e.size() + 1;
    }

    public boolean C(String str) {
        return this.f68218d.contains(str);
    }

    public void N(View view, int i10, int i11) {
        int itemCount = getItemCount() - 2;
        if (i11 > itemCount && itemCount >= 0) {
            i11 = itemCount;
        }
        List<String> list = this.f68217c;
        list.add(i11, list.remove(i10));
        notifyItemMoved(i10, i11);
        notifyDataSetChanged();
        View.OnClickListener onClickListener = this.f68224j;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: O */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        String str = this.f68217c.get(i10);
        eVar.T().setTag(str);
        eVar.T().K(i10 + 1 < getItemCount());
        if (this.f68216b) {
            eVar.T().setTitleText(str);
            eVar.T().setActionChecked(this.f68218d.contains(str));
            ExtensionsKt.U(eVar, i10, getItemCount(), 0);
            return;
        }
        v(eVar, i10);
    }

    @NonNull
    /* renamed from: P */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        if (this.f68216b) {
            S.T().setActionMode(1);
            S.T().getActionRadio().setClickable(false);
            S.T().setOnClickListener(this.f68222h);
        } else {
            S.T().setActionMode(0);
        }
        return S;
    }

    public void R(View.OnClickListener onClickListener) {
        this.f68222h = onClickListener;
    }

    public void S(boolean z10) {
        this.f68221g = z10;
        if (z10) {
            this.f68217c.remove("");
        } else if (!this.f68217c.contains("")) {
            this.f68217c.add("");
        }
        this.f68219e.clear();
        notifyDataSetChanged();
    }

    public void T(boolean z10) {
        this.f68220f = z10;
    }

    public void U(View.OnClickListener onClickListener) {
        this.f68224j = onClickListener;
    }

    public void V(n nVar) {
        this.f68223i = nVar;
    }

    public void W(String str, boolean z10) {
        if (z10) {
            this.f68218d.add(str);
        } else {
            this.f68218d.remove(str);
        }
        notifyItemChanged(this.f68217c.indexOf(str));
        notifyDataSetChanged();
    }

    public void X(List<String> list, List<String> list2) {
        this.f68221g = false;
        this.f68217c.clear();
        if (list != null) {
            this.f68217c.addAll(list);
        }
        if (this.f68215a) {
            this.f68217c.add("");
        }
        this.f68219e.clear();
        if (list2 != null) {
            this.f68219e.addAll(list2);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f68217c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void p(List<String> list) {
        if (list != null) {
            this.f68217c.remove("");
            this.f68217c.addAll(list);
            this.f68217c.add("");
            notifyItemRangeInserted((this.f68217c.size() - list.size()) - 1, list.size());
            notifyDataSetChanged();
        }
    }

    public List<String> s() {
        return this.f68219e;
    }

    public List<String> t() {
        ArrayList arrayList = new ArrayList(this.f68217c);
        arrayList.remove("");
        return arrayList;
    }

    public List<String> u() {
        return this.f68218d;
    }

    public void z(List<String> list) {
        this.f68217c.clear();
        this.f68217c.addAll(list);
        notifyDataSetChanged();
    }
}
