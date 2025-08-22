package com.tplink.apps.feature.nat.portforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import c8.d;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u001b\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/h;", "Landroidx/recyclerview/widget/t;", "Lc8/d;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "position", "k", "holder", "Lkotlin/d1;", "j", "Landroid/view/View$OnClickListener;", "itemClickListener", "l", "", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "", "c", "Ljava/util/Map;", "mServiceTypeMap", "d", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/util/Map;)V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class h extends t<d, c> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<EnumPortForwardingServiceType, String> f32711c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f32712d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/h$a;", "Landroidx/recyclerview/widget/j$f;", "Lc8/d;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<d> {
        /* renamed from: d */
        public boolean a(@NotNull d dVar, @NotNull d dVar2) {
            f0.p(dVar, "oldBean");
            f0.p(dVar2, "newBean");
            return f0.g(dVar, dVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull d dVar, @NotNull d dVar2) {
            f0.p(dVar, "oldBean");
            f0.p(dVar2, "newBean");
            return dVar.e() == dVar2.e();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull Map<EnumPortForwardingServiceType, String> map) {
        super(new a());
        f0.p(map, "mServiceTypeMap");
        this.f32711c = map;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        List e10 = e();
        f0.o(e10, "currentList");
        d dVar = (d) CollectionsKt___CollectionsKt.R2(e10, i10);
        if (dVar != null) {
            TPSingleLineItemView T = cVar.T();
            boolean z10 = true;
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            cVar.T().getTitle().setText(this.f32711c.get(dVar.e()));
            cVar.T().getActionRadio().setChecked(dVar.f());
            cVar.T().getActionRadio().setClickable(false);
            cVar.f13134a.setTag(dVar);
            cVar.f13134a.setOnClickListener(this.f32712d);
        }
    }

    @NotNull
    /* renamed from: k */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        c a10 = c.J.a(viewGroup);
        a10.T().setActionMode(1);
        return a10;
    }

    public final void l(@Nullable View.OnClickListener onClickListener) {
        this.f32712d = onClickListener;
    }
}
