package com.tplink.apps.data.security.homeshield.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/SecurityScanState;", "", "Companion", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface SecurityScanState {
    @NotNull
    public static final String ABORT = "abort";
    @NotNull
    public static final a Companion = a.f29037a;
    @NotNull
    public static final String IDLE = "idle";
    @NotNull
    public static final String SCANNING = "scanning";
    @NotNull
    public static final String UNKNOWN = "unknown";
    @NotNull
    public static final String WAITING = "waiting";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/SecurityScanState$a;", "", "", "b", "Ljava/lang/String;", "WAITING", "c", "SCANNING", "d", "UNKNOWN", "e", "IDLE", "f", "ABORT", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29037a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29038b = "waiting";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29039c = "scanning";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29040d = "unknown";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29041e = "idle";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29042f = "abort";

        private a() {
        }
    }
}
