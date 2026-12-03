package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i12 implements ky0 {

    /* JADX INFO: renamed from: c */
    public static final Object f5331c = new Object();

    /* JADX INFO: renamed from: a */
    public Object f5332a;

    /* JADX INFO: renamed from: b */
    public volatile Object f5333b;

    public /* synthetic */ i12(Object obj) {
        this.f5332a = obj;
    }

    /* JADX INFO: renamed from: a */
    public s90 m3943a() {
        if (((s90) this.f5333b) == null) {
            synchronized (this) {
                try {
                    if (((s90) this.f5333b) == null) {
                        File cacheDir = ((k00) ((w73) this.f5332a).f13766a).f6465a.getCacheDir();
                        ba0 ba0Var = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            ba0Var = new ba0(file);
                        }
                        this.f5333b = ba0Var;
                    }
                    if (((s90) this.f5333b) == null) {
                        this.f5333b = new vg3(16);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (s90) this.f5333b;
    }

    /* JADX INFO: renamed from: b */
    public void m3944b(EnumC0254cw enumC0254cw) {
        wx0.m8388l(enumC0254cw, "newState");
        if (((EnumC0254cw) this.f5333b) == enumC0254cw || ((EnumC0254cw) this.f5333b) == EnumC0254cw.f2729e) {
            return;
        }
        this.f5333b = enumC0254cw;
        if (((ArrayList) this.f5332a).isEmpty()) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f5332a;
        this.f5332a = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0327ew c0327ew = (C0327ew) obj;
            c0327ew.f3686b.execute(c0327ew.f3685a);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3945c(Set set) {
        i12 i12Var = (i12) this.f5333b;
        if (i12Var == f5331c) {
            return;
        }
        if (i12Var != null) {
            i12Var.m3945c(set);
        } else {
            synchronized (this) {
                ((HashSet) this.f5332a).addAll(set);
            }
        }
    }

    @Override // p000.ky0
    public Object get() {
        if (this.f5333b == null) {
            synchronized (this) {
                try {
                    if (this.f5333b == null) {
                        Object obj = ((ky0) this.f5332a).get();
                        f40.m2929f(obj, "Argument must not be null");
                        this.f5333b = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5333b;
    }
}
