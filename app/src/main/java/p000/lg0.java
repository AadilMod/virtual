package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lg0 {

    /* JADX INFO: renamed from: d */
    public static final ii3 f7223d;

    /* JADX INFO: renamed from: e */
    public static final ii3 f7224e;

    /* JADX INFO: renamed from: f */
    public static final ii3 f7225f;

    /* JADX INFO: renamed from: g */
    public static final ii3 f7226g;

    /* JADX INFO: renamed from: a */
    public final List f7227a;

    /* JADX INFO: renamed from: b */
    public final C0490jc f7228b;

    /* JADX INFO: renamed from: c */
    public final int f7229c;

    static {
        int i = 5;
        f7223d = new ii3("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE", i);
        f7224e = new ii3("io.grpc.EquivalentAddressGroup.LOCALITY", i);
        f7225f = new ii3("io.grpc.EquivalentAddressGroup.BACKEND_SERVICE", i);
        f7226g = new ii3("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT", i);
    }

    public lg0(List list, C0490jc c0490jc) {
        wx0.m8383g("addrs is empty", !list.isEmpty());
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f7227a = listUnmodifiableList;
        wx0.m8388l(c0490jc, "attrs");
        this.f7228b = c0490jc;
        this.f7229c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg0)) {
            return false;
        }
        lg0 lg0Var = (lg0) obj;
        List list = lg0Var.f7227a;
        List list2 = this.f7227a;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i = 0; i < list2.size(); i++) {
            if (!((SocketAddress) list2.get(i)).equals(list.get(i))) {
                return false;
            }
        }
        return this.f7228b.equals(lg0Var.f7228b);
    }

    public final int hashCode() {
        return this.f7229c;
    }

    public final String toString() {
        return "[" + this.f7227a + "/" + this.f7228b + "]";
    }

    public lg0(SocketAddress socketAddress) {
        this(C0490jc.f6117b, socketAddress);
    }

    public lg0(C0490jc c0490jc, SocketAddress socketAddress) {
        this(Collections.singletonList(socketAddress), c0490jc);
    }
}
