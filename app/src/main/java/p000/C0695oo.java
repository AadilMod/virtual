package p000;

/* JADX INFO: renamed from: oo */
/* JADX INFO: loaded from: classes.dex */
public final class C0695oo {
    private final boolean fromUser;
    private final String text;
    private final long time;
    private final boolean typing;

    public C0695oo(int i, String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = (i & 8) == 0;
        str.getClass();
        this.text = str;
        this.fromUser = z;
        this.time = jCurrentTimeMillis;
        this.typing = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6271a() {
        return this.fromUser;
    }

    /* JADX INFO: renamed from: b */
    public final String m6272b() {
        return this.text;
    }

    /* JADX INFO: renamed from: c */
    public final long m6273c() {
        return this.time;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6274d() {
        return this.typing;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0695oo)) {
            return false;
        }
        C0695oo c0695oo = (C0695oo) obj;
        return mb1.m5298b(this.text, c0695oo.text) && this.fromUser == c0695oo.fromUser && this.time == c0695oo.time && this.typing == c0695oo.typing;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.typing) + ((Long.hashCode(this.time) + ((Boolean.hashCode(this.fromUser) + (this.text.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChatMessage(text=" + this.text + ", fromUser=" + this.fromUser + ", time=" + this.time + ", typing=" + this.typing + ")";
    }
}
