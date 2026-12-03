package p000;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bk3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final int f1325a;

    /* JADX INFO: renamed from: b */
    public final yg3 f1326b;

    public bk3(yg3 yg3Var) throws C0323es {
        yg3Var.getClass();
        this.f1326b = yg3Var;
        AbstractC0878tk abstractC0878tkMo4104u = yg3Var.entrySet().mo4104u();
        int i = 0;
        while (abstractC0878tkMo4104u.hasNext()) {
            Map.Entry entry = (Map.Entry) abstractC0878tkMo4104u.next();
            int iMo1073a = ((ek3) entry.getKey()).mo1073a();
            i = i < iMo1073a ? iMo1073a : i;
            int iMo1073a2 = ((ek3) entry.getValue()).mo1073a();
            if (i < iMo1073a2) {
                i = iMo1073a2;
            }
        }
        int i2 = i + 1;
        this.f1325a = i2;
        if (i2 > 8) {
            throw new C0323es("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p000.ek3
    /* JADX INFO: renamed from: a */
    public final int mo1073a() {
        return this.f1325a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int iCompareTo;
        ek3 ek3Var = (ek3) obj;
        int iZza = ek3Var.zza();
        int iM2748d = ek3.m2748d((byte) -96);
        if (iM2748d != iZza) {
            return iM2748d - ek3Var.zza();
        }
        yg3 yg3Var = ((bk3) ek3Var).f1326b;
        yg3 yg3Var2 = this.f1326b;
        if (yg3Var2.f14967d.size() != yg3Var.f14967d.size()) {
            return yg3Var2.f14967d.size() - yg3Var.f14967d.size();
        }
        AbstractC0878tk abstractC0878tkMo4104u = yg3Var2.entrySet().mo4104u();
        AbstractC0878tk abstractC0878tkMo4104u2 = yg3Var.entrySet().mo4104u();
        do {
            if (!abstractC0878tkMo4104u.hasNext() && !abstractC0878tkMo4104u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) abstractC0878tkMo4104u.next();
            Map.Entry entry2 = (Map.Entry) abstractC0878tkMo4104u2.next();
            int iCompareTo2 = ((ek3) entry.getKey()).compareTo((ek3) entry2.getKey());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            iCompareTo = ((ek3) entry.getValue()).compareTo((ek3) entry2.getValue());
        } while (iCompareTo == 0);
        return iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bk3.class == obj.getClass()) {
            return this.f1326b.equals(((bk3) obj).f1326b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ek3.m2748d((byte) -96)), this.f1326b});
    }

    public final String toString() {
        yg3 yg3Var = this.f1326b;
        if (yg3Var.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC0878tk abstractC0878tkMo4104u = yg3Var.entrySet().mo4104u();
        while (abstractC0878tkMo4104u.hasNext()) {
            Map.Entry entry = (Map.Entry) abstractC0878tkMo4104u.next();
            linkedHashMap.put(((ek3) entry.getKey()).toString().replace("\n", "\n  "), ((ek3) entry.getValue()).toString().replace("\n", "\n  "));
        }
        sg1 sg1Var = new sg1(20);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            r43.m6911v(sb, linkedHashMap.entrySet().iterator(), sg1Var);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            C0933v1.m7857d(e);
            return null;
        }
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d((byte) -96);
    }
}
