package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: de */
/* JADX INFO: loaded from: classes.dex */
public final class C0273de {

    /* JADX INFO: renamed from: e */
    public static final C0346fe f2953e = new C0346fe(0, C0309ee.f3466d);

    /* JADX INFO: renamed from: a */
    public final int f2954a;

    /* JADX INFO: renamed from: b */
    public final String f2955b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f2956c;

    /* JADX INFO: renamed from: d */
    public final C0346fe f2957d;

    public C0273de(int i, String str, ArrayList arrayList, C0346fe c0346fe) {
        this.f2954a = i;
        if (str == null) {
            C0933v1.m7865l("Null collectionGroup");
            throw null;
        }
        this.f2955b = str;
        this.f2956c = arrayList;
        if (c0346fe != null) {
            this.f2957d = c0346fe;
        } else {
            C0933v1.m7865l("Null indexState");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0383ge m2231a() {
        ArrayList arrayList = this.f2956c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0383ge c0383ge = (C0383ge) obj;
            if (li2.m5061b(c0383ge.f4453b, 3)) {
                return c0383ge;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m2232b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f2956c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            C0383ge c0383ge = (C0383ge) obj;
            if (!li2.m5061b(c0383ge.f4453b, 3)) {
                arrayList.add(c0383ge);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0273de)) {
            return false;
        }
        C0273de c0273de = (C0273de) obj;
        return this.f2954a == c0273de.f2954a && this.f2955b.equals(c0273de.f2955b) && this.f2956c.equals(c0273de.f2956c) && this.f2957d.equals(c0273de.f2957d);
    }

    public final int hashCode() {
        return this.f2957d.hashCode() ^ ((((((this.f2954a ^ 1000003) * 1000003) ^ this.f2955b.hashCode()) * 1000003) ^ this.f2956c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "FieldIndex{indexId=" + this.f2954a + ", collectionGroup=" + this.f2955b + ", segments=" + this.f2956c + ", indexState=" + this.f2957d + "}";
    }
}
