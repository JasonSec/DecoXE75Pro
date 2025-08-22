package com.tplink.apps.data.security.homeshield.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/NetworkSecurityState;", "", "Companion", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface NetworkSecurityState {
    @NotNull
    public static final String ABORT = "abort";
    @NotNull
    public static final String CHECKING = "checking";
    @NotNull
    public static final a Companion = a.f29005a;
    @NotNull
    public static final String SAFE = "safe";
    @NotNull
    public static final String UNKNOWN = "unknown";
    @NotNull
    public static final String UNSAFE = "unsafe";
    @NotNull
    public static final String WAITING = "waiting";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/NetworkSecurityState$a;", "", "", "b", "Ljava/lang/String;", "CHECKING", "c", "WAITING", "d", "SAFE", "e", "UNSAFE", "f", "UNKNOWN", "g", "ABORT", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29005a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29006b = "checking";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29007c = "waiting";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29008d = "safe";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29009e = "unsafe";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29010f = "unknown";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f29011g = "abort";

        private a() {
        }
    }
}
