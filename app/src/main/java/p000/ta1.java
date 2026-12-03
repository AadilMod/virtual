package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ta1 implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final ta1 f12318b = new ta1();

    /* JADX INFO: renamed from: a */
    public final int f12319a = 132117;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ta1 ta1Var = (ta1) obj;
        ta1Var.getClass();
        return this.f12319a - ta1Var.f12319a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ta1 ta1Var = obj instanceof ta1 ? (ta1) obj : null;
        return ta1Var != null && this.f12319a == ta1Var.f12319a;
    }

    public final int hashCode() {
        return this.f12319a;
    }

    public final String toString() {
        return "2.4.21";
    }
}
