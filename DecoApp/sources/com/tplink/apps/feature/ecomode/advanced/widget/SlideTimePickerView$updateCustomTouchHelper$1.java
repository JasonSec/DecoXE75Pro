package com.tplink.apps.feature.ecomode.advanced.widget;

import com.tplink.apps.extensions.talkback.f;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/talkback/f;", "kotlin.jvm.PlatformType", "virtualView", "t1", "", "a", "(Lcom/tplink/apps/extensions/talkback/f;Lcom/tplink/apps/extensions/talkback/f;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class SlideTimePickerView$updateCustomTouchHelper$1 extends Lambda implements p<f, f, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final SlideTimePickerView$updateCustomTouchHelper$1 f31076a = new SlideTimePickerView$updateCustomTouchHelper$1();

    SlideTimePickerView$updateCustomTouchHelper$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Integer invoke(f fVar, f fVar2) {
        if (fVar.d().top != fVar2.d().top) {
            return fVar.d().top > fVar2.d().top ? 1 : -1;
        }
        if (fVar.d().left != fVar2.d().left) {
            return fVar.d().left > fVar2.d().left ? 1 : -1;
        }
        return 0;
    }
}
