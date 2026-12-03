package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kb1 implements d12 {

    /* JADX INFO: renamed from: a */
    public volatile Set f6717a;

    /* JADX INFO: renamed from: b */
    public volatile Set f6718b;

    @Override // p000.d12
    public final Object get() {
        if (this.f6718b == null) {
            synchronized (this) {
                try {
                    if (this.f6718b == null) {
                        this.f6718b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator it = this.f6717a.iterator();
                                while (it.hasNext()) {
                                    this.f6718b.add(((d12) it.next()).get());
                                }
                                this.f6717a = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.f6718b);
    }
}
