package com.tplink.apps.feature.security.norton.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.security.norton.model.EncryptionMode;
import com.tplink.apps.data.security.norton.model.NetworkEncryption;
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
import q8.p;
import sb.d;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u001cB\u0015\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$a;", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "", "g", "Lcom/tplink/apps/data/security/norton/model/EncryptionMode;", "wirelessEncryptionMode", "f", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "getItemCount", "holder", "position", "Lkotlin/d1;", "h", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$b;", "listener", "k", "a", "Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$b;", "onItemClickListener", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/NetworkEncryption;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "items", "", "list", "<init>", "(Ljava/util/List;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonRiskEncryptionIndicatorAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: c  reason: collision with root package name */
    private static sb.c f39621c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private b f39622a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<NetworkEncryption> f39623b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/p;", "I", "Lq8/p;", "S", "()Lq8/p;", "T", "(Lq8/p;)V", "itemBinding", "<init>", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull p pVar) {
            super(pVar.getRoot());
            f0.p(pVar, "itemBinding");
            this.I = pVar;
        }

        @NotNull
        public final p S() {
            return this.I;
        }

        public final void T(@NotNull p pVar) {
            f0.p(pVar, "<set-?>");
            this.I = pVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter$b;", "", "Lcom/tplink/apps/data/security/norton/model/WirelessType;", "wirelessType", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull WirelessType wirelessType);
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39624a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f39625b;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|(2:13|14)|15|17|18|19|20|(2:21|22)|23|25) */
        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|17|18|19|20|21|22|23|25) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004d */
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
                com.tplink.apps.data.security.norton.model.WirelessType r4 = com.tplink.apps.data.security.norton.model.WirelessType._5G2     // Catch:{ NoSuchFieldError -> 0x002b }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r5 = 4
                r0[r4] = r5     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.apps.data.security.norton.model.WirelessType r4 = com.tplink.apps.data.security.norton.model.WirelessType._GUEST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r5 = 5
                r0[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f39624a = r0
                com.tplink.apps.data.security.norton.model.EncryptionMode[] r0 = com.tplink.apps.data.security.norton.model.EncryptionMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.EncryptionMode r4 = com.tplink.apps.data.security.norton.model.EncryptionMode.NONE     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.tplink.apps.data.security.norton.model.EncryptionMode r1 = com.tplink.apps.data.security.norton.model.EncryptionMode.WPA3_OWE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.tplink.apps.data.security.norton.model.EncryptionMode r1 = com.tplink.apps.data.security.norton.model.EncryptionMode.WEP     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                f39625b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.adapter.NortonRiskEncryptionIndicatorAdapter.c.<clinit>():void");
        }
    }

    public NortonRiskEncryptionIndicatorAdapter(@NotNull List<NetworkEncryption> list) {
        f0.p(list, "list");
        ArrayList<NetworkEncryption> arrayList = new ArrayList<>();
        this.f39623b = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    @StringRes
    private final int f(EncryptionMode encryptionMode) {
        int i10 = c.f39625b[encryptionMode.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return c.g.mp_hs_security_norton_security_mode_none;
        }
        if (i10 != 3) {
            return 0;
        }
        return c.g.mp_hs_security_norton_security_mode_wep;
    }

    @StringRes
    private final int g(WirelessType wirelessType) {
        int i10 = c.f39624a[wirelessType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? c.g.mp_hs_security_norton_security_smart : c.g.mp_hs_security_norton_security_guest : c.g.mp_hs_security_norton_security_5g2 : c.g.mp_hs_security_norton_security_5g1 : c.g.mp_hs_security_norton_security_5g : c.g.mp_hs_security_norton_security_24g;
    }

    /* access modifiers changed from: private */
    public static final void i(NortonRiskEncryptionIndicatorAdapter nortonRiskEncryptionIndicatorAdapter, NetworkEncryption networkEncryption, View view) {
        if (f39621c == null) {
            f39621c = new sb.c();
        }
        if (!f39621c.b(d.b("com/tplink/apps/feature/security/norton/adapter/NortonRiskEncryptionIndicatorAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(nortonRiskEncryptionIndicatorAdapter, "this$0");
            f0.p(networkEncryption, "$bean");
            b bVar = nortonRiskEncryptionIndicatorAdapter.f39622a;
            if (bVar != null) {
                bVar.a(networkEncryption.k());
            }
        }
    }

    public int getItemCount() {
        return this.f39623b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        NetworkEncryption networkEncryption = this.f39623b.get(i10);
        aVar.S().f51767f.setText(g(networkEncryption.k()));
        aVar.S().f51765d.setText(f(networkEncryption.i()));
        aVar.S().f51764c.setVisibility(0);
        aVar.S().f51764c.setOnClickListener(new c(this, networkEncryption));
        TPConstraintCardView tPConstraintCardView = aVar.S().f51764c;
        f0.o(tPConstraintCardView, "holder.itemBinding.encryptionIndicatorCcv");
        g.g(tPConstraintCardView).r(new NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$2(aVar)).h(new NortonRiskEncryptionIndicatorAdapter$onBindViewHolder$1$3(aVar)).g();
    }

    @NotNull
    /* renamed from: j */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        p d10 = p.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n               …rent, false\n            )");
        return new a(d10);
    }

    public final void k(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39622a = bVar;
    }
}
