package p000;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zo1 {

    /* JADX INFO: renamed from: a */
    public final Collection f15678a;

    /* JADX INFO: renamed from: b */
    public final int f15679b;

    public zo1(lg0 lg0Var) {
        wx0.m8388l(lg0Var, "eag");
        List list = lg0Var.f7227a;
        if (list.size() < 10) {
            this.f15678a = list;
        } else {
            this.f15678a = new HashSet(list);
        }
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((SocketAddress) it.next()).hashCode();
        }
        this.f15679b = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo1)) {
            return false;
        }
        zo1 zo1Var = (zo1) obj;
        Collection collection = zo1Var.f15678a;
        if (zo1Var.f15679b == this.f15679b) {
            int size = collection.size();
            Collection<?> collection2 = this.f15678a;
            if (size == collection2.size()) {
                return collection.containsAll(collection2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f15679b;
    }

    public final String toString() {
        return this.f15678a.toString();
    }
}
