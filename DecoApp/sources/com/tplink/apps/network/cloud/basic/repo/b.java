package com.tplink.apps.network.cloud.basic.repo;

import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.cloud.core.repository.a;
import com.tplink.cloud.core.repository.b;
import com.tplink.cloud.repository.e;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0006\u001a\u00028\u0000\"\n\b\u0000\u0010\u0003*\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/b;", "Lcom/tplink/cloud/core/repository/b$c;", "Lcom/tplink/cloud/core/repository/a;", "T", "Ljava/lang/Class;", "repositoryClass", "a", "(Ljava/lang/Class;)Lcom/tplink/cloud/core/repository/a;", "Lmb/d;", "b", "Lmb/d;", "()Lmb/d;", "d", "(Lmb/d;)V", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "c", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "()Lcom/tplink/apps/network/cloud/basic/repo/a;", "e", "(Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "cloudDataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class b extends b.c {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private d f43741b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f43742c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull d dVar, @Nullable a aVar) {
        super(dVar.h());
        f0.p(dVar, "accountContext");
        this.f43741b = dVar;
        this.f43742c = aVar;
    }

    public <T extends a> T a(@NotNull Class<T> cls) {
        f0.p(cls, "repositoryClass");
        Class<d> cls2 = d.class;
        if (this.f43742c != null && (AbstractCloudStoreRepository.class.isAssignableFrom(cls) || AbstractNbuCloudStoreRepository.class.isAssignableFrom(cls))) {
            try {
                return (a) cls.getDeclaredConstructor(new Class[]{cls2, a.class}).newInstance(new Object[]{this.f43741b, this.f43742c});
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        } else if (!e.class.isAssignableFrom(cls)) {
            return super.a(cls);
        } else {
            try {
                return (a) cls.getDeclaredConstructor(new Class[]{cls2}).newInstance(new Object[]{this.f43741b});
            } catch (InstantiationException e14) {
                throw new RuntimeException("Cannot create an instance of " + cls, e14);
            } catch (IllegalAccessException e15) {
                throw new RuntimeException("Cannot create an instance of " + cls, e15);
            } catch (InvocationTargetException e16) {
                throw new RuntimeException("Cannot create an instance of " + cls, e16);
            } catch (NoSuchMethodException e17) {
                throw new RuntimeException("Cannot create an instance of " + cls, e17);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final d b() {
        return this.f43741b;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a c() {
        return this.f43742c;
    }

    /* access modifiers changed from: protected */
    public final void d(@NotNull d dVar) {
        f0.p(dVar, "<set-?>");
        this.f43741b = dVar;
    }

    /* access modifiers changed from: protected */
    public final void e(@Nullable a aVar) {
        this.f43742c = aVar;
    }
}
