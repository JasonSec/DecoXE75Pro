package com.tplink.libtpnetwork.mesh.global;

import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/notification/NbuNotificationIntegratedRepository;", "a", "()Lcom/tplink/apps/network/cloud/nbu/repo/notification/NbuNotificationIntegratedRepository;"}, k = 3, mv = {1, 7, 1})
final class TopoNetworkCloudRepository$mNotificationRepository$2 extends Lambda implements a<NbuNotificationIntegratedRepository> {
    final /* synthetic */ d $accountContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoNetworkCloudRepository$mNotificationRepository$2(d dVar) {
        super(0);
        this.$accountContext = dVar;
    }

    @NotNull
    /* renamed from: a */
    public final NbuNotificationIntegratedRepository invoke() {
        return (NbuNotificationIntegratedRepository) c.a(this.$accountContext, NbuNotificationIntegratedRepository.class);
    }
}
