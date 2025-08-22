package com.tplink.design.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.navigation.NavigationBarItemView;

@SuppressLint({"RestrictedApi"})
public class TPBottomNavigationMenuView extends BottomNavigationMenuView {
    public TPBottomNavigationMenuView(@NonNull Context context) {
        super(context);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public NavigationBarItemView g(@NonNull Context context) {
        return new TPBottomNavigationItemView(context);
    }
}
