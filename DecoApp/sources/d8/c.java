package d8;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.apps.design.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Ld8/c;", "Landroidx/recyclerview/widget/t;", "Le8/a;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "Lkotlin/d1;", "l", "Landroid/view/View$OnClickListener;", "itemClickListener", "p", "Landroid/view/View$OnLongClickListener;", "listener", "q", "c", "Landroid/view/View$OnClickListener;", "d", "Landroid/view/View$OnLongClickListener;", "longClickListener", "<init>", "()V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c extends t<e8.a, e> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f33082e;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f33083c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f33084d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Ld8/c$a;", "Landroidx/recyclerview/widget/j$f;", "Le8/a;", "oldInfo", "newInfo", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<e8.a> {
        /* renamed from: d */
        public boolean a(@NotNull e8.a aVar, @NotNull e8.a aVar2) {
            f0.p(aVar, "oldInfo");
            f0.p(aVar2, "newInfo");
            return f0.g(aVar, aVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull e8.a aVar, @NotNull e8.a aVar2) {
            f0.p(aVar, "oldInfo");
            f0.p(aVar2, "newInfo");
            return f0.g(aVar.e().getServiceType(), aVar2.e().getServiceType());
        }
    }

    public c() {
        super(new a());
    }

    /* access modifiers changed from: private */
    public static final void m(c cVar, View view) {
        if (f33082e == null) {
            f33082e = new sb.c();
        }
        if (!f33082e.b(d.b("com/tplink/apps/feature/nat/porttriggering/adapter/PortTriggeringAdapter", "onBindViewHolder$lambda$2$lambda$0", new Object[]{view}))) {
            f0.p(cVar, "this$0");
            View.OnClickListener onClickListener = cVar.f33083c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean n(c cVar, View view) {
        f0.p(cVar, "this$0");
        View.OnLongClickListener onLongClickListener = cVar.f33084d;
        if (onLongClickListener == null) {
            return false;
        }
        onLongClickListener.onLongClick(view);
        return false;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        int i11;
        TPTwoLineItemView tPTwoLineItemView;
        f0.p(eVar, "holder");
        int i12 = 0;
        eVar.T().K(i10 != getItemCount() - 1);
        e8.a aVar = (e8.a) f(i10);
        if (aVar != null) {
            eVar.T().getTitle().setText(aVar.e().getServiceType());
            if (f0.g(aVar.e().getEnable(), Boolean.TRUE)) {
                tPTwoLineItemView = eVar.T();
                i11 = c.k.common_enabled;
            } else {
                tPTwoLineItemView = eVar.T();
                i11 = c.k.common_disabled;
            }
            tPTwoLineItemView.setContentText(i11);
            eVar.T().setEndIcon(c.f.mp_svg_arrow_end);
            eVar.f13134a.setOnClickListener(new a(this));
            eVar.f13134a.setOnLongClickListener(new b(this));
            eVar.T().getEndIcon().setVisibility(aVar.f() ^ true ? 0 : 8);
            eVar.T().setEnabled(!aVar.f());
            TPLoadingIndicator actionLoading = eVar.T().getActionLoading();
            if (!aVar.f()) {
                i12 = 8;
            }
            actionLoading.setVisibility(i12);
            eVar.f13134a.setTag(aVar);
        }
    }

    @NotNull
    /* renamed from: o */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void p(@Nullable View.OnClickListener onClickListener) {
        this.f33083c = onClickListener;
    }

    public final void q(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f33084d = onLongClickListener;
    }
}
