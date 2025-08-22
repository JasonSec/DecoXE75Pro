package com.google.mlkit.vision.text.internal;

import java.util.Comparator;
import java.util.Map;

public final /* synthetic */ class m implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ m f26776a = new m();

    private /* synthetic */ m() {
    }

    public final int compare(Object obj, Object obj2) {
        return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
    }
}
