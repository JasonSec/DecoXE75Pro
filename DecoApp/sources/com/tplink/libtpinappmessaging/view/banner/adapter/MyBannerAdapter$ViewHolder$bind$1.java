package com.tplink.libtpinappmessaging.view.banner.adapter;

import android.content.Context;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yc.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0})
final class MyBannerAdapter$ViewHolder$bind$1 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $currentPosition;
    final /* synthetic */ String $imageDescription;
    final /* synthetic */ int $total;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MyBannerAdapter$ViewHolder$bind$1(Context context, int i10, int i11, String str) {
        super(0);
        this.$context = context;
        this.$currentPosition = i10;
        this.$total = i11;
        this.$imageDescription = str;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[2];
        String string = this.$context.getString(b.n.iac_banner_ada_current_page, new Object[]{Integer.valueOf(this.$currentPosition), Integer.valueOf(this.$total)});
        f0.o(string, "context.getString(R.stri…, currentPosition, total)");
        strArr[0] = string;
        String str = this.$imageDescription;
        if (str == null) {
            str = "";
        }
        strArr[1] = str;
        return IACAccessibilityUtilsKt.l(strArr, (Boolean) null, 2, (Object) null);
    }
}
