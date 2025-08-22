package com.tplink.apps.data.smartaction.model.automation.triggerfunction;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/smartaction/model/automation/triggerfunction/AutomationSubType;", "", "Companion", "a", "smartaction_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface AutomationSubType {
    @NotNull
    public static final String AUTOMATION = "automation";
    @NotNull
    public static final a Companion = a.f29231a;
    @NotNull
    public static final String SCHEDULE = "schedule";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/data/smartaction/model/automation/triggerfunction/AutomationSubType$a;", "", "", "b", "Ljava/lang/String;", "SCHEDULE", "c", "AUTOMATION", "<init>", "()V", "smartaction_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29231a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29232b = "schedule";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29233c = "automation";

        private a() {
        }
    }
}
