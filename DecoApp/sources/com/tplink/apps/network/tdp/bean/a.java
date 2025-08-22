package com.tplink.apps.network.tdp.bean;

import com.tplink.apps.network.tdp.TDPNetworkService;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.i;
import pe.j;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B1\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/a;", "Lpe/i;", "T", "Lcom/tplink/tdp/codec/a;", "Lpe/j;", "buildMagicConfig", "", "a", "Z", "broadcast", "Lcom/tplink/apps/network/tdp/TDPNetworkService;", "b", "Lcom/tplink/apps/network/tdp/TDPNetworkService;", "tdpNetworkService", "Ljava/lang/Class;", "payloadClazz", "", "requestData", "<init>", "(Ljava/lang/Class;Ljava/lang/String;ZLcom/tplink/apps/network/tdp/TDPNetworkService;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class a<T extends i> extends com.tplink.tdp.codec.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f44893a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final TDPNetworkService f44894b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull Class<T> cls, @Nullable String str, boolean z10, @NotNull TDPNetworkService tDPNetworkService) {
        super(cls, str);
        f0.p(cls, "payloadClazz");
        f0.p(tDPNetworkService, "tdpNetworkService");
        this.f44893a = z10;
        this.f44894b = tDPNetworkService;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Class cls, String str, boolean z10, TDPNetworkService tDPNetworkService, int i10, u uVar) {
        this(cls, str, (i10 & 4) != 0 ? true : z10, tDPNetworkService);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public j buildMagicConfig() {
        return this.f44894b.H(this.f44893a);
    }
}
