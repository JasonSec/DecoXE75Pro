package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.NetworkPsw;
import com.tplink.apps.data.security.norton.model.WirelessType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.r;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0013\u0019B\u0015\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0003J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$a;", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "", "f", "Landroid/view/ViewGroup;", "parent", "viewType", "i", "getItemCount", "holder", "position", "Lkotlin/d1;", "g", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$b;", "listener", "j", "a", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$b;", "onItemClickListener", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/NetworkPsw;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "items", "", "list", "<init>", "(Ljava/util/List;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonRiskPswIndicatorAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: c  reason: collision with root package name */
    private static sb.c f39626c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private b f39627a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<NetworkPsw> f39628b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/r;", "I", "Lq8/r;", "S", "()Lq8/r;", "T", "(Lq8/r;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private r I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull r rVar) {
            super(rVar.getRoot());
            f0.p(rVar, "itemBinding");
            this.I = rVar;
        }

        @NotNull
        public final r S() {
            return this.I;
        }

        public final void T(@NotNull r rVar) {
            f0.p(rVar, "<set-?>");
            this.I = rVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter$b;", "", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void b(@NotNull WirelessType wirelessType);
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39629a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f39630b;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0032 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
        static {
            /*
                com.tplink.apps.data.security.norton.model.PswStrengthLevel[] r0 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.security.norton.model.PswStrengthLevel r2 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.POOR     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.security.norton.model.PswStrengthLevel r3 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.NO_PSW     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f39629a = r0
                com.tplink.apps.data.security.norton.model.WirelessType[] r0 = com.tplink.apps.data.security.norton.model.WirelessType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.WirelessType r3 = com.tplink.apps.data.security.norton.model.WirelessType._24G     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G1     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._5G2     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                com.tplink.apps.data.security.norton.model.WirelessType r1 = com.tplink.apps.data.security.norton.model.WirelessType._GUEST     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                f39630b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.NortonRiskPswIndicatorAdapter.c.<clinit>():void");
        }
    }

    public NortonRiskPswIndicatorAdapter(@NotNull List<NetworkPsw> list) {
        f0.p(list, "list");
        ArrayList<NetworkPsw> arrayList = new ArrayList<>();
        this.f39628b = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    @StringRes
    private final int f(WirelessType wirelessType) {
        int i10 = c.f39630b[wirelessType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? c.g.mp_hs_security_norton_security_smart : c.g.mp_hs_security_norton_security_guest : c.g.mp_hs_security_norton_security_5g2 : c.g.mp_hs_security_norton_security_5g1 : c.g.mp_hs_security_norton_security_5g : c.g.mp_hs_security_norton_security_24g;
    }

    /* access modifiers changed from: private */
    public static final void h(NortonRiskPswIndicatorAdapter nortonRiskPswIndicatorAdapter, NetworkPsw networkPsw, View view) {
        if (f39626c == null) {
            f39626c = new sb.c();
        }
        if (!f39626c.b(d.b("com/tplink/apps/feature/security/norton/adapter/NortonRiskPswIndicatorAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(nortonRiskPswIndicatorAdapter, "this$0");
            f0.p(networkPsw, "$bean");
            b bVar = nortonRiskPswIndicatorAdapter.f39627a;
            if (bVar != null) {
                bVar.b(networkPsw.k());
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        Context context = aVar.S().getRoot().getContext();
        NetworkPsw networkPsw = this.f39628b.get(i10);
        aVar.S().f51781g.setText(f(networkPsw.k()));
        int i11 = c.f39629a[networkPsw.i().ordinal()];
        if (i11 == 1) {
            aVar.S().f51779e.setText(c.g.mp_hs_security_norton_security_psw_strength_poor);
            aVar.S().f51777c.setVisibility(0);
        } else if (i11 == 2) {
            aVar.S().f51779e.setText(c.g.mp_hs_security_norton_security_no_psw);
            aVar.S().f51777c.setVisibility(8);
        }
        aVar.S().f51778d.setVisibility(0);
        aVar.S().f51778d.setOnClickListener(new d(this, networkPsw));
        TPConstraintCardView tPConstraintCardView = aVar.S().f51778d;
        f0.o(tPConstraintCardView, "holder.itemBinding.pswIndicatorCcv");
        g.g(tPConstraintCardView).r(new NortonRiskPswIndicatorAdapter$onBindViewHolder$1$2(aVar, context)).h(new NortonRiskPswIndicatorAdapter$onBindViewHolder$1$3(aVar)).g();
    }

    public int getItemCount() {
        return this.f39628b.size();
    }

    @NotNull
    /* renamed from: i */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        r d10 = r.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n               …rent, false\n            )");
        return new a(d10);
    }

    public final void j(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39627a = bVar;
    }
}
