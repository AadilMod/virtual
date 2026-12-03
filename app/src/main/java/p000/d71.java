package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d71 {

    /* JADX INFO: renamed from: a */
    public final String f2880a;

    /* JADX INFO: renamed from: b */
    public final c71 f2881b;

    /* JADX INFO: renamed from: c */
    public final long f2882c;

    /* JADX INFO: renamed from: d */
    public final h71 f2883d;

    public d71(String str, c71 c71Var, long j, w71 w71Var) {
        this.f2880a = str;
        this.f2881b = c71Var;
        this.f2882c = j;
        this.f2883d = w71Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d71)) {
            return false;
        }
        d71 d71Var = (d71) obj;
        return Objects.equals(this.f2880a, d71Var.f2880a) && Objects.equals(this.f2881b, d71Var.f2881b) && this.f2882c == d71Var.f2882c && Objects.equals(this.f2883d, d71Var.f2883d);
    }

    public final int hashCode() {
        return Objects.hash(this.f2880a, this.f2881b, Long.valueOf(this.f2882c), null, this.f2883d);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f2880a, "description");
        y90VarM8980u.m8760d(this.f2881b, "severity");
        y90VarM8980u.m8761f("timestampNanos", this.f2882c);
        y90VarM8980u.m8760d(null, "channelRef");
        y90VarM8980u.m8760d(this.f2883d, "subchannelRef");
        return y90VarM8980u.toString();
    }
}
