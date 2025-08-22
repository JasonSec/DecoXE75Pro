package com.tplink.apps.data.ecomode.advanced.model;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 `2\u00020\u0001:\u0001aB\t\b\u0016¢\u0006\u0004\bZ\u0010[B\u0013\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bZ\u0010\u001aB\u001d\b\u0016\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bZ\u0010\\Bm\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00106\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010A\u001a\u0004\u0018\u00010/¢\u0006\u0004\bZ\u0010]Bc\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00106\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010D\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010G\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bZ\u0010^B\u0001\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00106\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010A\u001a\u0004\u0018\u00010/\u0012\b\u0010P\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R¢\u0006\u0004\bZ\u0010_J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0002J\u0010\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0014\u001a\u00020\u0002R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0016\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001aR$\u0010>\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010\u0018\"\u0004\b@\u0010\u001aR$\u0010A\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u00103\"\u0004\bC\u00105R$\u0010D\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0016\u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010\u001aR$\u0010G\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0016\u001a\u0004\bH\u0010\u0018\"\u0004\bI\u0010\u001aR$\u0010J\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0016\u001a\u0004\bP\u0010\u0018\"\u0004\bQ\u0010\u001aR*\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006b"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "Ljava/io/Serializable;", "", "isHideSkip", "Ljava/util/Calendar;", "getDeviceCalendar", "isDevicePhoneTimeDifferent", "isEcoAutoMode", "isEcoSmartMode", "isEcoLevel1", "isEcoLevelHigh", "", "getEcoActiveDeviceCount", "isEcoModeListSingle", "Lkotlin/d1;", "checkTurnOnParams", "isEcoAutoActive", "", "deviceId", "isDeviceLastTurnOff", "isEcoModeEnable", "hasSetEcoMode", "Ljava/lang/Boolean;", "getHasSetEcoMode", "()Ljava/lang/Boolean;", "setHasSetEcoMode", "(Ljava/lang/Boolean;)V", "hasSetEcoModeAuto", "getHasSetEcoModeAuto", "setHasSetEcoModeAuto", "enable", "getEnable", "setEnable", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "powerMode", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "getPowerMode", "()Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "setPowerMode", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "duration", "Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "getDuration", "()Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;", "setDuration", "(Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;)V", "", "systemTime", "Ljava/lang/Long;", "getSystemTime", "()Ljava/lang/Long;", "setSystemTime", "(Ljava/lang/Long;)V", "timezone", "Ljava/lang/Integer;", "getTimezone", "()Ljava/lang/Integer;", "setTimezone", "(Ljava/lang/Integer;)V", "isActive", "setActive", "canSkipSchedule", "getCanSkipSchedule", "setCanSkipSchedule", "timeStamp", "getTimeStamp", "setTimeStamp", "hasSkipSchedule", "getHasSkipSchedule", "setHasSkipSchedule", "dailylightSaving", "getDailylightSaving", "setDailylightSaving", "tzRegion", "Ljava/lang/String;", "getTzRegion", "()Ljava/lang/String;", "setTzRegion", "(Ljava/lang/String;)V", "isAllSet", "setAllSet", "", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "ecoModeList", "Ljava/util/List;", "getEcoModeList", "()Ljava/util/List;", "setEcoModeList", "(Ljava/util/List;)V", "<init>", "()V", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Boolean;)V", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;Ljava/lang/Long;)V", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/ecomode/advanced/model/DurationBean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;)V", "Companion", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModeAdvancedSettingsInfo implements Serializable {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int GAP_TIME = 10;
    public static final int MILLISECONDS_TRANS = 1000;
    public static final int MIN_SECOND = 60;
    @Nullable
    private Boolean canSkipSchedule;
    @Nullable
    private Boolean dailylightSaving;
    @Nullable
    private DurationBean duration;
    @Nullable
    private List<EcoModeDeviceItem> ecoModeList;
    @Nullable
    private Boolean enable;
    @Nullable
    private Boolean hasSetEcoMode;
    @Nullable
    private Boolean hasSetEcoModeAuto;
    @Nullable
    private Boolean hasSkipSchedule;
    @Nullable
    private Boolean isActive;
    @Nullable
    private Boolean isAllSet;
    @Nullable
    private PowerModeBean powerMode;
    @Nullable
    private Long systemTime;
    @Nullable
    private Long timeStamp;
    @Nullable
    private Integer timezone;
    @Nullable
    private String tzRegion;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo$a;", "", "", "GAP_TIME", "I", "MILLISECONDS_TRANS", "MIN_SECOND", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public EcoModeAdvancedSettingsInfo() {
    }

    public EcoModeAdvancedSettingsInfo(@Nullable PowerModeBean powerModeBean, @Nullable Boolean bool) {
        this.powerMode = powerModeBean;
        this.enable = bool;
    }

    public EcoModeAdvancedSettingsInfo(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public EcoModeAdvancedSettingsInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable PowerModeBean powerModeBean, @Nullable Long l10, @Nullable Integer num, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6) {
        this.hasSetEcoMode = bool;
        this.enable = bool2;
        this.powerMode = powerModeBean;
        this.systemTime = l10;
        this.timezone = num;
        this.isActive = bool3;
        this.canSkipSchedule = bool4;
        this.hasSkipSchedule = bool5;
        this.dailylightSaving = bool6;
    }

    public EcoModeAdvancedSettingsInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable PowerModeBean powerModeBean, @Nullable Long l10, @Nullable Integer num, @Nullable String str, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable DurationBean durationBean, @Nullable Long l11) {
        this.hasSetEcoMode = bool;
        this.enable = bool2;
        this.powerMode = powerModeBean;
        this.systemTime = l10;
        this.timezone = num;
        this.tzRegion = str;
        this.isActive = bool3;
        this.canSkipSchedule = bool4;
        this.duration = durationBean;
        this.timeStamp = l11;
    }

    public EcoModeAdvancedSettingsInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable PowerModeBean powerModeBean, @Nullable Long l10, @Nullable Integer num, @Nullable String str, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable DurationBean durationBean, @Nullable Long l11, @Nullable Boolean bool6, @Nullable List<EcoModeDeviceItem> list) {
        this.hasSetEcoMode = bool;
        this.hasSetEcoModeAuto = bool2;
        this.enable = bool3;
        this.powerMode = powerModeBean;
        this.systemTime = l10;
        this.timezone = num;
        this.tzRegion = str;
        this.isActive = bool4;
        this.canSkipSchedule = bool5;
        this.duration = durationBean;
        this.timeStamp = l11;
        this.isAllSet = bool6;
        this.ecoModeList = list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        if ((r0 == null || r0.isEmpty()) != false) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void checkTurnOnParams() {
        /*
            r2 = this;
            r0 = 0
            r2.isActive = r0
            java.lang.Boolean r0 = r2.isAllSet
            if (r0 == 0) goto L_0x0019
            java.util.List<com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem> r0 = r2.ecoModeList
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r0 = 0
            goto L_0x0017
        L_0x0016:
            r0 = 1
        L_0x0017:
            if (r0 == 0) goto L_0x001d
        L_0x0019:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.isAllSet = r0
        L_0x001d:
            java.lang.Boolean r0 = r2.isAllSet
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x003d
            r2.enable = r1
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r2.powerMode
            if (r0 != 0) goto L_0x0037
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = new com.tplink.apps.data.ecomode.advanced.model.PowerModeBean
            java.lang.String r1 = "auto_power"
            r0.<init>((java.lang.String) r1)
            r2.powerMode = r0
            goto L_0x0061
        L_0x0037:
            if (r0 == 0) goto L_0x0061
            r0.checkTurnOnPowerMode()
            goto L_0x0061
        L_0x003d:
            java.lang.Boolean r0 = r2.isAllSet
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0061
            java.util.List<com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem> r0 = r2.ecoModeList
            if (r0 == 0) goto L_0x0061
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0051:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0061
            java.lang.Object r1 = r0.next()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r1 = (com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem) r1
            r1.checkTurnOnParams()
            goto L_0x0051
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo.checkTurnOnParams():void");
    }

    @Nullable
    public final Boolean getCanSkipSchedule() {
        return this.canSkipSchedule;
    }

    @Nullable
    public final Boolean getDailylightSaving() {
        return this.dailylightSaving;
    }

    @NotNull
    public final Calendar getDeviceCalendar() {
        int i10;
        Calendar instance = Calendar.getInstance();
        if (!(this.timezone == null || this.systemTime == null)) {
            TimeZone timeZone = TimeZone.getDefault();
            String str = this.tzRegion;
            if (str != null) {
                timeZone = TimeZone.getTimeZone(str);
            } else {
                if (f0.g(this.dailylightSaving, Boolean.TRUE)) {
                    Integer num = this.timezone;
                    f0.m(num);
                    i10 = num.intValue() + 60;
                } else {
                    Integer num2 = this.timezone;
                    f0.m(num2);
                    i10 = num2.intValue();
                }
                timeZone.setRawOffset(i10 * 60 * 1000);
            }
            instance.setTimeZone(timeZone);
            Long l10 = this.systemTime;
            f0.m(l10);
            instance.setTime(new Date(l10.longValue() * ((long) 1000)));
        }
        f0.o(instance, "calendar");
        return instance;
    }

    @Nullable
    public final DurationBean getDuration() {
        return this.duration;
    }

    public final int getEcoActiveDeviceCount() {
        List<EcoModeDeviceItem> list = this.ecoModeList;
        int i10 = 0;
        if (list != null) {
            Iterable<EcoModeDeviceItem> iterable = list;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (EcoModeDeviceItem isActive2 : iterable) {
                    if (f0.g(isActive2.isActive(), Boolean.TRUE) && (i10 = i10 + 1) < 0) {
                        CollectionsKt__CollectionsKt.W();
                    }
                }
            }
        }
        return i10;
    }

    @Nullable
    public final List<EcoModeDeviceItem> getEcoModeList() {
        return this.ecoModeList;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getHasSetEcoMode() {
        return this.hasSetEcoMode;
    }

    @Nullable
    public final Boolean getHasSetEcoModeAuto() {
        return this.hasSetEcoModeAuto;
    }

    @Nullable
    public final Boolean getHasSkipSchedule() {
        return this.hasSkipSchedule;
    }

    @Nullable
    public final PowerModeBean getPowerMode() {
        return this.powerMode;
    }

    @Nullable
    public final Long getSystemTime() {
        return this.systemTime;
    }

    @Nullable
    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    @Nullable
    public final Integer getTimezone() {
        return this.timezone;
    }

    @Nullable
    public final String getTzRegion() {
        return this.tzRegion;
    }

    @Nullable
    public final Boolean isActive() {
        return this.isActive;
    }

    @Nullable
    public final Boolean isAllSet() {
        return this.isAllSet;
    }

    public final boolean isDeviceLastTurnOff(@Nullable String str) {
        boolean z10;
        boolean z11;
        List<EcoModeDeviceItem> list = this.ecoModeList;
        if (list != null) {
            f0.m(list);
            Iterator<EcoModeDeviceItem> it2 = list.iterator();
            z11 = false;
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                EcoModeDeviceItem next = it2.next();
                if (f0.g(str, next.getDeviceId())) {
                    z11 = f0.g(next.getEnable(), Boolean.TRUE);
                } else if (f0.g(next.getEnable(), Boolean.TRUE)) {
                    z10 = false;
                    break;
                } else {
                    z10 = true;
                }
            }
        } else {
            z11 = false;
            z10 = false;
        }
        return z11 && z10;
    }

    public final boolean isDevicePhoneTimeDifferent() {
        if (this.systemTime == null) {
            return false;
        }
        Long l10 = this.systemTime;
        f0.m(l10);
        return Math.abs((Calendar.getInstance().getTime().getTime() / ((long) 1000)) - l10.longValue()) > 600;
    }

    public final boolean isEcoAutoActive() {
        Boolean bool = this.isAllSet;
        Boolean bool2 = Boolean.TRUE;
        return f0.g(bool, bool2) ? f0.g(this.isActive, bool2) : getEcoActiveDeviceCount() != 0;
    }

    public final boolean isEcoAutoMode() {
        PowerModeBean powerModeBean = this.powerMode;
        return f0.g("auto", powerModeBean != null ? powerModeBean.getType() : null);
    }

    public final boolean isEcoLevel1() {
        PowerModeBean powerModeBean = this.powerMode;
        if (powerModeBean != null) {
            f0.m(powerModeBean);
            if (f0.g("normal_power", powerModeBean.getType())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEcoLevelHigh() {
        if (f0.g(this.isAllSet, Boolean.TRUE)) {
            PowerModeBean powerModeBean = this.powerMode;
            String str = null;
            if (f0.g("low_power", powerModeBean != null ? powerModeBean.getType() : null)) {
                return true;
            }
            PowerModeBean powerModeBean2 = this.powerMode;
            if (powerModeBean2 != null) {
                str = powerModeBean2.getType();
            }
            return f0.g("super_low_power", str);
        }
        Collection collection = this.ecoModeList;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        List<EcoModeDeviceItem> list = this.ecoModeList;
        f0.m(list);
        for (EcoModeDeviceItem isItemEcoLevelHigh : list) {
            if (isItemEcoLevelHigh.isItemEcoLevelHigh()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEcoModeEnable() {
        Boolean bool = this.isAllSet;
        Boolean bool2 = Boolean.TRUE;
        if (f0.g(bool, bool2)) {
            return f0.g(this.enable, bool2);
        }
        List<EcoModeDeviceItem> list = this.ecoModeList;
        if (list == null) {
            return false;
        }
        f0.m(list);
        for (EcoModeDeviceItem enable2 : list) {
            if (f0.g(enable2.getEnable(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEcoModeListSingle() {
        List<EcoModeDeviceItem> list = this.ecoModeList;
        return list != null && list.size() == 1;
    }

    public final boolean isEcoSmartMode() {
        PowerModeBean powerModeBean = this.powerMode;
        return f0.g("auto_power", powerModeBean != null ? powerModeBean.getType() : null);
    }

    public final boolean isHideSkip() {
        if (this.timeStamp != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Long l10 = this.timeStamp;
            f0.m(l10);
            if ((currentTimeMillis - l10.longValue()) / ((long) 1000) < 60) {
                return true;
            }
        }
        return false;
    }

    public final void setActive(@Nullable Boolean bool) {
        this.isActive = bool;
    }

    public final void setAllSet(@Nullable Boolean bool) {
        this.isAllSet = bool;
    }

    public final void setCanSkipSchedule(@Nullable Boolean bool) {
        this.canSkipSchedule = bool;
    }

    public final void setDailylightSaving(@Nullable Boolean bool) {
        this.dailylightSaving = bool;
    }

    public final void setDuration(@Nullable DurationBean durationBean) {
        this.duration = durationBean;
    }

    public final void setEcoModeList(@Nullable List<EcoModeDeviceItem> list) {
        this.ecoModeList = list;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setHasSetEcoMode(@Nullable Boolean bool) {
        this.hasSetEcoMode = bool;
    }

    public final void setHasSetEcoModeAuto(@Nullable Boolean bool) {
        this.hasSetEcoModeAuto = bool;
    }

    public final void setHasSkipSchedule(@Nullable Boolean bool) {
        this.hasSkipSchedule = bool;
    }

    public final void setPowerMode(@Nullable PowerModeBean powerModeBean) {
        this.powerMode = powerModeBean;
    }

    public final void setSystemTime(@Nullable Long l10) {
        this.systemTime = l10;
    }

    public final void setTimeStamp(@Nullable Long l10) {
        this.timeStamp = l10;
    }

    public final void setTimezone(@Nullable Integer num) {
        this.timezone = num;
    }

    public final void setTzRegion(@Nullable String str) {
        this.tzRegion = str;
    }
}
