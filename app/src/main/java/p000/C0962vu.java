package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: vu */
/* JADX INFO: loaded from: classes.dex */
public final class C0962vu implements ra0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13540a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f13541b;

    /* JADX INFO: renamed from: c */
    public Object f13542c;

    public /* synthetic */ C0962vu(int i) {
        this.f13540a = i;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8040a(ra0 ra0Var) {
        switch (this.f13540a) {
            case 0:
                if (!this.f13541b) {
                    synchronized (this) {
                        try {
                            if (!this.f13541b) {
                                C0250cs c0250cs = (C0250cs) this.f13542c;
                                if (c0250cs == null) {
                                    c0250cs = new C0250cs(3);
                                    int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                                    c0250cs.f2549b = iNumberOfLeadingZeros - 1;
                                    c0250cs.f2551d = (int) (0.75f * iNumberOfLeadingZeros);
                                    c0250cs.f2552e = new Object[iNumberOfLeadingZeros];
                                    this.f13542c = c0250cs;
                                }
                                c0250cs.m1830a(ra0Var);
                                return true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ra0Var.mo724c();
                return false;
            default:
                if (!this.f13541b) {
                    synchronized (this) {
                        try {
                            if (!this.f13541b) {
                                LinkedList linkedList = (LinkedList) this.f13542c;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f13542c = linkedList;
                                }
                                linkedList.add(ra0Var);
                                return true;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                ra0Var.mo724c();
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8041b(ra0 ra0Var) {
        switch (this.f13540a) {
            case 0:
                xk1.m8604v(ra0Var, "disposables is null");
                if (!this.f13541b) {
                    synchronized (this) {
                        try {
                            if (!this.f13541b) {
                                C0250cs c0250cs = (C0250cs) this.f13542c;
                                if (c0250cs != null) {
                                    Object[] objArr = (Object[]) c0250cs.f2552e;
                                    int i = c0250cs.f2549b;
                                    int iHashCode = ra0Var.hashCode() * (-1640531527);
                                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                                    Object obj = objArr[i2];
                                    if (obj != null) {
                                        if (obj.equals(ra0Var)) {
                                            c0250cs.m1826U(i2, i, objArr);
                                        } else {
                                            while (true) {
                                                i2 = (i2 + 1) & i;
                                                Object obj2 = objArr[i2];
                                                if (obj2 != null) {
                                                    if (obj2.equals(ra0Var)) {
                                                        c0250cs.m1826U(i2, i, objArr);
                                                    }
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return false;
            default:
                if (!this.f13541b) {
                    synchronized (this) {
                        try {
                            if (!this.f13541b) {
                                LinkedList linkedList = (LinkedList) this.f13542c;
                                if (linkedList != null && linkedList.remove(ra0Var)) {
                                    return true;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return false;
        }
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        ArrayList arrayList = null;
        switch (this.f13540a) {
            case 0:
                if (this.f13541b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f13541b) {
                            this.f13541b = true;
                            C0250cs c0250cs = (C0250cs) this.f13542c;
                            this.f13542c = null;
                            if (c0250cs != null) {
                                for (Object obj : (Object[]) c0250cs.f2552e) {
                                    if (obj instanceof ra0) {
                                        try {
                                            ((ra0) obj).mo724c();
                                        } catch (Throwable th) {
                                            lt2.m5156N(th);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(th);
                                        }
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new C1036xu(arrayList);
                                    }
                                    throw kh0.m4782c((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                if (this.f13541b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f13541b) {
                            this.f13541b = true;
                            LinkedList linkedList = (LinkedList) this.f13542c;
                            this.f13542c = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((ra0) it.next()).mo724c();
                                    } catch (Throwable th3) {
                                        lt2.m5156N(th3);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(th3);
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new C1036xu(arrayList);
                                    }
                                    throw kh0.m4782c((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8042d(ra0 ra0Var) {
        switch (this.f13540a) {
            case 0:
                if (!m8041b(ra0Var)) {
                    return false;
                }
                ra0Var.mo724c();
                return true;
            default:
                if (!m8041b(ra0Var)) {
                    return false;
                }
                ((yc2) ra0Var).mo724c();
                return true;
        }
    }
}
