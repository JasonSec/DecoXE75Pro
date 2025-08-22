package com.tplink.lib.networktoolsbox.common.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0011\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0004\u001a\u00020\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00018\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0013\u0010\f\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/c;", "", "T", "", "b", "c", "()Ljava/lang/Object;", "a", "Ljava/lang/Object;", "mContent", "Z", "hasBeenHandled", "contentIfNotHandled", "<init>", "(Ljava/lang/Object;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class c<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final T f54051a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f54052b;

    public c(@Nullable T t10) {
        this.f54051a = t10;
        if (t10 == null) {
            throw new IllegalArgumentException("null values in Event are not allowed.".toString());
        }
    }

    @Nullable
    public final T a() {
        if (this.f54052b) {
            return null;
        }
        this.f54052b = true;
        return this.f54051a;
    }

    public final boolean b() {
        return this.f54052b;
    }

    @Nullable
    public final T c() {
        return this.f54051a;
    }
}
