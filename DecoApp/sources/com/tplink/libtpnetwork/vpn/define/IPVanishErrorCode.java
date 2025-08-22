package com.tplink.libtpnetwork.vpn.define;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/define/IPVanishErrorCode;", "", "Companion", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface IPVanishErrorCode {
    public static final int COMMON_FAILED = -1;
    public static final int COMMON_SUCCESS = 0;
    @NotNull
    public static final a Companion = a.f57037a;
    public static final int ERROR_ACCOUNT_NOT_SUBSCRIBE = 1202;
    public static final int ERROR_INCORRECT_ACCOUNT = 1100;
    public static final int ERROR_INVALID_FILED = 1002;
    public static final int ERROR_REQUEST_LIMIT = 1099;
    public static final int ERROR_TOKEN_EXPIRED = 1105;
    public static final int ERROR_TOKEN_INVALID = 1001;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/define/IPVanishErrorCode$a;", "", "", "b", "I", "COMMON_SUCCESS", "c", "COMMON_FAILED", "d", "ERROR_REQUEST_LIMIT", "e", "ERROR_INCORRECT_ACCOUNT", "f", "ERROR_TOKEN_EXPIRED", "g", "ERROR_TOKEN_INVALID", "h", "ERROR_INVALID_FILED", "i", "ERROR_ACCOUNT_NOT_SUBSCRIBE", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f57037a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f57038b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f57039c = -1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f57040d = 1099;

        /* renamed from: e  reason: collision with root package name */
        public static final int f57041e = 1100;

        /* renamed from: f  reason: collision with root package name */
        public static final int f57042f = 1105;

        /* renamed from: g  reason: collision with root package name */
        public static final int f57043g = 1001;

        /* renamed from: h  reason: collision with root package name */
        public static final int f57044h = 1002;

        /* renamed from: i  reason: collision with root package name */
        public static final int f57045i = 1202;

        private a() {
        }
    }
}
