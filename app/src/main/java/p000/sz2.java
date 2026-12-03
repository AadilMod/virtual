package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sz2 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f12166a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m7399a() {
        LinkedHashMap linkedHashMap = this.f12166a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((oz2) it.next()).m6369a();
        }
        linkedHashMap.clear();
    }
}
