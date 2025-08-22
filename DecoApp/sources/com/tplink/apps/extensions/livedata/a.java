package com.tplink.apps.extensions.livedata;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00028\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R$\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@BX\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/extensions/livedata/a;", "T", "", "a", "()Ljava/lang/Object;", "c", "Ljava/lang/Object;", "content", "", "<set-?>", "b", "Z", "()Z", "hasBeenHandled", "<init>", "(Ljava/lang/Object;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f29734a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29735b;

    public a(T t10) {
        this.f29734a = t10;
    }

    @Nullable
    public final T a() {
        if (this.f29735b) {
            return null;
        }
        this.f29735b = true;
        return this.f29734a;
    }

    public final boolean b() {
        return this.f29735b;
    }

    public final T c() {
        return this.f29734a;
    }
}
