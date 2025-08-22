package com.caverock.androidsvg;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class PreserveAspectRatio {

    /* renamed from: c  reason: collision with root package name */
    public static final PreserveAspectRatio f19905c = new PreserveAspectRatio((Alignment) null, (Scale) null);

    /* renamed from: d  reason: collision with root package name */
    public static final PreserveAspectRatio f19906d = new PreserveAspectRatio(Alignment.none, (Scale) null);

    /* renamed from: e  reason: collision with root package name */
    public static final PreserveAspectRatio f19907e;

    /* renamed from: f  reason: collision with root package name */
    public static final PreserveAspectRatio f19908f;

    /* renamed from: g  reason: collision with root package name */
    public static final PreserveAspectRatio f19909g;

    /* renamed from: h  reason: collision with root package name */
    public static final PreserveAspectRatio f19910h;

    /* renamed from: i  reason: collision with root package name */
    public static final PreserveAspectRatio f19911i;

    /* renamed from: j  reason: collision with root package name */
    public static final PreserveAspectRatio f19912j;

    /* renamed from: k  reason: collision with root package name */
    public static final PreserveAspectRatio f19913k;

    /* renamed from: a  reason: collision with root package name */
    private Alignment f19914a;

    /* renamed from: b  reason: collision with root package name */
    private Scale f19915b;

    public enum Alignment {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum Scale {
        meet,
        slice
    }

    static {
        Alignment alignment = Alignment.xMidYMid;
        Scale scale = Scale.meet;
        f19907e = new PreserveAspectRatio(alignment, scale);
        Alignment alignment2 = Alignment.xMinYMin;
        f19908f = new PreserveAspectRatio(alignment2, scale);
        f19909g = new PreserveAspectRatio(Alignment.xMaxYMax, scale);
        f19910h = new PreserveAspectRatio(Alignment.xMidYMin, scale);
        f19911i = new PreserveAspectRatio(Alignment.xMidYMax, scale);
        Scale scale2 = Scale.slice;
        f19912j = new PreserveAspectRatio(alignment, scale2);
        f19913k = new PreserveAspectRatio(alignment2, scale2);
    }

    PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.f19914a = alignment;
        this.f19915b = scale;
    }

    public static PreserveAspectRatio c(String str) {
        try {
            return SVGParser.w0(str);
        } catch (SVGParseException e10) {
            throw new IllegalArgumentException(e10.getMessage());
        }
    }

    public Alignment a() {
        return this.f19914a;
    }

    public Scale b() {
        return this.f19915b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        return this.f19914a == preserveAspectRatio.f19914a && this.f19915b == preserveAspectRatio.f19915b;
    }

    public String toString() {
        return this.f19914a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f19915b;
    }
}
