package com.tplink.apps.extensions.spannable;

import android.text.SpannableStringBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/extensions/spannable/TPSpannableStringBuilder;", "Landroid/text/SpannableStringBuilder;", "Ljava/io/Serializable;", "text", "", "(Ljava/lang/CharSequence;)V", "extensions_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TPSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
    @JvmOverloads
    public TPSpannableStringBuilder() {
        this((CharSequence) null, 1, (u) null);
    }

    @JvmOverloads
    public TPSpannableStringBuilder(@Nullable CharSequence charSequence) {
        super(charSequence);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSpannableStringBuilder(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str);
    }

    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public /* bridge */ char get(int i10) {
        return super.charAt(i10);
    }

    public /* bridge */ int getLength() {
        return super.length();
    }

    public final /* bridge */ int length() {
        return getLength();
    }
}
