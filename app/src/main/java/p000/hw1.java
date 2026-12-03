package p000;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hw1 implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final String f5262b;

    /* JADX INFO: renamed from: a */
    public final C0110cl f5263a;

    static {
        String str = File.separator;
        str.getClass();
        f5262b = str;
    }

    public hw1(C0110cl c0110cl) {
        c0110cl.getClass();
        this.f5263a = c0110cl;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m3904a() {
        ArrayList arrayList = new ArrayList();
        int iM1271a = AbstractC0088c.m1271a(this);
        C0110cl c0110cl = this.f5263a;
        if (iM1271a == -1) {
            iM1271a = 0;
        } else if (iM1271a < c0110cl.mo1437q() && c0110cl.mo1441w(iM1271a) == 92) {
            iM1271a++;
        }
        int iMo1437q = c0110cl.mo1437q();
        int i = iM1271a;
        while (iM1271a < iMo1437q) {
            if (c0110cl.mo1441w(iM1271a) == 47 || c0110cl.mo1441w(iM1271a) == 92) {
                arrayList.add(c0110cl.mo1429C(i, iM1271a));
                i = iM1271a + 1;
            }
            iM1271a++;
        }
        if (i < c0110cl.mo1437q()) {
            arrayList.add(c0110cl.mo1429C(i, c0110cl.mo1437q()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final hw1 m3905c(String str) {
        str.getClass();
        C0802rj c0802rj = new C0802rj();
        c0802rj.m7028Q(str);
        return AbstractC0088c.m1272b(this, AbstractC0088c.m1274d(c0802rj, false), false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hw1 hw1Var = (hw1) obj;
        hw1Var.getClass();
        return this.f5263a.compareTo(hw1Var.f5263a);
    }

    /* JADX INFO: renamed from: d */
    public final Character m3906d() {
        C0110cl c0110cl = AbstractC0088c.f1506a;
        C0110cl c0110cl2 = this.f5263a;
        if (C0110cl.m1425u(c0110cl2, c0110cl) != -1 || c0110cl2.mo1437q() < 2 || c0110cl2.mo1441w(1) != 58) {
            return null;
        }
        char cMo1441w = (char) c0110cl2.mo1441w(0);
        if (('a' > cMo1441w || cMo1441w >= '{') && ('A' > cMo1441w || cMo1441w >= '[')) {
            return null;
        }
        return Character.valueOf(cMo1441w);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hw1) && mb1.m5298b(((hw1) obj).f5263a, this.f5263a);
    }

    public final int hashCode() {
        return this.f5263a.hashCode();
    }

    public final String toString() {
        return this.f5263a.m1432G();
    }
}
