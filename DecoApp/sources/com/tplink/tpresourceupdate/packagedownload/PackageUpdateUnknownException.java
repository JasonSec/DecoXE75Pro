package com.tplink.tpresourceupdate.packagedownload;

public class PackageUpdateUnknownException extends RuntimeException {
    public PackageUpdateUnknownException(String str) {
        super(str);
    }

    public PackageUpdateUnknownException(String str, Throwable th2) {
        super(str, th2);
    }
}
