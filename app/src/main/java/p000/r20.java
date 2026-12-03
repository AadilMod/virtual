package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r20 implements e41 {

    /* JADX INFO: renamed from: b */
    public static final C0535kk f11331b = new C0535kk(1);

    /* JADX INFO: renamed from: a */
    public final HashMap f11332a;

    public r20(int i) {
        switch (i) {
            case 2:
                this.f11332a = new HashMap();
                break;
            default:
                this.f11332a = new HashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6888a(sa3 sa3Var, Object obj) {
        Objects.requireNonNull(sa3Var, "prefix must be non-null");
        byte[] bArr = sa3Var.f11886a;
        if (bArr.length != 0 && bArr.length != 5) {
            xv2.m8669l("PrefixMap only supports 0 and 5 byte prefixes");
        } else {
            ((List) this.f11332a.computeIfAbsent(sa3Var, new uo3())).add(obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public wo3 m6889b() {
        sa3 sa3Var = wo3.f14000d;
        HashMap map = this.f11332a;
        List list = (List) map.get(sa3Var);
        List listUnmodifiableList = list != null ? Collections.unmodifiableList(new ArrayList(list)) : Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((sa3) entry.getKey()).f11886a.length == 5) {
                long jM8301b = wo3.m8301b(((sa3) entry.getKey()).m7231b());
                ArrayList arrayList2 = new ArrayList(listUnmodifiableList.size() + ((List) entry.getValue()).size());
                arrayList2.addAll((Collection) entry.getValue());
                arrayList2.addAll(listUnmodifiableList);
                arrayList.add(new vo3(jM8301b, Collections.unmodifiableList(arrayList2)));
            }
        }
        arrayList.sort(new kj2(23));
        long[] jArr = new long[arrayList.size()];
        List[] listArr = new List[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            jArr[i] = ((vo3) arrayList.get(i)).f13485a;
            listArr[i] = ((vo3) arrayList.get(i)).f13486b;
        }
        return new wo3(jArr, listArr, listUnmodifiableList);
    }

    @Override // p000.e41
    /* JADX INFO: renamed from: w */
    public Object mo823w(iw1 iw1Var, Object obj, Object obj2) {
        rr1 rr1Var = (rr1) obj;
        int i = iw1Var.f5845b;
        String string = "/";
        if (!iw1Var.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = i; i2 < iw1Var.f5846c; i2++) {
                if (i2 > i) {
                    sb.append("/");
                }
                sb.append(iw1Var.f5844a[i2].f15063a);
            }
            string = sb.toString();
        }
        this.f11332a.put(string, rr1Var.mo1777n(true));
        return null;
    }

    public r20(HashMap map) {
        this.f11332a = map;
    }
}
