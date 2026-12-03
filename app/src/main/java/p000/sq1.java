package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sq1 {

    /* JADX INFO: renamed from: a */
    public final List f12095a;

    /* JADX INFO: renamed from: b */
    public final int f12096b;

    public sq1(int i, List list) {
        this.f12095a = list;
        this.f12096b = i;
        if (list.isEmpty() && i == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i >= 0 && i < size) {
                return;
            }
        }
        StringBuilder sbM5072m = li2.m5072m("Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", i, "', bounds = '");
        sbM5072m.append(new t61(0, list.size() - 1, 1));
        sbM5072m.append("'.");
        throw new IllegalArgumentException(sbM5072m.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sq1.class != obj.getClass()) {
            return false;
        }
        sq1 sq1Var = (sq1) obj;
        return this.f12096b == sq1Var.f12096b && mb1.m5298b(this.f12095a, sq1Var.f12095a);
    }

    public final int hashCode() {
        return this.f12095a.hashCode() + (this.f12096b * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f12096b + ", mergedHistory=" + this.f12095a + ')';
    }

    public sq1() {
        this(-1, hf0.f4949a);
    }
}
