package com.tplink.apps.data.qos.dpi.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/SpeedTestStatus;", "", "Companion", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface SpeedTestStatus {
    @NotNull
    public static final a Companion = a.f28939a;
    @NotNull
    public static final String DOWNLOAD = "down_test";
    @NotNull
    public static final String IDLE = "idle";
    @NotNull
    public static final String UPLOAD = "up_test";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/SpeedTestStatus$a;", "", "", "b", "Ljava/lang/String;", "DOWNLOAD", "c", "UPLOAD", "d", "IDLE", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28939a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28940b = "down_test";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f28941c = "up_test";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f28942d = "idle";

        private a() {
        }
    }
}
