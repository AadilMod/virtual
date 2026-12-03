package p000;

import java.util.List;

/* JADX INFO: renamed from: nj */
/* JADX INFO: loaded from: classes.dex */
public final class C0645nj {

    /* JADX INFO: renamed from: a */
    public final boolean f8493a;

    /* JADX INFO: renamed from: b */
    public final List f8494b;

    public C0645nj(List list, boolean z) {
        this.f8494b = list;
        this.f8493a = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m5629a() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (gx2 gx2Var : this.f8494b) {
            if (!z) {
                sb.append(",");
            }
            sb.append(rx2.m7115a(gx2Var));
            z = false;
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0645nj.class == obj.getClass()) {
            C0645nj c0645nj = (C0645nj) obj;
            if (this.f8493a == c0645nj.f8493a && this.f8494b.equals(c0645nj.f8494b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8494b.hashCode() + ((this.f8493a ? 1 : 0) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bound(inclusive=");
        sb.append(this.f8493a);
        sb.append(", position=");
        int i = 0;
        while (true) {
            List list = this.f8494b;
            if (i >= list.size()) {
                sb.append(")");
                return sb.toString();
            }
            if (i > 0) {
                sb.append(" and ");
            }
            sb.append(rx2.m7115a((gx2) list.get(i)));
            i++;
        }
    }
}
