package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.NetworkPsw;
import com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.data.security.norton.model.PswStrengthLevel;
import com.tplink.apps.data.security.norton.model.WirelessType;
import com.tplink.apps.feature.security.norton.adapter.NortonRiskEncryptionIndicatorAdapter;
import com.tplink.apps.feature.security.norton.adapter.NortonRiskPswIndicatorAdapter;
import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType;
import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.view.b2;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.n;
import q8.o;
import q8.q;
import q8.s;
import q8.t;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\t+17;ABCDEB\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010>\u001a\u00020:¢\u0006\u0004\b?\u0010@J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0003J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0004H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0014\u0010)\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&R\u001b\u0010/\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R$\u00109\u001a\u0012\u0012\u0004\u0012\u00020'05j\b\u0012\u0004\u0012\u00020'`68\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006F"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "holder", "", "position", "Lkotlin/d1;", "G", "w", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "u", "Landroid/content/Context;", "context", "", "t", "x", "y", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$f;", "it", "C", "E", "v", "H", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$h;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "q", "Landroid/view/View;", "view", "O", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "getItemCount", "onBindViewHolder", "getItemViewType", "", "Lp8/b;", "list", "N", "Lcom/tplink/apps/feature/security/norton/view/a;", "a", "Lkotlin/p;", "r", "()Lcom/tplink/apps/feature/security/norton/view/a;", "horizontalSpaceItemDecoration", "Lcom/tplink/apps/feature/security/norton/view/b2;", "b", "s", "()Lcom/tplink/apps/feature/security/norton/view/b2;", "verticalSpaceItemDecoration", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "items", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$i;", "d", "Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$i;", "onItemClickListener", "listener", "<init>", "(Landroid/content/Context;Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$i;)V", "e", "f", "g", "h", "i", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonSecurityAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f39631e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    private static final float f39632f = 9.0f;

    /* renamed from: g  reason: collision with root package name */
    private static final float f39633g = 8.0f;

    /* renamed from: h  reason: collision with root package name */
    private static sb.c f39634h;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final p f39635a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f39636b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<p8.b> f39637c = new ArrayList<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public i f39638d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$a;", "", "", "HORIZON_SPACE", "F", "VERTICAL_SPACE", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B#\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$b;", "Landroidx/recyclerview/widget/j$b;", "", "e", "d", "oldItemPosition", "newItemPosition", "", "b", "a", "", "Lp8/b;", "Ljava/util/List;", "mOldList", "mNewList", "<init>", "(Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter;Ljava/util/List;Ljava/util/List;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends j.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<p8.b> f39639a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<p8.b> f39640b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ NortonSecurityAdapter f39641c;

        public b(@NotNull NortonSecurityAdapter nortonSecurityAdapter, @NotNull List<p8.b> list, List<p8.b> list2) {
            f0.p(list, "mOldList");
            f0.p(list2, "mNewList");
            this.f39641c = nortonSecurityAdapter;
            this.f39639a = list;
            this.f39640b = list2;
        }

        public boolean a(int i10, int i11) {
            return f0.g(this.f39639a.get(i10).e(), this.f39640b.get(i11).e());
        }

        public boolean b(int i10, int i11) {
            return this.f39639a.get(i10).f() == this.f39640b.get(i11).f();
        }

        public int d() {
            return this.f39640b.size();
        }

        public int e() {
            return this.f39639a.size();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/n;", "I", "Lq8/n;", "S", "()Lq8/n;", "T", "(Lq8/n;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends RecyclerView.a0 {
        @NotNull
        private n I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull n nVar) {
            super(nVar.getRoot());
            f0.p(nVar, "itemBinding");
            this.I = nVar;
        }

        @NotNull
        public final n S() {
            return this.I;
        }

        public final void T(@NotNull n nVar) {
            f0.p(nVar, "<set-?>");
            this.I = nVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$d;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/o;", "I", "Lq8/o;", "S", "()Lq8/o;", "T", "(Lq8/o;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends RecyclerView.a0 {
        @NotNull
        private o I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(@NotNull o oVar) {
            super(oVar.getRoot());
            f0.p(oVar, "itemBinding");
            this.I = oVar;
        }

        @NotNull
        public final o S() {
            return this.I;
        }

        public final void T(@NotNull o oVar) {
            f0.p(oVar, "<set-?>");
            this.I = oVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$e;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/q;", "I", "Lq8/q;", "S", "()Lq8/q;", "T", "(Lq8/q;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends RecyclerView.a0 {
        @NotNull
        private q I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@NotNull q qVar) {
            super(qVar.getRoot());
            f0.p(qVar, "itemBinding");
            this.I = qVar;
        }

        @NotNull
        public final q S() {
            return this.I;
        }

        public final void T(@NotNull q qVar) {
            f0.p(qVar, "<set-?>");
            this.I = qVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$f;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/s;", "I", "Lq8/s;", "S", "()Lq8/s;", "T", "(Lq8/s;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends RecyclerView.a0 {
        @NotNull
        private s I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(@NotNull s sVar) {
            super(sVar.getRoot());
            f0.p(sVar, "itemBinding");
            this.I = sVar;
        }

        @NotNull
        public final s S() {
            return this.I;
        }

        public final void T(@NotNull s sVar) {
            f0.p(sVar, "<set-?>");
            this.I = sVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$g;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/t;", "I", "Lq8/t;", "S", "()Lq8/t;", "T", "(Lq8/t;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends RecyclerView.a0 {
        @NotNull
        private t I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(@NotNull t tVar) {
            super(tVar.getRoot());
            f0.p(tVar, "itemBinding");
            this.I = tVar;
        }

        @NotNull
        public final t S() {
            return this.I;
        }

        public final void T(@NotNull t tVar) {
            f0.p(tVar, "<set-?>");
            this.I = tVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$h;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/u;", "I", "Lq8/u;", "S", "()Lq8/u;", "T", "(Lq8/u;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends RecyclerView.a0 {
        @NotNull
        private q8.u I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(@NotNull q8.u uVar) {
            super(uVar.getRoot());
            f0.p(uVar, "itemBinding");
            this.I = uVar;
        }

        @NotNull
        public final q8.u S() {
            return this.I;
        }

        public final void T(@NotNull q8.u uVar) {
            f0.p(uVar, "<set-?>");
            this.I = uVar;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0004H&J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$i;", "", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "a", "b", "e", "d", "g", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "", "tipsNum", "f", "c", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface i {
        void a(@NotNull WirelessType wirelessType);

        void b(@NotNull WirelessType wirelessType);

        void c(@Nullable NortonSecurityTip nortonSecurityTip);

        void d();

        void e();

        void f(@NotNull NortonSecurityTip nortonSecurityTip, int i10);

        void g();
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class j {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39642a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f39643b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f39644c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f39645d;

        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|(2:15|16)|17|19|20|21|22|23|24|(2:25|26)|27|29|30|31|32|33|35|36|37|38|39|41) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|19|20|21|22|23|24|(2:25|26)|27|29|30|31|32|33|35|36|37|38|39|41) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0055 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0087 */
        static {
            /*
                com.tplink.apps.data.security.norton.model.WirelessType[] r0 = com.tplink.apps.data.security.norton.model.WirelessType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.security.norton.model.WirelessType r2 = com.tplink.apps.data.security.norton.model.WirelessType._24G     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.security.norton.model.WirelessType r3 = com.tplink.apps.data.security.norton.model.WirelessType._5G     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.security.norton.model.WirelessType r4 = com.tplink.apps.data.security.norton.model.WirelessType._5G1     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.tplink.apps.data.security.norton.model.WirelessType r5 = com.tplink.apps.data.security.norton.model.WirelessType._5G2     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.apps.data.security.norton.model.WirelessType r5 = com.tplink.apps.data.security.norton.model.WirelessType._GUEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r6 = 5
                r0[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f39642a = r0
                com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType[] r0 = com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType r5 = com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType.NETWORK_TYPE     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r0[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType r5 = com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType.PSW_TYPE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r5] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType r5 = com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType.TPLINK_ID_BIND_TYPE     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r0[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType r3 = com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType.TWOFA_TYPE     // Catch:{ NoSuchFieldError -> 0x005d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x005d }
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x005d }
            L_0x005d:
                f39643b = r0
                com.tplink.apps.data.security.norton.model.PswStrengthLevel[] r0 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.PswStrengthLevel r3 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.POOR     // Catch:{ NoSuchFieldError -> 0x006e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.tplink.apps.data.security.norton.model.PswStrengthLevel r3 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.NO_PSW     // Catch:{ NoSuchFieldError -> 0x0076 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0076 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0076 }
            L_0x0076:
                f39644c = r0
                com.tplink.apps.data.security.norton.model.NortonSecurityTip[] r0 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.NortonSecurityTip r3 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.RealTimeThreatProtection     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                com.tplink.apps.data.security.norton.model.NortonSecurityTip r1 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.SecurityVPN     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                f39645d = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter.j.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$k", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$b;", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class k implements NortonRiskEncryptionIndicatorAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NortonSecurityAdapter f39646a;

        k(NortonSecurityAdapter nortonSecurityAdapter) {
            this.f39646a = nortonSecurityAdapter;
        }

        public void a(@NotNull WirelessType wirelessType) {
            f0.p(wirelessType, "wirelessType");
            i o10 = this.f39646a.f39638d;
            if (o10 != null) {
                o10.a(wirelessType);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter$l", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$b;", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class l implements NortonRiskPswIndicatorAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NortonSecurityAdapter f39647a;

        l(NortonSecurityAdapter nortonSecurityAdapter) {
            this.f39647a = nortonSecurityAdapter;
        }

        public void b(@NotNull WirelessType wirelessType) {
            f0.p(wirelessType, "wirelessType");
            i o10 = this.f39647a.f39638d;
            if (o10 != null) {
                o10.b(wirelessType);
            }
        }
    }

    public NortonSecurityAdapter(@NotNull Context context, @NotNull i iVar) {
        f0.p(context, "context");
        f0.p(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39635a = r.a(new NortonSecurityAdapter$horizontalSpaceItemDecoration$2(context));
        this.f39636b = r.a(new NortonSecurityAdapter$verticalSpaceItemDecoration$2(context));
        this.f39638d = iVar;
    }

    /* access modifiers changed from: private */
    public static final void A(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindRisksViewHolder$lambda$6$lambda$4", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            i iVar = nortonSecurityAdapter.f39638d;
            if (iVar != null) {
                iVar.g();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void B(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindRisksViewHolder$lambda$6$lambda$5", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            i iVar = nortonSecurityAdapter.f39638d;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007a, code lost:
        if (r8 != null) goto L_0x007f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void C(com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter.f r7, int r8) {
        /*
            r6 = this;
            q8.s r0 = r7.S()
            android.widget.TextView r0 = r0.f51785d
            r1 = 8
            r0.setVisibility(r1)
            q8.s r0 = r7.S()
            android.widget.ProgressBar r0 = r0.f51784c
            r0.setVisibility(r1)
            q8.s r0 = r7.S()
            android.widget.ImageView r0 = r0.f51789h
            int r1 = com.tplink.apps.feature.security.norton.c.b.mp_hs_security_norton_svg_norton_security_column_encryption
            r0.setImageResource(r1)
            java.util.ArrayList<p8.b> r0 = r6.f39637c
            java.lang.Object r8 = r0.get(r8)
            p8.b r8 = (p8.b) r8
            p8.c r8 = r8.e()
            com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo r8 = r8.h()
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L_0x007d
            com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo r8 = r8.u()
            if (r8 == 0) goto L_0x007d
            java.util.List r8 = r8.f()
            if (r8 == 0) goto L_0x007d
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L_0x0045:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L_0x0071
            java.lang.Object r2 = r8.next()
            r3 = r2
            com.tplink.apps.data.security.norton.model.NetworkEncryption r3 = (com.tplink.apps.data.security.norton.model.NetworkEncryption) r3
            com.tplink.apps.data.security.norton.model.EncryptionMode r4 = r3.i()
            com.tplink.apps.data.security.norton.model.EncryptionMode r5 = com.tplink.apps.data.security.norton.model.EncryptionMode.NONE
            if (r4 == r5) goto L_0x006d
            com.tplink.apps.data.security.norton.model.EncryptionMode r4 = r3.i()
            com.tplink.apps.data.security.norton.model.EncryptionMode r5 = com.tplink.apps.data.security.norton.model.EncryptionMode.WPA3_OWE
            if (r4 == r5) goto L_0x006d
            com.tplink.apps.data.security.norton.model.EncryptionMode r3 = r3.i()
            com.tplink.apps.data.security.norton.model.EncryptionMode r4 = com.tplink.apps.data.security.norton.model.EncryptionMode.WEP
            if (r3 != r4) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r3 = r0
            goto L_0x006e
        L_0x006d:
            r3 = r1
        L_0x006e:
            if (r3 == 0) goto L_0x0045
            goto L_0x0072
        L_0x0071:
            r2 = 0
        L_0x0072:
            com.tplink.apps.data.security.norton.model.NetworkEncryption r2 = (com.tplink.apps.data.security.norton.model.NetworkEncryption) r2
            if (r2 == 0) goto L_0x007d
            com.tplink.apps.data.security.norton.model.WirelessType r8 = r2.k()
            if (r8 == 0) goto L_0x007d
            goto L_0x007f
        L_0x007d:
            com.tplink.apps.data.security.norton.model.WirelessType r8 = com.tplink.apps.data.security.norton.model.WirelessType._24G
        L_0x007f:
            q8.s r2 = r7.S()
            com.tplink.design.card.TPConstraintCardView r2 = r2.f51786e
            android.content.Context r2 = r2.getContext()
            int r3 = r6.u(r8)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "it.itemBinding.risksCcv.…TypeString(wirelessType))"
            kotlin.jvm.internal.f0.o(r2, r3)
            q8.s r3 = r7.S()
            com.tplink.design.card.TPConstraintCardView r3 = r3.f51786e
            android.content.Context r3 = r3.getContext()
            int r4 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_security_network_encryption_result_bad
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = r3.getString(r4, r1)
            java.lang.String r1 = "it.itemBinding.risksCcv.…wirelessTypeStr\n        )"
            kotlin.jvm.internal.f0.o(r0, r1)
            q8.s r1 = r7.S()
            android.widget.TextView r1 = r1.f51788g
            r1.setText(r0)
            q8.s r1 = r7.S()
            android.widget.TextView r1 = r1.f51783b
            int r2 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_security_change_it
            r1.setText(r2)
            q8.s r1 = r7.S()
            com.tplink.design.card.TPConstraintCardView r1 = r1.f51786e
            com.tplink.apps.feature.security.norton.adapter.n r2 = new com.tplink.apps.feature.security.norton.adapter.n
            r2.<init>(r6, r8)
            r1.setOnClickListener(r2)
            q8.s r8 = r7.S()
            com.tplink.design.card.TPConstraintCardView r8 = r8.getRoot()
            java.lang.String r1 = "it.itemBinding.root"
            kotlin.jvm.internal.f0.o(r8, r1)
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r8)
            com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter$onBindRisksViewHolderNetworkType$2 r1 = new com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter$onBindRisksViewHolderNetworkType$2
            r1.<init>(r0, r7)
            r8.r(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter.C(com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter$f, int):void");
    }

    /* access modifiers changed from: private */
    public static final void D(NortonSecurityAdapter nortonSecurityAdapter, WirelessType wirelessType, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindRisksViewHolderNetworkType$lambda$8", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            f0.p(wirelessType, "$wirelessType");
            i iVar = nortonSecurityAdapter.f39638d;
            if (iVar != null) {
                iVar.a(wirelessType);
            }
        }
    }

    private final void E(f fVar, int i10) {
        PswStrengthLevel pswStrengthLevel;
        WirelessType wirelessType;
        NortonSecurityPswInfo v10;
        List<NetworkPsw> f10;
        NetworkPsw networkPsw;
        NortonSecurityPswInfo v11;
        List<NetworkPsw> f11;
        NetworkPsw networkPsw2;
        fVar.S().f51785d.setVisibility(0);
        fVar.S().f51784c.setVisibility(0);
        NortonSecurityScanInfo h10 = this.f39637c.get(i10).e().h();
        if (h10 == null || (v11 = h10.v()) == null || (f11 = v11.f()) == null || (networkPsw2 = f11.get(0)) == null || (pswStrengthLevel = networkPsw2.i()) == null) {
            pswStrengthLevel = PswStrengthLevel.POOR;
        }
        int i11 = j.f39644c[pswStrengthLevel.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                fVar.S().f51785d.setVisibility(8);
            } else {
                fVar.S().f51785d.setText(c.g.mp_hs_security_norton_security_no_psw);
            }
            fVar.S().f51784c.setVisibility(8);
        } else {
            fVar.S().f51785d.setText(c.g.mp_hs_security_norton_security_psw_strength_poor);
            fVar.S().f51784c.setVisibility(0);
        }
        fVar.S().f51789h.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_psw);
        NortonSecurityScanInfo h11 = this.f39637c.get(i10).e().h();
        if (h11 == null || (v10 = h11.v()) == null || (f10 = v10.f()) == null || (networkPsw = f10.get(0)) == null || (wirelessType = networkPsw.k()) == null) {
            wirelessType = WirelessType._24G;
        }
        Context context = fVar.S().f51786e.getContext();
        f0.o(context, "it.itemBinding.risksCcv.context");
        String t10 = t(context, wirelessType);
        String string = fVar.S().f51786e.getContext().getString(c.g.mp_hs_security_norton_security_psw_strength_result_bad, new Object[]{t10});
        f0.o(string, "it.itemBinding.risksCcv.…elessNetworkStr\n        )");
        fVar.S().f51788g.setText(string);
        fVar.S().f51783b.setText(c.g.mp_hs_security_norton_security_change_it);
        fVar.S().f51786e.setOnClickListener(new h(this, wirelessType));
        TPConstraintCardView b10 = fVar.S().getRoot();
        f0.o(b10, "it.itemBinding.root");
        com.tplink.design.util.accessibility.g.g(b10).r(new NortonSecurityAdapter$onBindRisksViewHolderPswType$2(fVar, string));
    }

    /* access modifiers changed from: private */
    public static final void F(NortonSecurityAdapter nortonSecurityAdapter, WirelessType wirelessType, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindRisksViewHolderPswType$lambda$9", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            f0.p(wirelessType, "$wirelessType");
            i iVar = nortonSecurityAdapter.f39638d;
            if (iVar != null) {
                iVar.b(wirelessType);
            }
        }
    }

    private final void G(RecyclerView.a0 a0Var, int i10) {
        g gVar = a0Var instanceof g ? (g) a0Var : null;
        if (gVar != null) {
            TPTextView tPTextView = gVar.S().f51791b;
            String j10 = this.f39637c.get(i10).e().j();
            if (j10 == null) {
                j10 = "";
            }
            tPTextView.setText(j10);
        }
    }

    private final void H(RecyclerView.a0 a0Var, int i10) {
        NortonSecurityTip nortonSecurityTip;
        h hVar = a0Var instanceof h ? (h) a0Var : null;
        if (hVar != null) {
            Context context = hVar.S().f51794c.getContext();
            NortonSecurityTip i11 = this.f39637c.get(i10).e().i();
            int i12 = i11 == null ? -1 : j.f39645d[i11.ordinal()];
            if (i12 == 1) {
                hVar.S().f51797f.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_tips_realtime);
                hVar.S().f51798g.setText(c.g.mp_hs_security_norton_security_tips_real_time);
                hVar.S().f51795d.setOnClickListener(new i(this));
                hVar.S().f51796e.setText(c.g.mp_hs_security_norton_security_tips_real_time_content);
                nortonSecurityTip = NortonSecurityTip.RealTimeThreatProtection;
            } else if (i12 != 2) {
                hVar.S().f51797f.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_tips_firewall);
                hVar.S().f51798g.setText(c.g.mp_hs_security_norton_security_tips_firewall);
                hVar.S().f51795d.setOnClickListener(new k(this));
                hVar.S().f51796e.setText(c.g.mp_hs_security_norton_security_tips_firewall_content);
                nortonSecurityTip = NortonSecurityTip.SmartFirewall;
            } else {
                hVar.S().f51797f.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_tips_vpn);
                hVar.S().f51798g.setText(c.g.mp_hs_security_norton_security_tips_vpn);
                hVar.S().f51795d.setOnClickListener(new j(this));
                hVar.S().f51796e.setText(c.g.mp_hs_security_norton_security_tips_vpn_content);
                nortonSecurityTip = NortonSecurityTip.SecurityVPN;
            }
            q(hVar, nortonSecurityTip);
            TPConstraintCardView tPConstraintCardView = hVar.S().f51794c;
            f0.o(tPConstraintCardView, "it.itemBinding.tipCcv");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g();
            f0.o(context, "context");
            if (com.tplink.design.util.accessibility.g.q(context)) {
                hVar.S().f51794c.setTag(this.f39637c.get(((h) a0Var).m()));
                hVar.S().f51794c.setOnClickListener(new l(this));
                hVar.S().f51799h.setClickable(false);
                return;
            }
            hVar.S().f51799h.setTag(this.f39637c.get(((h) a0Var).m()));
            hVar.S().f51799h.setOnClickListener(new m(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void I(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindTipsViewHolder$lambda$16$lambda$11", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            f0.o(view, "view");
            nortonSecurityAdapter.O(view, NortonSecurityTip.RealTimeThreatProtection);
        }
    }

    /* access modifiers changed from: private */
    public static final void J(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindTipsViewHolder$lambda$16$lambda$12", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            f0.o(view, "view");
            nortonSecurityAdapter.O(view, NortonSecurityTip.SecurityVPN);
        }
    }

    /* access modifiers changed from: private */
    public static final void K(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindTipsViewHolder$lambda$16$lambda$13", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            f0.o(view, "view");
            nortonSecurityAdapter.O(view, NortonSecurityTip.SmartFirewall);
        }
    }

    /* access modifiers changed from: private */
    public static final void L(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        i iVar;
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindTipsViewHolder$lambda$16$lambda$14", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            Object tag = view.getTag();
            if ((tag instanceof p8.b) && (iVar = nortonSecurityAdapter.f39638d) != null) {
                iVar.c(((p8.b) tag).e().i());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void M(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        i iVar;
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindTipsViewHolder$lambda$16$lambda$15", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            Object tag = view.getTag();
            if ((tag instanceof p8.b) && (iVar = nortonSecurityAdapter.f39638d) != null) {
                iVar.c(((p8.b) tag).e().i());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void O(View view, NortonSecurityTip nortonSecurityTip) {
        NortonSecurityTip nortonSecurityTip2 = nortonSecurityTip;
        ArrayList<p8.b> arrayList = this.f39637c;
        ArrayList arrayList2 = new ArrayList();
        for (T next : arrayList) {
            p8.b bVar = (p8.b) next;
            if (!(bVar.f() == NortonSecurityViewHolderType.TIPS || bVar.f() == NortonSecurityViewHolderType.TIPS_SUB_TITLE)) {
                arrayList2.add(next);
            }
        }
        List Q5 = CollectionsKt___CollectionsKt.Q5(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(Q5);
        ArrayList<p8.b> arrayList5 = this.f39637c;
        ArrayList<p8.b> arrayList6 = new ArrayList<>();
        for (T next2 : arrayList5) {
            if (((p8.b) next2).f() == NortonSecurityViewHolderType.TIPS) {
                arrayList6.add(next2);
            }
        }
        for (p8.b bVar2 : arrayList6) {
            if (bVar2.e().i() != nortonSecurityTip2) {
                NortonSecurityViewHolderType nortonSecurityViewHolderType = NortonSecurityViewHolderType.TIPS;
                NortonSecurityScanInfo nortonSecurityScanInfo = r12;
                NortonSecurityScanInfo nortonSecurityScanInfo2 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
                arrayList3.add(new p8.b(nortonSecurityViewHolderType, new p8.c(nortonSecurityScanInfo, bVar2.e().i(), (String) null, (NortonSecurityViewHolderIconType) null)));
            }
        }
        int size = arrayList3.size();
        if (!arrayList3.isEmpty()) {
            String string = size == 1 ? view.getContext().getString(c.g.mp_hs_security_norton_security_scan_result_tip, new Object[]{1}) : view.getContext().getString(c.g.mp_hs_security_norton_security_scan_result_tips, new Object[]{Integer.valueOf(size)});
            f0.o(string, "if (currentTipsNum == 1)…      )\n                }");
            NortonSecurityViewHolderType nortonSecurityViewHolderType2 = NortonSecurityViewHolderType.TIPS_SUB_TITLE;
            NortonSecurityScanInfo nortonSecurityScanInfo3 = r10;
            NortonSecurityScanInfo nortonSecurityScanInfo4 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
            arrayList4.add(new p8.b(nortonSecurityViewHolderType2, new p8.c(nortonSecurityScanInfo3, (NortonSecurityTip) null, string, (NortonSecurityViewHolderIconType) null)));
            arrayList4.addAll(arrayList3);
        }
        N(arrayList4);
        i iVar = this.f39638d;
        if (iVar != null) {
            iVar.f(nortonSecurityTip2, size);
        }
    }

    private final void q(h hVar, NortonSecurityTip nortonSecurityTip) {
        Context context = hVar.f13134a.getContext();
        f0.o(context, "context");
        if (com.tplink.design.util.accessibility.g.q(context)) {
            hVar.S().f51795d.setOnClickListener((View.OnClickListener) null);
            TPConstraintCardView tPConstraintCardView = hVar.S().f51794c;
            f0.o(tPConstraintCardView, "holder.itemBinding.tipCcv");
            com.tplink.design.util.accessibility.d r10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new NortonSecurityAdapter$bindAccessibility$1(hVar));
            int i10 = c.g.mp_hs_security_norton_ada_dismiss;
            String string = context.getString(i10);
            f0.o(string, "context.getString(R.stri…urity_norton_ada_dismiss)");
            r10.q(i10, string, new NortonSecurityAdapter$bindAccessibility$2(this, hVar, nortonSecurityTip));
        }
    }

    private final com.tplink.apps.feature.security.norton.view.a r() {
        return (com.tplink.apps.feature.security.norton.view.a) this.f39635a.getValue();
    }

    private final b2 s() {
        return (b2) this.f39636b.getValue();
    }

    private final String t(Context context, WirelessType wirelessType) {
        String str;
        int i10 = j.f39642a[wirelessType.ordinal()];
        if (i10 == 1) {
            str = context.getString(c.g.mp_hs_security_norton_security_network, new Object[]{context.getString(c.g.mp_hs_security_norton_security_24g)});
        } else if (i10 == 2) {
            str = context.getString(c.g.mp_hs_security_norton_security_network, new Object[]{context.getString(c.g.mp_hs_security_norton_security_5g)});
        } else if (i10 == 3) {
            str = context.getString(c.g.mp_hs_security_norton_security_network, new Object[]{context.getString(c.g.mp_hs_security_norton_security_5g1)});
        } else if (i10 == 4) {
            str = context.getString(c.g.mp_hs_security_norton_security_network, new Object[]{context.getString(c.g.mp_hs_security_norton_security_5g2)});
        } else if (i10 != 5) {
            str = context.getString(c.g.mp_hs_security_norton_security_network, new Object[]{context.getString(c.g.mp_hs_security_norton_security_smart)});
        } else {
            String string = context.getString(c.g.mp_hs_security_norton_security_guest_network);
            f0.o(string, "{\n                contex…st_network)\n            }");
            return string;
        }
        f0.o(str, "{\n                contex…          )\n            }");
        return str;
    }

    @StringRes
    private final int u(WirelessType wirelessType) {
        int i10 = j.f39642a[wirelessType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? c.g.mp_hs_security_norton_security_smart : c.g.mp_hs_security_norton_security_guest : c.g.mp_hs_security_norton_security_5g2 : c.g.mp_hs_security_norton_security_5g1 : c.g.mp_hs_security_norton_security_5g : c.g.mp_hs_security_norton_security_24g;
    }

    private final void v(RecyclerView.a0 a0Var, int i10) {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        c cVar = a0Var instanceof c ? (c) a0Var : null;
        if (cVar != null) {
            Context context = cVar.S().f51751b.getContext();
            NortonSecurityViewHolderIconType g10 = this.f39637c.get(i10).e().g();
            int i11 = g10 == null ? -1 : j.f39643b[g10.ordinal()];
            if (i11 == 1) {
                cVar.S().f51754e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_encryption);
                cVar.S().f51753d.setText(c.g.mp_hs_security_norton_security_network_encryption_result_good);
                TPConstraintCardView tPConstraintCardView = cVar.S().f51751b;
                f0.o(tPConstraintCardView, "it.itemBinding.noRisksCcv");
                dVar = com.tplink.design.util.accessibility.g.g(tPConstraintCardView);
                aVar = new NortonSecurityAdapter$onBindNoRisksViewHolder$1$1(context);
            } else if (i11 == 2) {
                cVar.S().f51754e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_psw);
                cVar.S().f51753d.setText(c.g.mp_hs_security_norton_security_psw_strength_result_good);
                TPConstraintCardView tPConstraintCardView2 = cVar.S().f51751b;
                f0.o(tPConstraintCardView2, "it.itemBinding.noRisksCcv");
                dVar = com.tplink.design.util.accessibility.g.g(tPConstraintCardView2);
                aVar = new NortonSecurityAdapter$onBindNoRisksViewHolder$1$2(context);
            } else if (i11 == 3) {
                cVar.S().f51754e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_id);
                cVar.S().f51753d.setText(c.g.mp_hs_security_norton_security_bound_tplink_id_result_good);
                TPConstraintCardView tPConstraintCardView3 = cVar.S().f51751b;
                f0.o(tPConstraintCardView3, "it.itemBinding.noRisksCcv");
                dVar = com.tplink.design.util.accessibility.g.g(tPConstraintCardView3);
                aVar = new NortonSecurityAdapter$onBindNoRisksViewHolder$1$3(context);
            } else if (i11 != 4) {
                cVar.S().f51754e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_login);
                cVar.S().f51753d.setText(c.g.mp_hs_security_norton_security_login_result_bad);
                TPConstraintCardView tPConstraintCardView4 = cVar.S().f51751b;
                f0.o(tPConstraintCardView4, "it.itemBinding.noRisksCcv");
                com.tplink.design.util.accessibility.g.g(tPConstraintCardView4).g();
                return;
            } else {
                cVar.S().f51754e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_2fa);
                cVar.S().f51753d.setText(c.g.mp_hs_security_norton_security_2fa_result_good);
                TPConstraintCardView tPConstraintCardView5 = cVar.S().f51751b;
                f0.o(tPConstraintCardView5, "it.itemBinding.noRisksCcv");
                dVar = com.tplink.design.util.accessibility.g.g(tPConstraintCardView5);
                aVar = new NortonSecurityAdapter$onBindNoRisksViewHolder$1$4(context);
            }
            dVar.r(aVar);
        }
    }

    private final void w(RecyclerView.a0 a0Var, int i10) {
        List list;
        NortonSecurityNetworkInfo u10;
        d dVar = a0Var instanceof d ? (d) a0Var : null;
        if (dVar != null) {
            dVar.S().f51758d.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_encryption);
            dVar.S().f51759e.setText(c.g.mp_hs_security_norton_security_network_encryption);
            Context context = dVar.S().f51757c.getContext();
            TPConstraintCardView tPConstraintCardView = dVar.S().f51757c;
            f0.o(tPConstraintCardView, "it.itemBinding.encryptionCcv");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new NortonSecurityAdapter$onBindRiskEncryptionViewHolder$1$1(context));
            NortonSecurityScanInfo h10 = this.f39637c.get(i10).e().h();
            if (h10 == null || (u10 = h10.u()) == null || (list = u10.f()) == null) {
                list = new ArrayList();
            }
            NortonRiskEncryptionIndicatorAdapter nortonRiskEncryptionIndicatorAdapter = new NortonRiskEncryptionIndicatorAdapter(list);
            nortonRiskEncryptionIndicatorAdapter.k(new k(this));
            dVar.S().f51760f.setNestedScrollingEnabled(false);
            dVar.S().f51760f.setAdapter(nortonRiskEncryptionIndicatorAdapter);
            if (r8.b.c(dVar.S().f51760f.getContext(), 0.0f, 1, (Object) null)) {
                dVar.S().f51760f.setLayoutManager(new GridLayoutManager(dVar.S().f51760f.getContext(), 1));
            } else {
                dVar.S().f51760f.addItemDecoration(r());
            }
            dVar.S().f51760f.addItemDecoration(s());
        }
    }

    private final void x(RecyclerView.a0 a0Var, int i10) {
        List list;
        NortonSecurityPswInfo v10;
        e eVar = a0Var instanceof e ? (e) a0Var : null;
        if (eVar != null) {
            eVar.S().f51772e.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_psw);
            eVar.S().f51773f.setText(c.g.mp_hs_security_norton_security_psw_strength);
            Context context = eVar.S().f51771d.getContext();
            TPConstraintCardView tPConstraintCardView = eVar.S().f51771d;
            f0.o(tPConstraintCardView, "it.itemBinding.pswCcv");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).r(new NortonSecurityAdapter$onBindRiskPswViewHolder$1$1(context));
            NortonSecurityScanInfo h10 = this.f39637c.get(i10).e().h();
            if (h10 == null || (v10 = h10.v()) == null || (list = v10.f()) == null) {
                list = new ArrayList();
            }
            NortonRiskPswIndicatorAdapter nortonRiskPswIndicatorAdapter = new NortonRiskPswIndicatorAdapter(list);
            nortonRiskPswIndicatorAdapter.j(new l(this));
            eVar.S().f51770c.setNestedScrollingEnabled(false);
            eVar.S().f51770c.setAdapter(nortonRiskPswIndicatorAdapter);
            if (r8.b.c(eVar.S().f51770c.getContext(), 0.0f, 1, (Object) null)) {
                eVar.S().f51770c.setLayoutManager(new GridLayoutManager(eVar.S().f51770c.getContext(), 1));
            } else {
                eVar.S().f51770c.addItemDecoration(r());
            }
            eVar.S().f51770c.addItemDecoration(s());
        }
    }

    private final void y(RecyclerView.a0 a0Var, int i10) {
        com.tplink.design.util.accessibility.d dVar;
        gm.a aVar;
        f fVar = a0Var instanceof f ? (f) a0Var : null;
        if (fVar != null) {
            NortonSecurityViewHolderIconType g10 = this.f39637c.get(i10).e().g();
            int i11 = g10 == null ? -1 : j.f39643b[g10.ordinal()];
            if (i11 == 1) {
                C(fVar, i10);
            } else if (i11 != 2) {
                if (i11 == 3) {
                    fVar.S().f51785d.setVisibility(8);
                    fVar.S().f51784c.setVisibility(8);
                    fVar.S().f51789h.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_id);
                    fVar.S().f51788g.setText(c.g.mp_hs_security_norton_security_bound_tplink_id_result_bad);
                    fVar.S().f51783b.setText(c.g.mp_hs_security_norton_security_bind_it);
                    fVar.S().f51786e.setOnClickListener(new e(this));
                    TPConstraintCardView b10 = fVar.S().getRoot();
                    f0.o(b10, "it.itemBinding.root");
                    dVar = com.tplink.design.util.accessibility.g.g(b10);
                    aVar = new NortonSecurityAdapter$onBindRisksViewHolder$1$2(fVar);
                } else if (i11 != 4) {
                    fVar.S().f51785d.setVisibility(8);
                    fVar.S().f51784c.setVisibility(8);
                    fVar.S().f51789h.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_login);
                    fVar.S().f51788g.setText(c.g.mp_hs_security_norton_security_login_result_bad);
                    fVar.S().f51783b.setText(c.g.mp_hs_security_norton_security_login);
                    fVar.S().f51786e.setOnClickListener(new g(this));
                    TPConstraintCardView b11 = fVar.S().getRoot();
                    f0.o(b11, "it.itemBinding.root");
                    dVar = com.tplink.design.util.accessibility.g.g(b11);
                    aVar = new NortonSecurityAdapter$onBindRisksViewHolder$1$6(fVar);
                } else {
                    fVar.S().f51785d.setVisibility(8);
                    fVar.S().f51784c.setVisibility(8);
                    fVar.S().f51789h.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_column_2fa);
                    fVar.S().f51788g.setText(c.g.mp_hs_security_norton_security_2fa_result_bad);
                    fVar.S().f51783b.setText(c.g.mp_hs_security_norton_security_enable_it);
                    fVar.S().f51786e.setOnClickListener(new f(this));
                    TPConstraintCardView b12 = fVar.S().getRoot();
                    f0.o(b12, "it.itemBinding.root");
                    dVar = com.tplink.design.util.accessibility.g.g(b12);
                    aVar = new NortonSecurityAdapter$onBindRisksViewHolder$1$4(fVar);
                }
                dVar.r(aVar);
            } else {
                E(fVar, i10);
            }
            TPConstraintCardView tPConstraintCardView = fVar.S().f51786e;
            f0.o(tPConstraintCardView, "it.itemBinding.risksCcv");
            com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g();
        }
    }

    /* access modifiers changed from: private */
    public static final void z(NortonSecurityAdapter nortonSecurityAdapter, View view) {
        if (f39634h == null) {
            f39634h = new sb.c();
        }
        if (!f39634h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonSecurityAdapter", "onBindRisksViewHolder$lambda$6$lambda$3", new Object[]{view}))) {
            f0.p(nortonSecurityAdapter, "this$0");
            i iVar = nortonSecurityAdapter.f39638d;
            if (iVar != null) {
                iVar.e();
            }
        }
    }

    public final void N(@NotNull List<p8.b> list) {
        f0.p(list, "list");
        List Q5 = CollectionsKt___CollectionsKt.Q5(this.f39637c);
        this.f39637c.clear();
        this.f39637c.addAll(list);
        j.e c10 = androidx.recyclerview.widget.j.c(new b(this, Q5, CollectionsKt___CollectionsKt.Q5(this.f39637c)), false);
        f0.o(c10, "calculateDiff(\n         …       ), false\n        )");
        c10.e(this);
    }

    public int getItemCount() {
        return this.f39637c.size();
    }

    public int getItemViewType(int i10) {
        return this.f39637c.get(i10).f().ordinal();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        if (a0Var instanceof g) {
            G(a0Var, i10);
        } else if (a0Var instanceof d) {
            w(a0Var, i10);
        } else if (a0Var instanceof e) {
            x(a0Var, i10);
        } else if (a0Var instanceof f) {
            y(a0Var, i10);
        } else if (a0Var instanceof c) {
            v(a0Var, i10);
        } else if (a0Var instanceof h) {
            H(a0Var, i10);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == NortonSecurityViewHolderType.SUB_TITLE.ordinal()) {
            t d10 = t.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d10, "inflate(\n               …lse\n                    )");
            g gVar = new g(d10);
            TPTextView tPTextView = gVar.S().f51791b;
            f0.o(tPTextView, "holder.itemBinding.subtitleTv");
            com.tplink.design.util.accessibility.g.g(tPTextView).t();
            return gVar;
        } else if (i10 == NortonSecurityViewHolderType.TIPS_SUB_TITLE.ordinal()) {
            t d11 = t.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d11, "inflate(\n               …lse\n                    )");
            g gVar2 = new g(d11);
            TPTextView tPTextView2 = gVar2.S().f51791b;
            f0.o(tPTextView2, "holder.itemBinding.subtitleTv");
            com.tplink.design.util.accessibility.g.g(tPTextView2).t();
            return gVar2;
        } else if (i10 == NortonSecurityViewHolderType.RISK_ENCRYPTION.ordinal()) {
            o d12 = o.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d12, "inflate(\n               …lse\n                    )");
            return new d(d12);
        } else if (i10 == NortonSecurityViewHolderType.RISK_PSW.ordinal()) {
            q d13 = q.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d13, "inflate(\n               …lse\n                    )");
            return new e(d13);
        } else if (i10 == NortonSecurityViewHolderType.RISKS.ordinal()) {
            s d14 = s.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d14, "inflate(\n               …lse\n                    )");
            return new f(d14);
        } else if (i10 == NortonSecurityViewHolderType.NO_RISKS.ordinal()) {
            n d15 = n.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d15, "inflate(\n               …lse\n                    )");
            return new c(d15);
        } else {
            q8.u d16 = q8.u.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            f0.o(d16, "inflate(\n               …lse\n                    )");
            return new h(d16);
        }
    }
}
