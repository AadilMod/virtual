package p000;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ef1 {

    /* JADX INFO: renamed from: b */
    public static final ef1 f3480b = new ef1(new ff1(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a */
    public final ff1 f3481a;

    public ef1(ff1 ff1Var) {
        this.f3481a = ff1Var;
    }

    /* JADX INFO: renamed from: a */
    public static ef1 m2696a(String str) {
        if (str == null || str.isEmpty()) {
            return f3480b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return new ef1(new ff1(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ef1) {
            return this.f3481a.equals(((ef1) obj).f3481a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3481a.f3911a.hashCode();
    }

    public final String toString() {
        return this.f3481a.f3911a.toString();
    }
}
