package s6;

import android.app.Activity;
import androidx.annotation.StringRes;
import com.tplink.apps.data.telephony.model.TelephonyFeature;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b'\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bg\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0019\u001a\u00020\f\u0012\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bF\u0010GJ\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014Jt\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u0013\u0010\"\u001a\u00020\u00122\b\u0010\u0002\u001a\u0004\u0018\u00010!HÖ\u0003R\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010,R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010,R$\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u0019\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R,\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u00100\u001a\u0004\b@\u00102\"\u0004\bA\u00104R$\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010\u0014\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Ls6/a;", "", "other", "", "a", "Lcom/tplink/apps/data/telephony/model/TelephonyFeature;", "c", "e", "()Ljava/lang/Integer;", "g", "", "h", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "j", "Ljava/lang/Class;", "Landroid/app/Activity;", "k", "l", "", "m", "()Ljava/lang/Boolean;", "feature", "title", "descriptionResId", "descriptionText", "category", "targetClass", "targetUrl", "isReadOnly", "p", "(Lcom/tplink/apps/data/telephony/model/TelephonyFeature;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Boolean;)Ls6/a;", "toString", "hashCode", "", "equals", "Lcom/tplink/apps/data/telephony/model/TelephonyFeature;", "u", "()Lcom/tplink/apps/data/telephony/model/TelephonyFeature;", "C", "(Lcom/tplink/apps/data/telephony/model/TelephonyFeature;)V", "b", "Ljava/lang/Integer;", "x", "G", "(Ljava/lang/Integer;)V", "s", "A", "d", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "B", "(Ljava/lang/String;)V", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "r", "()Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "z", "(Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;)V", "f", "Ljava/lang/Class;", "v", "()Ljava/lang/Class;", "E", "(Ljava/lang/Class;)V", "w", "F", "Ljava/lang/Boolean;", "y", "D", "(Ljava/lang/Boolean;)V", "<init>", "(Lcom/tplink/apps/data/telephony/model/TelephonyFeature;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Boolean;)V", "telephony_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Comparable<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private TelephonyFeature f34799a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f34800b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f34801c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f34802d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private TelephonyFeatureCategory f34803e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Class<? extends Activity> f34804f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f34805g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Boolean f34806h;

    public a(@NotNull TelephonyFeature telephonyFeature, @Nullable @StringRes Integer num, @Nullable @StringRes Integer num2, @Nullable String str, @NotNull TelephonyFeatureCategory telephonyFeatureCategory, @Nullable Class<? extends Activity> cls, @Nullable String str2, @Nullable Boolean bool) {
        f0.p(telephonyFeature, "feature");
        f0.p(telephonyFeatureCategory, "category");
        this.f34799a = telephonyFeature;
        this.f34800b = num;
        this.f34801c = num2;
        this.f34802d = str;
        this.f34803e = telephonyFeatureCategory;
        this.f34804f = cls;
        this.f34805g = str2;
        this.f34806h = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(com.tplink.apps.data.telephony.model.TelephonyFeature r13, java.lang.Integer r14, java.lang.Integer r15, java.lang.String r16, com.tplink.apps.data.telephony.model.TelephonyFeatureCategory r17, java.lang.Class r18, java.lang.String r19, java.lang.Boolean r20, int r21, kotlin.jvm.internal.u r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r5 = r2
            goto L_0x000a
        L_0x0009:
            r5 = r14
        L_0x000a:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0010
            r6 = r2
            goto L_0x0011
        L_0x0010:
            r6 = r15
        L_0x0011:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0017
            r7 = r2
            goto L_0x0019
        L_0x0017:
            r7 = r16
        L_0x0019:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x001f
            r9 = r2
            goto L_0x0021
        L_0x001f:
            r9 = r18
        L_0x0021:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0027
            r10 = r2
            goto L_0x0029
        L_0x0027:
            r10 = r19
        L_0x0029:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0031
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r11 = r0
            goto L_0x0033
        L_0x0031:
            r11 = r20
        L_0x0033:
            r3 = r12
            r4 = r13
            r8 = r17
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s6.a.<init>(com.tplink.apps.data.telephony.model.TelephonyFeature, java.lang.Integer, java.lang.Integer, java.lang.String, com.tplink.apps.data.telephony.model.TelephonyFeatureCategory, java.lang.Class, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a q(a aVar, TelephonyFeature telephonyFeature, Integer num, Integer num2, String str, TelephonyFeatureCategory telephonyFeatureCategory, Class cls, String str2, Boolean bool, int i10, Object obj) {
        a aVar2 = aVar;
        int i11 = i10;
        return aVar.p((i11 & 1) != 0 ? aVar2.f34799a : telephonyFeature, (i11 & 2) != 0 ? aVar2.f34800b : num, (i11 & 4) != 0 ? aVar2.f34801c : num2, (i11 & 8) != 0 ? aVar2.f34802d : str, (i11 & 16) != 0 ? aVar2.f34803e : telephonyFeatureCategory, (i11 & 32) != 0 ? aVar2.f34804f : cls, (i11 & 64) != 0 ? aVar2.f34805g : str2, (i11 & 128) != 0 ? aVar2.f34806h : bool);
    }

    public final void A(@Nullable Integer num) {
        this.f34801c = num;
    }

    public final void B(@Nullable String str) {
        this.f34802d = str;
    }

    public final void C(@NotNull TelephonyFeature telephonyFeature) {
        f0.p(telephonyFeature, "<set-?>");
        this.f34799a = telephonyFeature;
    }

    public final void D(@Nullable Boolean bool) {
        this.f34806h = bool;
    }

    public final void E(@Nullable Class<? extends Activity> cls) {
        this.f34804f = cls;
    }

    public final void F(@Nullable String str) {
        this.f34805g = str;
    }

    public final void G(@Nullable Integer num) {
        this.f34800b = num;
    }

    /* renamed from: a */
    public int compareTo(@NotNull a aVar) {
        int ordinal;
        Enum enumR;
        f0.p(aVar, "other");
        TelephonyFeatureCategory telephonyFeatureCategory = this.f34803e;
        if (telephonyFeatureCategory == aVar.f34803e) {
            ordinal = this.f34799a.ordinal();
            enumR = aVar.f34799a;
        } else {
            ordinal = telephonyFeatureCategory.ordinal();
            enumR = aVar.f34803e;
        }
        return ordinal - enumR.ordinal();
    }

    @NotNull
    public final TelephonyFeature c() {
        return this.f34799a;
    }

    @Nullable
    public final Integer e() {
        return this.f34800b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f34799a == aVar.f34799a && f0.g(this.f34800b, aVar.f34800b) && f0.g(this.f34801c, aVar.f34801c) && f0.g(this.f34802d, aVar.f34802d) && this.f34803e == aVar.f34803e && f0.g(this.f34804f, aVar.f34804f) && f0.g(this.f34805g, aVar.f34805g) && f0.g(this.f34806h, aVar.f34806h);
    }

    @Nullable
    public final Integer g() {
        return this.f34801c;
    }

    @Nullable
    public final String h() {
        return this.f34802d;
    }

    public int hashCode() {
        int hashCode = this.f34799a.hashCode() * 31;
        Integer num = this.f34800b;
        int i10 = 0;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f34801c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f34802d;
        int hashCode4 = (((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.f34803e.hashCode()) * 31;
        Class<? extends Activity> cls = this.f34804f;
        int hashCode5 = (hashCode4 + (cls == null ? 0 : cls.hashCode())) * 31;
        String str2 = this.f34805g;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f34806h;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return hashCode6 + i10;
    }

    @NotNull
    public final TelephonyFeatureCategory j() {
        return this.f34803e;
    }

    @Nullable
    public final Class<? extends Activity> k() {
        return this.f34804f;
    }

    @Nullable
    public final String l() {
        return this.f34805g;
    }

    @Nullable
    public final Boolean m() {
        return this.f34806h;
    }

    @NotNull
    public final a p(@NotNull TelephonyFeature telephonyFeature, @Nullable @StringRes Integer num, @Nullable @StringRes Integer num2, @Nullable String str, @NotNull TelephonyFeatureCategory telephonyFeatureCategory, @Nullable Class<? extends Activity> cls, @Nullable String str2, @Nullable Boolean bool) {
        f0.p(telephonyFeature, "feature");
        f0.p(telephonyFeatureCategory, "category");
        return new a(telephonyFeature, num, num2, str, telephonyFeatureCategory, cls, str2, bool);
    }

    @NotNull
    public final TelephonyFeatureCategory r() {
        return this.f34803e;
    }

    @Nullable
    public final Integer s() {
        return this.f34801c;
    }

    @Nullable
    public final String t() {
        return this.f34802d;
    }

    @NotNull
    public String toString() {
        return "TelephonyFeatureBean(feature=" + this.f34799a + ", title=" + this.f34800b + ", descriptionResId=" + this.f34801c + ", descriptionText=" + this.f34802d + ", category=" + this.f34803e + ", targetClass=" + this.f34804f + ", targetUrl=" + this.f34805g + ", isReadOnly=" + this.f34806h + ')';
    }

    @NotNull
    public final TelephonyFeature u() {
        return this.f34799a;
    }

    @Nullable
    public final Class<? extends Activity> v() {
        return this.f34804f;
    }

    @Nullable
    public final String w() {
        return this.f34805g;
    }

    @Nullable
    public final Integer x() {
        return this.f34800b;
    }

    @Nullable
    public final Boolean y() {
        return this.f34806h;
    }

    public final void z(@NotNull TelephonyFeatureCategory telephonyFeatureCategory) {
        f0.p(telephonyFeatureCategory, "<set-?>");
        this.f34803e = telephonyFeatureCategory;
    }
}
