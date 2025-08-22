package com.amazon.identity.auth.map.device.token;

import android.text.format.Time;
import java.util.Map;

public interface b {

    /* renamed from: f0  reason: collision with root package name */
    public static final String f18095f0 = "token";

    Map<String, String> getData();

    String getDirectedId();

    Time getLocalTimestamp();

    String getType();

    String toString();
}
