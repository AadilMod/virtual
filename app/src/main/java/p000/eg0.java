package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class eg0 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3489a;

    public eg0(ArrayList arrayList) {
        this.f3489a = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f3489a.iterator();
    }
}
