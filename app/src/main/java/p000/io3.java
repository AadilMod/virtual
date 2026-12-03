package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class io3 implements Iterator {

    /* JADX INFO: renamed from: a */
    public String f5690a;

    /* JADX INFO: renamed from: c */
    public final CharSequence f5692c;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5695f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f5696m;

    /* JADX INFO: renamed from: b */
    public int f5691b = 2;

    /* JADX INFO: renamed from: d */
    public int f5693d = 0;

    /* JADX INFO: renamed from: e */
    public int f5694e = Integer.MAX_VALUE;

    public io3(CharSequence charSequence, Object obj, int i) {
        this.f5695f = i;
        this.f5696m = obj;
        this.f5692c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int iEnd;
        int i = this.f5691b;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int i2 = i - 1;
        String string = null;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        this.f5691b = 4;
        int i3 = this.f5693d;
        while (true) {
            int iStart = this.f5693d;
            if (iStart != -1) {
                int i4 = this.f5695f;
                CharSequence charSequence = this.f5692c;
                Object obj = this.f5696m;
                switch (i4) {
                    case 0:
                        vi3 vi3Var = (vi3) obj;
                        int length = charSequence.length();
                        ye3.m8831L(iStart, length);
                        while (true) {
                            if (iStart < length) {
                                if (charSequence.charAt(iStart) != vi3Var.f13396a) {
                                    iStart++;
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        Matcher matcher = (Matcher) ((s82) obj).f11874a;
                        iStart = !matcher.find(iStart) ? -1 : matcher.start();
                        break;
                }
                if (iStart == -1) {
                    iStart = charSequence.length();
                    this.f5693d = -1;
                    iEnd = -1;
                } else {
                    switch (i4) {
                        case 0:
                            iEnd = iStart + 1;
                            break;
                        default:
                            iEnd = ((Matcher) ((s82) obj).f11874a).end();
                            break;
                    }
                    this.f5693d = iEnd;
                }
                if (iEnd == i3) {
                    int i5 = iEnd + 1;
                    this.f5693d = i5;
                    if (i5 > charSequence.length()) {
                        this.f5693d = -1;
                    }
                } else {
                    if (i3 < iStart) {
                        charSequence.charAt(i3);
                    }
                    if (i3 < iStart) {
                        charSequence.charAt(iStart - 1);
                    }
                    int i6 = this.f5694e;
                    if (i6 == 1) {
                        iStart = charSequence.length();
                        this.f5693d = -1;
                        if (iStart > i3) {
                            charSequence.charAt(iStart - 1);
                        }
                    } else {
                        this.f5694e = i6 - 1;
                    }
                    string = charSequence.subSequence(i3, iStart).toString();
                }
            } else {
                this.f5691b = 3;
            }
        }
        this.f5690a = string;
        if (this.f5691b == 3) {
            return false;
        }
        this.f5691b = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        this.f5691b = 2;
        String str = this.f5690a;
        this.f5690a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
