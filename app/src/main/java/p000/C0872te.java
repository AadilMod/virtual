package p000;

/* JADX INFO: renamed from: te */
/* JADX INFO: loaded from: classes.dex */
public final class C0872te {

    /* JADX INFO: renamed from: a */
    public final long f12355a;

    /* JADX INFO: renamed from: b */
    public final C0104cf f12356b;

    /* JADX INFO: renamed from: c */
    public final C1056yd f12357c;

    public C0872te(long j, C0104cf c0104cf, C1056yd c1056yd) {
        this.f12355a = j;
        this.f12356b = c0104cf;
        this.f12357c = c1056yd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0872te)) {
            return false;
        }
        C0872te c0872te = (C0872te) obj;
        return this.f12355a == c0872te.f12355a && this.f12356b.equals(c0872te.f12356b) && this.f12357c.equals(c0872te.f12357c);
    }

    public final int hashCode() {
        long j = this.f12355a;
        return this.f12357c.hashCode() ^ ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f12356b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f12355a + ", transportContext=" + this.f12356b + ", event=" + this.f12357c + "}";
    }
}
