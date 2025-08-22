package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "lastCacheAvatarName", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$updateAccountInfo$1 extends Lambda implements l<String, g> {
    final /* synthetic */ TCAccountBean $accountInfo;
    final /* synthetic */ String $avatarName;
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ String $cloudUserName;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$updateAccountInfo$1(String str, File file, TcAccountIntegratedRepository tcAccountIntegratedRepository, String str2, TCAccountBean tCAccountBean) {
        super(1);
        this.$avatarName = str;
        this.$cacheDir = file;
        this.this$0 = tcAccountIntegratedRepository;
        this.$cloudUserName = str2;
        this.$accountInfo = tCAccountBean;
    }

    /* renamed from: a */
    public final g invoke(@NotNull String str) {
        f0.p(str, "lastCacheAvatarName");
        if (!f0.g(str, this.$avatarName)) {
            if (str.length() > 0) {
                File file = new File(this.$cacheDir, str);
                if (file.exists()) {
                    file.delete();
                }
            }
            this.this$0.t4(this.$cloudUserName, this.$avatarName);
        }
        this.this$0.f43630b.n(this.$accountInfo);
        return a.w();
    }
}
