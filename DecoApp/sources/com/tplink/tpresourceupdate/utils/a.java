package com.tplink.tpresourceupdate.utils;

import java.io.File;
import java.io.FileFilter;

public final /* synthetic */ class a implements FileFilter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f80152a;

    public /* synthetic */ a(String str) {
        this.f80152a = str;
    }

    public final boolean accept(File file) {
        return d.k(this.f80152a, file);
    }
}
