package p000;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: yu */
/* JADX INFO: loaded from: classes.dex */
public final class C1073yu extends zl0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f15127a;

    /* JADX INFO: renamed from: b */
    public final int f15128b;

    /* JADX INFO: renamed from: c */
    public ArrayList f15129c;

    public C1073yu(int i, List list) {
        this.f15127a = new ArrayList(list);
        this.f15128b = i;
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: a */
    public final String mo5092a() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.f15127a;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                if (!m8944e()) {
                    break;
                }
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    sb.append(((zl0) obj2).mo5092a());
                }
                return sb.toString();
            }
            obj = arrayList.get(i2);
            i2++;
        } while (!(((zl0) obj) instanceof C1073yu));
        int i3 = this.f15128b;
        if (i3 == 1) {
            str = "and";
        } else {
            if (i3 != 2) {
                throw null;
            }
            str = "or";
        }
        sb.append(str.concat("("));
        sb.append(TextUtils.join(",", arrayList));
        sb.append(")");
        return sb.toString();
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: b */
    public final List mo5093b() {
        return Collections.unmodifiableList(this.f15127a);
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: c */
    public final List mo5094c() {
        ArrayList arrayList = this.f15129c;
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        this.f15129c = new ArrayList();
        ArrayList arrayList2 = this.f15127a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            this.f15129c.addAll(((zl0) obj).mo5094c());
        }
        return Collections.unmodifiableList(this.f15129c);
    }

    @Override // p000.zl0
    /* JADX INFO: renamed from: d */
    public final boolean mo3011d(kp1 kp1Var) {
        boolean zM8944e = m8944e();
        ArrayList arrayList = this.f15127a;
        if (zM8944e) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((zl0) obj).mo3011d(kp1Var)) {
                }
            }
            return true;
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((zl0) obj2).mo3011d(kp1Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8944e() {
        return this.f15128b == 1;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1073yu)) {
            return false;
        }
        C1073yu c1073yu = (C1073yu) obj;
        return this.f15128b == c1073yu.f15128b && this.f15127a.equals(c1073yu.f15127a);
    }

    public final int hashCode() {
        return this.f15127a.hashCode() + ((li2.m5079t(this.f15128b) + 1147) * 31);
    }

    public final String toString() {
        return mo5092a();
    }
}
