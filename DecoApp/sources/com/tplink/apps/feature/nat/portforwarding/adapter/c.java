package com.tplink.apps.feature.nat.portforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import c8.b;
import com.tplink.apps.design.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/c;", "Landroidx/recyclerview/widget/t;", "Lc8/b;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "Lkotlin/d1;", "l", "Landroid/view/View$OnClickListener;", "itemClickListener", "p", "Landroid/view/View$OnLongClickListener;", "listener", "q", "c", "Landroid/view/View$OnClickListener;", "d", "Landroid/view/View$OnLongClickListener;", "longClickListener", "<init>", "()V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c extends t<b, e> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f32697e;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f32698c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnLongClickListener f32699d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/c$a;", "Landroidx/recyclerview/widget/j$f;", "Lc8/b;", "oldInfo", "newInfo", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<b> {
        /* renamed from: d */
        public boolean a(@NotNull b bVar, @NotNull b bVar2) {
            f0.p(bVar, "oldInfo");
            f0.p(bVar2, "newInfo");
            return f0.g(bVar, bVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull b bVar, @NotNull b bVar2) {
            f0.p(bVar, "oldInfo");
            f0.p(bVar2, "newInfo");
            return f0.g(bVar.e().getPortForwardingId(), bVar2.e().getPortForwardingId());
        }
    }

    public c() {
        super(new a());
    }

    /* access modifiers changed from: private */
    public static final void m(c cVar, View view) {
        if (f32697e == null) {
            f32697e = new sb.c();
        }
        if (!f32697e.b(d.b("com/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingAdapter", "onBindViewHolder$lambda$2$lambda$0", new Object[]{view}))) {
            f0.p(cVar, "this$0");
            View.OnClickListener onClickListener = cVar.f32698c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean n(c cVar, View view) {
        f0.p(cVar, "this$0");
        View.OnLongClickListener onLongClickListener = cVar.f32699d;
        if (onLongClickListener == null) {
            return false;
        }
        onLongClickListener.onLongClick(view);
        return false;
    }

    /* renamed from: l */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        int i11 = 0;
        eVar.T().K(i10 != getItemCount() - 1);
        b bVar = (b) f(i10);
        if (bVar != null) {
            eVar.T().getTitle().setText(bVar.e().getServiceName());
            if (f0.g(bVar.e().getEnable(), Boolean.TRUE)) {
                TPTwoLineItemView T = eVar.T();
                s0 s0Var = s0.f92571a;
                String format = String.format("%s:%s", Arrays.copyOf(new Object[]{bVar.e().getAddressIp(), bVar.e().getExternalPort()}, 2));
                f0.o(format, "format(format, *args)");
                T.setContentText(format);
            } else {
                eVar.T().setContentText(c.k.common_disabled);
            }
            eVar.T().setEndIcon(c.f.mp_svg_arrow_end);
            eVar.f13134a.setOnClickListener(new a(this));
            eVar.f13134a.setOnLongClickListener(new b(this));
            eVar.T().getEndIcon().setVisibility(bVar.f() ^ true ? 0 : 8);
            eVar.T().setEnabled(!bVar.f());
            TPLoadingIndicator actionLoading = eVar.T().getActionLoading();
            if (!bVar.f()) {
                i11 = 8;
            }
            actionLoading.setVisibility(i11);
            eVar.f13134a.setTag(bVar);
        }
    }

    @NotNull
    /* renamed from: o */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void p(@Nullable View.OnClickListener onClickListener) {
        this.f32698c = onClickListener;
    }

    public final void q(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f32699d = onLongClickListener;
    }
}
