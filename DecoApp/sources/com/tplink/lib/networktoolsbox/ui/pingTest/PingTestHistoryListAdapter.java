package com.tplink.lib.networktoolsbox.ui.pingTest;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0017J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0019j\b\u0012\u0004\u0012\u00020\u0004`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/PingTestHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/PingTestHistoryListAdapter$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestHistoryItem;", "list", "Lkotlin/d1;", "l", "Landroid/view/ViewGroup;", "parent", "", "viewType", "k", "holder", "position", "h", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/a;", "b", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mList", "<init>", "(Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/ui/pingTest/a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestHistoryListAdapter extends RecyclerView.Adapter<a> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f54476a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f54477b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<PingTestHistoryItem> f54478c = new ArrayList<>();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00100\u001a\u00020\u0002¢\u0006\u0004\b1\u00102R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u001c\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000fR\u0017\u0010&\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b%\u0010\u000fR\u0017\u0010+\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\"\u0010\u000fR\u0017\u0010/\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b.\u0010\u000f¨\u00063"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/PingTestHistoryListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "I", "Landroid/view/View;", "U", "()Landroid/view/View;", "lineTop", "J", "T", "lineSame", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "e0", "()Landroid/widget/TextView;", "tvYear", "L", "d0", "tvTime", "M", "a0", "tvMonth", "P", "S", "lineBottom", "Q", "Y", "tvIp", "Lcom/tplink/design/text/TPTextView;", "Lcom/tplink/design/text/TPTextView;", "Z", "()Lcom/tplink/design/text/TPTextView;", "tvIpType", "W", "X", "tvAvgPingValue", "c0", "tvPacketLostValue", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "V", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "tvAvgPing", "b1", "b0", "tvPackageLost", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final View I;
        @NotNull
        private final View J;
        @NotNull
        private final TextView K;
        @NotNull
        private final TextView L;
        @NotNull
        private final TextView M;
        @NotNull
        private final View P;
        @NotNull
        private final TextView Q;
        @NotNull
        private final TPTextView S;
        @NotNull
        private final TextView W;
        @NotNull
        private final TextView X;
        @NotNull
        private final ConstraintLayout Y;
        @NotNull
        private final TextView Z;
        @NotNull

        /* renamed from: b1  reason: collision with root package name */
        private final TextView f54479b1;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.i.line_top);
            f0.o(findViewById, "itemView.findViewById(R.id.line_top)");
            this.I = findViewById;
            View findViewById2 = view.findViewById(c.i.line_same);
            f0.o(findViewById2, "itemView.findViewById(R.id.line_same)");
            this.J = findViewById2;
            View findViewById3 = view.findViewById(c.i.tv_year);
            f0.o(findViewById3, "itemView.findViewById(R.id.tv_year)");
            this.K = (TextView) findViewById3;
            View findViewById4 = view.findViewById(c.i.tv_time);
            f0.o(findViewById4, "itemView.findViewById(R.id.tv_time)");
            this.L = (TextView) findViewById4;
            View findViewById5 = view.findViewById(c.i.tv_month);
            f0.o(findViewById5, "itemView.findViewById(R.id.tv_month)");
            this.M = (TextView) findViewById5;
            View findViewById6 = view.findViewById(c.i.line_bottom);
            f0.o(findViewById6, "itemView.findViewById(R.id.line_bottom)");
            this.P = findViewById6;
            View findViewById7 = view.findViewById(c.i.tv_ip);
            f0.o(findViewById7, "itemView.findViewById(R.id.tv_ip)");
            this.Q = (TextView) findViewById7;
            View findViewById8 = view.findViewById(c.i.tv_ip_type);
            f0.o(findViewById8, "itemView.findViewById(R.id.tv_ip_type)");
            this.S = (TPTextView) findViewById8;
            View findViewById9 = view.findViewById(c.i.tv_avg_ping_value);
            f0.o(findViewById9, "itemView.findViewById(R.id.tv_avg_ping_value)");
            this.W = (TextView) findViewById9;
            View findViewById10 = view.findViewById(c.i.tv_packet_lost_value);
            f0.o(findViewById10, "itemView.findViewById(R.id.tv_packet_lost_value)");
            this.X = (TextView) findViewById10;
            View findViewById11 = view.findViewById(c.i.root_view);
            f0.o(findViewById11, "itemView.findViewById(R.id.root_view)");
            this.Y = (ConstraintLayout) findViewById11;
            View findViewById12 = view.findViewById(c.i.tv_avg_ping);
            f0.o(findViewById12, "itemView.findViewById(R.id.tv_avg_ping)");
            this.Z = (TextView) findViewById12;
            View findViewById13 = view.findViewById(c.i.tv_packet_lost);
            f0.o(findViewById13, "itemView.findViewById(R.id.tv_packet_lost)");
            this.f54479b1 = (TextView) findViewById13;
        }

        @NotNull
        public final View S() {
            return this.P;
        }

        @NotNull
        public final View T() {
            return this.J;
        }

        @NotNull
        public final View U() {
            return this.I;
        }

        @NotNull
        public final ConstraintLayout V() {
            return this.Y;
        }

        @NotNull
        public final TextView W() {
            return this.Z;
        }

        @NotNull
        public final TextView X() {
            return this.W;
        }

        @NotNull
        public final TextView Y() {
            return this.Q;
        }

        @NotNull
        public final TPTextView Z() {
            return this.S;
        }

        @NotNull
        public final TextView a0() {
            return this.M;
        }

        @NotNull
        public final TextView b0() {
            return this.f54479b1;
        }

        @NotNull
        public final TextView c0() {
            return this.X;
        }

        @NotNull
        public final TextView d0() {
            return this.L;
        }

        @NotNull
        public final TextView e0() {
            return this.K;
        }
    }

    public PingTestHistoryListAdapter(@NotNull Context context, @NotNull a aVar) {
        f0.p(context, "context");
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f54476a = context;
        this.f54477b = aVar;
    }

    /* access modifiers changed from: private */
    public static final boolean i(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean j(PingTestHistoryListAdapter pingTestHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, PingTestHistoryItem pingTestHistoryItem, View view) {
        f0.p(pingTestHistoryListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        f0.p(pingTestHistoryItem, "$item");
        a aVar = pingTestHistoryListAdapter.f54477b;
        f0.o(view, "it");
        aVar.a(view, floatRef.element, floatRef2.element, pingTestHistoryItem);
        return true;
    }

    public int getItemCount() {
        return this.f54478c.size();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: h */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        PingTestHistoryItem pingTestHistoryItem = this.f54478c.get(i10);
        f0.o(pingTestHistoryItem, "mList[position]");
        PingTestHistoryItem pingTestHistoryItem2 = pingTestHistoryItem;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        aVar.f13134a.setOnTouchListener(new b(floatRef, floatRef2));
        aVar.f13134a.setOnLongClickListener(new c(this, floatRef, floatRef2, pingTestHistoryItem2));
        int i11 = 0;
        aVar.U().setVisibility(!pingTestHistoryItem2.getShowYear() ? 0 : 4);
        aVar.T().setVisibility(!pingTestHistoryItem2.isShowDate() ? 0 : 4);
        TextView e02 = aVar.e0();
        e02.setText(pingTestHistoryItem2.getYear());
        e02.setVisibility(pingTestHistoryItem2.getShowYear() ? 0 : 4);
        TextView d02 = aVar.d0();
        d02.setText(pingTestHistoryItem2.getTime());
        d02.setVisibility(pingTestHistoryItem2.isShowDate() ? 0 : 4);
        TextView a02 = aVar.a0();
        a02.setText(pingTestHistoryItem2.getMonth());
        a02.setVisibility(pingTestHistoryItem2.isShowDate() ? 0 : 4);
        View S = aVar.S();
        if (!pingTestHistoryItem2.getShowBottomLine()) {
            i11 = 4;
        }
        S.setVisibility(i11);
        aVar.Y().setText(pingTestHistoryItem2.getHost());
        TPTextView Z = aVar.Z();
        Z.setText(pingTestHistoryItem2.getIpType());
        String ipType = pingTestHistoryItem2.getIpType();
        Context context = this.f54476a;
        int i12 = c.r.tools_common_ipv6;
        Z.setBackgroundResource(f0.g(ipType, context.getString(i12)) ? c.h.tools_shape_card_green_label : c.h.tools_shape_card_blue_label);
        Z.setBackgroundResourceHighContrast(f0.g(pingTestHistoryItem2.getIpType(), this.f54476a.getString(i12)) ? c.h.tools_shape_card_green_label_high_contrast : c.h.tools_shape_card_blue_label_high_contrast);
        aVar.X().setText(pingTestHistoryItem2.getAvgPing());
        aVar.c0().setText(pingTestHistoryItem2.getPacketLoss());
        g.g(aVar.V()).r(new PingTestHistoryListAdapter$onBindViewHolder$7(aVar, this));
    }

    @NotNull
    /* renamed from: k */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_ping_test_history, viewGroup, false);
        f0.o(inflate, "view");
        return new a(inflate);
    }

    public final void l(@NotNull List<PingTestHistoryItem> list) {
        f0.p(list, "list");
        this.f54478c.clear();
        this.f54478c.addAll(list);
        notifyDataSetChanged();
    }
}
