package com.tplink.apps.network.manager.model;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.tpm5.component.analysis.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00178\u0004X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/apps/network/manager/model/f;", "Lcom/tplink/apps/network/manager/model/d;", "Lcom/tplink/apps/network/manager/model/g;", "a", "", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "b", "d", "f", "g", "e", "component", "", "j", "h", "i", "group", "map", "Lkotlin/d1;", "k", "Lcom/tplink/apps/network/manager/model/g;", "negotiationGroup", "", "Ljava/util/Map;", "componentMap", "Ljava/util/concurrent/locks/ReadWriteLock;", "c", "Ljava/util/concurrent/locks/ReadWriteLock;", "componentMapLock", "<init>", "(Lcom/tplink/apps/network/manager/model/g;Ljava/util/Map;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class f implements d {
    @Nullable
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    protected g f44404a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    protected final Map<String, NegotiationComponent> f44405b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ReadWriteLock f44406c;

    public f() {
        this((g) null, (Map) null, 3, (u) null);
    }

    public f(@Nullable g gVar, @NotNull Map<String, NegotiationComponent> map) {
        f0.p(map, "componentMap");
        this.f44404a = gVar;
        this.f44405b = map;
        this.f44406c = new ReentrantReadWriteLock();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(g gVar, Map map, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : gVar, (i10 & 2) != 0 ? new HashMap() : map);
    }

    @Nullable
    public g a() {
        return this.f44404a;
    }

    @Nullable
    public Map<String, NegotiationComponent> b() {
        return this.f44405b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.g();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String d() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.g r0 = r1.f44404a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.g()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.f.d():java.lang.String");
    }

    @Nullable
    public String e() {
        g gVar = this.f44404a;
        if (gVar != null) {
            return gVar.h();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.i();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String f() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.g r0 = r1.f44404a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.i()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.f.f():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.j();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String g() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.g r0 = r1.f44404a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.j()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.f.g():java.lang.String");
    }

    @Nullable
    public NegotiationComponent h(@Nullable String str) {
        try {
            this.f44406c.readLock().lock();
            return this.f44405b.get(str);
        } finally {
            this.f44406c.readLock().unlock();
        }
    }

    public boolean i() {
        this.f44406c.readLock().lock();
        boolean isEmpty = this.f44405b.isEmpty();
        this.f44406c.readLock().unlock();
        return isEmpty;
    }

    public boolean j(@Nullable String str) {
        try {
            this.f44406c.readLock().lock();
            return this.f44405b.containsKey(str);
        } finally {
            this.f44406c.readLock().unlock();
        }
    }

    public void k(@NotNull g gVar, @NotNull Map<String, NegotiationComponent> map) {
        f0.p(gVar, "group");
        f0.p(map, a.c.f59462w);
        this.f44404a = gVar;
        try {
            this.f44406c.writeLock().lock();
            this.f44405b.clear();
            this.f44405b.putAll(map);
        } finally {
            this.f44406c.writeLock().unlock();
        }
    }
}
