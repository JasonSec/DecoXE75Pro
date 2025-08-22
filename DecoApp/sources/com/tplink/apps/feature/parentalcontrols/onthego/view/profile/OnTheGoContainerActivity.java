package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed.OnTheGoAlwaysAllowedFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.appblock.OnTheGoAppBlockFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit.OnTheGoAppLimitFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoBlockListFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoSafeSearchFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoWebFilterFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.filter.OnTheGoYoutubeRestrictedFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.systemmanage.OnTheGoSystemManageFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoBedtimeFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoOffTimeFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol.OnTheGoTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c;

@AndroidEntryPoint
public class OnTheGoContainerActivity extends b<c> {
    public static final int E3 = 11;
    public static final int O2 = 8;
    public static final int V1 = 1;
    public static final int V2 = 9;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f37932b2 = 2;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f37933i2 = 3;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f37934v2 = 4;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f37935w2 = 5;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f37936w3 = 10;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f37937x2 = 6;

    /* renamed from: y1  reason: collision with root package name */
    public static final String f37938y1 = "ON_THE_GO_PAGE_STATE";

    /* renamed from: y2  reason: collision with root package name */
    public static final int f37939y2 = 7;

    /* renamed from: x1  reason: collision with root package name */
    private int f37940x1 = 1;

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(String str) {
        if (str != null && str.equals(this.Y)) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        super.i2();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f37940x1 = extras.getInt(f37938y1);
        }
    }

    /* access modifiers changed from: protected */
    public void l2() {
        Fragment fragment;
        switch (this.f37940x1) {
            case 2:
                fragment = OnTheGoBlockListFragment.n2(this.X, this.Y);
                break;
            case 3:
                fragment = OnTheGoAppBlockFragment.D2(this.X, this.Y);
                break;
            case 4:
                fragment = OnTheGoAppLimitFragment.y2(this.X, this.Y);
                break;
            case 5:
                fragment = OnTheGoAlwaysAllowedFragment.w2(this.X, this.Y);
                break;
            case 6:
                fragment = OnTheGoBedtimeFragment.V2(this.X, this.Y);
                break;
            case 7:
                fragment = OnTheGoTimeLimitsFragment.w2(this.X, this.Y);
                break;
            case 8:
                fragment = OnTheGoOffTimeFragment.p3(this.X, this.Y);
                break;
            case 9:
                fragment = OnTheGoSystemManageFragment.W1(this.X, this.Y);
                break;
            case 10:
                fragment = OnTheGoSafeSearchFragment.U1(this.X, this.Y);
                break;
            case 11:
                fragment = OnTheGoYoutubeRestrictedFragment.Q1(this.X, this.Y);
                break;
            default:
                fragment = OnTheGoWebFilterFragment.c2(this.X, this.Y);
                break;
        }
        f0 u10 = B0().u();
        u10.C(c.d.parental_control_container, fragment);
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((OnTheGoProfileDetailViewModel) this.M).R4().j(this, new z(this));
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: w2 */
    public g8.c t1(@Nullable Bundle bundle) {
        getWindow().setSoftInputMode(35);
        return g8.c.c(getLayoutInflater());
    }
}
