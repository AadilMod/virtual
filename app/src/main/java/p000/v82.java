package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v82 extends AbstractC0836sg {

    /* JADX INFO: renamed from: b */
    public static final v82 f13205b = new v82(Collections.EMPTY_LIST);

    /* JADX INFO: renamed from: y */
    public static v82 m7941y(List list) {
        return list.isEmpty() ? f13205b : new v82(list);
    }

    /* JADX INFO: renamed from: z */
    public static v82 m7942z(String str) {
        if (str.contains("//")) {
            pt1.m6581o(hl0.m3742g("Invalid path (", str, "). Paths must not contain // in them."));
            return null;
        }
        String[] strArrSplit = str.split("/");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        return new v82(arrayList);
    }

    @Override // p000.AbstractC0836sg
    /* JADX INFO: renamed from: q */
    public final String mo5642q() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            List list = this.f11958a;
            if (i >= list.size()) {
                return sb.toString();
            }
            if (i > 0) {
                sb.append("/");
            }
            sb.append((String) list.get(i));
            i++;
        }
    }

    @Override // p000.AbstractC0836sg
    /* JADX INFO: renamed from: t */
    public final AbstractC0836sg mo5643t(List list) {
        return new v82(list);
    }
}
