package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: sd */
/* JADX INFO: loaded from: classes.dex */
public final class C0833sd extends AbstractC0725ph {

    /* JADX INFO: renamed from: a */
    public final ArrayList f11926a;

    public C0833sd(ArrayList arrayList) {
        this.f11926a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0725ph)) {
            return false;
        }
        return this.f11926a.equals(((C0833sd) ((AbstractC0725ph) obj)).f11926a);
    }

    public final int hashCode() {
        return this.f11926a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f11926a + "}";
    }
}
