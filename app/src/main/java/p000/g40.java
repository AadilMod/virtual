package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g40 {

    /* JADX INFO: renamed from: a */
    public final String f4355a;

    /* JADX INFO: renamed from: b */
    public final a22 f4356b;

    public g40(String str) {
        Objects.requireNonNull(str, "Provided decimal string must not be null.");
        this.f4355a = str;
        this.f4356b = a22.m48c(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g40.class == obj.getClass()) {
            a22 a22Var = ((g40) obj).f4356b;
            a22 a22Var2 = this.f4356b;
            if ((a22Var2.m51q() && a22Var.m51q()) || a22Var2.compareTo(a22Var) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a22 a22Var = this.f4356b;
        return a22Var.m51q() ? Objects.hash(a22.f27e) : a22Var.hashCode();
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("Decimal128Value{value="), this.f4355a, "}");
    }
}
