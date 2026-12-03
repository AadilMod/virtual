package p000;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class nl0 implements InterfaceC0810rr {

    /* JADX INFO: renamed from: a */
    public final File f8521a;

    /* JADX INFO: renamed from: b */
    public final kh2 f8522b;

    /* JADX INFO: renamed from: c */
    public final jl0 f8523c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f8524d;

    /* JADX INFO: renamed from: e */
    public final sp1 f8525e;

    public nl0(File file, kh2 kh2Var, jl0 jl0Var) {
        kh2Var.getClass();
        this.f8521a = file;
        this.f8522b = kh2Var;
        this.f8523c = jl0Var;
        this.f8524d = new AtomicBoolean(false);
        this.f8525e = new sp1();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:53:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [d30] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: a */
    public final Object m5644a(d30 d30Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        ll0 ll0Var;
        Throwable th;
        gl0 gl0Var;
        nl0 nl0Var;
        boolean z;
        ?? r8;
        if (abstractC0704ox instanceof ll0) {
            ll0Var = (ll0) abstractC0704ox;
            int i = ll0Var.f7333f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ll0Var.f7333f = i - Integer.MIN_VALUE;
            } else {
                ll0Var = new ll0(this, abstractC0704ox);
            }
        } else {
            ll0Var = new ll0(this, abstractC0704ox);
        }
        ?? r9 = ll0Var.f7331d;
        int i2 = ll0Var.f7333f;
        try {
            if (i2 == 0) {
                iw2.m4236H(r9);
                if (this.f8524d.get()) {
                    C0933v1.m7860g("StorageConnection has already been disposed.");
                    return null;
                }
                boolean zM7341e = this.f8525e.m7341e();
                gl0 gl0Var2 = new gl0(this.f8521a);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zM7341e);
                    ll0Var.f7328a = this;
                    ll0Var.f7329b = gl0Var2;
                    ll0Var.f7330c = zM7341e;
                    ll0Var.f7333f = 1;
                    Object objMo2179a = d30Var.mo2179a(gl0Var2, boolValueOf, ll0Var);
                    EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
                    if (objMo2179a == enumC0475iy) {
                        return enumC0475iy;
                    }
                    nl0Var = this;
                    z = zM7341e ? 1 : 0;
                    r8 = objMo2179a;
                    gl0Var = gl0Var2;
                    gl0Var.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z) {
                        nl0Var.f8525e.m7343g(null);
                    }
                    return r8;
                } catch (Throwable th2) {
                    th = th2;
                    gl0Var = gl0Var2;
                    r9 = zM7341e;
                    gl0Var.close();
                    throw th;
                }
            }
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ll0Var.f7330c;
            gl0Var = ll0Var.f7329b;
            nl0Var = ll0Var.f7328a;
            try {
                iw2.m4236H(r9);
                r8 = r9;
                try {
                    gl0Var.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (th != null) {
                    if (z) {
                        nl0Var.f8525e.m7343g(null);
                    }
                    return r8;
                }
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    r9 = z;
                    this = nl0Var;
                }
            } catch (Throwable th5) {
                r9 = z ? 1 : 0;
                this = nl0Var;
                th = th5;
                try {
                    gl0Var.close();
                    throw th;
                } catch (Throwable th6) {
                    r43.m6894b(th, th6);
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (r9 != 0) {
            this.f8525e.m7343g(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ca A[Catch: all -> 0x0105, IOException -> 0x0107, TRY_ENTER, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0 A[Catch: all -> 0x0105, IOException -> 0x0107, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8 A[Catch: all -> 0x0105, IOException -> 0x0107, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd A[Catch: all -> 0x0105, IOException -> 0x0107, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4 A[Catch: all -> 0x0105, IOException -> 0x0107, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0112 A[Catch: all -> 0x0105, IOException -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0107, blocks: (B:43:0x00ca, B:45:0x00d0, B:47:0x00d8, B:51:0x00e4, B:52:0x0104, B:48:0x00dd, B:59:0x0112, B:66:0x011f, B:65:0x011c), top: B:76:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00e4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX INFO: renamed from: b */
    public final Object m5645b(r30 r30Var, AbstractC0704ox abstractC0704ox) {
        ml0 ml0Var;
        File file;
        qp1 qp1Var;
        ju0 ju0Var;
        xl0 xl0Var;
        Throwable th;
        xl0 xl0Var2;
        nl0 nl0Var;
        File file2;
        File file3;
        boolean zRenameTo;
        if (abstractC0704ox instanceof ml0) {
            ml0Var = (ml0) abstractC0704ox;
            int i = ml0Var.f7901m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ml0Var.f7901m = i - Integer.MIN_VALUE;
            } else {
                ml0Var = new ml0(this, abstractC0704ox);
            }
        } else {
            ml0Var = new ml0(this, abstractC0704ox);
        }
        Object obj = ml0Var.f7899e;
        ?? r2 = ml0Var.f7901m;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            try {
                try {
                    try {
                        if (r2 == 0) {
                            iw2.m4236H(obj);
                            if (this.f8524d.get()) {
                                C0933v1.m7860g("StorageConnection has already been disposed.");
                                return null;
                            }
                            File file4 = this.f8521a;
                            File parentFile = file4.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    xv2.m8665h(file4, "Unable to create parent directories of ");
                                    return null;
                                }
                            }
                            ml0Var.f7895a = this;
                            ml0Var.f7896b = r30Var;
                            sp1 sp1Var = this.f8525e;
                            ml0Var.f7897c = sp1Var;
                            ml0Var.f7901m = 1;
                            if (sp1Var.m7340d(ml0Var) != enumC0475iy) {
                                qp1Var = sp1Var;
                                ju0Var = r30Var;
                            }
                            return enumC0475iy;
                        }
                        if (r2 != 1) {
                            if (r2 != 2) {
                                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xl0Var2 = ml0Var.f7898d;
                            File file5 = (File) ml0Var.f7897c;
                            qp1Var = (qp1) ml0Var.f7896b;
                            nl0Var = ml0Var.f7895a;
                            try {
                                iw2.m4236H(obj);
                                file2 = file5;
                                try {
                                    xl0Var2.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    file3 = nl0Var.f8521a;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = AbstractC0595m6.m5238f(file2, file3);
                                    } else {
                                        zRenameTo = file2.renameTo(file3);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + file2 + " to " + nl0Var.f8521a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                ((sp1) qp1Var).m7343g(null);
                                return fu2.f4218a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    xl0Var2.close();
                                } catch (Throwable th4) {
                                    r43.m6894b(th, th4);
                                }
                                throw th;
                            }
                        }
                        qp1 qp1Var2 = (qp1) ml0Var.f7897c;
                        ju0 ju0Var2 = (ju0) ml0Var.f7896b;
                        nl0 nl0Var2 = ml0Var.f7895a;
                        iw2.m4236H(obj);
                        qp1Var = qp1Var2;
                        this = nl0Var2;
                        ju0Var = ju0Var2;
                        ml0Var.f7895a = this;
                        ml0Var.f7896b = qp1Var;
                        ml0Var.f7897c = file;
                        ml0Var.f7898d = xl0Var;
                        ml0Var.f7901m = 2;
                        if (ju0Var.invoke(xl0Var, ml0Var) != enumC0475iy) {
                            nl0Var = this;
                            file2 = file;
                            xl0Var2 = xl0Var;
                            xl0Var2.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                file3 = nl0Var.f8521a;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    zRenameTo = AbstractC0595m6.m5238f(file2, file3);
                                } else {
                                    zRenameTo = file2.renameTo(file3);
                                }
                                if (zRenameTo) {
                                    throw new IOException("Unable to rename " + file2 + " to " + nl0Var.f8521a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                            }
                            ((sp1) qp1Var).m7343g(null);
                            return fu2.f4218a;
                        }
                        return enumC0475iy;
                    } catch (Throwable th5) {
                        th = th5;
                        xl0Var2 = xl0Var;
                        xl0Var2.close();
                        throw th;
                    }
                    xl0Var = new xl0(file);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.f8521a.getAbsolutePath() + ".tmp");
            } catch (IOException e2) {
                e = e2;
                file = r30Var;
            }
        } catch (Throwable th6) {
            ((sp1) r2).m7343g(null);
            throw th6;
        }
    }

    @Override // p000.InterfaceC0810rr
    public final void close() {
        this.f8524d.set(true);
        this.f8523c.invoke();
    }
}
