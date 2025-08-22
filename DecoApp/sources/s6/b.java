package s6;

import androidx.annotation.StringRes;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J2\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0016R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Ls6/b;", "", "", "a", "()Ljava/lang/Integer;", "", "b", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "c", "descriptionResId", "descriptionText", "category", "d", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;)Ls6/b;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "g", "j", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "f", "()Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "i", "(Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;)V", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;)V", "telephony_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Integer f34807a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f34808b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private TelephonyFeatureCategory f34809c;

    public b(@Nullable @StringRes Integer num, @Nullable String str, @NotNull TelephonyFeatureCategory telephonyFeatureCategory) {
        f0.p(telephonyFeatureCategory, "category");
        this.f34807a = num;
        this.f34808b = str;
        this.f34809c = telephonyFeatureCategory;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Integer num, String str, TelephonyFeatureCategory telephonyFeatureCategory, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, telephonyFeatureCategory);
    }

    public static /* synthetic */ b e(b bVar, Integer num, String str, TelephonyFeatureCategory telephonyFeatureCategory, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bVar.f34807a;
        }
        if ((i10 & 2) != 0) {
            str = bVar.f34808b;
        }
        if ((i10 & 4) != 0) {
            telephonyFeatureCategory = bVar.f34809c;
        }
        return bVar.d(num, str, telephonyFeatureCategory);
    }

    @Nullable
    public final Integer a() {
        return this.f34807a;
    }

    @Nullable
    public final String b() {
        return this.f34808b;
    }

    @NotNull
    public final TelephonyFeatureCategory c() {
        return this.f34809c;
    }

    @NotNull
    public final b d(@Nullable @StringRes Integer num, @Nullable String str, @NotNull TelephonyFeatureCategory telephonyFeatureCategory) {
        f0.p(telephonyFeatureCategory, "category");
        return new b(num, str, telephonyFeatureCategory);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f34807a, bVar.f34807a) && f0.g(this.f34808b, bVar.f34808b) && this.f34809c == bVar.f34809c;
    }

    @NotNull
    public final TelephonyFeatureCategory f() {
        return this.f34809c;
    }

    @Nullable
    public final Integer g() {
        return this.f34807a;
    }

    @Nullable
    public final String h() {
        return this.f34808b;
    }

    public int hashCode() {
        Integer num = this.f34807a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f34808b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return ((hashCode + i10) * 31) + this.f34809c.hashCode();
    }

    public final void i(@NotNull TelephonyFeatureCategory telephonyFeatureCategory) {
        f0.p(telephonyFeatureCategory, "<set-?>");
        this.f34809c = telephonyFeatureCategory;
    }

    public final void j(@Nullable Integer num) {
        this.f34807a = num;
    }

    public final void k(@Nullable String str) {
        this.f34808b = str;
    }

    @NotNull
    public String toString() {
        return "TelephonyFeatureTipBean(descriptionResId=" + this.f34807a + ", descriptionText=" + this.f34808b + ", category=" + this.f34809c + ')';
    }
}
