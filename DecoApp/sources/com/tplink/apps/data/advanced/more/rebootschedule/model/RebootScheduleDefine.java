package com.tplink.apps.data.advanced.more.rebootschedule.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine;", "", "", "b", "Ljava/lang/String;", "EVERY_DAY_TYPE", "c", "EVERY_WEEK_TYPE", "d", "EVERY_MONTH_TYPE", "<init>", "()V", "RepeatRuleMode", "more_release"}, k = 1, mv = {1, 7, 1})
public final class RebootScheduleDefine {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final RebootScheduleDefine f28174a = new RebootScheduleDefine();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f28175b = "every_day";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f28176c = "every_week";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f28177d = "every_month";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;", "", "", "toString", "strName", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "EVERY_DAY", "EVERY_WEEK", "EVERY_MONTH", "more_release"}, k = 1, mv = {1, 7, 1})
    public enum RepeatRuleMode {
        EVERY_DAY("every_day"),
        EVERY_WEEK("every_week"),
        EVERY_MONTH(RebootScheduleDefine.f28177d);
        
        @NotNull
        public static final a Companion = null;
        @NotNull
        private final String strName;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode$a;", "", "", "mode", "Lcom/tplink/apps/data/advanced/more/rebootschedule/model/RebootScheduleDefine$RepeatRuleMode;", "a", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @NotNull
            public final RepeatRuleMode a(@Nullable String str) {
                return f0.g("every_day", str) ? RepeatRuleMode.EVERY_DAY : f0.g(RebootScheduleDefine.f28177d, str) ? RepeatRuleMode.EVERY_MONTH : RepeatRuleMode.EVERY_WEEK;
            }
        }

        static {
            Companion = new a((u) null);
        }

        private RepeatRuleMode(String str) {
            this.strName = str;
        }

        @NotNull
        public String toString() {
            return this.strName;
        }
    }

    private RebootScheduleDefine() {
    }
}
