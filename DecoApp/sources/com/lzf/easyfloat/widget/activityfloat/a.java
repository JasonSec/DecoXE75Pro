package com.lzf.easyfloat.widget.activityfloat;

import com.lzf.easyfloat.enums.SidePattern;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final /* synthetic */ class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f27709a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int[] f27710b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int[] f27711c;

    static {
        int[] iArr = new int[SidePattern.values().length];
        f27709a = iArr;
        iArr[SidePattern.LEFT.ordinal()] = 1;
        iArr[SidePattern.RIGHT.ordinal()] = 2;
        iArr[SidePattern.TOP.ordinal()] = 3;
        iArr[SidePattern.BOTTOM.ordinal()] = 4;
        iArr[SidePattern.AUTO_HORIZONTAL.ordinal()] = 5;
        iArr[SidePattern.AUTO_VERTICAL.ordinal()] = 6;
        iArr[SidePattern.AUTO_SIDE.ordinal()] = 7;
        int[] iArr2 = new int[SidePattern.values().length];
        f27710b = iArr2;
        SidePattern sidePattern = SidePattern.RESULT_LEFT;
        iArr2[sidePattern.ordinal()] = 1;
        SidePattern sidePattern2 = SidePattern.RESULT_RIGHT;
        iArr2[sidePattern2.ordinal()] = 2;
        SidePattern sidePattern3 = SidePattern.RESULT_TOP;
        iArr2[sidePattern3.ordinal()] = 3;
        SidePattern sidePattern4 = SidePattern.RESULT_BOTTOM;
        iArr2[sidePattern4.ordinal()] = 4;
        SidePattern sidePattern5 = SidePattern.RESULT_HORIZONTAL;
        iArr2[sidePattern5.ordinal()] = 5;
        SidePattern sidePattern6 = SidePattern.RESULT_VERTICAL;
        iArr2[sidePattern6.ordinal()] = 6;
        SidePattern sidePattern7 = SidePattern.RESULT_SIDE;
        iArr2[sidePattern7.ordinal()] = 7;
        int[] iArr3 = new int[SidePattern.values().length];
        f27711c = iArr3;
        iArr3[sidePattern.ordinal()] = 1;
        iArr3[sidePattern2.ordinal()] = 2;
        iArr3[sidePattern5.ordinal()] = 3;
        iArr3[sidePattern3.ordinal()] = 4;
        iArr3[sidePattern4.ordinal()] = 5;
        iArr3[sidePattern6.ordinal()] = 6;
        iArr3[sidePattern7.ordinal()] = 7;
    }
}
