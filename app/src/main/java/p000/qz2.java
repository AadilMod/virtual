package p000;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class qz2 extends di1 {

    /* JADX INFO: renamed from: e */
    public static qz2 f11299e;

    /* JADX INFO: renamed from: f */
    public static final vh1 f11300f = new vh1(15);

    /* JADX INFO: renamed from: d */
    public final Application f11301d;

    public qz2(Application application) {
        super(15);
        this.f11301d = application;
    }

    @Override // p000.di1, p000.rz2
    /* JADX INFO: renamed from: a */
    public final oz2 mo1891a(Class cls) {
        Application application = this.f11301d;
        if (application != null) {
            return m6878t(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // p000.di1, p000.rz2
    /* JADX INFO: renamed from: b */
    public final oz2 mo2253b(Class cls, jp1 jp1Var) {
        if (this.f11301d != null) {
            return mo1891a(cls);
        }
        Application application = (Application) jp1Var.f3a.get(f11300f);
        if (application != null) {
            return m6878t(cls, application);
        }
        if (!AbstractC0825s5.class.isAssignableFrom(cls)) {
            return v41.m7888h(cls);
        }
        pt1.m6581o("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final oz2 m6878t(Class cls, Application application) {
        if (!AbstractC0825s5.class.isAssignableFrom(cls)) {
            return v41.m7888h(cls);
        }
        try {
            oz2 oz2Var = (oz2) cls.getConstructor(Application.class).newInstance(application);
            oz2Var.getClass();
            return oz2Var;
        } catch (IllegalAccessException e) {
            pt1.m6577k("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            pt1.m6577k("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            pt1.m6577k("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            pt1.m6577k("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
