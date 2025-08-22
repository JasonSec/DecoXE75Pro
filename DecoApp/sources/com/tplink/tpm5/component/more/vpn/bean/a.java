package com.tplink.tpm5.component.more.vpn.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.view.q7;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0011\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0002R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001c\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R$\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f\"\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/a;", "", "other", "", "a", "", "Z", "k", "()Z", "m", "(Z)V", "isSelected", "", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "c", "h", "mac", "d", "e", "clientType", "j", "isOnline", "f", "g", "ip", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "()Lcom/tplink/apps/data/client/model/ClientSampleModel;", "l", "(Lcom/tplink/apps/data/client/model/ClientSampleModel;)V", "clientModel", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "client", "<init>", "(Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f69413a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f69414b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f69415c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f69416d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f69417e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f69418f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private ClientSampleModel f69419g;

    public a(@NotNull ClientBean clientBean) {
        f0.p(clientBean, "client");
        String name = clientBean.getName();
        f0.o(name, "client.name");
        this.f69414b = name;
        String mac = clientBean.getMac();
        f0.o(mac, "client.mac");
        this.f69415c = mac;
        String clientType = clientBean.getClientType();
        f0.o(clientType, "client.clientType");
        this.f69416d = clientType;
        this.f69417e = clientBean.isOnline();
        String ip2 = clientBean.getIp();
        f0.o(ip2, "client.ip");
        this.f69418f = ip2;
    }

    /* renamed from: a */
    public int compareTo(@NotNull a aVar) {
        f0.p(aVar, "other");
        String str = this.f69414b;
        String str2 = aVar.f69414b;
        return q7.g(str, this.f69417e, this.f69415c, str2, aVar.f69417e, aVar.f69415c);
    }

    @Nullable
    public final ClientSampleModel c() {
        return this.f69419g;
    }

    @NotNull
    public final String e() {
        return this.f69416d;
    }

    @NotNull
    public final String g() {
        return this.f69418f;
    }

    @NotNull
    public final String getName() {
        return this.f69414b;
    }

    @NotNull
    public final String h() {
        return this.f69415c;
    }

    public final boolean j() {
        return this.f69417e;
    }

    public final boolean k() {
        return this.f69413a;
    }

    public final void l(@Nullable ClientSampleModel clientSampleModel) {
        this.f69419g = clientSampleModel;
    }

    public final void m(boolean z10) {
        this.f69413a = z10;
    }
}
