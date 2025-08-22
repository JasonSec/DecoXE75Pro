package com.tplink.libtpnetwork.resource.lifecycle;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0011\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "id", "", "b", "Z", "()Z", "f", "(Z)V", "invalid", "Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "c", "Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "d", "()Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "h", "(Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;)V", "strike", "Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "()Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "g", "(Lcom/tplink/libtpnetwork/resource/lifecycle/a;)V", "msg", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f56984a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f56985b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f56986c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a f56987d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "", "Lcom/tplink/libtpnetwork/resource/lifecycle/a;", "msg", "Lkotlin/d1;", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable a aVar);
    }

    @Nullable
    public final String a() {
        return this.f56984a;
    }

    public final boolean b() {
        return this.f56985b;
    }

    @Nullable
    public final a c() {
        return this.f56987d;
    }

    @Nullable
    public final a d() {
        return this.f56986c;
    }

    public final void e(@Nullable String str) {
        this.f56984a = str;
    }

    public final void f(boolean z10) {
        this.f56985b = z10;
    }

    public final void g(@Nullable a aVar) {
        this.f56987d = aVar;
    }

    public final void h(@Nullable a aVar) {
        this.f56986c = aVar;
    }
}
