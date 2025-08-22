package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import sb.d;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003).?B\u0017\u0012\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f¢\u0006\u0004\b<\u0010=J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0016\u0010\f\u001a\u00020\n*\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0016\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\nJ\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\nH\u0016J\u0014\u0010!\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001fJ\u0010\u0010#\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\"J\u0010\u0010$\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\"J\u000e\u0010&\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020%R+\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00050'j\b\u0012\u0004\u0012\u00020\u0005`(8FX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u00050'j\b\u0012\u0004\u0012\u00020\u0005`(8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R$\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u00050'j\b\u0012\u0004\u0012\u00020\u0005`(8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00105\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010:\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006@"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$ViewHolder;", "viewHolder", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "clientBean", "Lkotlin/d1;", "p", "Landroid/content/Context;", "", "attrResId", "i", "context", "minute", "", "j", "Lorg/libpag/PAGView;", "pagView", "l", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "position", "onBindViewHolder", "remainTime", "r", "", "getItemId", "getItemCount", "", "clients", "s", "Landroid/view/View$OnClickListener;", "o", "q", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$a;", "n", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Lkotlin/p;", "k", "()Ljava/util/ArrayList;", "removedClients", "b", "Ljava/util/ArrayList;", "_mRemovedClients", "c", "mPriorityClients", "d", "Landroid/view/View$OnClickListener;", "mClientItemClickListener", "e", "mClientRemoveListener", "f", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$a;", "mAdaClientItemClickListener", "priorityClients", "<init>", "(Ljava/util/List;)V", "g", "ViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class ClientAccelerateAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final b f38259g = new b((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static final float f38260h = 4.0f;

    /* renamed from: i  reason: collision with root package name */
    private static final float f38261i = 16.0f;

    /* renamed from: j  reason: collision with root package name */
    private static final int f38262j = 60;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f38263k = "pag/pag_client_accelerate.pag";

    /* renamed from: l  reason: collision with root package name */
    private static sb.c f38264l;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final p f38265a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38266b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38267c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f38268d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public View.OnClickListener f38269e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a f38270f;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/x;", "I", "Lkotlin/p;", "S", "()Lk8/x;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new ClientAccelerateAdapter$ViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final x S() {
            return (x) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$a;", "", "Landroid/view/View;", "v", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$b;", "", "", "DIMENS_16", "F", "DIMENS_4", "", "PAG_CLIENT_ACCELERATE", "Ljava/lang/String;", "", "TIME_BASE_CONVERSATION", "I", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$c", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClientAccelerateAdapter f38271a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ClientSampleModel f38272b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewHolder f38273c;

        /* renamed from: d  reason: collision with root package name */
        private sb.c f38274d;

        c(ClientAccelerateAdapter clientAccelerateAdapter, ClientSampleModel clientSampleModel, ViewHolder viewHolder) {
            this.f38271a = clientAccelerateAdapter;
            this.f38272b = clientSampleModel;
            this.f38273c = viewHolder;
        }

        public void onClick(@Nullable View view) {
            if (this.f38274d == null) {
                this.f38274d = new sb.c();
            }
            if (!this.f38274d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$onBindViewHolder$1", "onClick", new Object[]{view}))) {
                this.f38271a.f38267c.remove(this.f38272b);
                this.f38271a.f38266b.add(this.f38272b);
                this.f38271a.notifyItemRemoved(this.f38273c.j());
                View.OnClickListener f10 = this.f38271a.f38269e;
                if (f10 != null) {
                    f10.onClick(view);
                }
            }
        }
    }

    public ClientAccelerateAdapter() {
        this((List) null, 1, (u) null);
    }

    public ClientAccelerateAdapter(@NotNull List<ClientSampleModel> list) {
        f0.p(list, "priorityClients");
        this.f38265a = r.a(new ClientAccelerateAdapter$removedClients$2(this));
        this.f38266b = new ArrayList<>();
        ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
        this.f38267c = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientAccelerateAdapter(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }

    private final int i(Context context, int i10) {
        if (context == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private final String j(Context context, int i10) {
        int i11;
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        if (i10 >= 60) {
            sb2.append(context.getString(c.k.homecare_qos_hour, new Object[]{String.valueOf(i10 / 60)}));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        int i12 = i10 % 60;
        if (i12 == 0) {
            if (sb2.length() == 0) {
                z10 = true;
            }
            if (z10) {
                sb2.append(i12);
            }
            String sb3 = sb2.toString();
            f0.o(sb3, "result.toString()");
            return sb3;
        }
        sb2.append(i12);
        if (i12 == 1) {
            i11 = c.k.common_unit_minute_title;
            sb2.append(context.getString(i11));
            String sb32 = sb2.toString();
            f0.o(sb32, "result.toString()");
            return sb32;
        }
        i11 = c.k.common_unit_minutes_title;
        sb2.append(context.getString(i11));
        String sb322 = sb2.toString();
        f0.o(sb322, "result.toString()");
        return sb322;
    }

    private final void l(Context context, PAGView pAGView) {
        pAGView.setComposition(PAGFile.Load(context.getResources().getAssets(), f38263k));
        pAGView.setRepeatCount(0);
        pAGView.play();
    }

    /* access modifiers changed from: private */
    public static final void m(ClientAccelerateAdapter clientAccelerateAdapter, RecyclerView.a0 a0Var, View view) {
        if (f38264l == null) {
            f38264l = new sb.c();
        }
        if (!f38264l.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(clientAccelerateAdapter, "this$0");
            f0.p(a0Var, "$viewHolder");
            a aVar = clientAccelerateAdapter.f38270f;
            if (aVar != null) {
                TPConstraintCardView tPConstraintCardView = ((ViewHolder) a0Var).S().f48611c;
                f0.o(tPConstraintCardView, "viewHolder.itemBinding.clientInfoItem");
                aVar.a(tPConstraintCardView);
            }
        }
    }

    private final void p(ViewHolder viewHolder, ClientSampleModel clientSampleModel) {
        Context context = viewHolder.f13134a.getContext();
        if (clientSampleModel.Z() == null) {
            viewHolder.S().f48613e.setVisibility(8);
            viewHolder.S().f48617i.setVisibility(8);
            return;
        }
        Integer Z = clientSampleModel.Z();
        f0.m(Z);
        if (Z.intValue() > 0) {
            Integer Z2 = clientSampleModel.Z();
            f0.m(Z2);
            int intValue = Z2.intValue() / 3600;
            viewHolder.S().f48617i.setText(context.getString(c.k.homecare_qos_hour, new Object[]{String.valueOf(intValue)}));
            int b02 = clientSampleModel.b0();
            if (clientSampleModel.b0() < 0 || b02 > intValue * 60 * 60) {
                viewHolder.S().f48613e.setVisibility(8);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getString(c.g.client_duration_remain));
                sb2.append(' ');
                f0.o(context, "context");
                sb2.append(j(context, b02 / 60));
                viewHolder.S().f48613e.setText(sb2.toString());
                viewHolder.S().f48613e.setVisibility(0);
            }
        } else {
            viewHolder.S().f48613e.setVisibility(8);
            viewHolder.S().f48617i.setText(context.getString(c.g.client_duration_always));
        }
        viewHolder.S().f48617i.setEnabled(true);
        viewHolder.S().f48617i.setVisibility(0);
    }

    public int getItemCount() {
        return this.f38267c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NotNull
    public final ArrayList<ClientSampleModel> k() {
        return (ArrayList) this.f38265a.getValue();
    }

    public final void n(@NotNull a aVar) {
        f0.p(aVar, "l");
        this.f38270f = aVar;
    }

    public final void o(@Nullable View.OnClickListener onClickListener) {
        this.f38268d = onClickListener;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        T t10;
        String str;
        f0.p(a0Var, "viewHolder");
        ViewHolder viewHolder = (ViewHolder) a0Var;
        ClientSampleModel clientSampleModel = this.f38267c.get(i10);
        f0.o(clientSampleModel, "mPriorityClients[position]");
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        Context context = viewHolder.f13134a.getContext();
        f0.o(context, "context");
        PAGView pAGView = viewHolder.S().f48615g;
        f0.o(pAGView, "holder.itemBinding.pag");
        l(context, pAGView);
        PAGView pAGView2 = viewHolder.S().f48615g;
        f0.o(pAGView2, "holder.itemBinding.pag");
        pAGView2.setVisibility(clientSampleModel2.X() ? 0 : 8);
        if (f0.g(clientSampleModel2.H(), Boolean.TRUE)) {
            TextView textView = viewHolder.S().f48614f;
            f0.o(textView, "viewHolder.itemBinding.label");
            textView.setVisibility(0);
            viewHolder.S().f48614f.setText(c.k.common_me);
        } else {
            TextView textView2 = viewHolder.S().f48614f;
            f0.o(textView2, "viewHolder.itemBinding.label");
            textView2.setVisibility(8);
        }
        p(viewHolder, clientSampleModel2);
        viewHolder.S().f48618j.setText(b7.a.b(context, clientSampleModel2.V(), clientSampleModel2.c0()));
        viewHolder.S().f48612d.setText(clientSampleModel2.T());
        viewHolder.S().f48616h.setImageResource(b7.a.d(clientSampleModel2.c0(), clientSampleModel2.X()));
        viewHolder.S().f48610b.setTag(clientSampleModel2);
        viewHolder.S().f48611c.setTag(clientSampleModel2);
        if (!g.q(context)) {
            viewHolder.S().f48610b.setOnClickListener(new c(this, clientSampleModel2, viewHolder));
            viewHolder.S().f48611c.setOnClickListener(this.f38268d);
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.S().getRoot().getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
        int b10 = i10 == getItemCount() - 1 ? com.tplink.libtputility.platform.a.b(context, 16.0f) : 0;
        int marginStart = mVar.getMarginStart();
        int i11 = mVar.topMargin;
        int marginEnd = mVar.getMarginEnd();
        mVar.setMarginStart(marginStart);
        mVar.topMargin = i11;
        mVar.setMarginEnd(marginEnd);
        mVar.bottomMargin = b10;
        viewHolder.S().getRoot().setLayoutParams(mVar);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (clientSampleModel2.Z() != null) {
            Integer Z = clientSampleModel2.Z();
            if (Z != null && Z.intValue() == -1) {
                t10 = context.getString(c.g.mp_qos_dpi_always_high_priority);
                str = "{\n                contex…h_priority)\n            }";
            } else {
                int i12 = c.g.mp_qos_dpi_high_priority_remain_time;
                Integer Z2 = clientSampleModel2.Z();
                f0.m(Z2);
                t10 = context.getString(i12, new Object[]{r(context, Z2.intValue())});
                str = "{\n                contex…uration!!))\n            }";
            }
            f0.o(t10, str);
            objectRef.element = t10;
        }
        if (g.q(context)) {
            ConstraintLayout b11 = viewHolder.S().getRoot();
            f0.o(b11, "viewHolder.itemBinding.root");
            com.tplink.design.util.accessibility.d h10 = g.g(b11).g().r(new ClientAccelerateAdapter$onBindViewHolder$2(a0Var, context, this, clientSampleModel2, objectRef)).h(new ClientAccelerateAdapter$onBindViewHolder$3(context));
            int i13 = c.k.common_delete;
            String string = context.getString(i13);
            f0.o(string, "context.getString(com.tp…n.R.string.common_delete)");
            h10.q(i13, string, new ClientAccelerateAdapter$onBindViewHolder$4(this, clientSampleModel2, viewHolder, a0Var));
            viewHolder.S().getRoot().setOnClickListener(new b(this, a0Var));
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_client_accelerate, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ccelerate, parent, false)");
        return new ViewHolder(inflate);
    }

    public final void q(@Nullable View.OnClickListener onClickListener) {
        this.f38269e = onClickListener;
    }

    @NotNull
    public final String r(@NotNull Context context, int i10) {
        String str;
        f0.p(context, "context");
        if (i10 == -1) {
            String string = context.getString(c.g.client_duration_always);
            f0.o(string, "context.getString(R.string.client_duration_always)");
            return string;
        }
        int i11 = i10 / 60;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        String str2 = "";
        if (i12 == 0) {
            str = str2;
        } else if (i12 != 1) {
            str = context.getString(c.g.mp_qos_dpi_high_priority_remain_hours, new Object[]{Integer.valueOf(i12)});
        } else {
            str = context.getString(c.g.mp_qos_dpi_high_priority_remain_hour, new Object[]{Integer.valueOf(i12)});
        }
        f0.o(str, "if (hour == 1) {\n       …in_hours, hour)\n        }");
        if (i13 != 0) {
            if (i13 != 1) {
                str2 = context.getString(c.g.mp_qos_dpi_high_priority_remain_minutes, new Object[]{Integer.valueOf(i13)});
            } else {
                str2 = context.getString(c.g.mp_qos_dpi_high_priority_remain_minute, new Object[]{Integer.valueOf(i13)});
            }
        }
        f0.o(str2, "if (minute == 1) {\n     …inutes, minute)\n        }");
        if (i12 == 0) {
            return str2;
        }
        return str + ' ' + str2;
    }

    public final void s(@NotNull List<ClientSampleModel> list) {
        f0.p(list, "clients");
        this.f38266b.clear();
        this.f38267c.clear();
        this.f38267c.addAll(list);
        notifyDataSetChanged();
    }
}
