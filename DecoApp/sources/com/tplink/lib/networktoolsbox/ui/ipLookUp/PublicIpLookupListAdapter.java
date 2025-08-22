package com.tplink.lib.networktoolsbox.ui.ipLookUp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0017B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0017J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$b;", "", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "list", "Lkotlin/d1;", "k", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "holder", "position", "g", "getItemCount", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$a;", "a", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PublicIpLookupListAdapter extends RecyclerView.Adapter<b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f54343a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<PublicIpLookupResult> f54344b = new ArrayList<>();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$a;", "", "Landroid/view/View;", "view", "", "touchX", "touchY", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "item", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view, float f10, float f11, @NotNull PublicIpLookupResult publicIpLookupResult);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/PublicIpLookupListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "tvIp", "J", "U", "tvLocation", "K", "T", "tvIsp", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;
        @NotNull
        private final TextView K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.i.tv_ip);
            f0.o(findViewById, "itemView.findViewById(R.id.tv_ip)");
            this.I = (TextView) findViewById;
            View findViewById2 = view.findViewById(c.i.tv_location);
            f0.o(findViewById2, "itemView.findViewById(R.id.tv_location)");
            this.J = (TextView) findViewById2;
            View findViewById3 = view.findViewById(c.i.tv_isp);
            f0.o(findViewById3, "itemView.findViewById(R.id.tv_isp)");
            this.K = (TextView) findViewById3;
        }

        @NotNull
        public final TextView S() {
            return this.I;
        }

        @NotNull
        public final TextView T() {
            return this.K;
        }

        @NotNull
        public final TextView U() {
            return this.J;
        }
    }

    public PublicIpLookupListAdapter(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f54343a = aVar;
    }

    /* access modifiers changed from: private */
    public static final boolean h(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean i(PublicIpLookupListAdapter publicIpLookupListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, PublicIpLookupResult publicIpLookupResult, View view) {
        f0.p(publicIpLookupListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        f0.p(publicIpLookupResult, "$item");
        a aVar = publicIpLookupListAdapter.f54343a;
        f0.o(view, "it");
        aVar.a(view, floatRef.element, floatRef2.element, publicIpLookupResult);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: g */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        PublicIpLookupResult publicIpLookupResult = this.f54344b.get(i10);
        f0.o(publicIpLookupResult, "mList[position]");
        PublicIpLookupResult publicIpLookupResult2 = publicIpLookupResult;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        bVar.f13134a.setOnTouchListener(new a(floatRef, floatRef2));
        bVar.f13134a.setOnLongClickListener(new b(this, floatRef, floatRef2, publicIpLookupResult2));
        bVar.S().setText(publicIpLookupResult2.getIp());
        bVar.U().setText(publicIpLookupResult2.getLocation());
        bVar.T().setText(publicIpLookupResult2.getIsp());
        Context context = bVar.f13134a.getContext();
        View view = bVar.f13134a;
        f0.o(view, "holder.itemView");
        g.g(view).r(new PublicIpLookupListAdapter$onBindViewHolder$4(context, bVar));
    }

    public int getItemCount() {
        return this.f54344b.size();
    }

    @NotNull
    /* renamed from: j */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_public_ip_lookup, viewGroup, false);
        f0.o(inflate, "from(parent.context)\n   …ip_lookup, parent, false)");
        return new b(inflate);
    }

    public final void k(@NotNull List<PublicIpLookupResult> list) {
        f0.p(list, "list");
        this.f54344b.clear();
        this.f54344b.addAll(list);
        notifyDataSetChanged();
    }
}
