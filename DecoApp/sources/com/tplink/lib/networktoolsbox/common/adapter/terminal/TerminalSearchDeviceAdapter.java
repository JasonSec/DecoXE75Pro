package com.tplink.lib.networktoolsbox.common.adapter.terminal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0019\u001cB\u0007¢\u0006\u0004\b\"\u0010#J\u001c\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0014\u0010\u0018\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u0016\u0010\u001b\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter$b;", "Landroid/view/ViewGroup;", "viewGroup", "", "i", "viewHolder", "Lkotlin/d1;", "g", "getItemCount", "position", "", "getItemId", "f", "", "scanning", "l", "Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter$a;", "listener", "k", "", "Lcom/tplink/lib/networktoolsbox/common/model/terminal/TerminalItem;", "list", "j", "a", "Z", "mScanning", "b", "Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter$a;", "mListener", "c", "Ljava/util/List;", "mList", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TerminalSearchDeviceAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private static c f53902d;

    /* renamed from: a  reason: collision with root package name */
    private boolean f53903a = true;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f53904b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<TerminalItem> f53905c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter$a;", "", "Landroid/view/View;", "itemView", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable View view);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/TPThreeLineItemView;", "I", "Lcom/tplink/design/list/TPThreeLineItemView;", "S", "()Lcom/tplink/design/list/TPThreeLineItemView;", "deviceContentTpIv", "Landroid/widget/ProgressBar;", "J", "Landroid/widget/ProgressBar;", "U", "()Landroid/widget/ProgressBar;", "deviceScanningPb", "Landroid/view/View;", "K", "Landroid/view/View;", "T", "()Landroid/view/View;", "deviceItemDivider", "view", "<init>", "(Lcom/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter;Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        @NotNull
        private final TPThreeLineItemView I;
        @NotNull
        private final ProgressBar J;
        @NotNull
        private final View K;
        final /* synthetic */ TerminalSearchDeviceAdapter L;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull TerminalSearchDeviceAdapter terminalSearchDeviceAdapter, View view) {
            super(view);
            f0.p(view, "view");
            this.L = terminalSearchDeviceAdapter;
            View findViewById = view.findViewById(c.i.device_content_tp_iv);
            f0.o(findViewById, "view.findViewById(R.id.device_content_tp_iv)");
            this.I = (TPThreeLineItemView) findViewById;
            View findViewById2 = view.findViewById(c.i.device_scanning_pb);
            f0.o(findViewById2, "view.findViewById(R.id.device_scanning_pb)");
            this.J = (ProgressBar) findViewById2;
            View findViewById3 = view.findViewById(c.i.device_item_divider);
            f0.o(findViewById3, "view.findViewById(R.id.device_item_divider)");
            this.K = findViewById3;
        }

        @NotNull
        public final TPThreeLineItemView S() {
            return this.I;
        }

        @NotNull
        public final View T() {
            return this.K;
        }

        @NotNull
        public final ProgressBar U() {
            return this.J;
        }
    }

    public TerminalSearchDeviceAdapter() {
        setHasStableIds(true);
    }

    /* access modifiers changed from: private */
    public static final void h(TerminalSearchDeviceAdapter terminalSearchDeviceAdapter, View view) {
        if (f53902d == null) {
            f53902d = new sb.c();
        }
        if (!f53902d.b(d.b("com/tplink/lib/networktoolsbox/common/adapter/terminal/TerminalSearchDeviceAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(terminalSearchDeviceAdapter, "this$0");
            a aVar = terminalSearchDeviceAdapter.f53904b;
            if (aVar != null) {
                f0.m(aVar);
                aVar.a(view);
            }
        }
    }

    public final int f() {
        List<TerminalItem> list = this.f53905c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "viewHolder");
        if (i10 == f()) {
            bVar.S().setVisibility(8);
            bVar.T().setVisibility(8);
            bVar.U().setVisibility(0);
            bVar.f13134a.setClickable(false);
            View view = bVar.f13134a;
            f0.o(view, "viewHolder.itemView");
            com.tplink.design.util.accessibility.d g10 = g.g(view);
            String name = ImageView.class.getName();
            f0.o(name, "ImageView::class.java.name");
            g10.n(name).r(new TerminalSearchDeviceAdapter$onBindViewHolder$1(bVar));
            return;
        }
        List<TerminalItem> list = this.f53905c;
        f0.m(list);
        TerminalItem terminalItem = list.get(i10);
        bVar.U().setVisibility(8);
        bVar.T().setVisibility(0);
        TPThreeLineItemView S = bVar.S();
        S.setStartIcon(terminalItem.getTypeDrawable());
        S.getTitle().setText(terminalItem.getName());
        S.getTitle().setTextSize(16.0f);
        S.setContentText(terminalItem.getIp());
        S.getContent().setTextSize(14.0f);
        S.getDetail().setText(terminalItem.getBrand());
        S.getDetail().setTextSize(14.0f);
        S.setEndIcon(c.h.tools_ic_next_gray_rtl);
        S.K(false);
        S.setVisibility(0);
        bVar.f13134a.setTag(terminalItem);
        bVar.f13134a.setOnClickListener(new a(this));
        View view2 = bVar.f13134a;
        f0.o(view2, "viewHolder.itemView");
        g.g(view2).g().r(new TerminalSearchDeviceAdapter$onBindViewHolder$4(bVar, terminalItem));
    }

    public int getItemCount() {
        return this.f53903a ? f() + 1 : f();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NotNull
    /* renamed from: i */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "viewGroup");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_layout_terminal_search_device_item, viewGroup, false);
        f0.o(inflate, "view");
        return new b(this, inflate);
    }

    public final void j(@NotNull List<TerminalItem> list) {
        f0.p(list, "list");
        this.f53905c = list;
        notifyDataSetChanged();
    }

    public final void k(@Nullable a aVar) {
        this.f53904b = aVar;
    }

    public final void l(boolean z10) {
        this.f53903a = z10;
        notifyDataSetChanged();
    }
}
