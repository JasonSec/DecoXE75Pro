package com.tplink.libtpnetwork.cloud.basic.repository;

import android.text.TextUtils;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "tag", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TCAccountRepository$getNotificationTestTag$2 extends Lambda implements l<String, Boolean> {
    final /* synthetic */ String $notificationTag;
    final /* synthetic */ TCAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCAccountRepository$getNotificationTestTag$2(TCAccountRepository tCAccountRepository, String str) {
        super(1);
        this.this$0 = tCAccountRepository;
        this.$notificationTag = str;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull String str) {
        f0.p(str, "tag");
        if (TextUtils.isEmpty(str)) {
            this.this$0.y5(this.$notificationTag);
        } else {
            this.this$0.f56010p.n(Boolean.valueOf(f0.g(str, this.$notificationTag)));
        }
        return Boolean.TRUE;
    }
}
