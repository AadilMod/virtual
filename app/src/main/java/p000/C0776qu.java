package p000;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: qu */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0776qu implements d12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11169b;

    public /* synthetic */ C0776qu(Object obj, int i) {
        this.f11168a = i;
        this.f11169b = obj;
    }

    @Override // p000.d12
    public final Object get() {
        int i = this.f11168a;
        Object obj = this.f11169b;
        switch (i) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new h81("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " was not found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new h81(hl0.m3742g("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new h81(hl0.m3742g("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new h81(li2.m5067h("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new h81(li2.m5067h("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new l31((hm0) obj);
        }
    }
}
