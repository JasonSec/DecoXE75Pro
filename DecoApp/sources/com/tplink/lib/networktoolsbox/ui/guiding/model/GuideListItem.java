package com.tplink.lib.networktoolsbox.ui.guiding.model;

import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006!"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "", "title", "", "drawableId", "checked", "", "drawableIdChecked", "drawableIdUncheck", "type", "(IIZIII)V", "getChecked", "()Z", "setChecked", "(Z)V", "getDrawableId", "()I", "getDrawableIdChecked", "getDrawableIdUncheck", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GuideListItem {
    private boolean checked;
    private final int drawableId;
    private final int drawableIdChecked;
    private final int drawableIdUncheck;
    private final int title;
    private final int type;

    public GuideListItem(@StringRes int i10, int i11, boolean z10, int i12, int i13, int i14) {
        this.title = i10;
        this.drawableId = i11;
        this.checked = z10;
        this.drawableIdChecked = i12;
        this.drawableIdUncheck = i13;
        this.type = i14;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GuideListItem(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15, u uVar) {
        this(i10, i11, (i15 & 4) != 0 ? false : z10, i12, i13, (i15 & 32) != 0 ? 0 : i14);
    }

    public static /* synthetic */ GuideListItem copy$default(GuideListItem guideListItem, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = guideListItem.title;
        }
        if ((i15 & 2) != 0) {
            i11 = guideListItem.drawableId;
        }
        int i16 = i11;
        if ((i15 & 4) != 0) {
            z10 = guideListItem.checked;
        }
        boolean z11 = z10;
        if ((i15 & 8) != 0) {
            i12 = guideListItem.drawableIdChecked;
        }
        int i17 = i12;
        if ((i15 & 16) != 0) {
            i13 = guideListItem.drawableIdUncheck;
        }
        int i18 = i13;
        if ((i15 & 32) != 0) {
            i14 = guideListItem.type;
        }
        return guideListItem.copy(i10, i16, z11, i17, i18, i14);
    }

    public final int component1() {
        return this.title;
    }

    public final int component2() {
        return this.drawableId;
    }

    public final boolean component3() {
        return this.checked;
    }

    public final int component4() {
        return this.drawableIdChecked;
    }

    public final int component5() {
        return this.drawableIdUncheck;
    }

    public final int component6() {
        return this.type;
    }

    @NotNull
    public final GuideListItem copy(@StringRes int i10, int i11, boolean z10, int i12, int i13, int i14) {
        return new GuideListItem(i10, i11, z10, i12, i13, i14);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideListItem)) {
            return false;
        }
        GuideListItem guideListItem = (GuideListItem) obj;
        return this.title == guideListItem.title && this.drawableId == guideListItem.drawableId && this.checked == guideListItem.checked && this.drawableIdChecked == guideListItem.drawableIdChecked && this.drawableIdUncheck == guideListItem.drawableIdUncheck && this.type == guideListItem.type;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final int getDrawableId() {
        return this.drawableId;
    }

    public final int getDrawableIdChecked() {
        return this.drawableIdChecked;
    }

    public final int getDrawableIdUncheck() {
        return this.drawableIdUncheck;
    }

    public final int getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.title) * 31) + Integer.hashCode(this.drawableId)) * 31;
        boolean z10 = this.checked;
        if (z10) {
            z10 = true;
        }
        return ((((((hashCode + (z10 ? 1 : 0)) * 31) + Integer.hashCode(this.drawableIdChecked)) * 31) + Integer.hashCode(this.drawableIdUncheck)) * 31) + Integer.hashCode(this.type);
    }

    public final void setChecked(boolean z10) {
        this.checked = z10;
    }

    @NotNull
    public String toString() {
        return "GuideListItem(title=" + this.title + ", drawableId=" + this.drawableId + ", checked=" + this.checked + ", drawableIdChecked=" + this.drawableIdChecked + ", drawableIdUncheck=" + this.drawableIdUncheck + ", type=" + this.type + ')';
    }
}
