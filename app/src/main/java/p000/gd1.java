package p000;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gd1 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public String f4447a;

    /* JADX INFO: renamed from: b */
    public boolean f4448b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0417hb f4449c;

    public gd1(C0417hb c0417hb) {
        this.f4449c = c0417hb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f4447a == null && !this.f4448b) {
            String line = ((BufferedReader) this.f4449c.f4898b).readLine();
            this.f4447a = line;
            if (line == null) {
                this.f4448b = true;
            }
        }
        return this.f4447a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        String str = this.f4447a;
        this.f4447a = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
