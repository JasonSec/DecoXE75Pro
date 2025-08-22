package com.tplink.lib.networktoolsbox;

import android.app.Application;
import android.content.Context;
import com.tplink.lib.networktoolsbox.common.di.AccountContextKt;
import com.tplink.lib.networktoolsbox.common.di.RepositoryModuleKt;
import com.tplink.lib.networktoolsbox.common.di.ViewModelModuleKt;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.logger.Level;
import tp.b;
import up.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lorg/koin/core/KoinApplication;", "Lkotlin/d1;", "a", "(Lorg/koin/core/KoinApplication;)V"}, k = 3, mv = {1, 7, 1})
final class NetworkToolsBox$init$1$1 extends Lambda implements l<KoinApplication, d1> {
    final /* synthetic */ d $accountContext;
    final /* synthetic */ Application $it;
    final /* synthetic */ NetworkToolsBox this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkToolsBox$init$1$1(Application application, NetworkToolsBox networkToolsBox, d dVar) {
        super(1);
        this.$it = application;
        this.this$0 = networkToolsBox;
        this.$accountContext = dVar;
    }

    public final void a(@NotNull KoinApplication koinApplication) {
        f0.p(koinApplication, "$this$startKoin");
        KoinExtKt.e(koinApplication, (Level) null, 1, (Object) null);
        Context applicationContext = this.$it.getApplicationContext();
        f0.o(applicationContext, "it.applicationContext");
        KoinExtKt.a(koinApplication, applicationContext);
        KoinExtKt.c(koinApplication, (String) null, 1, (Object) null);
        koinApplication.o(AccountContextKt.getAccountContextModule());
        koinApplication.o(RepositoryModuleKt.getRepositoryModule());
        koinApplication.o(ViewModelModuleKt.getViewModelModule());
        NetworkToolsBox networkToolsBox = this.this$0;
        final d dVar = this.$accountContext;
        networkToolsBox.getKoin().y().t(n0.d(d.class), (a) null, new gm.a<tp.a>() {
            @NotNull
            /* renamed from: a */
            public final tp.a invoke() {
                return b.b(dVar);
            }
        });
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((KoinApplication) obj);
        return d1.f92397a;
    }
}
