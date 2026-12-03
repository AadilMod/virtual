package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class rb2 {

    /* JADX INFO: renamed from: a */
    public final String f11431a;

    /* JADX INFO: renamed from: b */
    public final int f11432b;

    /* JADX INFO: renamed from: c */
    public final int f11433c;

    public rb2(String str, int i, int i2) {
        this.f11431a = str;
        this.f11432b = i;
        this.f11433c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rb2)) {
            return false;
        }
        rb2 rb2Var = (rb2) obj;
        return this.f11432b == rb2Var.f11432b && this.f11433c == rb2Var.f11433c && Objects.equals(this.f11431a, rb2Var.f11431a);
    }

    public final int hashCode() {
        return Objects.hash(this.f11431a, Integer.valueOf(this.f11432b), Integer.valueOf(this.f11433c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentTypeBackfiller.BackfillKey(path=");
        sb.append(this.f11431a);
        sb.append(", readTimeSeconds=");
        sb.append(this.f11432b);
        sb.append(", readTimeNanos=");
        return li2.m5070k(sb, this.f11433c, ")");
    }
}
