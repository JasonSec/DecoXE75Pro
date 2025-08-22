package com.tplink.libtpnetwork.vpn.define;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/define/PureVpnErrorCode;", "", "Companion", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface PureVpnErrorCode {
    public static final int COMMON_FAILED = -1;
    public static final int COMMON_SUCCESS = 0;
    @NotNull
    public static final a Companion = a.f57046a;
    public static final int RESPONSE_SUCCESS = 200;
    public static final int RESPONSE_TOKEN_EXPIRED = 401;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/define/PureVpnErrorCode$a;", "", "", "b", "I", "COMMON_SUCCESS", "c", "COMMON_FAILED", "d", "RESPONSE_SUCCESS", "e", "RESPONSE_TOKEN_EXPIRED", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f57046a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f57047b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f57048c = -1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f57049d = 200;

        /* renamed from: e  reason: collision with root package name */
        public static final int f57050e = 401;

        private a() {
        }
    }
}
