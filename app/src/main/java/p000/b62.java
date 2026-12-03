package p000;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class b62 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Pattern f1179a;

    public b62(String str, int i) {
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.f1179a = patternCompile;
    }

    /* JADX INFO: renamed from: b */
    public static if2 m974b(b62 b62Var, String str) {
        b62Var.getClass();
        str.getClass();
        Matcher matcher = b62Var.f1179a.matcher(str);
        matcher.getClass();
        return lt2.m5159c(matcher, 0, str);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m975a(String str) {
        str.getClass();
        return this.f1179a.matcher(str).find();
    }

    /* JADX INFO: renamed from: c */
    public final if2 m976c(int i, String str) {
        str.getClass();
        Matcher matcherRegion = this.f1179a.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new if2(matcherRegion, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m977d(CharSequence charSequence) {
        charSequence.getClass();
        return this.f1179a.matcher(charSequence).matches();
    }

    public final String toString() {
        String string = this.f1179a.toString();
        string.getClass();
        return string;
    }

    public b62(String str) {
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.f1179a = patternCompile;
    }
}
