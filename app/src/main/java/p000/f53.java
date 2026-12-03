package p000;

/* JADX INFO: loaded from: classes.dex */
public final class f53 {

    /* JADX INFO: renamed from: a */
    public final int f3798a;

    /* JADX INFO: renamed from: b */
    public final long f3799b;

    public f53(int i, long j) {
        this.f3798a = i;
        this.f3799b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f53)) {
            return false;
        }
        f53 f53Var = (f53) obj;
        return this.f3798a == f53Var.f3798a && this.f3799b == f53Var.f3799b;
    }

    public final int hashCode() {
        long j = this.f3799b;
        return ((this.f3798a ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append(this.f3798a);
        sb.append(", eventTimestamp=");
        return hl0.m3744i(sb, this.f3799b, "}");
    }
}
