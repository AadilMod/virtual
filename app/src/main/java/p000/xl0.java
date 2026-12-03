package p000;

import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class xl0 extends gl0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m8610b(Object obj, AbstractC0704ox abstractC0704ox) {
        wl0 wl0Var;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (abstractC0704ox instanceof wl0) {
            wl0Var = (wl0) abstractC0704ox;
            int i = wl0Var.f13959e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wl0Var.f13959e = i - Integer.MIN_VALUE;
            } else {
                wl0Var = new wl0(this, abstractC0704ox);
            }
        } else {
            wl0Var = new wl0(this, abstractC0704ox);
        }
        Object obj2 = wl0Var.f13957c;
        int i2 = wl0Var.f13959e;
        fu2 fu2Var = fu2.f4218a;
        if (i2 == 0) {
            iw2.m4236H(obj2);
            if (this.f4569b.get()) {
                C0933v1.m7860g("This scope has already been closed.");
                return null;
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f4568a);
            try {
                em1 em1Var = new em1(fileOutputStream3);
                wl0Var.f13955a = fileOutputStream3;
                wl0Var.f13956b = fileOutputStream3;
                wl0Var.f13959e = 1;
                ae0.m159k(obj, em1Var);
                EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
                if (fu2Var == enumC0475iy) {
                    return enumC0475iy;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fileOutputStream2 = wl0Var.f13956b;
            fileOutputStream = wl0Var.f13955a;
            try {
                iw2.m4236H(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    ho3.m3799c(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        ho3.m3799c(fileOutputStream, null);
        return fu2Var;
    }
}
