package com.tplink.lib.networktoolsbox.common.di;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.koin.core.module.a;
import org.koin.dsl.c;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/koin/core/module/a;", "accountContextModule", "Lorg/koin/core/module/a;", "getAccountContextModule", "()Lorg/koin/core/module/a;", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class AccountContextKt {
    @NotNull
    private static final a accountContextModule = c.b(false, false, AccountContextKt$accountContextModule$1.INSTANCE, 3, (Object) null);

    @NotNull
    public static final a getAccountContextModule() {
        return accountContextModule;
    }
}
