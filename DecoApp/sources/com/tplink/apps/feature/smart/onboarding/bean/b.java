package com.tplink.apps.feature.smart.onboarding.bean;

import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/bean/b;", "", "", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "matterPayloadMethod", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "b", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "()Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "f", "(Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;)V", "chipDeviceInfo", "", "c", "I", "()I", "e", "(I)V", "bluetoothConnectionId", "", "J", "()J", "g", "(J)V", "matterIotNodeId", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f40921a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private IotMatterInfoBean f40922b;

    /* renamed from: c  reason: collision with root package name */
    private int f40923c;

    /* renamed from: d  reason: collision with root package name */
    private long f40924d = -1;

    public final int a() {
        return this.f40923c;
    }

    @Nullable
    public final IotMatterInfoBean b() {
        return this.f40922b;
    }

    public final long c() {
        return this.f40924d;
    }

    @Nullable
    public final String d() {
        return this.f40921a;
    }

    public final void e(int i10) {
        this.f40923c = i10;
    }

    public final void f(@Nullable IotMatterInfoBean iotMatterInfoBean) {
        this.f40922b = iotMatterInfoBean;
    }

    public final void g(long j10) {
        this.f40924d = j10;
    }

    public final void h(@Nullable String str) {
        this.f40921a = str;
    }
}
