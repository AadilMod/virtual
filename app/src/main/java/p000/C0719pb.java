package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: pb */
/* JADX INFO: loaded from: classes.dex */
public final class C0719pb {

    /* JADX INFO: renamed from: h */
    public static final ExecutorC0674ob f10244h = new ExecutorC0674ob();

    /* JADX INFO: renamed from: a */
    public final C0777qv f10245a;

    /* JADX INFO: renamed from: b */
    public final my0 f10246b;

    /* JADX INFO: renamed from: e */
    public ArrayList f10249e;

    /* JADX INFO: renamed from: g */
    public int f10251g;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f10248d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public List f10250f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c */
    public final ExecutorC0674ob f10247c = f10244h;

    public C0719pb(C0777qv c0777qv, my0 my0Var) {
        this.f10245a = c0777qv;
        this.f10246b = my0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m6440a() {
        Iterator it = this.f10248d.iterator();
        while (it.hasNext()) {
            so1 so1Var = ((id1) it.next()).f5481a;
        }
    }
}
