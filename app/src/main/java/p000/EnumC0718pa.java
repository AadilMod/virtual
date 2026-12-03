package p000;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: pa */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0718pa implements Callable, ku0 {

    /* JADX INFO: renamed from: a */
    public static final EnumC0718pa f10231a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumC0718pa[] f10232b;

    static {
        EnumC0718pa enumC0718pa = new EnumC0718pa("INSTANCE", 0);
        f10231a = enumC0718pa;
        f10232b = new EnumC0718pa[]{enumC0718pa};
    }

    public static EnumC0718pa valueOf(String str) {
        return (EnumC0718pa) Enum.valueOf(EnumC0718pa.class, str);
    }

    public static EnumC0718pa[] values() {
        return (EnumC0718pa[]) f10232b.clone();
    }

    @Override // p000.ku0
    public final Object apply(Object obj) {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new ArrayList();
    }
}
