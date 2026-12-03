package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class gy2 {

    /* JADX INFO: renamed from: a */
    public final C0942va f4742a;

    /* JADX INFO: renamed from: b */
    public final C0942va f4743b;

    /* JADX INFO: renamed from: c */
    public final C0942va f4744c;

    public gy2(C0942va c0942va, C0942va c0942va2, C0942va c0942va3) {
        this.f4742a = c0942va;
        this.f4743b = c0942va2;
        this.f4744c = c0942va3;
    }

    /* JADX INFO: renamed from: a */
    public abstract hy2 mo3572a();

    /* JADX INFO: renamed from: b */
    public final Class m3573b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0942va c0942va = this.f4744c;
        Class cls2 = (Class) c0942va.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c0942va.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m3574c(String str) throws NoSuchMethodException {
        C0942va c0942va = this.f4742a;
        Method method = (Method) c0942va.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, gy2.class.getClassLoader()).getDeclaredMethod("read", gy2.class);
        c0942va.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m3575d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0942va c0942va = this.f4743b;
        Method method = (Method) c0942va.get(name);
        if (method != null) {
            return method;
        }
        Class clsM3573b = m3573b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM3573b.getDeclaredMethod("write", cls, gy2.class);
        c0942va.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3576e(int i);

    /* JADX INFO: renamed from: f */
    public final int m3577f(int i, int i2) {
        return !mo3576e(i2) ? i : ((hy2) this).f5283e.readInt();
    }

    /* JADX INFO: renamed from: g */
    public final Parcelable m3578g(Parcelable parcelable, int i) {
        if (!mo3576e(i)) {
            return parcelable;
        }
        return ((hy2) this).f5283e.readParcelable(hy2.class.getClassLoader());
    }

    /* JADX INFO: renamed from: h */
    public final iy2 m3579h() {
        String string = ((hy2) this).f5283e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (iy2) m3574c(string).invoke(null, mo3572a());
        } catch (ClassNotFoundException e) {
            C0933v1.m7863j("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            C0933v1.m7863j("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            C0933v1.m7863j("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            C0933v1.m7863j("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo3580i(int i);

    /* JADX INFO: renamed from: j */
    public final void m3581j(int i, int i2) {
        mo3580i(i2);
        ((hy2) this).f5283e.writeInt(i);
    }

    /* JADX INFO: renamed from: k */
    public final void m3582k(iy2 iy2Var) {
        if (iy2Var == null) {
            ((hy2) this).f5283e.writeString(null);
            return;
        }
        try {
            ((hy2) this).f5283e.writeString(m3573b(iy2Var.getClass()).getName());
            hy2 hy2VarMo3572a = mo3572a();
            try {
                m3575d(iy2Var.getClass()).invoke(null, iy2Var, hy2VarMo3572a);
                Parcel parcel = hy2VarMo3572a.f5283e;
                int i = hy2VarMo3572a.f5287i;
                if (i >= 0) {
                    int i2 = hy2VarMo3572a.f5282d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                C0933v1.m7863j("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                C0933v1.m7863j("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                C0933v1.m7863j("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                C0933v1.m7863j("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            C0933v1.m7863j(iy2Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
