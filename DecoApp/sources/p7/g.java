package p7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o7.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006\""}, d2 = {"Lp7/g;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lp7/g$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "", "showAddText", "k", "Landroid/view/View$OnClickListener;", "listener", "i", "needHide", "j", "", "a", "Ljava/lang/String;", "titleText", "b", "Z", "c", "Landroid/view/View$OnClickListener;", "addTextClickListener", "d", "isNeedHide", "<init>", "(Ljava/lang/String;Z)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class g extends RecyclerView.Adapter<a> {

    /* renamed from: e  reason: collision with root package name */
    private static c f34700e;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f34701a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f34702b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f34703c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f34704d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lp7/g$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lo7/q;", "I", "Lo7/q;", "S", "()Lo7/q;", "binding", "<init>", "(Lo7/q;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final q I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull q qVar) {
            super(qVar.getRoot());
            f0.p(qVar, "binding");
            this.I = qVar;
        }

        @NotNull
        public final q S() {
            return this.I;
        }
    }

    public g(@Nullable String str, boolean z10) {
        this.f34701a = str;
        this.f34702b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, boolean z10, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? false : z10);
    }

    /* access modifiers changed from: private */
    public static final void g(g gVar, View view) {
        if (f34700e == null) {
            f34700e = new c();
        }
        if (!f34700e.b(d.b("com/tplink/apps/feature/internet/multiwan/adapter/InternetProfileTitleAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(gVar, "this$0");
            View.OnClickListener onClickListener = gVar.f34703c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        q S = aVar.S();
        S.f33979c.setText(this.f34701a);
        TextView textView = S.f33978b;
        f0.o(textView, "mpWlAddProfileTv");
        textView.setVisibility(this.f34702b ? 0 : 8);
        TextView textView2 = S.f33978b;
        textView2.setText("+ " + S.f33979c.getContext().getString(c.k.common_add));
        S.f33978b.setOnClickListener(new f(this));
        r7.a.g(aVar, this.f34704d ^ true);
    }

    public int getItemCount() {
        return 1;
    }

    @NotNull
    /* renamed from: h */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        q d10 = q.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n               …rent, false\n            )");
        return new a(d10);
    }

    public final void i(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34703c = onClickListener;
    }

    public final void j(boolean z10) {
        if (this.f34704d != z10) {
            this.f34704d = z10;
            notifyItemChanged(0);
        }
    }

    public final void k(boolean z10) {
        this.f34702b = z10;
        notifyDataSetChanged();
    }
}
