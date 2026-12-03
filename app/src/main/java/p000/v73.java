package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class v73 {

    /* JADX INFO: renamed from: a */
    public static final e31 f13195a = new e31("GoogleSignInCommon", new String[0]);

    /* JADX INFO: renamed from: a */
    public static void m7920a(Context context) {
        w73.m8155z(context).m8156A();
        Set set = x53.f14255b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            az0.m793a();
        } else {
            ((x53) it.next()).getClass();
            pt1.m6570b();
        }
    }
}
