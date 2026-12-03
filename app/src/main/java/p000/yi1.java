package p000;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class yi1 extends AbstractC0708p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14985a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f14986b;

    public yi1(List list) {
        list.getClass();
        this.f14986b = list;
    }

    @Override // p000.AbstractC0819s, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f14985a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // p000.AbstractC0819s
    /* JADX INFO: renamed from: d */
    public final int mo3669d() {
        int i = this.f14985a;
        Object obj = this.f14986b;
        switch (i) {
            case 0:
                return ((Matcher) ((if2) obj).f5506b).groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f14985a;
        Object obj = this.f14986b;
        switch (i2) {
            case 0:
                String strGroup = ((Matcher) ((if2) obj).f5506b).group(i);
                return strGroup == null ? "" : strGroup;
            default:
                List list = (List) obj;
                if (i >= 0 && i <= AbstractC0654ns.m5681D(this)) {
                    return list.get(AbstractC0654ns.m5681D(this) - i);
                }
                StringBuilder sbM5072m = li2.m5072m("Element index ", i, " must be in range [");
                sbM5072m.append(new t61(0, AbstractC0654ns.m5681D(this), 1));
                sbM5072m.append("].");
                throw new IndexOutOfBoundsException(sbM5072m.toString());
        }
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f14985a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p000.AbstractC0708p0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f14985a) {
            case 1:
                return new fa2(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f14985a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public ListIterator listIterator() {
        switch (this.f14985a) {
            case 1:
                return new fa2(this, 0);
            default:
                return super.listIterator();
        }
    }

    public yi1(if2 if2Var) {
        this.f14986b = if2Var;
    }

    @Override // p000.AbstractC0708p0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.f14985a) {
            case 1:
                return new fa2(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
