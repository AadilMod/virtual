package p000;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: sm */
/* JADX INFO: loaded from: classes.dex */
public final class C0842sm {

    /* JADX INFO: renamed from: a */
    public final int f12052a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12053b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CarouselLayoutManager f12054c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0842sm(CarouselLayoutManager carouselLayoutManager, int i) {
        this(1);
        this.f12053b = i;
        switch (i) {
            case 1:
                this.f12054c = carouselLayoutManager;
                this(0);
                break;
            default:
                this.f12054c = carouselLayoutManager;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m7315a() {
        switch (this.f12053b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f12054c;
                if (carouselLayoutManager.m1595F0()) {
                    return carouselLayoutManager.f1167n;
                }
                return 0;
        }
    }

    public C0842sm(int i) {
        this.f12052a = i;
    }
}
