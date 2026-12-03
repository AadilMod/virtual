package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vw0 {

    /* JADX INFO: renamed from: a */
    public final List f13629a;

    public vw0(List list) {
        this.f13629a = list;
        if (list.isEmpty()) {
            pt1.m6581o("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                }
            }
            for (gx0 gx0Var : this.f13629a) {
            }
        }
    }
}
