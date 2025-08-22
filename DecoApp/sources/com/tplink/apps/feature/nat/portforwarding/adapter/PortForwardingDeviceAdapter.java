package com.tplink.apps.feature.nat.portforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingDeviceAdapter;", "Landroidx/recyclerview/widget/t;", "Lc8/a;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "holder", "position", "Lkotlin/d1;", "k", "Landroid/view/View$OnClickListener;", "itemClickListener", "m", "", "c", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "isMac", "d", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/Boolean;)V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingDeviceAdapter extends t<c8.a, e> {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Boolean f32693c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f32694d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingDeviceAdapter$a;", "Landroidx/recyclerview/widget/j$f;", "Lc8/a;", "oldClientDevice", "newClientDevice", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<c8.a> {
        /* renamed from: d */
        public boolean a(@NotNull c8.a aVar, @NotNull c8.a aVar2) {
            f0.p(aVar, "oldClientDevice");
            f0.p(aVar2, "newClientDevice");
            return f0.g(aVar, aVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull c8.a aVar, @NotNull c8.a aVar2) {
            f0.p(aVar, "oldClientDevice");
            f0.p(aVar2, "newClientDevice");
            return f0.g(aVar.e().h(), aVar2.e().h());
        }
    }

    public PortForwardingDeviceAdapter() {
        this((Boolean) null, 1, (u) null);
    }

    public PortForwardingDeviceAdapter(@Nullable Boolean bool) {
        super(new a());
        this.f32693c = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortForwardingDeviceAdapter(Boolean bool, int i10, u uVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool);
    }

    @Nullable
    public final Boolean j() {
        return this.f32693c;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        String str;
        f0.p(eVar, "holder");
        c8.a aVar = (c8.a) f(i10);
        if (aVar != null) {
            eVar.T().setActionMode(1);
            if (i10 == getItemCount() - 1) {
                eVar.T().K(false);
            }
            eVar.T().getStartIcon().setImageResource(b7.a.c(aVar.e().g()));
            eVar.T().getStartIcon().setVisibility(0);
            eVar.T().getTitle().setText(aVar.e().j());
            if (f0.g(this.f32693c, Boolean.TRUE)) {
                tPTwoLineItemView = eVar.T();
                str = u.k2(aVar.e().i(), ":", "-", false, 4, (Object) null);
            } else {
                tPTwoLineItemView = eVar.T();
                str = aVar.e().h();
            }
            tPTwoLineItemView.setContentText(str);
            eVar.T().getActionRadio().setClickable(false);
            eVar.T().getActionRadio().setChecked(aVar.f());
            eVar.f13134a.setOnClickListener(this.f32694d);
            eVar.f13134a.setTag(aVar);
            View view = eVar.f13134a;
            f0.o(view, "holder.itemView");
            g.g(view).r(new PortForwardingDeviceAdapter$onBindViewHolder$1$1(eVar));
        }
    }

    @NotNull
    /* renamed from: l */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void m(@Nullable View.OnClickListener onClickListener) {
        this.f32694d = onClickListener;
    }
}
