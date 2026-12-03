package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: m0 */
/* JADX INFO: loaded from: classes.dex */
public class C0589m0 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7567a = 0;

    /* JADX INFO: renamed from: b */
    public int f7568b;

    /* JADX INFO: renamed from: c */
    public final Object f7569c;

    public C0589m0(zc0 zc0Var) {
        this.f7569c = zc0Var.f15380a.iterator();
        this.f7568b = zc0Var.f15381b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f7567a;
        Object obj = this.f7569c;
        switch (i) {
            case 0:
                return this.f7568b < ((AbstractC0708p0) obj).mo3669d();
            case 1:
                return this.f7568b < ((Object[]) obj).length;
            default:
                Iterator it = (Iterator) obj;
                while (this.f7568b > 0 && it.hasNext()) {
                    it.next();
                    this.f7568b--;
                }
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f7567a;
        Object obj = this.f7569c;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    p41.m6411k();
                    return null;
                }
                int i2 = this.f7568b;
                this.f7568b = i2 + 1;
                return ((AbstractC0708p0) obj).get(i2);
            case 1:
                try {
                    int i3 = this.f7568b;
                    this.f7568b = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f7568b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                Iterator it = (Iterator) obj;
                while (this.f7568b > 0 && it.hasNext()) {
                    it.next();
                    this.f7568b--;
                }
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7567a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0589m0(AbstractC0708p0 abstractC0708p0) {
        this.f7569c = abstractC0708p0;
    }

    public C0589m0(Object[] objArr) {
        objArr.getClass();
        this.f7569c = objArr;
    }
}
