package p000;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class gl0 implements InterfaceC0810rr {

    /* JADX INFO: renamed from: a */
    public final File f4568a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f4569b = new AtomicBoolean(false);

    public gl0(File file) {
        this.f4568a = file;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [gl0] */
    /* JADX WARN: Type inference failed for: r8v0, types: [gl0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [gl0] */
    /* JADX INFO: renamed from: a */
    public static Object m3417a(gl0 gl0Var, AbstractC0704ox abstractC0704ox) {
        fl0 fl0Var;
        FileInputStream fileInputStream;
        Throwable th;
        Closeable closeable;
        mp1 mp1VarM157g;
        FileInputStream fileInputStream2;
        Throwable th2;
        if (abstractC0704ox instanceof fl0) {
            fl0Var = (fl0) abstractC0704ox;
            int i = fl0Var.f4025e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl0Var.f4025e = i - Integer.MIN_VALUE;
            } else {
                fl0Var = new fl0(gl0Var, abstractC0704ox);
            }
        } else {
            fl0Var = new fl0(gl0Var, abstractC0704ox);
        }
        Object obj = fl0Var.f4023c;
        ?? r1 = fl0Var.f4025e;
        boolean z = true;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (r1 != 0) {
                if (r1 == 1) {
                    fileInputStream2 = fl0Var.f4022b;
                    r1 = (gl0) fl0Var.f4021a;
                    try {
                        iw2.m4236H(obj);
                        ho3.m3799c(fileInputStream2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            ho3.m3799c(fileInputStream2, th2);
                            throw th4;
                        }
                    }
                }
                if (r1 != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) fl0Var.f4021a;
                try {
                    iw2.m4236H(obj);
                    ho3.m3799c(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        ho3.m3799c(closeable, th);
                        throw th6;
                    }
                }
            }
            iw2.m4236H(obj);
            if (gl0Var.f4569b.get()) {
                C0933v1.m7860g("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream3 = new FileInputStream(gl0Var.f4568a);
                try {
                    fl0Var.f4021a = gl0Var;
                    fl0Var.f4022b = fileInputStream3;
                    fl0Var.f4025e = 1;
                    mp1 mp1VarM157g2 = ae0.m157g(fileInputStream3);
                    if (mp1VarM157g2 != enumC0475iy) {
                        fileInputStream2 = fileInputStream3;
                        obj = mp1VarM157g2;
                        ho3.m3799c(fileInputStream2, null);
                        return obj;
                    }
                    return enumC0475iy;
                } catch (Throwable th7) {
                    r1 = gl0Var;
                    fileInputStream2 = fileInputStream3;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (gl0Var.f4568a.exists()) {
                    return new mp1(z);
                }
                fileInputStream = new FileInputStream(gl0Var.f4568a);
                try {
                    fl0Var.f4021a = fileInputStream;
                    fl0Var.f4022b = null;
                    fl0Var.f4025e = 2;
                    mp1VarM157g = ae0.m157g(fileInputStream);
                    if (mp1VarM157g != enumC0475iy) {
                        obj = mp1VarM157g;
                        closeable = fileInputStream;
                        ho3.m3799c(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream;
                    throw th;
                }
            }
        } catch (FileNotFoundException unused2) {
            gl0Var = r1;
            if (gl0Var.f4568a.exists()) {
                return new mp1(z);
            }
            fileInputStream = new FileInputStream(gl0Var.f4568a);
            fl0Var.f4021a = fileInputStream;
            fl0Var.f4022b = null;
            fl0Var.f4025e = 2;
            mp1VarM157g = ae0.m157g(fileInputStream);
            if (mp1VarM157g != enumC0475iy) {
                obj = mp1VarM157g;
                closeable = fileInputStream;
                ho3.m3799c(closeable, null);
                return obj;
            }
            return enumC0475iy;
        }
    }

    @Override // p000.InterfaceC0810rr
    public final void close() {
        this.f4569b.set(true);
    }
}
