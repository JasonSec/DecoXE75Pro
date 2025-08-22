package com.tplink.apps.network.cloud.basic.repo.message;

import com.tplink.cloud.define.CloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "t", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class TcMessagePushIntegratedRepository$getCloudMessageByPage$2 extends Lambda implements l<Throwable, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcMessagePushIntegratedRepository$getCloudMessageByPage$2 f43807a = new TcMessagePushIntegratedRepository$getCloudMessageByPage$2();

    TcMessagePushIntegratedRepository$getCloudMessageByPage$2() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@Nullable Throwable th2) {
        return Boolean.valueOf((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -2);
    }
}
