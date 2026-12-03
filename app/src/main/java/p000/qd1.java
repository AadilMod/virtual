package p000;

/* JADX INFO: loaded from: classes.dex */
public final class qd1 extends rd1 {

    /* JADX INFO: renamed from: a */
    public final String f10873a;

    public qd1(String str) {
        this.f10873a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qd1) && this.f10873a.equals(((qd1) obj).f10873a);
    }

    public final int hashCode() {
        return this.f10873a.hashCode();
    }

    public final String toString() {
        return hl0.m3742g("Header(title=", this.f10873a, ")");
    }
}
