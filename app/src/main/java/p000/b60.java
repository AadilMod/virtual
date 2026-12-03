package p000;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b60 {

    /* JADX INFO: renamed from: a */
    public final String f1173a;

    /* JADX INFO: renamed from: b */
    public final my0 f1174b;

    public b60(Set set, my0 my0Var) {
        this.f1173a = m968b(set);
        this.f1174b = my0Var;
    }

    /* JADX INFO: renamed from: b */
    public static String m968b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0603me c0603me = (C0603me) it.next();
            sb.append(c0603me.f7735a);
            sb.append('/');
            sb.append(c0603me.f7736b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final String m969a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        my0 my0Var = this.f1174b;
        synchronized (((HashSet) my0Var.f8105b)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) my0Var.f8105b);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f1173a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) my0Var.f8105b)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) my0Var.f8105b);
        }
        sb.append(m968b(setUnmodifiableSet2));
        return sb.toString();
    }
}
