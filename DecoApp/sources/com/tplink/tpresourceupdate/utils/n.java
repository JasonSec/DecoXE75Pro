package com.tplink.tpresourceupdate.utils;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.tpresourceupdate.TPResourceUpdate;
import com.tplink.tpresourceupdate.b;
import com.tplink.tpresourceupdate.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001a\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u001a&\u0010\f\u001a\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¨\u0006\r"}, d2 = {"Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Lcom/tplink/tpresourceupdate/d;", "options", "Lkotlin/d1;", "a", "Landroid/widget/TextView;", "", "resourcePackageName", "stringKey", "stringFileName", "b", "tpresourceupdate_release"}, k = 2, mv = {1, 6, 0})
public final class n {
    public static final void a(@NotNull ImageView imageView, @NotNull Context context, @NotNull d dVar) {
        f0.p(imageView, "<this>");
        f0.p(context, "context");
        f0.p(dVar, "options");
        TPResourceUpdate.f79940h.a().x(context, imageView, dVar);
    }

    public static final void b(@NotNull TextView textView, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        f0.p(textView, "<this>");
        f0.p(str, b.F);
        f0.p(str2, "stringKey");
        TPResourceUpdate.f79940h.a().s(textView, str, str2, str3);
    }

    public static /* synthetic */ void c(TextView textView, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "strings.xml";
        }
        b(textView, str, str2, str3);
    }
}
