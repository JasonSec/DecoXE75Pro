package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.graphics.drawable.Drawable;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardItem;", "", "title", "", "content", "btnText", "icon", "Landroid/graphics/drawable/Drawable;", "type", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "(IIILandroid/graphics/drawable/Drawable;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;)V", "getBtnText", "()I", "getContent", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getTitle", "getType", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/TipsCardType;", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TipsCardItem {
    private final int btnText;
    private final int content;
    @Nullable
    private final Drawable icon;
    private final int title;
    @NotNull
    private final TipsCardType type;

    public TipsCardItem(@StringRes int i10, @StringRes int i11, @StringRes int i12, @Nullable Drawable drawable, @NotNull TipsCardType tipsCardType) {
        f0.p(tipsCardType, "type");
        this.title = i10;
        this.content = i11;
        this.btnText = i12;
        this.icon = drawable;
        this.type = tipsCardType;
    }

    public final int getBtnText() {
        return this.btnText;
    }

    public final int getContent() {
        return this.content;
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getTitle() {
        return this.title;
    }

    @NotNull
    public final TipsCardType getType() {
        return this.type;
    }
}
