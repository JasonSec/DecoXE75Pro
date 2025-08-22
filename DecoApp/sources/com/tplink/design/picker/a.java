package com.tplink.design.picker;

import com.zyyoona7.wheel.formatter.b;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\b"}, d2 = {"Lcom/tplink/design/picker/a;", "Lcom/zyyoona7/wheel/formatter/b;", "", "item", "", "c", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends b<Integer> {
    public a() {
        super("%s");
    }

    public /* bridge */ /* synthetic */ Object b(Object obj) {
        return c(((Number) obj).intValue());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Object c(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.set(2, i10 - 1);
        instance.set(5, 1);
        String displayName = instance.getDisplayName(2, 2, Locale.getDefault());
        f0.n(displayName, "null cannot be cast to non-null type kotlin.Any");
        return displayName;
    }
}
