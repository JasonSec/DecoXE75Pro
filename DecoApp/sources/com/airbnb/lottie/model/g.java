package com.airbnb.lottie.model;

public class g {

    /* renamed from: d  reason: collision with root package name */
    private static String f17010d = "\r";

    /* renamed from: a  reason: collision with root package name */
    private final String f17011a;

    /* renamed from: b  reason: collision with root package name */
    public final float f17012b;

    /* renamed from: c  reason: collision with root package name */
    public final float f17013c;

    public g(String str, float f10, float f11) {
        this.f17011a = str;
        this.f17013c = f11;
        this.f17012b = f10;
    }

    public boolean a(String str) {
        if (this.f17011a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f17011a.endsWith(f17010d)) {
            String str2 = this.f17011a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
