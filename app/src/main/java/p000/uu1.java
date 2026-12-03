package p000;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class uu1 {

    /* JADX INFO: renamed from: e */
    public static final vh1 f13001e = new vh1(3);

    /* JADX INFO: renamed from: a */
    public final Object f13002a;

    /* JADX INFO: renamed from: b */
    public final tu1 f13003b;

    /* JADX INFO: renamed from: c */
    public final String f13004c;

    /* JADX INFO: renamed from: d */
    public volatile byte[] f13005d;

    public uu1(String str, Object obj, tu1 tu1Var) {
        if (TextUtils.isEmpty(str)) {
            pt1.m6581o("Must not be null or empty");
            throw null;
        }
        this.f13004c = str;
        this.f13002a = obj;
        this.f13003b = tu1Var;
    }

    /* JADX INFO: renamed from: a */
    public static uu1 m7813a(Object obj, String str) {
        return new uu1(str, obj, f13001e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uu1) {
            return this.f13004c.equals(((uu1) obj).f13004c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13004c.hashCode();
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("Option{key='"), this.f13004c, "'}");
    }
}
