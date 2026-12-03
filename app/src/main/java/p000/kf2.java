package p000;

/* JADX INFO: loaded from: classes.dex */
public final class kf2 {

    /* JADX INFO: renamed from: b */
    public static final kf2 f6768b = new kf2(false);

    /* JADX INFO: renamed from: c */
    public static final kf2 f6769c = new kf2(true);

    /* JADX INFO: renamed from: a */
    public final boolean f6770a;

    public kf2(boolean z) {
        this.f6770a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kf2.class == obj.getClass() && this.f6770a == ((kf2) obj).f6770a;
    }

    public final int hashCode() {
        return (this.f6770a ? 1 : 0) * 31;
    }
}
