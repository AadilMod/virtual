package p000;

/* JADX INFO: renamed from: yo */
/* JADX INFO: loaded from: classes.dex */
public class C1067yo implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final C1067yo f15060b = new C1067yo("[MIN_NAME]");

    /* JADX INFO: renamed from: c */
    public static final C1067yo f15061c = new C1067yo("[MAX_KEY]");

    /* JADX INFO: renamed from: d */
    public static final C1067yo f15062d = new C1067yo(".priority");

    /* JADX INFO: renamed from: a */
    public final String f15063a;

    public C1067yo(String str) {
        this.f15063a = str;
    }

    /* JADX INFO: renamed from: c */
    public static C1067yo m8899c(String str) {
        Integer numM5285B = mb1.m5285B(str);
        if (numM5285B != null) {
            return new C1030xo(str, numM5285B.intValue());
        }
        if (str.equals(".priority")) {
            return f15062d;
        }
        mb1.m5311s(!str.contains("/"));
        return new C1067yo(str);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1067yo c1067yo) {
        int i;
        if (this == c1067yo) {
            return 0;
        }
        String str = this.f15063a;
        if (!str.equals("[MIN_NAME]")) {
            String str2 = c1067yo.f15063a;
            if (!str2.equals("[MAX_KEY]")) {
                if (!str2.equals("[MIN_NAME]") && !str.equals("[MAX_KEY]")) {
                    if (this instanceof C1030xo) {
                        if (c1067yo instanceof C1030xo) {
                            int i2 = ((C1030xo) c1067yo).f14527e;
                            int i3 = ((C1030xo) this).f14527e;
                            if (i3 < i2) {
                                i = -1;
                            } else {
                                i = i3 == i2 ? 0 : 1;
                            }
                            if (i != 0) {
                                return i;
                            }
                            int length = str.length();
                            int length2 = str2.length();
                            if (length < length2) {
                                return -1;
                            }
                            return length == length2 ? 0 : 1;
                        }
                    } else if (!(c1067yo instanceof C1030xo)) {
                        return str.compareTo(str2);
                    }
                }
                return 1;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1067yo)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f15063a.equals(((C1067yo) obj).f15063a);
    }

    public final int hashCode() {
        return this.f15063a.hashCode();
    }

    public String toString() {
        return li2.m5071l(new StringBuilder("ChildKey(\""), this.f15063a, "\")");
    }
}
