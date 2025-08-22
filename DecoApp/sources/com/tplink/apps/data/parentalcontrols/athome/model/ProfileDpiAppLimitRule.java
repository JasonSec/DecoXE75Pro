package com.tplink.apps.data.parentalcontrols.athome.model;

import fr.bmartel.protocol.http.utils.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b+\b\b\u0018\u00002\u00020\u0001B«\u0001\b\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0019\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0004\bS\u0010TB)\b\u0016\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0004\bS\u0010UB\u0013\b\u0016\u0012\b\u0010V\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\bS\u0010WJ\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002J\u000b\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0004J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0004J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0004J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÆ\u0003J²\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00102\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00102\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\u0002HÖ\u0001J\u0013\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003R$\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u00105\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u00108R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R$\u0010!\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u00100\u001a\u0004\b@\u00102\"\u0004\bA\u00104R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010B\u001a\u0004\bC\u0010\u0004\"\u0004\bD\u0010ER$\u0010#\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u00105\u001a\u0004\bF\u0010\u000f\"\u0004\bG\u00108R$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010B\u001a\u0004\bH\u0010\u0004\"\u0004\bI\u0010ER$\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u00105\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u00108R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010B\u001a\u0004\bL\u0010\u0004\"\u0004\bM\u0010ER$\u0010'\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010N\u001a\u0004\bO\u0010\u001b\"\u0004\bP\u0010QR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u00109\u001a\u0004\bR\u0010;\"\u0004\b\u000b\u0010=¨\u0006X"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "Ljava/io/Serializable;", "", "getIdInt", "()Ljava/lang/Integer;", "", "isEnable", "Lkotlin/d1;", "sortCategoryList", "index", "time", "setCustomTime", "", "component1", "component2", "()Ljava/lang/Boolean;", "", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "", "component11", "()Ljava/lang/Byte;", "component12", "id", "enable", "categoryList", "appList", "mode", "dailyTime", "workdayTimeLimit", "workdayTime", "weekendTimeLimit", "weekendTime", "enableCustomDay", "customTime", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "toString", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getEnable", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getCategoryList", "()Ljava/util/List;", "setCategoryList", "(Ljava/util/List;)V", "getAppList", "setAppList", "getMode", "setMode", "Ljava/lang/Integer;", "getDailyTime", "setDailyTime", "(Ljava/lang/Integer;)V", "getWorkdayTimeLimit", "setWorkdayTimeLimit", "getWorkdayTime", "setWorkdayTime", "getWeekendTimeLimit", "setWeekendTimeLimit", "getWeekendTime", "setWeekendTime", "Ljava/lang/Byte;", "getEnableCustomDay", "setEnableCustomDay", "(Ljava/lang/Byte;)V", "getCustomTime", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/util/List;)V", "(Ljava/util/List;Ljava/util/List;)V", "bean", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ProfileDpiAppLimitRule implements Serializable {
    @Nullable
    private List<String> appList;
    @Nullable
    private List<String> categoryList;
    @Nullable
    private List<Integer> customTime;
    @Nullable
    private Integer dailyTime;
    @Nullable
    private Boolean enable;
    @Nullable
    private Byte enableCustomDay;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private String f28709id;
    @Nullable
    private String mode;
    @Nullable
    private Integer weekendTime;
    @Nullable
    private Boolean weekendTimeLimit;
    @Nullable
    private Integer workdayTime;
    @Nullable
    private Boolean workdayTimeLimit;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(Integer.valueOf(g.b((String) t10)), Integer.valueOf(g.b((String) t11)));
        }
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule() {
        this((String) null, (Boolean) null, (List) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, c.f80366b, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ProfileDpiAppLimitRule(@Nullable ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        this((String) null, (Boolean) null, (List) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, c.f80366b, (u) null);
        ProfileDpiAppLimitRule profileDpiAppLimitRule2;
        String str;
        List<Integer> list;
        List<String> list2;
        List<String> list3;
        ProfileDpiAppLimitRule profileDpiAppLimitRule3 = profileDpiAppLimitRule;
        Byte b10 = null;
        if (profileDpiAppLimitRule3 != null) {
            str = profileDpiAppLimitRule3.f28709id;
            profileDpiAppLimitRule2 = this;
        } else {
            profileDpiAppLimitRule2 = this;
            str = null;
        }
        ProfileDpiAppLimitRule profileDpiAppLimitRule4 = profileDpiAppLimitRule3;
        profileDpiAppLimitRule2.f28709id = str;
        profileDpiAppLimitRule2.enable = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.enable : null;
        profileDpiAppLimitRule2.categoryList = (profileDpiAppLimitRule4 == null || (list3 = profileDpiAppLimitRule4.categoryList) == null) ? new ArrayList() : new ArrayList(list3);
        profileDpiAppLimitRule2.appList = (profileDpiAppLimitRule4 == null || (list2 = profileDpiAppLimitRule4.appList) == null) ? new ArrayList() : new ArrayList(list2);
        profileDpiAppLimitRule2.mode = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.mode : null;
        profileDpiAppLimitRule2.dailyTime = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.dailyTime : null;
        profileDpiAppLimitRule2.workdayTimeLimit = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.workdayTimeLimit : null;
        profileDpiAppLimitRule2.workdayTime = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.workdayTime : null;
        profileDpiAppLimitRule2.weekendTimeLimit = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.weekendTimeLimit : null;
        profileDpiAppLimitRule2.weekendTime = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.weekendTime : null;
        profileDpiAppLimitRule2.enableCustomDay = profileDpiAppLimitRule4 != null ? profileDpiAppLimitRule4.enableCustomDay : b10;
        profileDpiAppLimitRule2.customTime = (profileDpiAppLimitRule4 == null || (list = profileDpiAppLimitRule4.customTime) == null) ? new ArrayList(CollectionsKt__CollectionsKt.M(0, 0, 0, 0, 0, 0, 0)) : new ArrayList(list);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str) {
        this(str, (Boolean) null, (List) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4094, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool) {
        this(str, bool, (List) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4092, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list) {
        this(str, bool, list, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4088, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2) {
        this(str, bool, list, list2, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4080, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2) {
        this(str, bool, list, list2, str2, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4064, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num) {
        this(str, bool, list, list2, str2, num, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 4032, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2) {
        this(str, bool, list, list2, str2, num, bool2, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, 3968, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2) {
        this(str, bool, list, list2, str2, num, bool2, num2, (Boolean) null, (Integer) null, (Byte) null, (List) null, 3840, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3) {
        this(str, bool, list, list2, str2, num, bool2, num2, bool3, (Integer) null, (Byte) null, (List) null, 3584, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3) {
        this(str, bool, list, list2, str2, num, bool2, num2, bool3, num3, (Byte) null, (List) null, 3072, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10) {
        this(str, bool, list, list2, str2, num, bool2, num2, bool3, num3, b10, (List) null, 2048, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppLimitRule(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10, @Nullable List<Integer> list3) {
        this.f28709id = str;
        this.enable = bool;
        this.categoryList = list;
        this.appList = list2;
        this.mode = str2;
        this.dailyTime = num;
        this.workdayTimeLimit = bool2;
        this.workdayTime = num2;
        this.weekendTimeLimit = bool3;
        this.weekendTime = num3;
        this.enableCustomDay = b10;
        this.customTime = list3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProfileDpiAppLimitRule(java.lang.String r14, java.lang.Boolean r15, java.util.List r16, java.util.List r17, java.lang.String r18, java.lang.Integer r19, java.lang.Boolean r20, java.lang.Integer r21, java.lang.Boolean r22, java.lang.Integer r23, java.lang.Byte r24, java.util.List r25, int r26, kotlin.jvm.internal.u r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r2
            goto L_0x0049
        L_0x0047:
            r10 = r22
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r2
            goto L_0x0051
        L_0x004f:
            r11 = r23
        L_0x0051:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0057
            r12 = r2
            goto L_0x0059
        L_0x0057:
            r12 = r24
        L_0x0059:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r2 = r25
        L_0x0060:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule.<init>(java.lang.String, java.lang.Boolean, java.util.List, java.util.List, java.lang.String, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Byte, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ProfileDpiAppLimitRule(@Nullable List<String> list, @Nullable List<String> list2) {
        this((String) null, (Boolean) null, (List) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Byte) null, (List) null, c.f80366b, (u) null);
        this.categoryList = list;
        this.appList = list2;
    }

    public static /* synthetic */ ProfileDpiAppLimitRule copy$default(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str, Boolean bool, List list, List list2, String str2, Integer num, Boolean bool2, Integer num2, Boolean bool3, Integer num3, Byte b10, List list3, int i10, Object obj) {
        ProfileDpiAppLimitRule profileDpiAppLimitRule2 = profileDpiAppLimitRule;
        int i11 = i10;
        return profileDpiAppLimitRule.copy((i11 & 1) != 0 ? profileDpiAppLimitRule2.f28709id : str, (i11 & 2) != 0 ? profileDpiAppLimitRule2.enable : bool, (i11 & 4) != 0 ? profileDpiAppLimitRule2.categoryList : list, (i11 & 8) != 0 ? profileDpiAppLimitRule2.appList : list2, (i11 & 16) != 0 ? profileDpiAppLimitRule2.mode : str2, (i11 & 32) != 0 ? profileDpiAppLimitRule2.dailyTime : num, (i11 & 64) != 0 ? profileDpiAppLimitRule2.workdayTimeLimit : bool2, (i11 & 128) != 0 ? profileDpiAppLimitRule2.workdayTime : num2, (i11 & 256) != 0 ? profileDpiAppLimitRule2.weekendTimeLimit : bool3, (i11 & 512) != 0 ? profileDpiAppLimitRule2.weekendTime : num3, (i11 & 1024) != 0 ? profileDpiAppLimitRule2.enableCustomDay : b10, (i11 & 2048) != 0 ? profileDpiAppLimitRule2.customTime : list3);
    }

    @Nullable
    public final String component1() {
        return this.f28709id;
    }

    @Nullable
    public final Integer component10() {
        return this.weekendTime;
    }

    @Nullable
    public final Byte component11() {
        return this.enableCustomDay;
    }

    @Nullable
    public final List<Integer> component12() {
        return this.customTime;
    }

    @Nullable
    public final Boolean component2() {
        return this.enable;
    }

    @Nullable
    public final List<String> component3() {
        return this.categoryList;
    }

    @Nullable
    public final List<String> component4() {
        return this.appList;
    }

    @Nullable
    public final String component5() {
        return this.mode;
    }

    @Nullable
    public final Integer component6() {
        return this.dailyTime;
    }

    @Nullable
    public final Boolean component7() {
        return this.workdayTimeLimit;
    }

    @Nullable
    public final Integer component8() {
        return this.workdayTime;
    }

    @Nullable
    public final Boolean component9() {
        return this.weekendTimeLimit;
    }

    @NotNull
    public final ProfileDpiAppLimitRule copy(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str2, @Nullable Integer num, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable Integer num3, @Nullable Byte b10, @Nullable List<Integer> list3) {
        return new ProfileDpiAppLimitRule(str, bool, list, list2, str2, num, bool2, num2, bool3, num3, b10, list3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileDpiAppLimitRule)) {
            return false;
        }
        ProfileDpiAppLimitRule profileDpiAppLimitRule = (ProfileDpiAppLimitRule) obj;
        return f0.g(this.f28709id, profileDpiAppLimitRule.f28709id) && f0.g(this.enable, profileDpiAppLimitRule.enable) && f0.g(this.categoryList, profileDpiAppLimitRule.categoryList) && f0.g(this.appList, profileDpiAppLimitRule.appList) && f0.g(this.mode, profileDpiAppLimitRule.mode) && f0.g(this.dailyTime, profileDpiAppLimitRule.dailyTime) && f0.g(this.workdayTimeLimit, profileDpiAppLimitRule.workdayTimeLimit) && f0.g(this.workdayTime, profileDpiAppLimitRule.workdayTime) && f0.g(this.weekendTimeLimit, profileDpiAppLimitRule.weekendTimeLimit) && f0.g(this.weekendTime, profileDpiAppLimitRule.weekendTime) && f0.g(this.enableCustomDay, profileDpiAppLimitRule.enableCustomDay) && f0.g(this.customTime, profileDpiAppLimitRule.customTime);
    }

    @Nullable
    public final List<String> getAppList() {
        return this.appList;
    }

    @Nullable
    public final List<String> getCategoryList() {
        return this.categoryList;
    }

    @Nullable
    public final List<Integer> getCustomTime() {
        return this.customTime;
    }

    @Nullable
    public final Integer getDailyTime() {
        return this.dailyTime;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Byte getEnableCustomDay() {
        return this.enableCustomDay;
    }

    @Nullable
    public final String getId() {
        return this.f28709id;
    }

    @Nullable
    public final Integer getIdInt() {
        String str = this.f28709id;
        if (str != null) {
            return t.X0(str);
        }
        return null;
    }

    @Nullable
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final Integer getWeekendTime() {
        return this.weekendTime;
    }

    @Nullable
    public final Boolean getWeekendTimeLimit() {
        return this.weekendTimeLimit;
    }

    @Nullable
    public final Integer getWorkdayTime() {
        return this.workdayTime;
    }

    @Nullable
    public final Boolean getWorkdayTimeLimit() {
        return this.workdayTimeLimit;
    }

    public int hashCode() {
        String str = this.f28709id;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.enable;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.categoryList;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.appList;
        int hashCode4 = (hashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.mode;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.dailyTime;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.workdayTimeLimit;
        int hashCode7 = (hashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.workdayTime;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.weekendTimeLimit;
        int hashCode9 = (hashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num3 = this.weekendTime;
        int hashCode10 = (hashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Byte b10 = this.enableCustomDay;
        int hashCode11 = (hashCode10 + (b10 == null ? 0 : b10.hashCode())) * 31;
        List<Integer> list3 = this.customTime;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return hashCode11 + i10;
    }

    public final boolean isEnable() {
        Boolean bool = this.enable;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void setAppList(@Nullable List<String> list) {
        this.appList = list;
    }

    public final void setCategoryList(@Nullable List<String> list) {
        this.categoryList = list;
    }

    public final void setCustomTime(int i10, int i11) {
        if (this.customTime == null) {
            this.customTime = new ArrayList();
        }
        List<Integer> list = this.customTime;
        List<Integer> list2 = null;
        int[] P5 = list != null ? CollectionsKt___CollectionsKt.P5(list) : null;
        if (P5 != null) {
            P5[i10] = i11;
        }
        if (P5 != null) {
            list2 = m.r(P5);
        }
        this.customTime = list2;
    }

    public final void setCustomTime(@Nullable List<Integer> list) {
        this.customTime = list;
    }

    public final void setDailyTime(@Nullable Integer num) {
        this.dailyTime = num;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableCustomDay(@Nullable Byte b10) {
        this.enableCustomDay = b10;
    }

    public final void setId(@Nullable String str) {
        this.f28709id = str;
    }

    public final void setMode(@Nullable String str) {
        this.mode = str;
    }

    public final void setWeekendTime(@Nullable Integer num) {
        this.weekendTime = num;
    }

    public final void setWeekendTimeLimit(@Nullable Boolean bool) {
        this.weekendTimeLimit = bool;
    }

    public final void setWorkdayTime(@Nullable Integer num) {
        this.workdayTime = num;
    }

    public final void setWorkdayTimeLimit(@Nullable Boolean bool) {
        this.workdayTimeLimit = bool;
    }

    public final void sortCategoryList() {
        List<String> list = this.categoryList;
        this.categoryList = list != null ? CollectionsKt___CollectionsKt.p5(list, new a()) : null;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiAppLimitRule(id=" + this.f28709id + ", enable=" + this.enable + ", categoryList=" + this.categoryList + ", appList=" + this.appList + ", mode=" + this.mode + ", dailyTime=" + this.dailyTime + ", workdayTimeLimit=" + this.workdayTimeLimit + ", workdayTime=" + this.workdayTime + ", weekendTimeLimit=" + this.weekendTimeLimit + ", weekendTime=" + this.weekendTime + ", enableCustomDay=" + this.enableCustomDay + ", customTime=" + this.customTime + ')';
    }
}
