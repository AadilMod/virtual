package p000;

import android.util.Log;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class vr2 {

    /* JADX INFO: renamed from: d */
    public static final Pattern f13531d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    public final String f13532a;

    /* JADX INFO: renamed from: b */
    public final String f13533b;

    /* JADX INFO: renamed from: c */
    public final String f13534c;

    public vr2(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f13531d.matcher(strSubstring).matches()) {
            pt1.m6581o(hl0.m3742g("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
            throw null;
        }
        this.f13532a = strSubstring;
        this.f13533b = str;
        this.f13534c = li2.m5068i(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vr2)) {
            return false;
        }
        vr2 vr2Var = (vr2) obj;
        return this.f13532a.equals(vr2Var.f13532a) && this.f13533b.equals(vr2Var.f13533b);
    }

    public final int hashCode() {
        return Objects.hash(this.f13533b, this.f13532a);
    }
}
