package com.amazon.identity.auth.device.authorization;

import com.amazon.identity.auth.device.api.authorization.Region;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f17573a = "AUTO";

    /* renamed from: b  reason: collision with root package name */
    public static final String f17574b = "NA";

    /* renamed from: c  reason: collision with root package name */
    public static final String f17575c = "EU";

    /* renamed from: d  reason: collision with root package name */
    public static final String f17576d = "FE";

    public static Region a(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("regionString cannot be null or empty");
        } else if (f17573a.equals(str)) {
            return Region.AUTO;
        } else {
            if (f17574b.equals(str)) {
                return Region.NA;
            }
            if (f17575c.equals(str)) {
                return Region.EU;
            }
            if (f17576d.equals(str)) {
                return Region.FE;
            }
            throw new IllegalArgumentException("Undefined region for string: " + str);
        }
    }
}
