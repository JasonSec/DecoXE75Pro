package com.tplink.apps.feature.nat.ipmacbinding.bean;

import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.bsd.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\fHÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "Ljava/io/Serializable;", "isEmpty", "", "isTitle", "isSubTitle", "isCustom", "isExpand", "isFirst", "isLast", "isNote", "itemCount", "", "bindingItem", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "(ZZZZZZZZILcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;)V", "getBindingItem", "()Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "setBindingItem", "(Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;)V", "()Z", "setCustom", "(Z)V", "setEmpty", "setExpand", "setFirst", "setLast", "setNote", "setSubTitle", "setTitle", "getItemCount", "()I", "setItemCount", "(I)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IpMacBindingCategoryBean implements Serializable {
    @Nullable
    private IpMacBindingItem bindingItem;
    private boolean isCustom;
    private boolean isEmpty;
    private boolean isExpand;
    private boolean isFirst;
    private boolean isLast;
    private boolean isNote;
    private boolean isSubTitle;
    private boolean isTitle;
    private int itemCount;

    public IpMacBindingCategoryBean() {
        this(false, false, false, false, false, false, false, false, 0, (IpMacBindingItem) null, a.A, (u) null);
    }

    public IpMacBindingCategoryBean(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i10, @Nullable IpMacBindingItem ipMacBindingItem) {
        this.isEmpty = z10;
        this.isTitle = z11;
        this.isSubTitle = z12;
        this.isCustom = z13;
        this.isExpand = z14;
        this.isFirst = z15;
        this.isLast = z16;
        this.isNote = z17;
        this.itemCount = i10;
        this.bindingItem = ipMacBindingItem;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IpMacBindingCategoryBean(boolean r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, int r20, com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem r21, int r22, kotlin.jvm.internal.u r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003d
            r9 = r2
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            r2 = r20
        L_0x0046:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x004c
            r0 = 0
            goto L_0x004e
        L_0x004c:
            r0 = r21
        L_0x004e:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r2
            r22 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean.<init>(boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IpMacBindingCategoryBean copy$default(IpMacBindingCategoryBean ipMacBindingCategoryBean, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i10, IpMacBindingItem ipMacBindingItem, int i11, Object obj) {
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        int i12 = i11;
        return ipMacBindingCategoryBean.copy((i12 & 1) != 0 ? ipMacBindingCategoryBean2.isEmpty : z10, (i12 & 2) != 0 ? ipMacBindingCategoryBean2.isTitle : z11, (i12 & 4) != 0 ? ipMacBindingCategoryBean2.isSubTitle : z12, (i12 & 8) != 0 ? ipMacBindingCategoryBean2.isCustom : z13, (i12 & 16) != 0 ? ipMacBindingCategoryBean2.isExpand : z14, (i12 & 32) != 0 ? ipMacBindingCategoryBean2.isFirst : z15, (i12 & 64) != 0 ? ipMacBindingCategoryBean2.isLast : z16, (i12 & 128) != 0 ? ipMacBindingCategoryBean2.isNote : z17, (i12 & 256) != 0 ? ipMacBindingCategoryBean2.itemCount : i10, (i12 & 512) != 0 ? ipMacBindingCategoryBean2.bindingItem : ipMacBindingItem);
    }

    public final boolean component1() {
        return this.isEmpty;
    }

    @Nullable
    public final IpMacBindingItem component10() {
        return this.bindingItem;
    }

    public final boolean component2() {
        return this.isTitle;
    }

    public final boolean component3() {
        return this.isSubTitle;
    }

    public final boolean component4() {
        return this.isCustom;
    }

    public final boolean component5() {
        return this.isExpand;
    }

    public final boolean component6() {
        return this.isFirst;
    }

    public final boolean component7() {
        return this.isLast;
    }

    public final boolean component8() {
        return this.isNote;
    }

    public final int component9() {
        return this.itemCount;
    }

    @NotNull
    public final IpMacBindingCategoryBean copy(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i10, @Nullable IpMacBindingItem ipMacBindingItem) {
        return new IpMacBindingCategoryBean(z10, z11, z12, z13, z14, z15, z16, z17, i10, ipMacBindingItem);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IpMacBindingCategoryBean)) {
            return false;
        }
        IpMacBindingCategoryBean ipMacBindingCategoryBean = (IpMacBindingCategoryBean) obj;
        return this.isEmpty == ipMacBindingCategoryBean.isEmpty && this.isTitle == ipMacBindingCategoryBean.isTitle && this.isSubTitle == ipMacBindingCategoryBean.isSubTitle && this.isCustom == ipMacBindingCategoryBean.isCustom && this.isExpand == ipMacBindingCategoryBean.isExpand && this.isFirst == ipMacBindingCategoryBean.isFirst && this.isLast == ipMacBindingCategoryBean.isLast && this.isNote == ipMacBindingCategoryBean.isNote && this.itemCount == ipMacBindingCategoryBean.itemCount && f0.g(this.bindingItem, ipMacBindingCategoryBean.bindingItem);
    }

    @Nullable
    public final IpMacBindingItem getBindingItem() {
        return this.bindingItem;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public int hashCode() {
        boolean z10 = this.isEmpty;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.isTitle;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.isSubTitle;
        if (z13) {
            z13 = true;
        }
        int i12 = (i11 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.isCustom;
        if (z14) {
            z14 = true;
        }
        int i13 = (i12 + (z14 ? 1 : 0)) * 31;
        boolean z15 = this.isExpand;
        if (z15) {
            z15 = true;
        }
        int i14 = (i13 + (z15 ? 1 : 0)) * 31;
        boolean z16 = this.isFirst;
        if (z16) {
            z16 = true;
        }
        int i15 = (i14 + (z16 ? 1 : 0)) * 31;
        boolean z17 = this.isLast;
        if (z17) {
            z17 = true;
        }
        int i16 = (i15 + (z17 ? 1 : 0)) * 31;
        boolean z18 = this.isNote;
        if (!z18) {
            z11 = z18;
        }
        int hashCode = (((i16 + (z11 ? 1 : 0)) * 31) + Integer.hashCode(this.itemCount)) * 31;
        IpMacBindingItem ipMacBindingItem = this.bindingItem;
        return hashCode + (ipMacBindingItem == null ? 0 : ipMacBindingItem.hashCode());
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final boolean isLast() {
        return this.isLast;
    }

    public final boolean isNote() {
        return this.isNote;
    }

    public final boolean isSubTitle() {
        return this.isSubTitle;
    }

    public final boolean isTitle() {
        return this.isTitle;
    }

    public final void setBindingItem(@Nullable IpMacBindingItem ipMacBindingItem) {
        this.bindingItem = ipMacBindingItem;
    }

    public final void setCustom(boolean z10) {
        this.isCustom = z10;
    }

    public final void setEmpty(boolean z10) {
        this.isEmpty = z10;
    }

    public final void setExpand(boolean z10) {
        this.isExpand = z10;
    }

    public final void setFirst(boolean z10) {
        this.isFirst = z10;
    }

    public final void setItemCount(int i10) {
        this.itemCount = i10;
    }

    public final void setLast(boolean z10) {
        this.isLast = z10;
    }

    public final void setNote(boolean z10) {
        this.isNote = z10;
    }

    public final void setSubTitle(boolean z10) {
        this.isSubTitle = z10;
    }

    public final void setTitle(boolean z10) {
        this.isTitle = z10;
    }

    @NotNull
    public String toString() {
        return "IpMacBindingCategoryBean(isEmpty=" + this.isEmpty + ", isTitle=" + this.isTitle + ", isSubTitle=" + this.isSubTitle + ", isCustom=" + this.isCustom + ", isExpand=" + this.isExpand + ", isFirst=" + this.isFirst + ", isLast=" + this.isLast + ", isNote=" + this.isNote + ", itemCount=" + this.itemCount + ", bindingItem=" + this.bindingItem + ')';
    }
}
