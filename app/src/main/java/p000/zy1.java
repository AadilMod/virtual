package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zy1 {

    /* JADX INFO: renamed from: a */
    public final String f15782a;

    public zy1(String str) {
        str.getClass();
        this.f15782a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zy1)) {
            return false;
        }
        return mb1.m5298b(this.f15782a, ((zy1) obj).f15782a);
    }

    public final int hashCode() {
        return this.f15782a.hashCode();
    }

    public final String toString() {
        return this.f15782a;
    }
}
