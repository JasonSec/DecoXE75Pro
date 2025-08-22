package com.tplink.lib.networktoolsbox.common.adapter.wifi_exam;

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
import com.tplink.base.util.c0;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0016B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0017J\u0014\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0019j\b\u0012\u0004\u0012\u00020\r`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$b;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "m", "holder", "position", "Lkotlin/d1;", "i", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "list", "n", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$a;", "b", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mList", "<init>", "(Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryListAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private static c f53907d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f53908a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f53909b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<ExamineResult> f53910c = new ArrayList<>();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "item", "Lkotlin/d1;", "b", "Landroid/view/View;", "view", "", "touchX", "touchY", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view, float f10, float f11, @NotNull ExamineResult examineResult);

        void b(@NotNull ExamineResult examineResult);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "historySsidTv", "J", "V", "timeTv", "Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar;", "K", "Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar;", "S", "()Lcom/tplink/lib/networktoolsbox/common/widget/TPRatingBar;", "gradeRb", "Landroidx/constraintlayout/widget/ConstraintLayout;", "L", "Landroidx/constraintlayout/widget/ConstraintLayout;", "U", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootLy", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        @NotNull
        private final TextView J;
        @NotNull
        private final TPRatingBar K;
        @NotNull
        private final ConstraintLayout L;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            View findViewById = this.f13134a.findViewById(c.i.history_ssid_tv);
            f0.o(findViewById, "itemView.findViewById(R.id.history_ssid_tv)");
            this.I = (TextView) findViewById;
            View findViewById2 = this.f13134a.findViewById(c.i.time_tv);
            f0.o(findViewById2, "itemView.findViewById(R.id.time_tv)");
            this.J = (TextView) findViewById2;
            View findViewById3 = this.f13134a.findViewById(c.i.grade_rb);
            f0.o(findViewById3, "itemView.findViewById(R.id.grade_rb)");
            this.K = (TPRatingBar) findViewById3;
            View findViewById4 = this.f13134a.findViewById(c.i.root_ly);
            f0.o(findViewById4, "itemView.findViewById(R.id.root_ly)");
            this.L = (ConstraintLayout) findViewById4;
        }

        @NotNull
        public final TPRatingBar S() {
            return this.K;
        }

        @NotNull
        public final TextView T() {
            return this.I;
        }

        @NotNull
        public final ConstraintLayout U() {
            return this.L;
        }

        @NotNull
        public final TextView V() {
            return this.J;
        }
    }

    public ExamHistoryListAdapter(@NotNull Context context, @NotNull a aVar) {
        f0.p(context, "context");
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f53908a = context;
        this.f53909b = aVar;
    }

    /* access modifiers changed from: private */
    public static final void j(ExamHistoryListAdapter examHistoryListAdapter, ExamineResult examineResult, View view) {
        if (f53907d == null) {
            f53907d = new sb.c();
        }
        if (!f53907d.b(d.b("com/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter", "onBindViewHolder$lambda$3$lambda$0", new Object[]{view}))) {
            f0.p(examHistoryListAdapter, "this$0");
            f0.p(examineResult, "$item");
            examHistoryListAdapter.f53909b.b(examineResult);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean k(ExamHistoryListAdapter examHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ExamineResult examineResult, View view) {
        f0.p(examHistoryListAdapter, "this$0");
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        f0.p(examineResult, "$item");
        a aVar = examHistoryListAdapter.f53909b;
        f0.o(view, "v");
        aVar.a(view, floatRef.element, floatRef2.element, examineResult);
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean l(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    public int getItemCount() {
        return this.f53910c.size();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: i */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        ExamineResult examineResult = this.f53910c.get(i10);
        f0.o(examineResult, "mList[position]");
        ExamineResult examineResult2 = examineResult;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        bVar.T().setText(examineResult2.getSsid());
        bVar.V().setText(c0.h(this.f53908a, Long.valueOf(examineResult2.getTime())));
        bVar.S().setRating((int) examineResult2.getExamineResult());
        bVar.U().setOnClickListener(new a(this, examineResult2));
        bVar.U().setOnLongClickListener(new b(this, floatRef, floatRef2, examineResult2));
        bVar.U().setOnTouchListener(new c(floatRef, floatRef2));
        g.g(bVar.U()).r(new ExamHistoryListAdapter$onBindViewHolder$1$4(bVar, examineResult2, this));
    }

    @NotNull
    /* renamed from: m */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_exam_history, viewGroup, false);
        f0.o(inflate, "view");
        return new b(inflate);
    }

    public final void n(@NotNull List<ExamineResult> list) {
        f0.p(list, "list");
        this.f53910c.clear();
        this.f53910c.addAll(list);
        notifyDataSetChanged();
    }
}
