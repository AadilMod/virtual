package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class iq0 extends AbstractC0680oh {

    /* JADX INFO: renamed from: a */
    public Iterator f5727a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f5728b;

    /* JADX INFO: renamed from: c */
    public boolean f5729c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5730d;

    /* JADX INFO: renamed from: e */
    public final xq0 f5731e;

    public iq0(xq0 xq0Var, Iterator it, int i) {
        this.f5730d = i;
        this.f5727a = it;
        this.f5731e = xq0Var;
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f5728b = true;
    }

    @Override // p000.dh2
    public final void clear() {
        this.f5727a = null;
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j) && f40.m2921b(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                switch (this.f5730d) {
                    case 0:
                        Iterator it = this.f5727a;
                        InterfaceC0739pv interfaceC0739pv = (InterfaceC0739pv) this.f5731e;
                        while (!this.f5728b) {
                            try {
                                Object next = it.next();
                                if (this.f5728b) {
                                    break;
                                } else if (next == null) {
                                    interfaceC0739pv.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    break;
                                } else {
                                    interfaceC0739pv.mo604f(next);
                                    if (this.f5728b) {
                                        break;
                                    } else {
                                        try {
                                            if (!it.hasNext()) {
                                                if (!this.f5728b) {
                                                    interfaceC0739pv.mo1794a();
                                                }
                                                break;
                                            }
                                        } catch (Throwable th) {
                                            lt2.m5156N(th);
                                            interfaceC0739pv.onError(th);
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                lt2.m5156N(th2);
                                interfaceC0739pv.onError(th2);
                            }
                        }
                        break;
                    default:
                        Iterator it2 = this.f5727a;
                        xq0 xq0Var = this.f5731e;
                        while (!this.f5728b) {
                            try {
                                Object next2 = it2.next();
                                if (this.f5728b) {
                                    break;
                                } else if (next2 == null) {
                                    xq0Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    break;
                                } else {
                                    xq0Var.mo603e(next2);
                                    if (this.f5728b) {
                                        break;
                                    } else {
                                        try {
                                            if (!it2.hasNext()) {
                                                if (!this.f5728b) {
                                                    xq0Var.mo1794a();
                                                }
                                                break;
                                            }
                                        } catch (Throwable th3) {
                                            lt2.m5156N(th3);
                                            xq0Var.onError(th3);
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                lt2.m5156N(th4);
                                xq0Var.onError(th4);
                                return;
                            }
                        }
                        break;
                }
            }
            switch (this.f5730d) {
                case 0:
                    Iterator it3 = this.f5727a;
                    InterfaceC0739pv interfaceC0739pv2 = (InterfaceC0739pv) this.f5731e;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 == j) {
                                j = get();
                                if (j2 == j) {
                                }
                            } else if (this.f5728b) {
                                break;
                            } else {
                                try {
                                    Object next3 = it3.next();
                                    if (this.f5728b) {
                                        break;
                                    } else if (next3 == null) {
                                        interfaceC0739pv2.onError(new NullPointerException("Iterator.next() returned a null value"));
                                        break;
                                    } else {
                                        boolean zMo604f = interfaceC0739pv2.mo604f(next3);
                                        if (this.f5728b) {
                                            break;
                                        } else {
                                            try {
                                                if (!it3.hasNext()) {
                                                    if (!this.f5728b) {
                                                        interfaceC0739pv2.mo1794a();
                                                    }
                                                    break;
                                                } else if (zMo604f) {
                                                    j2++;
                                                }
                                            } catch (Throwable th5) {
                                                lt2.m5156N(th5);
                                                interfaceC0739pv2.onError(th5);
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    lt2.m5156N(th6);
                                    interfaceC0739pv2.onError(th6);
                                    return;
                                }
                            }
                        }
                        j = addAndGet(-j2);
                    } while (j != 0);
                    break;
                default:
                    Iterator it4 = this.f5727a;
                    xq0 xq0Var2 = this.f5731e;
                    do {
                        long j3 = 0;
                        while (true) {
                            if (j3 != j) {
                                if (!this.f5728b) {
                                    try {
                                        Object next4 = it4.next();
                                        if (!this.f5728b) {
                                            if (next4 == null) {
                                                xq0Var2.onError(new NullPointerException("Iterator.next() returned a null value"));
                                            } else {
                                                xq0Var2.mo603e(next4);
                                                if (!this.f5728b) {
                                                    try {
                                                        if (it4.hasNext()) {
                                                            j3++;
                                                        } else if (!this.f5728b) {
                                                            xq0Var2.mo1794a();
                                                        }
                                                    } catch (Throwable th7) {
                                                        lt2.m5156N(th7);
                                                        xq0Var2.onError(th7);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        lt2.m5156N(th8);
                                        xq0Var2.onError(th8);
                                        return;
                                    }
                                }
                                break;
                            } else {
                                j = get();
                                if (j3 == j) {
                                }
                            }
                        }
                        j = addAndGet(-j3);
                    } while (j != 0);
                    break;
            }
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        Iterator it = this.f5727a;
        return it == null || !it.hasNext();
    }

    @Override // p000.dh2
    public final Object poll() {
        Iterator it = this.f5727a;
        if (it == null) {
            return null;
        }
        if (!this.f5729c) {
            this.f5729c = true;
        } else if (!it.hasNext()) {
            return null;
        }
        Object next = this.f5727a.next();
        xk1.m8604v(next, "Iterator.next() returned a null value");
        return next;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        return 1;
    }
}
