package com.tplink.apps.data.ecomode.advanced.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 S2\u00020\u0001:\u0001TB\t\b\u0016¢\u0006\u0004\bK\u0010'B\u0011\b\u0016\u0012\u0006\u0010L\u001a\u00020\u0000¢\u0006\u0004\bK\u0010MB\u0011\b\u0016\u0012\u0006\u0010N\u001a\u00020D¢\u0006\u0004\bK\u0010JB\u0013\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bK\u0010%B\u001d\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010(\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bK\u0010OB\u001d\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bK\u0010PB\u0001\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010(\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010+\u001a\u0004\u0018\u00010\u001f\u0012\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0014\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030A\u0018\u00010A\u0012\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bK\u0010QBm\b\u0016\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010(\u001a\u0004\u0018\u00010\u001f\u0012\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0014\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030A\u0018\u00010A¢\u0006\u0004\bK\u0010RJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u001e\u0010\b\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u0002H\u0002J \u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J.\u0010\u0012\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u0014J\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0000J\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0017J\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0000R*\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010(\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R$\u0010+\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010/\u001a\u0004\b<\u00101\"\u0004\b=\u00103R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010/\u001a\u0004\b?\u00101\"\u0004\b@\u00103R0\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030A\u0018\u00010A8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010/\u001a\u0004\bC\u00101\"\u0004\b\u0018\u00103R$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006U"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "Ljava/io/Serializable;", "", "", "list", "", "isListEmptyOrAllZeros", "customList", "isCustomListEmpty", "initialBean", "powerMode", "isAllZero", "isDailyChanged", "isWeekdayChanged", "isCustomChanged", "T", "l1", "l2", "isListNotEquals", "isAdvancedPowerMoe", "", "index", "getCustomTimeFromIndex", "Lkotlin/d1;", "setCustomTime", "other", "isScheduleTypeChanged", "checkParamsAvailable", "checkTurnOnPowerMode", "that", "merge", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getType$annotations", "()V", "scheduleMode", "getScheduleMode", "setScheduleMode", "beyondScheduleMode", "getBeyondScheduleMode", "setBeyondScheduleMode", "dailyTime", "Ljava/util/List;", "getDailyTime", "()Ljava/util/List;", "setDailyTime", "(Ljava/util/List;)V", "", "workdayConfig", "Ljava/lang/Byte;", "getWorkdayConfig", "()Ljava/lang/Byte;", "setWorkdayConfig", "(Ljava/lang/Byte;)V", "workdayTime", "getWorkdayTime", "setWorkdayTime", "weekendTime", "getWeekendTime", "setWeekendTime", "", "customTime", "getCustomTime", "Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;", "subOptions", "Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;", "getSubOptions", "()Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;", "setSubOptions", "(Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;)V", "<init>", "bean", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "option", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/tplink/apps/data/ecomode/advanced/model/SubOptionsInfo;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Byte;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Companion", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class PowerModeBean implements Serializable {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int LIST_SIZE = 7;
    public static final int MAX_NUM = 6;
    public static final int MIN_NUM = 0;
    @Nullable
    private String beyondScheduleMode;
    @Nullable
    private List<List<Short>> customTime;
    @Nullable
    private List<Short> dailyTime;
    @Nullable
    private String scheduleMode;
    @Nullable
    private SubOptionsInfo subOptions;
    @Nullable
    private String type;
    @Nullable
    private List<Short> weekendTime;
    @Nullable
    private Byte workdayConfig;
    @Nullable
    private List<Short> workdayTime;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean$a;", "", "", "LIST_SIZE", "I", "MAX_NUM", "MIN_NUM", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public PowerModeBean() {
    }

    public PowerModeBean(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "bean");
        this.type = powerModeBean.type;
        this.scheduleMode = powerModeBean.scheduleMode;
    }

    public PowerModeBean(@NotNull SubOptionsInfo subOptionsInfo) {
        f0.p(subOptionsInfo, "option");
        this.subOptions = subOptionsInfo;
    }

    public PowerModeBean(@Nullable String str) {
        this.type = str;
    }

    public PowerModeBean(@Nullable String str, @Nullable SubOptionsInfo subOptionsInfo) {
        this.type = str;
        this.subOptions = subOptionsInfo;
    }

    public PowerModeBean(@Nullable String str, @Nullable String str2) {
        this.type = str;
        this.scheduleMode = str2;
    }

    public PowerModeBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Short> list, @Nullable Byte b10, @Nullable List<Short> list2, @Nullable List<Short> list3, @Nullable List<List<Short>> list4, @Nullable SubOptionsInfo subOptionsInfo) {
        this.type = str;
        this.scheduleMode = str2;
        this.beyondScheduleMode = str3;
        this.dailyTime = list;
        this.workdayConfig = b10;
        this.workdayTime = list2;
        this.weekendTime = list3;
        this.customTime = list4;
        this.subOptions = subOptionsInfo;
    }

    public PowerModeBean(@Nullable String str, @Nullable String str2, @Nullable List<Short> list, @Nullable Byte b10, @Nullable List<Short> list2, @Nullable List<Short> list3, @Nullable List<List<Short>> list4) {
        this.type = str;
        this.scheduleMode = str2;
        this.dailyTime = list;
        this.workdayConfig = b10;
        this.workdayTime = list2;
        this.weekendTime = list3;
        this.customTime = list4;
    }

    public static /* synthetic */ void getType$annotations() {
    }

    private final boolean isAdvancedPowerMoe() {
        return f0.g(this.type, "auto_power") || f0.g(this.type, "normal_power") || f0.g(this.type, "low_power") || f0.g(this.type, "super_low_power");
    }

    private final boolean isCustomChanged(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!f0.g("custom", powerModeBean.scheduleMode) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        return isListNotEquals(powerModeBean2.customTime, powerModeBean.customTime);
    }

    private final boolean isCustomListEmpty(List<? extends List<Short>> list) {
        if (list == null) {
            return true;
        }
        Iterable<List> iterable = list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (List isListEmptyOrAllZeros : iterable) {
            if (!isListEmptyOrAllZeros(isListEmptyOrAllZeros)) {
                return false;
            }
        }
        return true;
    }

    private final boolean isDailyChanged(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!f0.g("daily", powerModeBean.scheduleMode) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        return isListNotEquals(powerModeBean2.dailyTime, powerModeBean.dailyTime);
    }

    private final boolean isListEmptyOrAllZeros(List<Short> list) {
        boolean z10;
        if (list == null) {
            return true;
        }
        Iterable<Number> iterable = list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Number shortValue : iterable) {
            if (shortValue.shortValue() == 0) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    private final <T> boolean isListNotEquals(List<? extends T> list, List<? extends T> list2) {
        return (list == list2 || list == null || list2 == null || f0.g(list, list2)) ? false : true;
    }

    private final boolean isWeekdayChanged(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!f0.g("workday", powerModeBean.scheduleMode) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        Byte b10 = powerModeBean2.workdayConfig;
        Integer num = null;
        Integer valueOf = b10 != null ? Integer.valueOf(b10.byteValue()) : null;
        Byte b11 = powerModeBean.workdayConfig;
        if (b11 != null) {
            num = Integer.valueOf(b11.byteValue());
        }
        if (f0.g(valueOf, num) && !isListNotEquals(powerModeBean2.workdayTime, powerModeBean.workdayTime)) {
            return isListNotEquals(powerModeBean2.weekendTime, powerModeBean.weekendTime);
        }
        return true;
    }

    public final boolean checkParamsAvailable() {
        String str = this.scheduleMode;
        if (str == null) {
            return true;
        }
        int hashCode = str.hashCode();
        if (hashCode != -1349088399) {
            if (hashCode != 95346201) {
                if (hashCode != 1525159659 || !str.equals("workday") || !isListEmptyOrAllZeros(this.workdayTime) || !isListEmptyOrAllZeros(this.weekendTime)) {
                    return true;
                }
            } else if (!str.equals("daily") || !isListEmptyOrAllZeros(this.dailyTime)) {
                return true;
            }
        } else if (!str.equals("custom") || !isCustomListEmpty(this.customTime)) {
            return true;
        }
        return false;
    }

    public final void checkTurnOnPowerMode() {
        String str = this.type;
        boolean z10 = false;
        if ((str == null || str.length() == 0) || !isAdvancedPowerMoe()) {
            this.type = "auto_power";
        }
        if (!f0.g(this.type, "auto_power")) {
            String str2 = this.scheduleMode;
            if (str2 == null || str2.length() == 0) {
                z10 = true;
            }
            if (z10) {
                this.scheduleMode = "always";
            }
        }
    }

    @Nullable
    public final String getBeyondScheduleMode() {
        return this.beyondScheduleMode;
    }

    @Nullable
    public final List<List<Short>> getCustomTime() {
        return this.customTime;
    }

    @NotNull
    public final List<Short> getCustomTimeFromIndex(int i10) {
        List<List<Short>> list = this.customTime;
        if (list != null) {
            f0.m(list);
            if (list.size() > i10) {
                List<List<Short>> list2 = this.customTime;
                f0.m(list2);
                return list2.get(i10);
            }
        }
        return new ArrayList();
    }

    @Nullable
    public final List<Short> getDailyTime() {
        return this.dailyTime;
    }

    @Nullable
    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    @Nullable
    public final SubOptionsInfo getSubOptions() {
        return this.subOptions;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<Short> getWeekendTime() {
        return this.weekendTime;
    }

    @Nullable
    public final Byte getWorkdayConfig() {
        return this.workdayConfig;
    }

    @Nullable
    public final List<Short> getWorkdayTime() {
        return this.workdayTime;
    }

    public final boolean isScheduleTypeChanged(@Nullable PowerModeBean powerModeBean) {
        boolean z10 = true;
        if (powerModeBean == null) {
            return true;
        }
        if (!f0.g(this.scheduleMode, powerModeBean.scheduleMode) && f0.g("always", powerModeBean.scheduleMode)) {
            return true;
        }
        boolean isListEmptyOrAllZeros = isListEmptyOrAllZeros(powerModeBean.dailyTime);
        if (f0.g("daily", powerModeBean.scheduleMode)) {
            return isDailyChanged(this, powerModeBean, isListEmptyOrAllZeros);
        }
        if (!isListEmptyOrAllZeros(powerModeBean.workdayTime) || !isListEmptyOrAllZeros(powerModeBean.weekendTime)) {
            z10 = false;
        }
        if (f0.g("workday", powerModeBean.scheduleMode)) {
            return isWeekdayChanged(this, powerModeBean, z10);
        }
        boolean isCustomListEmpty = isCustomListEmpty(powerModeBean.customTime);
        if (f0.g("custom", powerModeBean.scheduleMode)) {
            return isCustomChanged(this, powerModeBean, isCustomListEmpty);
        }
        return false;
    }

    public final void merge(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "that");
        String str = powerModeBean.type;
        if (str != null) {
            this.type = str;
        }
        String str2 = powerModeBean.scheduleMode;
        if (str2 != null) {
            this.scheduleMode = str2;
        }
        List<Short> list = powerModeBean.dailyTime;
        if (list != null) {
            this.dailyTime = list;
        }
        List<Short> list2 = powerModeBean.workdayTime;
        if (list2 != null) {
            this.workdayTime = list2;
        }
        List<Short> list3 = powerModeBean.weekendTime;
        if (list3 != null) {
            this.weekendTime = list3;
        }
        Byte b10 = powerModeBean.workdayConfig;
        if (b10 != null) {
            this.workdayConfig = b10;
        }
        List<List<Short>> list4 = powerModeBean.customTime;
        if (list4 != null) {
            this.customTime = list4;
        }
    }

    public final void setBeyondScheduleMode(@Nullable String str) {
        this.beyondScheduleMode = str;
    }

    public final void setCustomTime(int i10, @Nullable List<Short> list) {
        Collection collection = this.customTime;
        boolean z10 = false;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList(7);
            this.customTime = arrayList;
            f0.n(arrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            arrayList.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list2 = this.customTime;
            f0.n(list2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list2).add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list3 = this.customTime;
            f0.n(list3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list3).add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list4 = this.customTime;
            f0.n(list4, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list4).add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list5 = this.customTime;
            f0.n(list5, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list5).add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list6 = this.customTime;
            f0.n(list6, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list6).add(new ArrayList(Collections.nCopies(6, (short) 0)));
            List<List<Short>> list7 = this.customTime;
            f0.n(list7, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableList<kotlin.Short>>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.collections.MutableList<kotlin.Short>> }");
            ((ArrayList) list7).add(new ArrayList(Collections.nCopies(6, (short) 0)));
        }
        List<List<Short>> list8 = this.customTime;
        f0.m(list8);
        if (list8.size() > i10) {
            List<List<Short>> list9 = this.customTime;
            f0.m(list9);
            list9.get(i10).clear();
            List<List<Short>> list10 = this.customTime;
            f0.m(list10);
            f0.m(list);
            list10.get(i10).addAll(list);
        }
    }

    public final void setCustomTime(@Nullable List<List<Short>> list) {
        this.customTime = list;
    }

    public final void setDailyTime(@Nullable List<Short> list) {
        this.dailyTime = list;
    }

    public final void setScheduleMode(@Nullable String str) {
        this.scheduleMode = str;
    }

    public final void setSubOptions(@Nullable SubOptionsInfo subOptionsInfo) {
        this.subOptions = subOptionsInfo;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setWeekendTime(@Nullable List<Short> list) {
        this.weekendTime = list;
    }

    public final void setWorkdayConfig(@Nullable Byte b10) {
        this.workdayConfig = b10;
    }

    public final void setWorkdayTime(@Nullable List<Short> list) {
        this.workdayTime = list;
    }
}
