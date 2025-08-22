package com.zyyoona7.wheel.formatter;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\r"}, d2 = {"Lcom/zyyoona7/wheel/formatter/b;", "T", "Lcom/zyyoona7/wheel/formatter/c;", "", "item", "", "a", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/String;", "format", "<init>", "(Ljava/lang/String;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class b<T> implements c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f80207a;

    @JvmOverloads
    public b() {
        this((String) null, 1, (u) null);
    }

    @JvmOverloads
    public b(@NotNull String str) {
        f0.p(str, "format");
        this.f80207a = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? "%s" : str);
    }

    @NotNull
    public String a(@Nullable Object obj) {
        if (obj == null) {
            return "";
        }
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), this.f80207a, Arrays.copyOf(new Object[]{b(obj)}, 1));
        f0.o(format, "format(locale, format, *args)");
        return format == null ? "" : format;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Object b(T t10) {
        f0.n(t10, "null cannot be cast to non-null type kotlin.Any");
        return t10;
    }
}
