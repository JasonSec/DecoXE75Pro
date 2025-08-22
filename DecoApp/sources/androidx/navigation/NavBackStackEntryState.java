package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 (2\u00020\u0001:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010#\u001a\u00020\n¢\u0006\u0004\b$\u0010%B\u0011\b\u0016\u0012\u0006\u0010&\u001a\u00020\u000e¢\u0006\u0004\b$\u0010'J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\b\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b!\u0010\u001f¨\u0006)"}, d2 = {"Landroidx/navigation/NavBackStackEntryState;", "Landroid/os/Parcelable;", "Landroid/content/Context;", "context", "Landroidx/navigation/NavDestination;", "destination", "Landroidx/lifecycle/Lifecycle$State;", "hostLifecycleState", "Landroidx/navigation/s;", "viewModel", "Landroidx/navigation/NavBackStackEntry;", "i", "", "describeContents", "Landroid/os/Parcel;", "parcel", "Lkotlin/d1;", "writeToParcel", "", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "id", "b", "I", "c", "()I", "destinationId", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "args", "f", "savedState", "entry", "<init>", "(Landroidx/navigation/NavBackStackEntry;)V", "inParcel", "(Landroid/os/Parcel;)V", "e", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
@SuppressLint({"BanParcelableUsage"})
public final class NavBackStackEntryState implements Parcelable {
    @NotNull
    @JvmField
    public static final Parcelable.Creator<NavBackStackEntryState> CREATOR = new a();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final b f12488e = new b((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f12489a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12490b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f12491c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Bundle f12492d;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/navigation/NavBackStackEntryState$a", "Landroid/os/Parcelable$Creator;", "Landroidx/navigation/NavBackStackEntryState;", "Landroid/os/Parcel;", "inParcel", "a", "", "size", "", "b", "(I)[Landroidx/navigation/NavBackStackEntryState;", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements Parcelable.Creator<NavBackStackEntryState> {
        a() {
        }

        @NotNull
        /* renamed from: a */
        public NavBackStackEntryState createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "inParcel");
            return new NavBackStackEntryState(parcel);
        }

        @NotNull
        /* renamed from: b */
        public NavBackStackEntryState[] newArray(int i10) {
            return new NavBackStackEntryState[i10];
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/navigation/NavBackStackEntryState$b;", "", "Landroid/os/Parcelable$Creator;", "Landroidx/navigation/NavBackStackEntryState;", "CREATOR", "Landroid/os/Parcelable$Creator;", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }
    }

    public NavBackStackEntryState(@NotNull Parcel parcel) {
        f0.p(parcel, "inParcel");
        String readString = parcel.readString();
        f0.m(readString);
        this.f12489a = readString;
        this.f12490b = parcel.readInt();
        Class<NavBackStackEntryState> cls = NavBackStackEntryState.class;
        this.f12491c = parcel.readBundle(cls.getClassLoader());
        Bundle readBundle = parcel.readBundle(cls.getClassLoader());
        f0.m(readBundle);
        this.f12492d = readBundle;
    }

    public NavBackStackEntryState(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "entry");
        this.f12489a = navBackStackEntry.g();
        this.f12490b = navBackStackEntry.f().w();
        this.f12491c = navBackStackEntry.d();
        Bundle bundle = new Bundle();
        this.f12492d = bundle;
        navBackStackEntry.k(bundle);
    }

    @Nullable
    public final Bundle b() {
        return this.f12491c;
    }

    public final int c() {
        return this.f12490b;
    }

    @NotNull
    public final String d() {
        return this.f12489a;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final Bundle f() {
        return this.f12492d;
    }

    @NotNull
    public final NavBackStackEntry i(@NotNull Context context, @NotNull NavDestination navDestination, @NotNull Lifecycle.State state, @Nullable s sVar) {
        f0.p(context, "context");
        f0.p(navDestination, RtspHeaders.Values.DESTINATION);
        f0.p(state, "hostLifecycleState");
        Bundle bundle = this.f12491c;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        return NavBackStackEntry.f12473n.a(context, navDestination, bundle, state, sVar, this.f12489a, this.f12492d);
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "parcel");
        parcel.writeString(this.f12489a);
        parcel.writeInt(this.f12490b);
        parcel.writeBundle(this.f12491c);
        parcel.writeBundle(this.f12492d);
    }
}
