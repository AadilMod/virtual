package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: he */
/* JADX INFO: loaded from: classes.dex */
public final class C0420he {

    /* JADX INFO: renamed from: a */
    public final String f4942a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f4943b;

    public C0420he(String str, ArrayList arrayList) {
        if (str == null) {
            C0933v1.m7865l("Null userAgent");
            throw null;
        }
        this.f4942a = str;
        this.f4943b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0420he)) {
            return false;
        }
        C0420he c0420he = (C0420he) obj;
        return this.f4942a.equals(c0420he.f4942a) && this.f4943b.equals(c0420he.f4943b);
    }

    public final int hashCode() {
        return this.f4943b.hashCode() ^ ((this.f4942a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f4942a + ", usedDates=" + this.f4943b + "}";
    }
}
