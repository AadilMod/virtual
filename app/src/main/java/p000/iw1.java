package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class iw1 implements Iterable, Comparable {

    /* JADX INFO: renamed from: d */
    public static final iw1 f5843d = new iw1("");

    /* JADX INFO: renamed from: a */
    public final C1067yo[] f5844a;

    /* JADX INFO: renamed from: b */
    public final int f5845b;

    /* JADX INFO: renamed from: c */
    public final int f5846c;

    public iw1(String str) {
        String[] strArrSplit = str.split("/", -1);
        int i = 0;
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                i++;
            }
        }
        this.f5844a = new C1067yo[i];
        int i2 = 0;
        for (String str3 : strArrSplit) {
            if (str3.length() > 0) {
                this.f5844a[i2] = C1067yo.m8899c(str3);
                i2++;
            }
        }
        this.f5845b = 0;
        this.f5846c = this.f5844a.length;
    }

    /* JADX INFO: renamed from: x */
    public static iw1 m4219x(iw1 iw1Var, iw1 iw1Var2) {
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        C1067yo c1067yoM4226v2 = iw1Var2.m4226v();
        if (c1067yoM4226v == null) {
            return iw1Var2;
        }
        if (c1067yoM4226v.equals(c1067yoM4226v2)) {
            return m4219x(iw1Var.m4228y(), iw1Var2.m4228y());
        }
        throw new v30("INTERNAL ERROR: " + iw1Var2 + " is not contained in " + iw1Var);
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m4220a() {
        ArrayList arrayList = new ArrayList(size());
        gw1 gw1Var = new gw1(this);
        while (gw1Var.hasNext()) {
            arrayList.add(((C1067yo) gw1Var.next()).f15063a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final iw1 m4221d(C1067yo c1067yo) {
        int size = size();
        int i = size + 1;
        C1067yo[] c1067yoArr = new C1067yo[i];
        System.arraycopy(this.f5844a, this.f5845b, c1067yoArr, 0, size);
        c1067yoArr[size] = c1067yo;
        return new iw1(c1067yoArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iw1)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        iw1 iw1Var = (iw1) obj;
        if (size() != iw1Var.size()) {
            return false;
        }
        int i = this.f5845b;
        for (int i2 = iw1Var.f5845b; i < this.f5846c && i2 < iw1Var.f5846c; i2++) {
            if (!this.f5844a[i].equals(iw1Var.f5844a[i2])) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (int i = this.f5845b; i < this.f5846c; i++) {
            iHashCode = (iHashCode * 37) + this.f5844a[i].f15063a.hashCode();
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f5845b >= this.f5846c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gw1(this);
    }

    /* JADX INFO: renamed from: q */
    public final iw1 m4222q(iw1 iw1Var) {
        int size = iw1Var.size() + size();
        C1067yo[] c1067yoArr = new C1067yo[size];
        System.arraycopy(this.f5844a, this.f5845b, c1067yoArr, 0, size());
        System.arraycopy(iw1Var.f5844a, iw1Var.f5845b, c1067yoArr, size(), iw1Var.size());
        return new iw1(c1067yoArr, 0, size);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(iw1 iw1Var) {
        int i;
        int i2 = iw1Var.f5845b;
        int i3 = iw1Var.f5846c;
        int i4 = this.f5845b;
        while (true) {
            i = this.f5846c;
            if (i4 >= i || i2 >= i3) {
                break;
            }
            int iCompareTo = this.f5844a[i4].compareTo(iw1Var.f5844a[i2]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i4++;
            i2++;
        }
        if (i4 == i && i2 == i3) {
            return 0;
        }
        return i4 == i ? -1 : 1;
    }

    public final int size() {
        return this.f5846c - this.f5845b;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4224t(iw1 iw1Var) {
        if (size() > iw1Var.size()) {
            return false;
        }
        int i = iw1Var.f5845b;
        int i2 = this.f5845b;
        while (i2 < this.f5846c) {
            if (!this.f5844a[i2].equals(iw1Var.f5844a[i])) {
                return false;
            }
            i2++;
            i++;
        }
        return true;
    }

    public final String toString() {
        if (isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = this.f5845b; i < this.f5846c; i++) {
            sb.append("/");
            sb.append(this.f5844a[i].f15063a);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final C1067yo m4225u() {
        if (isEmpty()) {
            return null;
        }
        return this.f5844a[this.f5846c - 1];
    }

    /* JADX INFO: renamed from: v */
    public final C1067yo m4226v() {
        if (isEmpty()) {
            return null;
        }
        return this.f5844a[this.f5845b];
    }

    /* JADX INFO: renamed from: w */
    public final iw1 m4227w() {
        if (isEmpty()) {
            return null;
        }
        return new iw1(this.f5844a, this.f5845b, this.f5846c - 1);
    }

    /* JADX INFO: renamed from: y */
    public final iw1 m4228y() {
        boolean zIsEmpty = isEmpty();
        int i = this.f5845b;
        if (!zIsEmpty) {
            i++;
        }
        return new iw1(this.f5844a, i, this.f5846c);
    }

    public iw1(List list) {
        this.f5844a = new C1067yo[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            this.f5844a[i] = C1067yo.m8899c((String) it.next());
            i++;
        }
        this.f5845b = 0;
        this.f5846c = list.size();
    }

    public iw1(C1067yo... c1067yoArr) {
        this.f5844a = (C1067yo[]) Arrays.copyOf(c1067yoArr, c1067yoArr.length);
        this.f5845b = 0;
        this.f5846c = c1067yoArr.length;
        for (C1067yo c1067yo : c1067yoArr) {
            mb1.m5310r("Can't construct a path with a null value!", c1067yo != null);
        }
    }

    public iw1(C1067yo[] c1067yoArr, int i, int i2) {
        this.f5844a = c1067yoArr;
        this.f5845b = i;
        this.f5846c = i2;
    }
}
