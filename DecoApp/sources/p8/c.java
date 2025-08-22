package p8;

import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b(\u0010)J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\n\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\tH\u0002J\u0013\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\t\u0010\u0019\u001a\u00020\tHÖ\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"R$\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lp8/c;", "", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "bean", "objBean", "", "k", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "l", "", "m", "other", "equals", "", "hashCode", "a", "b", "c", "Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderIconType;", "d", "nortonSecurityScanInfo", "nortonSecurityTip", "title", "iconType", "e", "toString", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "h", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "i", "()Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderIconType;", "g", "()Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderIconType;", "n", "(Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderIconType;)V", "<init>", "(Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;Ljava/lang/String;Lcom/tplink/apps/feature/security/norton/bean/NortonSecurityViewHolderIconType;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final NortonSecurityScanInfo f51317a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final NortonSecurityTip f51318b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f51319c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private NortonSecurityViewHolderIconType f51320d;

    public c() {
        this((NortonSecurityScanInfo) null, (NortonSecurityTip) null, (String) null, (NortonSecurityViewHolderIconType) null, 15, (u) null);
    }

    public c(@Nullable NortonSecurityScanInfo nortonSecurityScanInfo, @Nullable NortonSecurityTip nortonSecurityTip, @Nullable String str, @Nullable NortonSecurityViewHolderIconType nortonSecurityViewHolderIconType) {
        this.f51317a = nortonSecurityScanInfo;
        this.f51318b = nortonSecurityTip;
        this.f51319c = str;
        this.f51320d = nortonSecurityViewHolderIconType;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityTip nortonSecurityTip, String str, NortonSecurityViewHolderIconType nortonSecurityViewHolderIconType, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : nortonSecurityScanInfo, (i10 & 2) != 0 ? null : nortonSecurityTip, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : nortonSecurityViewHolderIconType);
    }

    public static /* synthetic */ c f(c cVar, NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityTip nortonSecurityTip, String str, NortonSecurityViewHolderIconType nortonSecurityViewHolderIconType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nortonSecurityScanInfo = cVar.f51317a;
        }
        if ((i10 & 2) != 0) {
            nortonSecurityTip = cVar.f51318b;
        }
        if ((i10 & 4) != 0) {
            str = cVar.f51319c;
        }
        if ((i10 & 8) != 0) {
            nortonSecurityViewHolderIconType = cVar.f51320d;
        }
        return cVar.e(nortonSecurityScanInfo, nortonSecurityTip, str, nortonSecurityViewHolderIconType);
    }

    private final boolean k(NortonSecurityScanInfo nortonSecurityScanInfo, NortonSecurityScanInfo nortonSecurityScanInfo2) {
        if (nortonSecurityScanInfo == null && nortonSecurityScanInfo2 == null) {
            return true;
        }
        return nortonSecurityScanInfo != null && nortonSecurityScanInfo.equals(nortonSecurityScanInfo2);
    }

    private final boolean l(NortonSecurityTip nortonSecurityTip, NortonSecurityTip nortonSecurityTip2) {
        if (nortonSecurityTip == null && nortonSecurityTip2 == null) {
            return true;
        }
        return nortonSecurityTip != null && nortonSecurityTip.equals(nortonSecurityTip2);
    }

    private final boolean m(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        return str != null && str.equals(str2);
    }

    @Nullable
    public final NortonSecurityScanInfo a() {
        return this.f51317a;
    }

    @Nullable
    public final NortonSecurityTip b() {
        return this.f51318b;
    }

    @Nullable
    public final String c() {
        return this.f51319c;
    }

    @Nullable
    public final NortonSecurityViewHolderIconType d() {
        return this.f51320d;
    }

    @NotNull
    public final c e(@Nullable NortonSecurityScanInfo nortonSecurityScanInfo, @Nullable NortonSecurityTip nortonSecurityTip, @Nullable String str, @Nullable NortonSecurityViewHolderIconType nortonSecurityViewHolderIconType) {
        return new c(nortonSecurityScanInfo, nortonSecurityTip, str, nortonSecurityViewHolderIconType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), c.class)) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                return k(this.f51317a, cVar.f51317a) && l(this.f51318b, cVar.f51318b) && m(this.f51319c, cVar.f51319c);
            }
        }
        return false;
    }

    @Nullable
    public final NortonSecurityViewHolderIconType g() {
        return this.f51320d;
    }

    @Nullable
    public final NortonSecurityScanInfo h() {
        return this.f51317a;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f51317a, this.f51318b, this.f51319c});
    }

    @Nullable
    public final NortonSecurityTip i() {
        return this.f51318b;
    }

    @Nullable
    public final String j() {
        return this.f51319c;
    }

    public final void n(@Nullable NortonSecurityViewHolderIconType nortonSecurityViewHolderIconType) {
        this.f51320d = nortonSecurityViewHolderIconType;
    }

    @NotNull
    public String toString() {
        return "NortonSecurityItem(nortonSecurityScanInfo=" + this.f51317a + ", nortonSecurityTip=" + this.f51318b + ", title=" + this.f51319c + ", iconType=" + this.f51320d + ')';
    }
}
