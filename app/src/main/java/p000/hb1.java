package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hb1 {

    /* JADX INFO: renamed from: a */
    public final String f4899a;

    public hb1(String str) {
        this.f4899a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hb1) {
            return this.f4899a.equals(((hb1) obj).f4899a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4899a.hashCode();
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("StringHeaderFactory{value='"), this.f4899a, "'}");
    }
}
