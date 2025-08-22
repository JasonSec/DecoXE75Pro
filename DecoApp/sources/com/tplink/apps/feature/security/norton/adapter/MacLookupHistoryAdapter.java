package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.divider.MaterialDivider;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u001f \u0012\u0016\u0019B!\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter;", "Landroidx/recyclerview/widget/t;", "Lp8/a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "content", "o", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemViewType", "Landroid/content/Context;", "c", "Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$c;", "d", "Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$c;", "callback", "e", "I", "maxHistoryNum", "<init>", "(Landroid/content/Context;Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$c;I)V", "f", "a", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupHistoryAdapter extends t<p8.a, RecyclerView.a0> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f39612f = new a((u) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f39613g = "REACH_LIMIT";

    /* renamed from: h  reason: collision with root package name */
    public static final int f39614h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f39615i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static sb.c f39616j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Context f39617c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final c f39618d;

    /* renamed from: e  reason: collision with root package name */
    private final int f39619e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$a;", "", "", "EXPLANATION_TYPE", "I", "HISTORY_ITEM_TYPE", "", "REACH_LIMIT", "Ljava/lang/String;", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "I", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "tipTv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter;Landroid/view/View;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        private final TextView I;
        final /* synthetic */ MacLookupHistoryAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull MacLookupHistoryAdapter macLookupHistoryAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.J = macLookupHistoryAdapter;
            this.I = (TextView) view.findViewById(c.C0342c.explanation_tv);
        }

        public final TextView S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$c;", "", "", "mac", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a(@NotNull String str);

        void b(@NotNull View view, @NotNull String str);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$d;", "Landroidx/recyclerview/widget/j$f;", "Lp8/a;", "oldItem", "newItem", "", "e", "d", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends j.f<p8.a> {
        /* renamed from: d */
        public boolean a(@NotNull p8.a aVar, @NotNull p8.a aVar2) {
            f0.p(aVar, "oldItem");
            f0.p(aVar2, "newItem");
            return f0.g(aVar.g(), aVar2.g()) && f0.g(aVar.i(), aVar2.i()) && f0.g(aVar.j(), aVar2.j()) && aVar.h() == aVar2.h();
        }

        /* renamed from: e */
        public boolean b(@NotNull p8.a aVar, @NotNull p8.a aVar2) {
            f0.p(aVar, "oldItem");
            f0.p(aVar2, "newItem");
            return f0.g(aVar.g(), aVar2.g());
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\u000b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R\u001f\u0010\u000e\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0005\u001a\u0004\b\r\u0010\u0007R\u001f\u0010\u0014\u001a\n \u0003*\u0004\u0018\u00010\u000f0\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u001a\u001a\n \u0003*\u0004\u0018\u00010\u00150\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$e;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "I", "Landroid/widget/TextView;", "W", "()Landroid/widget/TextView;", "macTv", "J", "V", "locationTv", "K", "T", "companyTv", "Lcom/tplink/design/divider/MaterialDivider;", "L", "Lcom/tplink/design/divider/MaterialDivider;", "U", "()Lcom/tplink/design/divider/MaterialDivider;", "divider", "Landroidx/constraintlayout/widget/ConstraintLayout;", "M", "Landroidx/constraintlayout/widget/ConstraintLayout;", "S", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "bg", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter;Landroid/view/View;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public final class e extends RecyclerView.a0 {
        private final TextView I;
        private final TextView J;
        private final TextView K;
        private final MaterialDivider L;
        private final ConstraintLayout M;
        final /* synthetic */ MacLookupHistoryAdapter P;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@NotNull MacLookupHistoryAdapter macLookupHistoryAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.P = macLookupHistoryAdapter;
            this.I = (TextView) view.findViewById(c.C0342c.mac_result_tv);
            this.J = (TextView) view.findViewById(c.C0342c.location_tv);
            this.K = (TextView) view.findViewById(c.C0342c.company_tv);
            this.L = (MaterialDivider) view.findViewById(c.C0342c.item_divider);
            this.M = (ConstraintLayout) view.findViewById(c.C0342c.bg_cl);
        }

        public final ConstraintLayout S() {
            return this.M;
        }

        public final TextView T() {
            return this.K;
        }

        public final MaterialDivider U() {
            return this.L;
        }

        public final TextView V() {
            return this.J;
        }

        public final TextView W() {
            return this.I;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class f {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39620a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tplink.apps.feature.security.norton.bean.ListType[] r0 = com.tplink.apps.feature.security.norton.bean.ListType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.security.norton.bean.ListType r1 = com.tplink.apps.feature.security.norton.bean.ListType.TOP     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.feature.security.norton.bean.ListType r1 = com.tplink.apps.feature.security.norton.bean.ListType.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.feature.security.norton.bean.ListType r1 = com.tplink.apps.feature.security.norton.bean.ListType.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.feature.security.norton.bean.ListType r1 = com.tplink.apps.feature.security.norton.bean.ListType.ONLY     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f39620a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.f.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MacLookupHistoryAdapter(@NotNull Context context, @Nullable c cVar, int i10) {
        super(new d());
        f0.p(context, "context");
        this.f39617c = context;
        this.f39618d = cVar;
        this.f39619e = i10;
    }

    /* access modifiers changed from: private */
    public final String o(String str) {
        if (!(str.length() == 0) && !f0.g(str, "--")) {
            return str;
        }
        String string = this.f39617c.getString(c.k.common_unknown);
        f0.o(string, "{\n            context.ge…common_unknown)\n        }");
        return string;
    }

    /* access modifiers changed from: private */
    public static final void p(MacLookupHistoryAdapter macLookupHistoryAdapter, p8.a aVar, View view) {
        if (f39616j == null) {
            f39616j = new sb.c();
        }
        if (!f39616j.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(macLookupHistoryAdapter, "this$0");
            c cVar = macLookupHistoryAdapter.f39618d;
            if (cVar != null) {
                cVar.a(aVar.g());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean q(MacLookupHistoryAdapter macLookupHistoryAdapter, p8.a aVar, View view) {
        f0.p(macLookupHistoryAdapter, "this$0");
        c cVar = macLookupHistoryAdapter.f39618d;
        if (cVar == null) {
            return true;
        }
        f0.o(view, "it");
        cVar.b(view, aVar.g());
        return true;
    }

    public int getItemViewType(int i10) {
        return f0.g(((p8.a) f(i10)).g(), f39613g) ^ true ? 1 : 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0132  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.a0 r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r7, r0)
            boolean r0 = r7 instanceof com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.b
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x003f
            if (r0 == 0) goto L_0x0011
            com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$b r7 = (com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.b) r7
            goto L_0x0012
        L_0x0011:
            r7 = r3
        L_0x0012:
            if (r7 == 0) goto L_0x0019
            android.widget.TextView r8 = r7.S()
            goto L_0x001a
        L_0x0019:
            r8 = r3
        L_0x001a:
            if (r8 != 0) goto L_0x001d
            goto L_0x0032
        L_0x001d:
            android.content.Context r0 = r6.f39617c
            int r4 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_keep_history_num
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r5 = r6.f39619e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1[r2] = r5
            java.lang.String r0 = r0.getString(r4, r1)
            r8.setText(r0)
        L_0x0032:
            if (r7 == 0) goto L_0x0036
            android.view.View r3 = r7.f13134a
        L_0x0036:
            if (r3 != 0) goto L_0x003a
            goto L_0x014d
        L_0x003a:
            r3.setClickable(r2)
            goto L_0x014d
        L_0x003f:
            boolean r0 = r7 instanceof com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.e
            if (r0 == 0) goto L_0x0046
            com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$e r7 = (com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.e) r7
            goto L_0x0047
        L_0x0046:
            r7 = r3
        L_0x0047:
            java.lang.Object r8 = r6.f(r8)
            p8.a r8 = (p8.a) r8
            if (r7 == 0) goto L_0x0054
            android.widget.TextView r0 = r7.W()
            goto L_0x0055
        L_0x0054:
            r0 = r3
        L_0x0055:
            if (r0 != 0) goto L_0x0058
            goto L_0x005f
        L_0x0058:
            java.lang.String r4 = r8.g()
            r0.setText(r4)
        L_0x005f:
            if (r7 == 0) goto L_0x0066
            android.widget.TextView r0 = r7.T()
            goto L_0x0067
        L_0x0066:
            r0 = r3
        L_0x0067:
            java.lang.String r4 = ""
            if (r0 != 0) goto L_0x006c
            goto L_0x007a
        L_0x006c:
            java.lang.String r5 = r8.i()
            if (r5 != 0) goto L_0x0073
            r5 = r4
        L_0x0073:
            java.lang.String r5 = r6.o(r5)
            r0.setText(r5)
        L_0x007a:
            if (r7 == 0) goto L_0x0081
            android.widget.TextView r0 = r7.V()
            goto L_0x0082
        L_0x0081:
            r0 = r3
        L_0x0082:
            if (r0 != 0) goto L_0x0085
            goto L_0x0094
        L_0x0085:
            java.lang.String r5 = r8.j()
            if (r5 != 0) goto L_0x008c
            goto L_0x008d
        L_0x008c:
            r4 = r5
        L_0x008d:
            java.lang.String r4 = r6.o(r4)
            r0.setText(r4)
        L_0x0094:
            if (r7 == 0) goto L_0x00a2
            android.view.View r0 = r7.f13134a
            if (r0 == 0) goto L_0x00a2
            com.tplink.apps.feature.security.norton.adapter.a r4 = new com.tplink.apps.feature.security.norton.adapter.a
            r4.<init>(r6, r8)
            r0.setOnClickListener(r4)
        L_0x00a2:
            if (r7 == 0) goto L_0x00b0
            android.view.View r0 = r7.f13134a
            if (r0 == 0) goto L_0x00b0
            com.tplink.apps.feature.security.norton.adapter.b r4 = new com.tplink.apps.feature.security.norton.adapter.b
            r4.<init>(r6, r8)
            r0.setOnLongClickListener(r4)
        L_0x00b0:
            if (r7 == 0) goto L_0x00b6
            com.tplink.design.divider.MaterialDivider r3 = r7.U()
        L_0x00b6:
            if (r3 != 0) goto L_0x00b9
            goto L_0x00d5
        L_0x00b9:
            com.tplink.apps.feature.security.norton.bean.ListType r0 = r8.h()
            com.tplink.apps.feature.security.norton.bean.ListType r4 = com.tplink.apps.feature.security.norton.bean.ListType.MIDDLE
            if (r0 == r4) goto L_0x00cc
            com.tplink.apps.feature.security.norton.bean.ListType r0 = r8.h()
            com.tplink.apps.feature.security.norton.bean.ListType r4 = com.tplink.apps.feature.security.norton.bean.ListType.TOP
            if (r0 != r4) goto L_0x00ca
            goto L_0x00cc
        L_0x00ca:
            r0 = r2
            goto L_0x00cd
        L_0x00cc:
            r0 = r1
        L_0x00cd:
            if (r0 == 0) goto L_0x00d0
            goto L_0x00d2
        L_0x00d0:
            r2 = 8
        L_0x00d2:
            r3.setVisibility(r2)
        L_0x00d5:
            com.tplink.apps.feature.security.norton.bean.ListType r0 = r8.h()
            int[] r2 = com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.f.f39620a
            int r0 = r0.ordinal()
            r0 = r2[r0]
            if (r0 == r1) goto L_0x010e
            r1 = 2
            if (r0 == r1) goto L_0x0103
            r1 = 3
            if (r0 == r1) goto L_0x00f8
            r1 = 4
            if (r0 == r1) goto L_0x00ed
            goto L_0x011b
        L_0x00ed:
            if (r7 == 0) goto L_0x011b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.S()
            if (r0 == 0) goto L_0x011b
            int r1 = com.tplink.apps.design.c.f.mp_shape_card_background_both_corner
            goto L_0x0118
        L_0x00f8:
            if (r7 == 0) goto L_0x011b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.S()
            if (r0 == 0) goto L_0x011b
            int r1 = com.tplink.apps.design.c.f.mp_shape_card_background_no_corner
            goto L_0x0118
        L_0x0103:
            if (r7 == 0) goto L_0x011b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.S()
            if (r0 == 0) goto L_0x011b
            int r1 = com.tplink.apps.design.c.f.mp_shape_card_background_bottom_corner
            goto L_0x0118
        L_0x010e:
            if (r7 == 0) goto L_0x011b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.S()
            if (r0 == 0) goto L_0x011b
            int r1 = com.tplink.apps.design.c.f.mp_shape_card_background_top_corner
        L_0x0118:
            r0.setBackgroundResource(r1)
        L_0x011b:
            if (r7 == 0) goto L_0x014d
            android.view.View r0 = r7.f13134a
            if (r0 == 0) goto L_0x014d
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            if (r0 == 0) goto L_0x014d
            com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$onBindViewHolder$3 r1 = new com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$onBindViewHolder$3
            r1.<init>(r6, r8)
            com.tplink.design.util.accessibility.d r0 = r0.r(r1)
            if (r0 == 0) goto L_0x014d
            int r1 = com.tplink.apps.design.c.k.common_delete
            android.content.Context r2 = r6.f39617c
            java.lang.String r2 = r2.getString(r1)
            java.lang.String r3 = "context.getString(com.tp…n.R.string.common_delete)"
            kotlin.jvm.internal.f0.o(r2, r3)
            com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$onBindViewHolder$4 r3 = new com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter$onBindViewHolder$4
            r3.<init>(r6, r7, r8)
            com.tplink.design.util.accessibility.d r7 = r0.q(r1, r2, r3)
            if (r7 == 0) goto L_0x014d
            r7.g()
        L_0x014d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == 0) {
            View inflate = LayoutInflater.from(this.f39617c).inflate(c.d.mp_hs_security_norton_item_history_explanation, viewGroup, false);
            f0.o(inflate, "from(context)\n          …                        )");
            return new b(this, inflate);
        }
        View inflate2 = LayoutInflater.from(this.f39617c).inflate(c.d.mp_hs_security_norton_item_mac_lookup_history, viewGroup, false);
        f0.o(inflate2, "from(context)\n          …                        )");
        return new e(this, inflate2);
    }
}
