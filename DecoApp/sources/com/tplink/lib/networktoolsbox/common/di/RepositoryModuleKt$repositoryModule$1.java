package com.tplink.lib.networktoolsbox.common.di;

import com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.GuidingRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import dc.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.definition.d;
import org.koin.core.module.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lorg/koin/core/module/a;", "Lkotlin/d1;", "invoke", "(Lorg/koin/core/module/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RepositoryModuleKt$repositoryModule$1 extends Lambda implements l<a, d1> {
    public static final RepositoryModuleKt$repositoryModule$1 INSTANCE = new RepositoryModuleKt$repositoryModule$1();

    RepositoryModuleKt$repositoryModule$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull a aVar) {
        f0.p(aVar, "$this$module");
        AnonymousClass1 r02 = AnonymousClass1.INSTANCE;
        c cVar = c.f103513a;
        Kind kind = Kind.Single;
        BeanDefinition beanDefinition = new BeanDefinition((up.a) null, (up.a) null, n0.d(WifiRepository.class));
        beanDefinition.p(r02);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new d(false, false));
        AnonymousClass2 r03 = AnonymousClass2.INSTANCE;
        BeanDefinition beanDefinition2 = new BeanDefinition((up.a) null, (up.a) null, n0.d(GuidingRepository.class));
        beanDefinition2.p(r03);
        beanDefinition2.r(kind);
        aVar.a(beanDefinition2, new d(false, false));
        AnonymousClass3 r04 = AnonymousClass3.INSTANCE;
        Kind kind2 = Kind.Factory;
        BeanDefinition beanDefinition3 = new BeanDefinition((up.a) null, (up.a) null, n0.d(StorageRepository.class));
        beanDefinition3.p(r04);
        beanDefinition3.r(kind2);
        aVar.a(beanDefinition3, new d(false, false, 1, (u) null));
        AnonymousClass4 r05 = AnonymousClass4.INSTANCE;
        BeanDefinition beanDefinition4 = new BeanDefinition((up.a) null, (up.a) null, n0.d(ClientScanRepository.class));
        beanDefinition4.p(r05);
        beanDefinition4.r(kind2);
        aVar.a(beanDefinition4, new d(false, false, 1, (u) null));
        AnonymousClass5 r06 = AnonymousClass5.INSTANCE;
        BeanDefinition beanDefinition5 = new BeanDefinition((up.a) null, (up.a) null, n0.d(CloudRepository.class));
        beanDefinition5.p(r06);
        beanDefinition5.r(kind2);
        aVar.a(beanDefinition5, new d(false, false, 1, (u) null));
        AnonymousClass6 r07 = AnonymousClass6.INSTANCE;
        BeanDefinition beanDefinition6 = new BeanDefinition((up.a) null, (up.a) null, n0.d(DataBaseStorageRepository.class));
        beanDefinition6.p(r07);
        beanDefinition6.r(kind2);
        aVar.a(beanDefinition6, new d(false, false, 1, (u) null));
        AnonymousClass7 r08 = AnonymousClass7.INSTANCE;
        BeanDefinition beanDefinition7 = new BeanDefinition((up.a) null, (up.a) null, n0.d(WifiInterferRepository.class));
        beanDefinition7.p(r08);
        beanDefinition7.r(kind2);
        aVar.a(beanDefinition7, new d(false, false, 1, (u) null));
        AnonymousClass8 r09 = AnonymousClass8.INSTANCE;
        BeanDefinition beanDefinition8 = new BeanDefinition((up.a) null, (up.a) null, n0.d(b.class));
        beanDefinition8.p(r09);
        beanDefinition8.r(kind);
        aVar.a(beanDefinition8, new d(false, false));
    }
}
