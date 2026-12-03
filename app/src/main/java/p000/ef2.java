package p000;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ef2 {

    /* JADX INFO: renamed from: a */
    public final String f3482a;

    /* JADX INFO: renamed from: b */
    public final Map f3483b;

    public ef2(Map map, String str) {
        wx0.m8388l(str, "policyName");
        this.f3482a = str;
        wx0.m8388l(map, "rawConfigValue");
        this.f3483b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ef2) {
            ef2 ef2Var = (ef2) obj;
            if (this.f3482a.equals(ef2Var.f3482a) && this.f3483b.equals(ef2Var.f3483b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f3482a, this.f3483b);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f3482a, "policyName");
        y90VarM8980u.m8760d(this.f3483b, "rawConfigValue");
        return y90VarM8980u.toString();
    }
}
