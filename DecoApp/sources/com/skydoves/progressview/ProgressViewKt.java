package com.skydoves.progressview;

import android.content.Context;
import com.skydoves.progressview.ProgressView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¨\u0006\t"}, d2 = {"Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/skydoves/progressview/ProgressView$Builder;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/skydoves/progressview/ProgressView;", "progressView", "progressview_release"}, k = 2, mv = {1, 4, 0})
public final class ProgressViewKt {
    @NotNull
    public static final ProgressView progressView(@NotNull Context context, @NotNull l<? super ProgressView.Builder, d1> lVar) {
        f0.q(context, "context");
        f0.q(lVar, "block");
        ProgressView.Builder builder = new ProgressView.Builder(context);
        lVar.invoke(builder);
        return builder.build();
    }
}
