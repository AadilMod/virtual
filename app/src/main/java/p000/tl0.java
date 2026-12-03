package p000;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class tl0 extends AbstractC0552l0 {

    /* JADX INFO: renamed from: c */
    public final ArrayDeque f12439c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ f70 f12440d;

    public tl0(f70 f70Var) {
        this.f12440d = f70Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12439c = arrayDeque;
        File file = (File) f70Var.f3811b;
        if (file.isDirectory()) {
            arrayDeque.push(m7552c(file));
        } else if (!file.isFile()) {
            this.f7006a = 2;
        } else {
            file.getClass();
            arrayDeque.push(new rl0(file));
        }
    }

    @Override // p000.AbstractC0552l0
    /* JADX INFO: renamed from: b */
    public final void mo3303b() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.f12439c;
            ul0 ul0Var = (ul0) arrayDeque.peek();
            if (ul0Var == null) {
                file = null;
                break;
            }
            File fileMo6790a = ul0Var.mo6790a();
            if (fileMo6790a == null) {
                arrayDeque.pop();
            } else {
                if (fileMo6790a.equals(ul0Var.f12852a) || !fileMo6790a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileMo6790a;
                    break;
                }
                arrayDeque.push(m7552c(fileMo6790a));
            }
        }
        if (file == null) {
            this.f7006a = 2;
        } else {
            this.f7007b = file;
            this.f7006a = 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final pl0 m7552c(File file) {
        int iOrdinal = ((vl0) this.f12440d.f3812c).ordinal();
        if (iOrdinal == 0) {
            file.getClass();
            return new sl0(file);
        }
        if (iOrdinal == 1) {
            file.getClass();
            return new ql0(file);
        }
        p41.m6402a();
        return null;
    }
}
