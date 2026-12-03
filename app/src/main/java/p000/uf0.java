package p000;

/* JADX INFO: loaded from: classes.dex */
public final class uf0 {

    /* JADX INFO: renamed from: a */
    public final String f12766a;

    public uf0(String str) {
        if (str != null) {
            this.f12766a = str;
        } else {
            C0933v1.m7865l("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf0)) {
            return false;
        }
        return this.f12766a.equals(((uf0) obj).f12766a);
    }

    public final int hashCode() {
        return this.f12766a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("Encoding{name=\""), this.f12766a, "\"}");
    }
}
