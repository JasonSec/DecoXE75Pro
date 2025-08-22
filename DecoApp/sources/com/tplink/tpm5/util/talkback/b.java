package com.tplink.tpm5.util.talkback;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

public class b {
    private b() {
    }

    public static boolean a(Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static void b(Context context) {
        ((AccessibilityManager) context.getSystemService("accessibility")).interrupt();
    }

    public static boolean c(List<c> list, c cVar) {
        for (c next : list) {
            if ((next.b().equals(cVar.b()) || next.b().contains(cVar.b())) && next.d().equals(cVar.d())) {
                return true;
            }
        }
        return false;
    }
}
