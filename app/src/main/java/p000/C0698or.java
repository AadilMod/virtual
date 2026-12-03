package p000;

import java.util.Objects;

/* JADX INFO: renamed from: or */
/* JADX INFO: loaded from: classes.dex */
public final class C0698or {

    /* JADX INFO: renamed from: a */
    public String f9914a;

    /* JADX INFO: renamed from: b */
    public C0490jc f9915b;

    /* JADX INFO: renamed from: c */
    public c31 f9916c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0698or)) {
            return false;
        }
        C0698or c0698or = (C0698or) obj;
        return this.f9914a.equals(c0698or.f9914a) && this.f9915b.equals(c0698or.f9915b) && Objects.equals(this.f9916c, c0698or.f9916c);
    }

    public final int hashCode() {
        return Objects.hash(this.f9914a, this.f9915b, null, this.f9916c);
    }
}
