package p000;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: jc */
/* JADX INFO: loaded from: classes.dex */
public final class C0490jc {

    /* JADX INFO: renamed from: b */
    public static final C0490jc f6117b = new C0490jc(new IdentityHashMap());

    /* JADX INFO: renamed from: a */
    public final IdentityHashMap f6118a;

    public C0490jc(IdentityHashMap identityHashMap) {
        this.f6118a = identityHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0490jc.class != obj.getClass()) {
            return false;
        }
        IdentityHashMap identityHashMap = ((C0490jc) obj).f6118a;
        IdentityHashMap identityHashMap2 = this.f6118a;
        if (identityHashMap2.size() != identityHashMap.size()) {
            return false;
        }
        for (Map.Entry entry : identityHashMap2.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey()) || !Objects.equals(entry.getValue(), identityHashMap.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHash = 0;
        for (Map.Entry entry : this.f6118a.entrySet()) {
            iHash += Objects.hash(entry.getKey(), entry.getValue());
        }
        return iHash;
    }

    public final String toString() {
        return this.f6118a.toString();
    }
}
