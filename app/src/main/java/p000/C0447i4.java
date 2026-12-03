package p000;

/* JADX INFO: renamed from: i4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0447i4 {

    /* JADX INFO: renamed from: a */
    public int f5353a;

    /* JADX INFO: renamed from: b */
    public int f5354b;

    /* JADX INFO: renamed from: c */
    public Object f5355c;

    /* JADX INFO: renamed from: d */
    public int f5356d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C0447i4)) {
                return false;
            }
            C0447i4 c0447i4 = (C0447i4) obj;
            int i = this.f5353a;
            if (i != c0447i4.f5353a) {
                return false;
            }
            if (i != 8 || Math.abs(this.f5356d - this.f5354b) != 1 || this.f5356d != c0447i4.f5354b || this.f5354b != c0447i4.f5356d) {
                if (this.f5356d != c0447i4.f5356d || this.f5354b != c0447i4.f5354b) {
                    return false;
                }
                Object obj2 = this.f5355c;
                Object obj3 = c0447i4.f5355c;
                if (obj2 != null) {
                    if (!obj2.equals(obj3)) {
                        return false;
                    }
                } else if (obj3 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f5353a * 31) + this.f5354b) * 31) + this.f5356d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.f5353a;
        if (i == 1) {
            str = "add";
        } else if (i == 2) {
            str = "rm";
        } else if (i != 4) {
            str = i != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f5354b);
        sb.append("c:");
        sb.append(this.f5356d);
        sb.append(",p:");
        sb.append(this.f5355c);
        sb.append("]");
        return sb.toString();
    }
}
