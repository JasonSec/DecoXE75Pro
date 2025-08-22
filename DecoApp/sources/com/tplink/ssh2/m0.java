package com.tplink.ssh2;

import com.jcraft.jsch.UIKeyboardInteractive;
import com.jcraft.jsch.UserInfo;

public class m0 implements UserInfo, UIKeyboardInteractive {

    /* renamed from: a  reason: collision with root package name */
    private String f57581a = "";

    public void a(String str) {
        this.f57581a = str;
    }

    public String getPassphrase() {
        return null;
    }

    public String getPassword() {
        return this.f57581a;
    }

    public String[] promptKeyboardInteractive(String str, String str2, String str3, String[] strArr, boolean[] zArr) {
        return null;
    }

    public boolean promptPassphrase(String str) {
        return true;
    }

    public boolean promptPassword(String str) {
        return true;
    }

    public boolean promptYesNo(String str) {
        return true;
    }

    public void showMessage(String str) {
    }
}
