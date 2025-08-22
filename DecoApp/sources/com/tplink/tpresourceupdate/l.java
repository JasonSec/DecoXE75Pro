package com.tplink.tpresourceupdate;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.tpresourceupdate.enums.ImageFolderType;
import com.tplink.tpresourceupdate.resourceload.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pk.c;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u0004H&J\u0018\u0010\u0012\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010H&J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0017\u0010\u0015J\u001e\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\t\u001a\u00020\bH&J\b\u0010\u001a\u001a\u00020\u0006H&J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH&J,\u0010\u001f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u001dH&J \u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH&J4\u0010\"\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u001dH&J*\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\fH&J \u0010)\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H&J.\u0010+\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0*H&J\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H&J0\u0010.\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0*H&J\"\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H&J0\u00101\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0*H&J \u00108\u001a\u00020\u00062\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H&J\u0018\u0010:\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u00020\fH&J,\u0010;\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u00109\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u001dH&J\u0018\u0010=\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010<\u001a\u00020\fH&J,\u0010>\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010<\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u001dH&J\u0018\u0010@\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010?\u001a\u00020\fH&J,\u0010A\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010?\u001a\u00020\f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u001dH&J\u0012\u0010C\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010\fH&J\u0012\u0010E\u001a\u00020\u00062\b\u0010D\u001a\u0004\u0018\u00010\fH&¨\u0006F"}, d2 = {"Lcom/tplink/tpresourceupdate/l;", "", "Lcom/tplink/tpresourceupdate/e;", "ruContext", "", "resourceIsLoadFromCloud", "Lkotlin/d1;", "d", "Lpk/c;", "listener", "j", "h", "", "resourcePackageName", "g", "w", "", "localeList", "r", "isNightMode", "n", "(Ljava/lang/Boolean;)V", "isRTL", "D", "packageNameList", "q", "e", "stringKey", "C", "Lkotlin/Function1;", "callback", "o", "stringFileName", "f", "u", "Landroid/widget/TextView;", "textView", "s", "imageName", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "imageFolderType", "A", "Lcom/tplink/tpresourceupdate/resourceload/a;", "y", "Landroid/graphics/Bitmap;", "i", "t", "Landroid/graphics/drawable/Drawable;", "k", "z", "Landroid/content/Context;", "context", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/tpresourceupdate/d;", "options", "x", "svgName", "B", "m", "animName", "p", "c", "assetName", "v", "l", "accountId", "a", "countryCode", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public interface l {
    @NotNull
    String A(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType);

    @NotNull
    String B(@NotNull String str, @NotNull String str2);

    @NotNull
    String C(@NotNull String str, @NotNull String str2);

    void D(@Nullable Boolean bool);

    void a(@Nullable String str);

    void b(@Nullable String str);

    void c(@NotNull String str, @NotNull String str2, @NotNull gm.l<? super String, d1> lVar);

    void d(@NotNull e eVar, boolean z10);

    void e();

    @NotNull
    String f(@NotNull String str, @NotNull String str2, @NotNull String str3);

    boolean g(@NotNull String str);

    void h(@NotNull c cVar);

    @Nullable
    Bitmap i(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType);

    void j(@NotNull c cVar);

    @Nullable
    Drawable k(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType);

    void l(@NotNull String str, @NotNull String str2, @NotNull gm.l<? super String, d1> lVar);

    void m(@NotNull String str, @NotNull String str2, @NotNull gm.l<? super String, d1> lVar);

    void n(@Nullable Boolean bool);

    void o(@NotNull String str, @NotNull String str2, @NotNull gm.l<? super String, d1> lVar);

    @NotNull
    String p(@NotNull String str, @NotNull String str2);

    void q(@NotNull List<String> list, @NotNull c cVar);

    void r(@Nullable List<String> list);

    void s(@NotNull TextView textView, @NotNull String str, @NotNull String str2, @Nullable String str3);

    void t(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull a<Bitmap> aVar);

    void u(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull gm.l<? super String, d1> lVar);

    @NotNull
    String v(@NotNull String str, @NotNull String str2);

    boolean w();

    void x(@NotNull Context context, @NotNull ImageView imageView, @NotNull d dVar);

    void y(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull a<String> aVar);

    void z(@NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType, @NotNull a<Drawable> aVar);
}
