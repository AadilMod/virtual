package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class pz2 {

    /* JADX INFO: renamed from: a */
    public final sg1 f10603a = new sg1(12);

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f10604b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f10605c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public volatile boolean f10606d;

    /* JADX INFO: renamed from: a */
    public static void m6615a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                ky2.m4903d(autoCloseable);
            } catch (Exception e) {
                qm0.m6797h(e);
            }
        }
    }
}
