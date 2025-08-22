package ha;

import com.tplink.nbu.bean.billing.DeviceSubscriptionResult;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b*\b\b\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b4\u00105B-\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b4\u00106J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J \u0010\f\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011JV\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010-R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010-R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010*\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010-R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010*\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u0010-¨\u00067"}, d2 = {"Lha/c;", "", "", "productGroup", "", "state", "Lkotlin/d1;", "o", "", "Lcom/tplink/nbu/bean/billing/DeviceSubscriptionResult$DeviceSubscriptionBean;", "deviceSubscriptionList", "deviceId", "p", "", "a", "b", "c", "()Ljava/lang/Integer;", "d", "e", "f", "isOwner", "securityState", "parentalControlState", "parentalControlHomeCareAdvancedState", "homeCareState", "g", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lha/c;", "toString", "hashCode", "other", "equals", "Z", "n", "()Z", "s", "(Z)V", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "m", "v", "(Ljava/lang/Integer;)V", "l", "u", "k", "t", "j", "r", "<init>", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "(ZLjava/lang/String;Ljava/lang/String;I)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f47954a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f47955b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f47956c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f47957d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f47958e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Integer f47959f;

    @JvmOverloads
    public c() {
        this(false, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 63, (u) null);
    }

    @JvmOverloads
    public c(boolean z10) {
        this(z10, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 62, (u) null);
    }

    @JvmOverloads
    public c(boolean z10, @Nullable String str) {
        this(z10, str, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 60, (u) null);
    }

    @JvmOverloads
    public c(boolean z10, @Nullable String str, @Nullable Integer num) {
        this(z10, str, num, (Integer) null, (Integer) null, (Integer) null, 56, (u) null);
    }

    @JvmOverloads
    public c(boolean z10, @Nullable String str, @Nullable Integer num, @Nullable Integer num2) {
        this(z10, str, num, num2, (Integer) null, (Integer) null, 48, (u) null);
    }

    @JvmOverloads
    public c(boolean z10, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this(z10, str, num, num2, num3, (Integer) null, 32, (u) null);
    }

    @JvmOverloads
    public c(boolean z10, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.f47954a = z10;
        this.f47955b = str;
        this.f47956c = num;
        this.f47957d = num2;
        this.f47958e = num3;
        this.f47959f = num4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(boolean r5, java.lang.String r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Integer r9, java.lang.Integer r10, int r11, kotlin.jvm.internal.u r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L_0x0005
            r5 = 0
        L_0x0005:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto L_0x000c
            r12 = r0
            goto L_0x000d
        L_0x000c:
            r12 = r6
        L_0x000d:
            r6 = r11 & 4
            if (r6 == 0) goto L_0x0013
            r1 = r0
            goto L_0x0014
        L_0x0013:
            r1 = r7
        L_0x0014:
            r6 = r11 & 8
            if (r6 == 0) goto L_0x001a
            r2 = r0
            goto L_0x001b
        L_0x001a:
            r2 = r8
        L_0x001b:
            r6 = r11 & 16
            if (r6 == 0) goto L_0x0021
            r3 = r0
            goto L_0x0022
        L_0x0021:
            r3 = r9
        L_0x0022:
            r6 = r11 & 32
            if (r6 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r0 = r10
        L_0x0028:
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.c.<init>(boolean, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public c(boolean z10, @Nullable String str, @Nullable String str2, int i10) {
        this(false, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 63, (u) null);
        this.f47954a = z10;
        this.f47955b = str;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -2116121678:
                    if (str2.equals(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS)) {
                        this.f47958e = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -1661506646:
                    if (str2.equals(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) {
                        this.f47957d = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -1151564226:
                    if (str2.equals("HOMECARE_PRO")) {
                        this.f47959f = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -752868201:
                    if (str2.equals(SubscriptionGroup.HOMESHIELD_SECURITY)) {
                        this.f47956c = Integer.valueOf(i10);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public static /* synthetic */ c h(c cVar, boolean z10, String str, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cVar.f47954a;
        }
        if ((i10 & 2) != 0) {
            str = cVar.f47955b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            num = cVar.f47956c;
        }
        Integer num5 = num;
        if ((i10 & 8) != 0) {
            num2 = cVar.f47957d;
        }
        Integer num6 = num2;
        if ((i10 & 16) != 0) {
            num3 = cVar.f47958e;
        }
        Integer num7 = num3;
        if ((i10 & 32) != 0) {
            num4 = cVar.f47959f;
        }
        return cVar.g(z10, str2, num5, num6, num7, num4);
    }

    public final boolean a() {
        return this.f47954a;
    }

    @Nullable
    public final String b() {
        return this.f47955b;
    }

    @Nullable
    public final Integer c() {
        return this.f47956c;
    }

    @Nullable
    public final Integer d() {
        return this.f47957d;
    }

    @Nullable
    public final Integer e() {
        return this.f47958e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f47954a == cVar.f47954a && f0.g(this.f47955b, cVar.f47955b) && f0.g(this.f47956c, cVar.f47956c) && f0.g(this.f47957d, cVar.f47957d) && f0.g(this.f47958e, cVar.f47958e) && f0.g(this.f47959f, cVar.f47959f);
    }

    @Nullable
    public final Integer f() {
        return this.f47959f;
    }

    @NotNull
    public final c g(boolean z10, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        return new c(z10, str, num, num2, num3, num4);
    }

    public int hashCode() {
        boolean z10 = this.f47954a;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.f47955b;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f47956c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f47957d;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f47958e;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f47959f;
        if (num4 != null) {
            i11 = num4.hashCode();
        }
        return hashCode4 + i11;
    }

    @Nullable
    public final String i() {
        return this.f47955b;
    }

    @Nullable
    public final Integer j() {
        return this.f47959f;
    }

    @Nullable
    public final Integer k() {
        return this.f47958e;
    }

    @Nullable
    public final Integer l() {
        return this.f47957d;
    }

    @Nullable
    public final Integer m() {
        return this.f47956c;
    }

    public final boolean n() {
        return this.f47954a;
    }

    public final void o(@Nullable String str, int i10) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2116121678:
                    if (str.equals(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS)) {
                        this.f47958e = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -1661506646:
                    if (str.equals(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) {
                        this.f47957d = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -1151564226:
                    if (str.equals("HOMECARE_PRO")) {
                        this.f47959f = Integer.valueOf(i10);
                        return;
                    }
                    return;
                case -752868201:
                    if (str.equals(SubscriptionGroup.HOMESHIELD_SECURITY)) {
                        this.f47956c = Integer.valueOf(i10);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public final void p(@Nullable List<? extends DeviceSubscriptionResult.DeviceSubscriptionBean> list, @Nullable String str) {
        String subscriptionGroup;
        if (list != null) {
            this.f47954a = false;
            this.f47955b = str;
            for (DeviceSubscriptionResult.DeviceSubscriptionBean deviceSubscriptionBean : list) {
                if (!(deviceSubscriptionBean.getSubscriptionGroup() == null || (subscriptionGroup = deviceSubscriptionBean.getSubscriptionGroup()) == null)) {
                    switch (subscriptionGroup.hashCode()) {
                        case -2116121678:
                            if (subscriptionGroup.equals(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS)) {
                                this.f47958e = Integer.valueOf(deviceSubscriptionBean.getState());
                                break;
                            } else {
                                break;
                            }
                        case -1661506646:
                            if (subscriptionGroup.equals(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) {
                                this.f47957d = Integer.valueOf(deviceSubscriptionBean.getState());
                                break;
                            } else {
                                break;
                            }
                        case -1151564226:
                            if (subscriptionGroup.equals("HOMECARE_PRO")) {
                                this.f47959f = Integer.valueOf(deviceSubscriptionBean.getState());
                                break;
                            } else {
                                break;
                            }
                        case -752868201:
                            if (subscriptionGroup.equals(SubscriptionGroup.HOMESHIELD_SECURITY)) {
                                this.f47956c = Integer.valueOf(deviceSubscriptionBean.getState());
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
    }

    public final void q(@Nullable String str) {
        this.f47955b = str;
    }

    public final void r(@Nullable Integer num) {
        this.f47959f = num;
    }

    public final void s(boolean z10) {
        this.f47954a = z10;
    }

    public final void t(@Nullable Integer num) {
        this.f47958e = num;
    }

    @NotNull
    public String toString() {
        return "SubscriptionItemBean(isOwner=" + this.f47954a + ", deviceId=" + this.f47955b + ", securityState=" + this.f47956c + ", parentalControlState=" + this.f47957d + ", parentalControlHomeCareAdvancedState=" + this.f47958e + ", homeCareState=" + this.f47959f + ')';
    }

    public final void u(@Nullable Integer num) {
        this.f47957d = num;
    }

    public final void v(@Nullable Integer num) {
        this.f47956c = num;
    }
}
