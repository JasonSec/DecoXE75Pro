package z7;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import ub.b;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u001d\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019\u0012\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b0\u00101J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0017\u001a\u00020\fH\u0016J\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fJ\u0014\u0010\u001b\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\fJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00020\"j\b\u0012\u0004\u0012\u00020\u0002`#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00020\"j\b\u0012\u0004\u0012\u00020\u0002`#8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00064"}, d2 = {"Lz7/b;", "Lub/b;", "Lw5/a;", "Landroid/content/Context;", "context", "", "queryText", "client", "", "q", "Lcom/tplink/design/list/TPTwoLineItemView;", "view", "", "position", "Lkotlin/d1;", "p", "Landroid/view/ViewGroup;", "parent", "viewType", "Lub/c;", "i", "holder", "h", "getItemCount", "u", "", "list", "s", "o", "n", "v", "Landroid/view/View$OnClickListener;", "listener", "t", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "mClients", "g", "mOriginalClients", "I", "mAdapterType", "mSelectPosition", "j", "Landroid/view/View$OnClickListener;", "mClickListener", "adapterType", "<init>", "(Ljava/util/List;I)V", "k", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b extends ub.b<w5.a> {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f35506k = new a((u) null);

    /* renamed from: l  reason: collision with root package name */
    public static final int f35507l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f35508m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static c f35509n;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<w5.a> f35510f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<w5.a> f35511g;

    /* renamed from: h  reason: collision with root package name */
    private int f35512h;

    /* renamed from: i  reason: collision with root package name */
    private int f35513i = -1;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private View.OnClickListener f35514j;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lz7/b$a;", "", "", "ADAPTER_TYPE_NORMAL", "I", "ADAPTER_TYPE_SEARCH", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull List<w5.a> list, int i10) {
        super(list, (b.c) null);
        f0.p(list, "list");
        ArrayList<w5.a> arrayList = new ArrayList<>();
        this.f35510f = arrayList;
        ArrayList<w5.a> arrayList2 = new ArrayList<>();
        this.f35511g = arrayList2;
        this.f35512h = i10;
        arrayList.clear();
        Collection collection = list;
        arrayList.addAll(collection);
        arrayList2.clear();
        arrayList2.addAll(collection);
    }

    private final void p(TPTwoLineItemView tPTwoLineItemView, int i10) {
        int i11 = this.f35513i;
        boolean z10 = false;
        if (i10 == i11) {
            this.f35513i = -1;
            tPTwoLineItemView.setActionChecked(false);
            return;
        }
        this.f35513i = i10;
        if (i11 >= 0 && i11 < getItemCount()) {
            z10 = true;
        }
        if (z10) {
            notifyItemChanged(i11);
        }
        tPTwoLineItemView.setActionChecked(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean q(android.content.Context r8, java.lang.String r9, w5.a r10) {
        /*
            r7 = this;
            r0 = 1
            if (r9 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = r10.h()
            java.lang.String r2 = r10.f()
            java.lang.String r8 = b7.a.b(r8, r1, r2)
            r1 = 0
            r2 = 2
            r3 = 0
            if (r8 == 0) goto L_0x003d
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.lang.String r5 = "getDefault()"
            kotlin.jvm.internal.f0.o(r4, r5)
            java.lang.String r8 = r8.toLowerCase(r4)
            java.lang.String r4 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.f0.o(r8, r4)
            java.util.Locale r6 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r6, r5)
            java.lang.String r5 = r9.toLowerCase(r6)
            kotlin.jvm.internal.f0.o(r5, r4)
            boolean r8 = kotlin.text.StringsKt__StringsKt.V2(r8, r5, r3, r2, r1)
            if (r8 == 0) goto L_0x003d
            r8 = r0
            goto L_0x003e
        L_0x003d:
            r8 = r3
        L_0x003e:
            java.lang.String r10 = r10.g()
            boolean r9 = kotlin.text.StringsKt__StringsKt.V2(r10, r9, r3, r2, r1)
            if (r9 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = r8
        L_0x004a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.b.q(android.content.Context, java.lang.String, w5.a):boolean");
    }

    /* access modifiers changed from: private */
    public static final void r(b bVar, TPTwoLineItemView tPTwoLineItemView, int i10, View view) {
        if (f35509n == null) {
            f35509n = new c();
        }
        if (!f35509n.b(d.b("com/tplink/apps/feature/nat/dmz/adapter/ClientIpDeviceSearchAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            f0.o(tPTwoLineItemView, "view");
            bVar.p(tPTwoLineItemView, i10);
            View.OnClickListener onClickListener = bVar.f35514j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int getItemCount() {
        return this.f35510f.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull ub.c cVar, int i10) {
        f0.p(cVar, "holder");
        w5.a aVar = this.f35510f.get(i10);
        f0.o(aVar, "mClients[position]");
        w5.a aVar2 = aVar;
        Context context = cVar.f13134a.getContext();
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.f13134a.findViewById(b.h.item);
        TextView title = tPTwoLineItemView.getTitle();
        f0.o(context, "context");
        title.setText(b7.a.b(context, aVar2.h(), aVar2.f()));
        tPTwoLineItemView.setContentText(aVar2.g());
        tPTwoLineItemView.setStartIcon(b7.a.c(aVar2.f()));
        boolean z10 = true;
        tPTwoLineItemView.setActionChecked(i10 == this.f35513i);
        tPTwoLineItemView.getActionRadio().setClickable(false);
        cVar.f13134a.setOnClickListener(new a(this, tPTwoLineItemView, i10));
        TPListItemViewHelper itemViewHelper = tPTwoLineItemView.getItemViewHelper();
        if (i10 == this.f35510f.size() - 1) {
            z10 = false;
        }
        itemViewHelper.R(z10);
        if (this.f35512h == 0) {
            b7.a.o(cVar, i10, getItemCount(), 0);
        }
    }

    @NotNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_layout_list_item_two_line, viewGroup, false);
        f0.n(inflate, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) inflate;
        if (this.f35512h == 0) {
            int dimensionPixelOffset = tPTwoLineItemView.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16);
            ViewGroup.LayoutParams layoutParams = tPTwoLineItemView.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            tPTwoLineItemView.setLayoutParams(marginLayoutParams);
        }
        tPTwoLineItemView.setActionMode(1);
        ub.c S = ub.c.S(tPTwoLineItemView);
        f0.o(S, "getCommonViewHolder(view)");
        return S;
    }

    @Nullable
    public final String n() {
        int i10 = this.f35513i;
        if (i10 == -1) {
            return null;
        }
        return this.f35510f.get(i10).g();
    }

    public final int o() {
        return this.f35513i;
    }

    public final void s(@NotNull List<w5.a> list) {
        f0.p(list, "list");
        this.f35510f.clear();
        Collection collection = list;
        this.f35510f.addAll(collection);
        this.f35511g.clear();
        this.f35511g.addAll(collection);
    }

    public final void t(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35514j = onClickListener;
    }

    public final void u(int i10) {
        this.f35513i = i10;
        notifyDataSetChanged();
    }

    public final void v(@NotNull Context context, @Nullable String str) {
        f0.p(context, "context");
        this.f35510f.clear();
        if (TextUtils.isEmpty(str)) {
            this.f35510f.addAll(this.f35511g);
            notifyDataSetChanged();
            return;
        }
        Iterator<w5.a> it2 = this.f35511g.iterator();
        while (it2.hasNext()) {
            w5.a next = it2.next();
            f0.o(next, "client");
            if (q(context, str, next)) {
                this.f35510f.add(next);
            }
        }
        notifyDataSetChanged();
    }
}
