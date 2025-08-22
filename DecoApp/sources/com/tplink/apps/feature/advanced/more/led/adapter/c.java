package com.tplink.apps.feature.advanced.more.led.adapter;

import androidx.recyclerview.widget.j;
import com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import l7.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/adapter/c;", "Landroidx/recyclerview/widget/j$f;", "Ll7/a;", "oldItem", "newItem", "", "e", "d", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class c extends j.f<a> {
    /* renamed from: d */
    public boolean a(@NotNull a aVar, @NotNull a aVar2) {
        f0.p(aVar, "oldItem");
        f0.p(aVar2, "newItem");
        if (aVar.j() == LEDIControlType.TO) {
            return false;
        }
        return f0.g(aVar, aVar2);
    }

    /* renamed from: e */
    public boolean b(@NotNull a aVar, @NotNull a aVar2) {
        f0.p(aVar, "oldItem");
        f0.p(aVar2, "newItem");
        return aVar.j() == aVar2.j();
    }
}
