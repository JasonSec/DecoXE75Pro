package com.tplink.apps.network.cloud.basic.repo.account;

import gm.l;
import i.c;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "lastCacheAvatarName", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$getAccountAvatarCacheUrl$1 extends Lambda implements l<String, String> {
    final /* synthetic */ String $avatarUrl;
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ String $cloudUserName;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$getAccountAvatarCacheUrl$1(String str, File file, TcAccountIntegratedRepository tcAccountIntegratedRepository, String str2) {
        super(1);
        this.$avatarUrl = str;
        this.$cacheDir = file;
        this.this$0 = tcAccountIntegratedRepository;
        this.$cloudUserName = str2;
    }

    /* renamed from: a */
    public final String invoke(@NotNull String str) {
        f0.p(str, "lastCacheAvatarName");
        String str2 = this.$avatarUrl;
        boolean z10 = false;
        if (str2 == null) {
            File file = new File(this.$cacheDir, str);
            if (str.length() > 0) {
                z10 = true;
            }
            return (!z10 || !file.exists()) ? "" : file.getAbsolutePath();
        }
        f0.o(str2, "avatarUrl");
        String str3 = this.$avatarUrl;
        f0.o(str3, "avatarUrl");
        String substring = str2.substring(StringsKt__StringsKt.E3(str3, c.f16177b, 0, false, 6, (Object) null) + 1);
        f0.o(substring, "this as java.lang.String).substring(startIndex)");
        if (!f0.g(str, substring)) {
            if (str.length() > 0) {
                z10 = true;
            }
            if (z10) {
                File file2 = new File(this.$cacheDir, str);
                if (file2.exists()) {
                    file2.delete();
                }
            }
            this.this$0.t4(this.$cloudUserName, substring);
        }
        return this.$avatarUrl;
    }
}
