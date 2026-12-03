package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d61 {

    /* JADX INFO: renamed from: a */
    public int f2867a;

    /* JADX INFO: renamed from: b */
    public int f2868b;

    /* JADX INFO: renamed from: c */
    public int f2869c;

    /* JADX INFO: renamed from: d */
    public int[] f2870d;

    /* JADX INFO: renamed from: a */
    public static String m2190a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        for (int i : iArr) {
            xk1.m8587e(i, sb);
        }
        sb.append('\"');
        return sb.toString();
    }

    public final String toString() {
        switch (this.f2867a) {
            case 1:
                return "alt -> " + this.f2868b + ", " + this.f2869c;
            case 2:
                return "altmatch -> " + this.f2868b + ", " + this.f2869c;
            case 3:
                return "cap " + this.f2869c + " -> " + this.f2868b;
            case 4:
                return "empty " + this.f2869c + " -> " + this.f2868b;
            case 5:
                return "fail";
            case 6:
                return "match";
            case 7:
                return "nop -> " + this.f2868b;
            case 8:
                if (this.f2870d == null) {
                    return "rune <null>";
                }
                StringBuilder sb = new StringBuilder("rune ");
                sb.append(m2190a(this.f2870d));
                sb.append((this.f2869c & 1) != 0 ? "/i" : "");
                sb.append(" -> ");
                sb.append(this.f2868b);
                return sb.toString();
            case 9:
                return "rune1 " + m2190a(this.f2870d) + " -> " + this.f2868b;
            case 10:
                return "any -> " + this.f2868b;
            case 11:
                return "anynotnl -> " + this.f2868b;
            default:
                C0933v1.m7860g("unhandled case in Inst.toString");
                return null;
        }
    }
}
