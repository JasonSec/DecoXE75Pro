package com.tplink.tpm5.component.account.cooperation.view;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.k6;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class SpotifyIntroduceActivity extends BaseActivity<k6> {
    private static final String S = "com.spotify.music";
    private c Q;

    private void q2() {
        String str = "adjust_campaign=" + getPackageName() + "&adjust_tracker=ndjczk&utm_source=adjust_preinstall";
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", S).appendQueryParameter("referrer", str).build()));
        } catch (ActivityNotFoundException unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details").buildUpon().appendQueryParameter("id", S).appendQueryParameter("referrer", str).build()));
        }
    }

    private void r2() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("http://www.spotify.com/connect"));
        startActivity(intent);
    }

    private boolean s2() {
        try {
            getPackageManager().getPackageInfo(S, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.Q == null) {
            this.Q = new c();
        }
        if (!this.Q.b(d.b("com/tplink/tpm5/component/account/cooperation/view/SpotifyIntroduceActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            r2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.Q == null) {
            this.Q = new c();
        }
        if (!this.Q.b(d.b("com/tplink/tpm5/component/account/cooperation/view/SpotifyIntroduceActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            if (s2()) {
                v2();
            } else {
                q2();
            }
        }
    }

    private void v2() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(S);
        if (launchIntentForPackage != null) {
            launchIntentForPackage.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + getPackageName()));
        }
        startActivity(launchIntentForPackage);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        l2(R.string.navigation_view_add_spotify_title);
        ((k6) this.J).f83138f.setText(s2() ? R.string.spotify_open_note : R.string.spotify_get_note);
        ((k6) this.J).f83136d.setOnClickListener(new b(this));
        ((k6) this.J).f83138f.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: p2 */
    public k6 t1(@androidx.annotation.Nullable Bundle bundle) {
        return k6.c(getLayoutInflater());
    }
}
