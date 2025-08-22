package com.tplink.tpm5.component.parentalcontrol.avira;

import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoFamilyTimeRepository;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.TopoOnTheGoRepository;
import com.tplink.tpm5.component.parentalcontrol.avira.scaffold.repository.TopoParentControlScaffoldRepository;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.scopes.ViewModelScoped;
import i6.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yk.f;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J2\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007J2\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/ParentalControlModule;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "Lae/g;", "homeCareApi", "Llb/u;", "webServiceV2Api", "Lae/o;", "uploadApi", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/g0;", "b", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/f0;", "a", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/a;", "d", "Lcom/tplink/apps/data/parentalcontrols/onthego/repository/v0;", "e", "Li6/a;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
@InstallIn({f.class})
@Module
public final class ParentalControlModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final ParentalControlModule f75320a = new ParentalControlModule();

    private ParentalControlModule() {
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [gm.a] */
    /* JADX WARNING: type inference failed for: r1v2, types: [com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$1] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$2] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    @dagger.hilt.android.scopes.ViewModelScoped
    @dagger.Provides
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.repository.f0 a(@dagger.hilt.android.qualifiers.ApplicationContext @org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.context.c r10, @org.jetbrains.annotations.NotNull ae.g r11, @org.jetbrains.annotations.NotNull lb.u r12, @org.jetbrains.annotations.NotNull ae.o r13) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "meshNetworkContext"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = "homeCareApi"
            kotlin.jvm.internal.f0.p(r11, r0)
            java.lang.String r0 = "webServiceV2Api"
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "uploadApi"
            kotlin.jvm.internal.f0.p(r13, r0)
            boolean r0 = r10.e4()
            if (r0 != 0) goto L_0x003a
            boolean r0 = r10.d4()
            if (r0 == 0) goto L_0x0026
            goto L_0x003a
        L_0x0026:
            ja.a$a r0 = ja.a.f48363b
            ja.a r0 = r0.a(r10)
            com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$2 r7 = new com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$2
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository> r9 = com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository.class
            goto L_0x004d
        L_0x003a:
            ja.a$a r0 = ja.a.f48363b
            ja.a r0 = r0.a(r10)
            com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$1 r7 = new com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeInsightsRepository$1
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.TopoHomeCareParentControlRepository> r9 = com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.TopoHomeCareParentControlRepository.class
        L_0x004d:
            java.lang.Object r9 = r0.h(r9, r7)
            com.tplink.apps.data.parentalcontrols.athome.repository.f0 r9 = (com.tplink.apps.data.parentalcontrols.athome.repository.f0) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule.a(android.content.Context, com.tplink.libtpnetwork.mesh.context.c, ae.g, lb.u, ae.o):com.tplink.apps.data.parentalcontrols.athome.repository.f0");
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [gm.a] */
    /* JADX WARNING: type inference failed for: r1v2, types: [com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$1] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$2] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    @dagger.hilt.android.scopes.ViewModelScoped
    @dagger.Provides
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.repository.g0 b(@dagger.hilt.android.qualifiers.ApplicationContext @org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.context.c r10, @org.jetbrains.annotations.NotNull ae.g r11, @org.jetbrains.annotations.NotNull lb.u r12, @org.jetbrains.annotations.NotNull ae.o r13) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "meshNetworkContext"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r0 = "homeCareApi"
            kotlin.jvm.internal.f0.p(r11, r0)
            java.lang.String r0 = "webServiceV2Api"
            kotlin.jvm.internal.f0.p(r12, r0)
            java.lang.String r0 = "uploadApi"
            kotlin.jvm.internal.f0.p(r13, r0)
            boolean r0 = r10.e4()
            if (r0 != 0) goto L_0x003a
            boolean r0 = r10.d4()
            if (r0 == 0) goto L_0x0026
            goto L_0x003a
        L_0x0026:
            ja.a$a r0 = ja.a.f48363b
            ja.a r0 = r0.a(r10)
            com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$2 r7 = new com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$2
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository> r9 = com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository.class
            goto L_0x004d
        L_0x003a:
            ja.a$a r0 = ja.a.f48363b
            ja.a r0 = r0.a(r10)
            com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$1 r7 = new com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule$providerAtHomeRepository$1
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Class<com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.TopoHomeCareParentControlRepository> r9 = com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.TopoHomeCareParentControlRepository.class
        L_0x004d:
            java.lang.Object r9 = r0.h(r9, r7)
            com.tplink.apps.data.parentalcontrols.athome.repository.g0 r9 = (com.tplink.apps.data.parentalcontrols.athome.repository.g0) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.ParentalControlModule.b(android.content.Context, com.tplink.libtpnetwork.mesh.context.c, ae.g, lb.u, ae.o):com.tplink.apps.data.parentalcontrols.athome.repository.g0");
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final a c(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (a) ja.a.f48363b.a(cVar).h(TopoParentControlScaffoldRepository.class, new ParentalControlModule$providerFamilyCareRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final com.tplink.apps.data.parentalcontrols.athome.repository.a d(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (com.tplink.apps.data.parentalcontrols.athome.repository.a) ja.a.f48363b.a(cVar).h(TopoFamilyTimeRepository.class, new ParentalControlModule$providerFamilyTimeRepository$1(cVar));
    }

    @NotNull
    @ViewModelScoped
    @Provides
    public final v0 e(@NotNull c cVar) {
        f0.p(cVar, "meshNetworkContext");
        return (v0) ja.a.f48363b.a(cVar).h(TopoOnTheGoRepository.class, new ParentalControlModule$providerOnTheGoRepository$1(cVar));
    }
}
