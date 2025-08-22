package com.tplink.apps.feature.parentalcontrols.athome.view.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAlwaysAllowedFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiFilterContentFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiWebFilterFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiAppLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeAppBlockFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeBlockListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeFilterContentFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeSafeSearchFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeYoutubeRestrictedFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeOffTimeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeTimeLimitsFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import g8.c;

@AndroidEntryPoint
public class AtHomeContainerActivity extends b2<c, AtHomeProfileDetailViewModel> {
    public static final int O2 = 20;
    public static final int V1 = 5;

    /* renamed from: b1  reason: collision with root package name */
    public static final String f36977b1 = "page_state";

    /* renamed from: b2  reason: collision with root package name */
    public static final int f36978b2 = 6;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f36979i1 = 1;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f36980i2 = 7;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f36981v1 = 2;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f36982v2 = 8;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f36983w2 = 17;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f36984x1 = 3;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f36985x2 = 18;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f36986y1 = 4;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f36987y2 = 19;
    private int Z = 1;

    private void t2() {
        ((AtHomeProfileDetailViewModel) this.M).U1();
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        super.i2();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.Z = extras.getInt("page_state");
        }
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileDetailViewModel> j2() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        Fragment fragment;
        t2();
        int i10 = this.Z;
        switch (i10) {
            case 2:
                fragment = AtHomeBlockListFragment.b2(this.P);
                break;
            case 3:
                fragment = AtHomeBedtimeFragment.M2(this.P);
                break;
            case 4:
                fragment = AtHomeTimeLimitsFragment.q2(this.P);
                break;
            case 5:
                fragment = AtHomeOffTimeFragment.h3(this.P);
                break;
            case 6:
                fragment = AtHomeSafeSearchFragment.T1(this.P);
                break;
            case 7:
                fragment = AtHomeYoutubeRestrictedFragment.P1(this.P);
                break;
            case 8:
                fragment = AtHomeAppBlockFragment.e2(this.P);
                break;
            default:
                switch (i10) {
                    case 17:
                        fragment = DpiFilterContentFragment.p2(this.P);
                        break;
                    case 18:
                        fragment = DpiAppLimitsFragment.l2(this.P);
                        break;
                    case 19:
                        fragment = DpiAlwaysAllowedFragment.k2(this.P);
                        break;
                    case 20:
                        fragment = DpiWebFilterFragment.A2(this.P);
                        break;
                    default:
                        fragment = AtHomeFilterContentFragment.V1(this.P);
                        break;
                }
        }
        f0 u10 = B0().u();
        u10.C(c.d.parental_control_container, fragment);
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void n2() {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            return false;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public g8.c t1(@Nullable Bundle bundle) {
        getWindow().setSoftInputMode(35);
        return g8.c.c(getLayoutInflater());
    }
}
