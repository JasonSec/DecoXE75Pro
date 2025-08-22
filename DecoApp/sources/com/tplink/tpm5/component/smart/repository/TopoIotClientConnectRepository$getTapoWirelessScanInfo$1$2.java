package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.i;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lio/reactivex/e0;", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$2 extends Lambda implements l<Throwable, e0<? extends i>> {
    final /* synthetic */ String $apEncryptionMode;
    final /* synthetic */ Ref.ObjectRef<String> $tapoWirelessKeyType;
    final /* synthetic */ TopoIotClientConnectRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$2(Ref.ObjectRef<String> objectRef, TopoIotClientConnectRepository topoIotClientConnectRepository, String str) {
        super(1);
        this.$tapoWirelessKeyType = objectRef;
        this.this$0 = topoIotClientConnectRepository;
        this.$apEncryptionMode = str;
    }

    /* renamed from: a */
    public final e0<? extends i> invoke(@Nullable Throwable th2) {
        this.$tapoWirelessKeyType.element = this.this$0.m0(this.$apEncryptionMode);
        return z.just(new i((String) this.$tapoWirelessKeyType.element));
    }
}
