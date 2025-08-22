package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import ub.b;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001+B\u0015\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'¢\u0006\u0004\b)\u0010*J\"\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0002J\u001a\u0010\u0019\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001dj\b\u0012\u0004\u0012\u00020\u0002`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001dj\b\u0012\u0004\u0012\u00020\u0002`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/z;", "Lub/b;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Landroid/content/Context;", "context", "", "queryText", "clientModel", "", "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lub/c;", "i", "holder", "position", "Lkotlin/d1;", "h", "getItemCount", "selectPosition", "q", "item", "r", "s", "Lcom/tplink/apps/feature/security/norton/adapter/z$a;", "listener", "p", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "clientList", "g", "originalClients", "I", "selectClientPosition", "Lcom/tplink/apps/feature/security/norton/adapter/z$a;", "", "list", "<init>", "(Ljava/util/List;)V", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class z extends b<ClientSampleModel> {

    /* renamed from: j  reason: collision with root package name */
    private static c f39714j;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f39715f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<ClientSampleModel> f39716g;

    /* renamed from: h  reason: collision with root package name */
    private int f39717h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private a f39718i;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/z$a;", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "client", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull ClientSampleModel clientSampleModel);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(@NotNull List<ClientSampleModel> list) {
        super(list, (b.c) null);
        f0.p(list, "list");
        ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
        this.f39715f = arrayList;
        ArrayList<ClientSampleModel> arrayList2 = new ArrayList<>();
        this.f39716g = arrayList2;
        arrayList.clear();
        Collection collection = list;
        arrayList.addAll(collection);
        arrayList2.clear();
        arrayList2.addAll(collection);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean n(android.content.Context r9, java.lang.String r10, com.tplink.apps.data.client.model.ClientSampleModel r11) {
        /*
            r8 = this;
            java.lang.String r0 = r11.V()
            r1 = 1
            r2 = 2
            r3 = 0
            java.lang.String r4 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r5 = "getDefault()"
            r6 = 0
            if (r0 == 0) goto L_0x0044
            if (r9 == 0) goto L_0x001d
            java.lang.String r0 = r11.V()
            java.lang.String r7 = r11.V()
            java.lang.String r9 = b7.a.b(r9, r0, r7)
            goto L_0x001e
        L_0x001d:
            r9 = r3
        L_0x001e:
            if (r9 == 0) goto L_0x0044
            java.util.Locale r0 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.String r9 = r9.toLowerCase(r0)
            kotlin.jvm.internal.f0.o(r9, r4)
            java.util.Locale r0 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.String r0 = r10.toLowerCase(r0)
            kotlin.jvm.internal.f0.o(r0, r4)
            boolean r9 = kotlin.text.StringsKt__StringsKt.V2(r9, r0, r6, r2, r3)
            if (r9 == 0) goto L_0x0044
            r9 = r1
            goto L_0x0045
        L_0x0044:
            r9 = r6
        L_0x0045:
            java.lang.String r0 = r11.K()
            if (r0 == 0) goto L_0x0075
            java.lang.String r11 = r11.K()
            kotlin.jvm.internal.f0.m(r11)
            java.util.Locale r0 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.String r11 = r11.toLowerCase(r0)
            kotlin.jvm.internal.f0.o(r11, r4)
            java.util.Locale r0 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.String r10 = r10.toLowerCase(r0)
            kotlin.jvm.internal.f0.o(r10, r4)
            boolean r10 = kotlin.text.StringsKt__StringsKt.V2(r11, r10, r6, r2, r3)
            if (r10 == 0) goto L_0x0075
            goto L_0x0076
        L_0x0075:
            r1 = r9
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.z.n(android.content.Context, java.lang.String, com.tplink.apps.data.client.model.ClientSampleModel):boolean");
    }

    /* access modifiers changed from: private */
    public static final void o(z zVar, ClientSampleModel clientSampleModel, View view) {
        if (f39714j == null) {
            f39714j = new c();
        }
        if (!f39714j.b(d.b("com/tplink/apps/feature/security/norton/adapter/PortCheckerSearchClientListAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(zVar, "this$0");
            f0.p(clientSampleModel, "$item");
            a aVar = zVar.f39718i;
            if (aVar != null) {
                aVar.a(clientSampleModel);
            }
        }
    }

    public int getItemCount() {
        return this.f39715f.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull ub.c cVar, int i10) {
        f0.p(cVar, "holder");
        ClientSampleModel clientSampleModel = this.f39715f.get(i10);
        f0.o(clientSampleModel, "clientList[position]");
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        cVar.f13134a.setOnClickListener(new y(this, clientSampleModel2));
        View view = cVar.f13134a;
        f0.n(view, "null cannot be cast to non-null type com.tplink.design.list.TPTwoLineItemView");
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view;
        tPTwoLineItemView.setTitleText(clientSampleModel2.V());
        tPTwoLineItemView.setContentText(clientSampleModel2.K());
        tPTwoLineItemView.setActionMode(1);
        tPTwoLineItemView.getActionRadio().setClickable(false);
        if (i10 == this.f39717h) {
            tPTwoLineItemView.setActionChecked(true);
        } else {
            tPTwoLineItemView.setActionChecked(false);
        }
    }

    @NotNull
    /* renamed from: i */
    public ub.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_layout_list_item_two_line, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…  parent, false\n        )");
        ub.c S = ub.c.S(inflate);
        f0.o(S, "getCommonViewHolder(view)");
        return S;
    }

    public final void p(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39718i = aVar;
    }

    public final void q(int i10) {
        int i11 = this.f39717h;
        this.f39717h = i10;
        notifyItemChanged(i11);
        notifyItemChanged(this.f39717h);
    }

    public final void r(@NotNull ClientSampleModel clientSampleModel) {
        f0.p(clientSampleModel, "item");
        int i10 = this.f39717h;
        this.f39717h = this.f39715f.indexOf(clientSampleModel);
        notifyItemChanged(i10);
        notifyItemChanged(this.f39717h);
    }

    public final void s(@Nullable Context context, @Nullable String str) {
        this.f39715f.clear();
        if (TextUtils.isEmpty(str)) {
            this.f39715f.addAll(this.f39716g);
            notifyDataSetChanged();
            return;
        }
        Iterator<ClientSampleModel> it2 = this.f39716g.iterator();
        while (it2.hasNext()) {
            ClientSampleModel next = it2.next();
            String str2 = str == null ? "" : str;
            f0.o(next, "clientModel");
            if (n(context, str2, next)) {
                this.f39715f.add(next);
            }
        }
        notifyDataSetChanged();
    }
}
