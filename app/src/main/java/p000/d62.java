package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d62 {

    /* JADX INFO: renamed from: a */
    public final String f2871a;

    /* JADX INFO: renamed from: b */
    public final String f2872b;

    public d62(String str, String str2) {
        Objects.requireNonNull(str, "Provided pattern must not be null.");
        Objects.requireNonNull(str2, "Provided options must not be null.");
        this.f2871a = str;
        this.f2872b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d62)) {
            return false;
        }
        d62 d62Var = (d62) obj;
        return this.f2871a.equals(d62Var.f2871a) && this.f2872b.equals(d62Var.f2872b);
    }

    public final int hashCode() {
        return this.f2872b.hashCode() + (this.f2871a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegexValue{pattern='");
        sb.append(this.f2871a);
        sb.append("', options='");
        return li2.m5071l(sb, this.f2872b, "'}");
    }
}
