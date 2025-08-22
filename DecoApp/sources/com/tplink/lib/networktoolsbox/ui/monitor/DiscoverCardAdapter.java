package com.tplink.lib.networktoolsbox.ui.monitor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B.\u0012%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR1\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "g", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;", "list", "h", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "a", "Lgm/l;", "optionBtnClick", "b", "Ljava/util/List;", "mList", "<init>", "(Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class DiscoverCardAdapter extends RecyclerView.Adapter<a> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final l<TipsCardItem, d1> f54394a;

    /* renamed from: b  reason: collision with root package name */
    private List<TipsCardItem> f54395b;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/DiscoverCardAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/card/TPConstraintCardView;", "I", "Lcom/tplink/design/card/TPConstraintCardView;", "T", "()Lcom/tplink/design/card/TPConstraintCardView;", "card", "Landroid/widget/ImageView;", "J", "Landroid/widget/ImageView;", "U", "()Landroid/widget/ImageView;", "ivContent", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "W", "()Landroid/widget/TextView;", "tvTitle", "L", "V", "tvContent", "Landroid/widget/Button;", "M", "Landroid/widget/Button;", "S", "()Landroid/widget/Button;", "btnOption", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final TPConstraintCardView I;
        @NotNull
        private final ImageView J;
        @NotNull
        private final TextView K;
        @NotNull
        private final TextView L;
        @NotNull
        private final Button M;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "view");
            View findViewById = view.findViewById(c.i.card);
            f0.o(findViewById, "view.findViewById(R.id.card)");
            this.I = (TPConstraintCardView) findViewById;
            View findViewById2 = view.findViewById(c.i.iv_content);
            f0.o(findViewById2, "view.findViewById(R.id.iv_content)");
            this.J = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(c.i.tv_title);
            f0.o(findViewById3, "view.findViewById(R.id.tv_title)");
            this.K = (TextView) findViewById3;
            View findViewById4 = view.findViewById(c.i.tv_content);
            f0.o(findViewById4, "view.findViewById(R.id.tv_content)");
            this.L = (TextView) findViewById4;
            View findViewById5 = view.findViewById(c.i.btn_option);
            f0.o(findViewById5, "view.findViewById(R.id.btn_option)");
            this.M = (Button) findViewById5;
        }

        @NotNull
        public final Button S() {
            return this.M;
        }

        @NotNull
        public final TPConstraintCardView T() {
            return this.I;
        }

        @NotNull
        public final ImageView U() {
            return this.J;
        }

        @NotNull
        public final TextView V() {
            return this.L;
        }

        @NotNull
        public final TextView W() {
            return this.K;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54396a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType[] r0 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.CAMERA_DETECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.SPEED_TEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.WIFI_EXAM     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r1 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN_DISCOVER     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f54396a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter.b.<clinit>():void");
        }
    }

    public DiscoverCardAdapter() {
        this((l) null, 1, (u) null);
    }

    public DiscoverCardAdapter(@Nullable l<? super TipsCardItem, d1> lVar) {
        this.f54394a = lVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DiscoverCardAdapter(l lVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : lVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0066, code lost:
        if (com.tplink.base.module.q.n() == false) goto L_0x0069;
     */
    /* renamed from: f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter.a r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r8, r0)
            java.util.List<com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem> r0 = r7.f54395b
            r1 = 0
            if (r0 != 0) goto L_0x0010
            java.lang.String r0 = "mList"
            kotlin.jvm.internal.f0.S(r0)
            r0 = r1
        L_0x0010:
            java.lang.Object r9 = r0.get(r9)
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem r9 = (com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardItem) r9
            android.widget.ImageView r0 = r8.U()
            android.graphics.drawable.Drawable r2 = r9.getIcon()
            r0.setImageDrawable(r2)
            android.widget.TextView r0 = r8.W()
            int r2 = r9.getTitle()
            r0.setText(r2)
            android.widget.TextView r0 = r8.V()
            int r2 = r9.getContent()
            r0.setText(r2)
            android.widget.Button r0 = r8.S()
            int r2 = r9.getBtnText()
            r0.setText(r2)
            android.widget.Button r0 = r8.S()
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r2 = r9.getType()
            int[] r3 = com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter.b.f54396a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            r4 = 0
            if (r2 == r3) goto L_0x0068
            r5 = 2
            if (r2 == r5) goto L_0x0068
            r5 = 3
            if (r2 == r5) goto L_0x0068
            r5 = 4
            r6 = 8
            if (r2 == r5) goto L_0x0062
            goto L_0x0069
        L_0x0062:
            boolean r2 = com.tplink.base.module.q.n()
            if (r2 == 0) goto L_0x0069
        L_0x0068:
            r6 = r4
        L_0x0069:
            r0.setVisibility(r6)
            com.tplink.design.card.TPConstraintCardView r0 = r8.T()
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r2 = r9.getType()
            com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType r5 = com.tplink.lib.networktoolsbox.ui.monitor.model.TipsCardType.VPN_DISCOVER
            if (r2 != r5) goto L_0x007f
            boolean r2 = com.tplink.base.module.q.n()
            if (r2 == 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r3 = r4
        L_0x0080:
            r0.setEnabled(r3)
            android.widget.Button r0 = r8.S()
            com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$onBindViewHolder$1 r2 = new com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$onBindViewHolder$1
            r2.<init>(r7, r9, r1)
            com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt.W(r0, r2)
            com.tplink.design.card.TPConstraintCardView r8 = r8.T()
            com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$onBindViewHolder$2 r0 = new com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$onBindViewHolder$2
            r0.<init>(r7, r9, r1)
            com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt.W(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter.onBindViewHolder(com.tplink.lib.networktoolsbox.ui.monitor.DiscoverCardAdapter$a, int):void");
    }

    @NotNull
    /* renamed from: g */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_item_discover, viewGroup, false);
        f0.o(inflate, "view");
        return new a(inflate);
    }

    public int getItemCount() {
        List<TipsCardItem> list = this.f54395b;
        if (list == null) {
            f0.S("mList");
            list = null;
        }
        return list.size();
    }

    public final void h(@NotNull List<TipsCardItem> list) {
        f0.p(list, "list");
        this.f54395b = list;
    }
}
