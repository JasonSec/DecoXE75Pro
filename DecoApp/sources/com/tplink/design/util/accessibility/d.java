package com.tplink.design.util.accessibility;

import android.view.View;
import androidx.core.view.accessibility.f0;
import gm.a;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&J\u0018\u0010\u0006\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&J\u001a\u0010\b\u001a\u00020\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002H&J\"\u0010\r\u001a\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\tH&J\u0018\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002H&J#\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002H&J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0000H&J\b\u0010\u0018\u001a\u00020\u0000H&J\u0010\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007H&J\b\u0010\u001b\u001a\u00020\u0000H&J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H&J&\u0010!\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u0002H&J\u0016\u0010$\u001a\u00020\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"H&J\b\u0010%\u001a\u00020\u0000H&J\u0018\u0010&\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002H&J\u0018\u0010'\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002H&J\b\u0010(\u001a\u00020\fH&R\u001c\u0010)\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001c\u0010/\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,¨\u00061À\u0006\u0003"}, d2 = {"Lcom/tplink/design/util/accessibility/d;", "", "Lkotlin/Function0;", "", "obj", "i", "f", "", "r", "Lkotlin/Function2;", "Landroid/view/View;", "Landroidx/core/view/accessibility/f0;", "Lkotlin/d1;", "o", "k", "targetView", "", "firstViewId", "a", "(Landroid/view/View;Ljava/lang/Integer;)V", "h", "className", "n", "g", "s", "actionClickLabel", "b", "t", "isHead", "m", "customActionId", "customActionLabel", "customActionListener", "q", "", "customActionIdList", "e", "p", "c", "j", "l", "isSelected", "()Z", "d", "(Z)V", "isChecked", "setChecked", "isCheckable", "setCheckable", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface d {
    void a(@Nullable View view, @Nullable Integer num);

    @NotNull
    d b(@NotNull String str);

    @NotNull
    d c(@Nullable a<d1> aVar);

    void d(boolean z10);

    @NotNull
    d e(@NotNull List<Integer> list);

    @NotNull
    d f(@Nullable a<Boolean> aVar);

    @NotNull
    d g();

    @NotNull
    d h(@Nullable a<String> aVar);

    @NotNull
    d i(@Nullable a<Boolean> aVar);

    boolean isCheckable();

    boolean isChecked();

    boolean isSelected();

    @NotNull
    d j(@Nullable a<d1> aVar);

    @NotNull
    d k(@Nullable a<d1> aVar);

    void l();

    @NotNull
    d m(boolean z10);

    @NotNull
    d n(@NotNull String str);

    @NotNull
    d o(@NotNull p<? super View, ? super f0, d1> pVar);

    @NotNull
    d p();

    @NotNull
    d q(int i10, @NotNull String str, @NotNull a<d1> aVar);

    @NotNull
    d r(@Nullable a<String> aVar);

    @NotNull
    d s();

    void setCheckable(boolean z10);

    void setChecked(boolean z10);

    @NotNull
    d t();
}
