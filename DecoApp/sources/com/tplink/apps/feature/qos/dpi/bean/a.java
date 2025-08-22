package com.tplink.apps.feature.qos.dpi.bean;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.apps.feature.qos.dpi.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zl.c;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\f\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u0000*\u0004\u0018\u00010\u0003H\u0007\u001a\f\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u0000*\u0004\u0018\u00010\u0003H\u0007\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u0003¨\u0006\n"}, d2 = {"", "d", "(Ljava/lang/Integer;)I", "", "e", "f", "b", "c", "Lcom/tplink/apps/feature/qos/dpi/bean/b;", "a", "dpi_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @Nullable
    public static final b a(@Nullable String str) {
        String str2 = str;
        if (str2 != null) {
            switch (str.hashCode()) {
                case -1287364786:
                    if (str2.equals("file_transfer")) {
                        return new b(CollectionsKt__CollectionsKt.s(c.f98594b), CollectionsKt__CollectionsKt.F());
                    }
                    break;
                case -953378361:
                    if (str2.equals("streaming_media")) {
                        return new b(CollectionsKt__CollectionsKt.s("13"), CollectionsKt__CollectionsKt.F());
                    }
                    break;
                case -897050771:
                    if (str2.equals("social")) {
                        return new b(CollectionsKt__CollectionsKt.s("12"), CollectionsKt__CollectionsKt.F());
                    }
                    break;
                case 3165170:
                    if (str2.equals("game")) {
                        return new b(CollectionsKt__CollectionsKt.s("6"), CollectionsKt__CollectionsKt.F());
                    }
                    break;
                case 1685963400:
                    if (str2.equals("online_conference")) {
                        return new b(CollectionsKt__CollectionsKt.F(), CollectionsKt__CollectionsKt.s("449", "853", "443", "1596", "18", "1605", "610", "540", "1604", "1773", "470", "1074", "1018", "399", "1329", "621", "58", "1230", "439", "1037", "1383", "892", "794", "776", "52", "613", "796", "899", "480", "774", c.f98594b, "444", "79", "402", "11", "711", "1126", "1295", "401", "476", "453", "2", "447", "91", "437", "384", "565", "24", "411", "1219", "46", "761", "6", "446", "432", "33", "821", "29", "405", "140", "1193", "809"));
                    }
                    break;
            }
        }
        return null;
    }

    @NotNull
    public static final String b(@Nullable String str) {
        if (str == null) {
            return "game";
        }
        switch (str.hashCode()) {
            case -1287364786:
                return !str.equals("file_transfer") ? "game" : "file";
            case -953378361:
                return !str.equals("streaming_media") ? "game" : "media";
            case -897050771:
                return !str.equals("social") ? "game" : "social";
            case 3165170:
                boolean equals = str.equals("game");
                return "game";
            case 1685963400:
                return !str.equals("online_conference") ? "game" : "meeting";
            default:
                return "game";
        }
    }

    @StringRes
    public static final int c(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1287364786:
                    if (str.equals("file_transfer")) {
                        return c.g.qos_scene_name_file_transfer;
                    }
                    break;
                case -953378361:
                    if (str.equals("streaming_media")) {
                        return c.g.qos_scene_name_streaming_media;
                    }
                    break;
                case -897050771:
                    if (str.equals("social")) {
                        return c.g.qos_scene_name_social;
                    }
                    break;
                case 1685963400:
                    if (str.equals("online_conference")) {
                        return c.g.qos_scene_name_online_conference;
                    }
                    break;
            }
        }
        return c.g.qos_scene_name_game;
    }

    public static final int d(@Nullable Integer num) {
        if (num == null) {
            return 13;
        }
        int i10 = 6;
        if (num.intValue() == 6) {
            return 1;
        }
        int i11 = 2;
        if (num.intValue() != 13) {
            int i12 = 3;
            if (num.intValue() != 3) {
                i12 = 4;
                if (num.intValue() != 12) {
                    if (num.intValue() == 9) {
                        return 5;
                    }
                    if (num.intValue() != 5) {
                        i10 = 7;
                        if (num.intValue() != 2) {
                            i11 = 8;
                            if (num.intValue() != 8) {
                                i11 = 11;
                                if (num.intValue() == 11) {
                                    return 9;
                                }
                                if (num.intValue() == 4) {
                                    return 10;
                                }
                                if (num.intValue() != 14) {
                                    return num.intValue() == 7 ? 12 : 13;
                                }
                            }
                        }
                    }
                    return i10;
                }
            }
            return i12;
        }
        return i11;
    }

    public static final int e(@Nullable String str) {
        return d(str != null ? t.X0(str) : null);
    }

    @DrawableRes
    public static final int f(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -897050771:
                    if (str.equals("social")) {
                        return c.b.svg_scene_social;
                    }
                    break;
                case 3143036:
                    if (str.equals("file")) {
                        return c.b.svg_scene_file;
                    }
                    break;
                case 3165170:
                    boolean equals = str.equals("game");
                    break;
                case 3208415:
                    if (str.equals("home")) {
                        return c.b.svg_scene_home;
                    }
                    break;
                case 3321751:
                    if (str.equals("like")) {
                        return c.b.svg_scene_like;
                    }
                    break;
                case 3496342:
                    if (str.equals("read")) {
                        return c.b.svg_scene_read;
                    }
                    break;
                case 93166550:
                    if (str.equals("audio")) {
                        return c.b.svg_scene_audio;
                    }
                    break;
                case 102970646:
                    if (str.equals("light")) {
                        return c.b.svg_scene_light;
                    }
                    break;
                case 103772132:
                    if (str.equals("media")) {
                        return c.b.svg_scene_media;
                    }
                    break;
                case 104263205:
                    if (str.equals("music")) {
                        return c.b.svg_scene_music;
                    }
                    break;
                case 109522647:
                    if (str.equals("sleep")) {
                        return c.b.svg_scene_sleep;
                    }
                    break;
                case 942033467:
                    if (str.equals("meeting")) {
                        return c.b.svg_scene_meeting;
                    }
                    break;
            }
        }
        return c.b.svg_scene_game;
    }
}
