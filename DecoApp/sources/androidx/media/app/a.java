package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.core.app.z;
import androidx.media.q;

public class a {

    /* renamed from: androidx.media.app.a$a  reason: collision with other inner class name */
    public static class C0111a extends b {
        private void L(RemoteViews remoteViews) {
            remoteViews.setInt(q.e.status_bar_latest_event_content, "setBackgroundColor", this.f8354a.r() != 0 ? this.f8354a.r() : this.f8354a.f8275a.getResources().getColor(q.b.notification_material_background_media_default_color));
        }

        /* access modifiers changed from: package-private */
        public int E(int i10) {
            return i10 <= 3 ? q.g.notification_template_big_media_narrow_custom : q.g.notification_template_big_media_custom;
        }

        /* access modifiers changed from: package-private */
        public int F() {
            return this.f8354a.s() != null ? q.g.notification_template_media_custom : super.F();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void b(z zVar) {
            zVar.a().setStyle(A(new Notification.DecoratedMediaCustomViewStyle()));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews v(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews w(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews x(z zVar) {
            return null;
        }
    }

    public static class b extends NotificationCompat.k {

        /* renamed from: i  reason: collision with root package name */
        private static final int f12341i = 3;

        /* renamed from: j  reason: collision with root package name */
        private static final int f12342j = 5;

        /* renamed from: e  reason: collision with root package name */
        int[] f12343e = null;

        /* renamed from: f  reason: collision with root package name */
        MediaSessionCompat.Token f12344f;

        /* renamed from: g  reason: collision with root package name */
        boolean f12345g;

        /* renamed from: h  reason: collision with root package name */
        PendingIntent f12346h;

        public b() {
        }

        public b(NotificationCompat.e eVar) {
            z(eVar);
        }

        private RemoteViews D(NotificationCompat.Action action) {
            boolean z10 = action.a() == null;
            RemoteViews remoteViews = new RemoteViews(this.f8354a.f8275a.getPackageName(), q.g.notification_media_action);
            int i10 = q.e.action0;
            remoteViews.setImageViewResource(i10, action.e());
            if (!z10) {
                remoteViews.setOnClickPendingIntent(i10, action.a());
            }
            remoteViews.setContentDescription(i10, action.j());
            return remoteViews;
        }

        public static MediaSessionCompat.Token G(Notification notification) {
            Parcelable parcelable;
            Bundle n10 = NotificationCompat.n(notification);
            if (n10 == null || (parcelable = n10.getParcelable(NotificationCompat.f8156c0)) == null) {
                return null;
            }
            return MediaSessionCompat.Token.fromToken(parcelable);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(21)
        public Notification.MediaStyle A(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.f12343e;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f12344f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        /* access modifiers changed from: package-private */
        public RemoteViews B() {
            int min = Math.min(this.f8354a.f8276b.size(), 5);
            RemoteViews c10 = c(false, E(min), false);
            c10.removeAllViews(q.e.media_actions);
            if (min > 0) {
                for (int i10 = 0; i10 < min; i10++) {
                    c10.addView(q.e.media_actions, D(this.f8354a.f8276b.get(i10)));
                }
            }
            if (this.f12345g) {
                int i11 = q.e.cancel_action;
                c10.setViewVisibility(i11, 0);
                c10.setInt(i11, "setAlpha", this.f8354a.f8275a.getResources().getInteger(q.f.cancel_button_image_alpha));
                c10.setOnClickPendingIntent(i11, this.f12346h);
            } else {
                c10.setViewVisibility(q.e.cancel_action, 8);
            }
            return c10;
        }

        /* access modifiers changed from: package-private */
        public RemoteViews C() {
            RemoteViews c10 = c(false, F(), true);
            int size = this.f8354a.f8276b.size();
            int[] iArr = this.f12343e;
            int min = iArr == null ? 0 : Math.min(iArr.length, 3);
            c10.removeAllViews(q.e.media_actions);
            if (min > 0) {
                int i10 = 0;
                while (i10 < min) {
                    if (i10 < size) {
                        c10.addView(q.e.media_actions, D(this.f8354a.f8276b.get(this.f12343e[i10])));
                        i10++;
                    } else {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", new Object[]{Integer.valueOf(i10), Integer.valueOf(size - 1)}));
                    }
                }
            }
            if (this.f12345g) {
                c10.setViewVisibility(q.e.end_padder, 8);
                int i11 = q.e.cancel_action;
                c10.setViewVisibility(i11, 0);
                c10.setOnClickPendingIntent(i11, this.f12346h);
                c10.setInt(i11, "setAlpha", this.f8354a.f8275a.getResources().getInteger(q.f.cancel_button_image_alpha));
            } else {
                c10.setViewVisibility(q.e.end_padder, 0);
                c10.setViewVisibility(q.e.cancel_action, 8);
            }
            return c10;
        }

        /* access modifiers changed from: package-private */
        public int E(int i10) {
            return i10 <= 3 ? q.g.notification_template_big_media_narrow : q.g.notification_template_big_media;
        }

        /* access modifiers changed from: package-private */
        public int F() {
            return q.g.notification_template_media;
        }

        public b H(PendingIntent pendingIntent) {
            this.f12346h = pendingIntent;
            return this;
        }

        public b I(MediaSessionCompat.Token token) {
            this.f12344f = token;
            return this;
        }

        public b J(int... iArr) {
            this.f12343e = iArr;
            return this;
        }

        public b K(boolean z10) {
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void b(z zVar) {
            zVar.a().setStyle(A(new Notification.MediaStyle()));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews v(z zVar) {
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public RemoteViews w(z zVar) {
            return null;
        }
    }

    private a() {
    }
}
