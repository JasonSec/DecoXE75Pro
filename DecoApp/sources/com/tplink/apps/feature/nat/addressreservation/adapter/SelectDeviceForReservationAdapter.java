package com.tplink.apps.feature.nat.addressreservation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.p;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003+,\u0015B\u0007¢\u0006\u0004\b)\u0010*J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fR&\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter;", "Landroidx/recyclerview/widget/t;", "Ls5/a;", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$b;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lkotlin/d1;", "n", "maxSize", "t", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$a;", "listener", "q", "Ljava/util/ArrayList;", "Ls5/c;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "selectList", "Landroid/content/Context;", "d", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "r", "(Landroid/content/Context;)V", "context", "e", "I", "m", "()I", "s", "(I)V", "max", "f", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$a;", "<init>", "()V", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class SelectDeviceForReservationAdapter extends t<s5.a, b> {

    /* renamed from: g  reason: collision with root package name */
    private static sb.c f32326g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<s5.c> f32327c = new ArrayList<>();
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Context f32328d;

    /* renamed from: e  reason: collision with root package name */
    private int f32329e = 16;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private a f32330f;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$a;", "", "", "mac", "ip", "", "isChecked", "isReachLimit", "Lkotlin/d1;", "B", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface a {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter$a$a  reason: collision with other inner class name */
        public static final class C0301a {
        }

        static /* synthetic */ void z(a aVar, String str, String str2, boolean z10, Boolean bool, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 8) != 0) {
                    bool = Boolean.FALSE;
                }
                aVar.B(str, str2, z10, bool);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCheckChanged");
        }

        void B(@NotNull String str, @NotNull String str2, boolean z10, @Nullable Boolean bool);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Ly7/p;", "I", "Ly7/p;", "T", "()Ly7/p;", "binding", "<init>", "(Ly7/p;)V", "J", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        public static final a J = new a((u) null);
        @NotNull
        private final p I;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$b$a;", "", "Landroid/view/ViewGroup;", "parent", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$b;", "a", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @JvmStatic
            @NotNull
            public final b a(@NotNull ViewGroup viewGroup) {
                f0.p(viewGroup, "parent");
                p d10 = p.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                f0.o(d10, "inflate(\n               …lse\n                    )");
                return new b(d10, (u) null);
            }
        }

        private b(p pVar) {
            super(pVar.getRoot());
            this.I = pVar;
        }

        public /* synthetic */ b(p pVar, u uVar) {
            this(pVar);
        }

        @JvmStatic
        @NotNull
        public static final b S(@NotNull ViewGroup viewGroup) {
            return J.a(viewGroup);
        }

        @NotNull
        public final p T() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$c;", "Landroidx/recyclerview/widget/j$f;", "Ls5/a;", "oldItem", "newItem", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends j.f<s5.a> {
        /* renamed from: d */
        public boolean a(@NotNull s5.a aVar, @NotNull s5.a aVar2) {
            f0.p(aVar, "oldItem");
            f0.p(aVar2, "newItem");
            return f0.g(aVar, aVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull s5.a aVar, @NotNull s5.a aVar2) {
            f0.p(aVar, "oldItem");
            f0.p(aVar2, "newItem");
            return f0.g(aVar.k(), aVar2.k());
        }
    }

    public SelectDeviceForReservationAdapter() {
        super(new c());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o(y7.p r11, s5.a r12, com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter r13, android.view.View r14) {
        /*
            sb.c r0 = f32326g
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            f32326g = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r14
            java.lang.String r14 = "com/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter"
            java.lang.String r3 = "onBindViewHolder$lambda$3$lambda$2"
            sb.d r14 = sb.d.b(r14, r3, r1)
            sb.c r1 = f32326g
            boolean r14 = r1.b(r14)
            if (r14 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r14 = "$this_with"
            kotlin.jvm.internal.f0.p(r11, r14)
            java.lang.String r14 = "this$0"
            kotlin.jvm.internal.f0.p(r13, r14)
            com.tplink.design.checkbox.TPCheckbox r14 = r11.f35453f
            boolean r14 = r14.isChecked()
            r14 = r14 ^ r0
            s5.c r1 = new s5.c
            java.lang.String r4 = r12.j()
            java.lang.String r5 = r12.k()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 28
            r10 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            if (r14 == 0) goto L_0x0064
            java.util.ArrayList<s5.c> r3 = r13.f32327c
            int r3 = r3.size()
            int r4 = r13.f32329e
            if (r3 != r4) goto L_0x0059
            com.tplink.design.checkbox.TPCheckbox r11 = r11.f35453f
            r11.setChecked(r2)
            goto L_0x006f
        L_0x0059:
            java.util.ArrayList<s5.c> r3 = r13.f32327c
            r3.add(r1)
            com.tplink.design.checkbox.TPCheckbox r11 = r11.f35453f
            r11.setChecked(r0)
            goto L_0x006e
        L_0x0064:
            java.util.ArrayList<s5.c> r0 = r13.f32327c
            r0.remove(r1)
            com.tplink.design.checkbox.TPCheckbox r11 = r11.f35453f
            r11.setChecked(r2)
        L_0x006e:
            r0 = r2
        L_0x006f:
            com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter$a r11 = r13.f32330f
            if (r11 == 0) goto L_0x0082
            java.lang.String r13 = r12.k()
            java.lang.String r12 = r12.j()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r11.B(r13, r12, r14, r0)
        L_0x0082:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter.o(y7.p, s5.a, com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter, android.view.View):void");
    }

    @Nullable
    public final Context l() {
        return this.f32328d;
    }

    public final int m() {
        return this.f32329e;
    }

    /* renamed from: n */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        boolean z10;
        f0.p(bVar, "holder");
        s5.a aVar = (s5.a) f(i10);
        p T = bVar.T();
        ConstraintLayout b10 = T.getRoot();
        f0.o(b10, "root");
        g.g(b10).r(new SelectDeviceForReservationAdapter$onBindViewHolder$1$1(aVar, this, T)).g().f(new SelectDeviceForReservationAdapter$onBindViewHolder$1$2(this, aVar));
        T.f35451d.setImageResource(b7.a.c(aVar.i()));
        T.f35456i.setText(aVar.l());
        TextView textView = T.f35455h;
        Context context = this.f32328d;
        T t10 = null;
        boolean z11 = true;
        int i11 = 0;
        textView.setText(context != null ? context.getString(c.e.mp_wl_address_reservation_mac_with_placeholder, new Object[]{aVar.k()}) : null);
        TextView textView2 = T.f35454g;
        Context context2 = this.f32328d;
        textView2.setText(context2 != null ? context2.getString(c.e.mp_wl_address_reservation_ip_with_placeholder, new Object[]{aVar.j()}) : null);
        ImageView imageView = T.f35450c;
        f0.o(imageView, "imgOnline");
        imageView.setVisibility(aVar.n() ? 0 : 8);
        TPCheckbox tPCheckbox = T.f35453f;
        Iterator<T> it2 = this.f32327c.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            T next = it2.next();
            s5.c cVar = (s5.c) next;
            if (!f0.g(cVar.k(), aVar.k()) || !f0.g(cVar.i(), aVar.j())) {
                z10 = false;
                continue;
            } else {
                z10 = true;
                continue;
            }
            if (z10) {
                t10 = next;
                break;
            }
        }
        tPCheckbox.setChecked(((s5.c) t10) != null);
        T.getRoot().setOnClickListener(new e(T, aVar, this));
        TPTextView tPTextView = T.f35452e;
        f0.o(tPTextView, "meTag");
        tPTextView.setVisibility(aVar.m() ? 0 : 8);
        MaterialDivider materialDivider = T.f35449b;
        f0.o(materialDivider, "divider");
        if (i10 == getItemCount() - 1) {
            z11 = false;
        }
        if (!z11) {
            i11 = 8;
        }
        materialDivider.setVisibility(i11);
    }

    @NotNull
    /* renamed from: p */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return b.J.a(viewGroup);
    }

    public final void q(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32330f = aVar;
    }

    public final void r(@Nullable Context context) {
        this.f32328d = context;
    }

    public final void s(int i10) {
        this.f32329e = i10;
    }

    public final void t(int i10) {
        this.f32329e = i10;
    }
}
