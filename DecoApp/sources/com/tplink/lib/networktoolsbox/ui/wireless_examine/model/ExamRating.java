package com.tplink.lib.networktoolsbox.ui.wireless_examine.model;

import android.text.SpannableString;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/model/ExamRating;", "", "rating", "", "quantityRate", "", "tip", "Landroid/text/SpannableString;", "(ILjava/lang/String;Landroid/text/SpannableString;)V", "getQuantityRate", "()Ljava/lang/String;", "getRating", "()I", "getTip", "()Landroid/text/SpannableString;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ExamRating {
    @NotNull
    private final String quantityRate;
    private final int rating;
    @NotNull
    private final SpannableString tip;

    public ExamRating(int i10, @NotNull String str, @NotNull SpannableString spannableString) {
        f0.p(str, "quantityRate");
        f0.p(spannableString, "tip");
        this.rating = i10;
        this.quantityRate = str;
        this.tip = spannableString;
    }

    public static /* synthetic */ ExamRating copy$default(ExamRating examRating, int i10, String str, SpannableString spannableString, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = examRating.rating;
        }
        if ((i11 & 2) != 0) {
            str = examRating.quantityRate;
        }
        if ((i11 & 4) != 0) {
            spannableString = examRating.tip;
        }
        return examRating.copy(i10, str, spannableString);
    }

    public final int component1() {
        return this.rating;
    }

    @NotNull
    public final String component2() {
        return this.quantityRate;
    }

    @NotNull
    public final SpannableString component3() {
        return this.tip;
    }

    @NotNull
    public final ExamRating copy(int i10, @NotNull String str, @NotNull SpannableString spannableString) {
        f0.p(str, "quantityRate");
        f0.p(spannableString, "tip");
        return new ExamRating(i10, str, spannableString);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExamRating)) {
            return false;
        }
        ExamRating examRating = (ExamRating) obj;
        return this.rating == examRating.rating && f0.g(this.quantityRate, examRating.quantityRate) && f0.g(this.tip, examRating.tip);
    }

    @NotNull
    public final String getQuantityRate() {
        return this.quantityRate;
    }

    public final int getRating() {
        return this.rating;
    }

    @NotNull
    public final SpannableString getTip() {
        return this.tip;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.rating) * 31) + this.quantityRate.hashCode()) * 31) + this.tip.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExamRating(rating=" + this.rating + ", quantityRate=" + this.quantityRate + ", tip=" + this.tip + ')';
    }
}
