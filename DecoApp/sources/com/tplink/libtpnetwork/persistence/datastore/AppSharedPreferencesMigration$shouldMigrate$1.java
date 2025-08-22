package com.tplink.libtpnetwork.persistence.datastore;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.tplink.libtpnetwork.persistence.datastore.AppSharedPreferencesMigration", f = "AppSharedPreferencesMigration.kt", i = {0}, l = {147}, m = "shouldMigrate", n = {"this"}, s = {"L$0"})
final class AppSharedPreferencesMigration$shouldMigrate$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSharedPreferencesMigration<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppSharedPreferencesMigration$shouldMigrate$1(AppSharedPreferencesMigration<T> appSharedPreferencesMigration, c<? super AppSharedPreferencesMigration$shouldMigrate$1> cVar) {
        super(cVar);
        this.this$0 = appSharedPreferencesMigration;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
