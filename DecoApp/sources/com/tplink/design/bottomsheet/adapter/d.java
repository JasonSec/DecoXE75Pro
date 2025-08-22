package com.tplink.design.bottomsheet.adapter;

import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/d;", "Lcom/tplink/design/bottomsheet/adapter/e;", "", "getTitle", "a", "Ljava/lang/String;", "mTitle", "", "b", "I", "()I", "textColor", "<init>", "(Ljava/lang/String;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class d implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f46056a;
    @ColorInt

    /* renamed from: b  reason: collision with root package name */
    private final int f46057b;

    public d(@NotNull String str, @ColorInt int i10) {
        f0.p(str, "mTitle");
        this.f46056a = str;
        this.f46057b = i10;
    }

    @ColorInt
    public final int a() {
        return this.f46057b;
    }

    @Nullable
    public String getTitle() {
        return this.f46056a;
    }
}
