package com.aadil.virtual.ui.fragments.mods;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import p000.d02;
import p000.fr2;
import p000.hf0;
import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class AppData {
    private List<String> architecture;
    private boolean debugging;
    private String fullDetail;
    private String icon;
    private boolean isFree;
    private String name;
    private String originalLink;
    private String packageName;
    private boolean publishedByOwner;
    private String publisher;
    private int rank;
    private List<String> screenshots;
    private String shortDetail;
    private String signature;
    private String tag;
    private fr2 uploadDate;
    private String version;
    private long versionCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppData(String str, String str2, String str3, String str4, long j, String str5, String str6, List list, fr2 fr2Var, String str7, String str8, int i, String str9, boolean z, String str10, boolean z2, List list2, boolean z3, int i2, q40 q40Var) {
        String str11 = (i2 & 1) != 0 ? "" : str;
        String str12 = (i2 & 2) != 0 ? "" : str2;
        String str13 = (i2 & 4) != 0 ? "" : str3;
        String str14 = (i2 & 8) != 0 ? "" : str4;
        long j2 = (i2 & 16) != 0 ? 0L : j;
        String str15 = (i2 & 32) != 0 ? "" : str5;
        String str16 = (i2 & 64) != 0 ? "" : str6;
        int i3 = i2 & 128;
        List list3 = hf0.f4949a;
        this(str11, str12, str13, str14, j2, str15, str16, i3 != 0 ? list3 : list, (i2 & 256) != 0 ? new fr2(0, 0L) : fr2Var, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & 2048) != 0 ? 0 : i, (i2 & 4096) != 0 ? "" : str9, (i2 & 8192) != 0 ? false : z, (i2 & 16384) == 0 ? str10 : "", (32768 & i2) != 0 ? false : z2, (i2 & 65536) == 0 ? list2 : list3, (i2 & 131072) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppData copy$default(AppData appData, String str, String str2, String str3, String str4, long j, String str5, String str6, List list, fr2 fr2Var, String str7, String str8, int i, String str9, boolean z, String str10, boolean z2, List list2, boolean z3, int i2, Object obj) {
        boolean z4;
        List list3;
        String str11 = (i2 & 1) != 0 ? appData.tag : str;
        String str12 = (i2 & 2) != 0 ? appData.name : str2;
        String str13 = (i2 & 4) != 0 ? appData.icon : str3;
        String str14 = (i2 & 8) != 0 ? appData.version : str4;
        long j2 = (i2 & 16) != 0 ? appData.versionCode : j;
        String str15 = (i2 & 32) != 0 ? appData.packageName : str5;
        String str16 = (i2 & 64) != 0 ? appData.signature : str6;
        List list4 = (i2 & 128) != 0 ? appData.architecture : list;
        fr2 fr2Var2 = (i2 & 256) != 0 ? appData.uploadDate : fr2Var;
        String str17 = (i2 & 512) != 0 ? appData.shortDetail : str7;
        String str18 = (i2 & 1024) != 0 ? appData.fullDetail : str8;
        int i3 = (i2 & 2048) != 0 ? appData.rank : i;
        String str19 = (i2 & 4096) != 0 ? appData.publisher : str9;
        String str20 = str11;
        boolean z5 = (i2 & 8192) != 0 ? appData.publishedByOwner : z;
        String str21 = (i2 & 16384) != 0 ? appData.originalLink : str10;
        boolean z6 = (i2 & 32768) != 0 ? appData.isFree : z2;
        List list5 = (i2 & 65536) != 0 ? appData.screenshots : list2;
        if ((i2 & 131072) != 0) {
            list3 = list5;
            z4 = appData.debugging;
        } else {
            z4 = z3;
            list3 = list5;
        }
        return appData.copy(str20, str12, str13, str14, j2, str15, str16, list4, fr2Var2, str17, str18, i3, str19, z5, str21, z6, list3, z4);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component10() {
        return this.shortDetail;
    }

    public final String component11() {
        return this.fullDetail;
    }

    public final int component12() {
        return this.rank;
    }

    public final String component13() {
        return this.publisher;
    }

    public final boolean component14() {
        return this.publishedByOwner;
    }

    public final String component15() {
        return this.originalLink;
    }

    public final boolean component16() {
        return this.isFree;
    }

    public final List<String> component17() {
        return this.screenshots;
    }

    public final boolean component18() {
        return this.debugging;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.icon;
    }

    public final String component4() {
        return this.version;
    }

    public final long component5() {
        return this.versionCode;
    }

    public final String component6() {
        return this.packageName;
    }

    public final String component7() {
        return this.signature;
    }

    public final List<String> component8() {
        return this.architecture;
    }

    public final fr2 component9() {
        return this.uploadDate;
    }

    public final AppData copy(String str, String str2, String str3, String str4, long j, String str5, String str6, List<String> list, fr2 fr2Var, String str7, String str8, int i, String str9, boolean z, String str10, boolean z2, List<String> list2, boolean z3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        fr2Var.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        list2.getClass();
        return new AppData(str, str2, str3, str4, j, str5, str6, list, fr2Var, str7, str8, i, str9, z, str10, z2, list2, z3);
    }

    public final long dateMillis() {
        return this.uploadDate.m3138c().getTime();
    }

    public final String dateText() {
        if (this.uploadDate.f4184a == 0) {
            return "";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(this.uploadDate.m3138c());
        str.getClass();
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppData)) {
            return false;
        }
        AppData appData = (AppData) obj;
        return mb1.m5298b(this.tag, appData.tag) && mb1.m5298b(this.name, appData.name) && mb1.m5298b(this.icon, appData.icon) && mb1.m5298b(this.version, appData.version) && this.versionCode == appData.versionCode && mb1.m5298b(this.packageName, appData.packageName) && mb1.m5298b(this.signature, appData.signature) && mb1.m5298b(this.architecture, appData.architecture) && mb1.m5298b(this.uploadDate, appData.uploadDate) && mb1.m5298b(this.shortDetail, appData.shortDetail) && mb1.m5298b(this.fullDetail, appData.fullDetail) && this.rank == appData.rank && mb1.m5298b(this.publisher, appData.publisher) && this.publishedByOwner == appData.publishedByOwner && mb1.m5298b(this.originalLink, appData.originalLink) && this.isFree == appData.isFree && mb1.m5298b(this.screenshots, appData.screenshots) && this.debugging == appData.debugging;
    }

    public final List<String> getArchitecture() {
        return this.architecture;
    }

    public final boolean getDebugging() {
        return this.debugging;
    }

    public final String getFullDetail() {
        return this.fullDetail;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginalLink() {
        return this.originalLink;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getPublishedByOwner() {
        return this.publishedByOwner;
    }

    public final String getPublisher() {
        return this.publisher;
    }

    public final int getRank() {
        return this.rank;
    }

    public final List<String> getScreenshots() {
        return this.screenshots;
    }

    public final String getShortDetail() {
        return this.shortDetail;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getTag() {
        return this.tag;
    }

    public final fr2 getUploadDate() {
        return this.uploadDate;
    }

    public final String getVersion() {
        return this.version;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        return Boolean.hashCode(this.debugging) + ((this.screenshots.hashCode() + ((Boolean.hashCode(this.isFree) + li2.m5063d((Boolean.hashCode(this.publishedByOwner) + li2.m5063d((Integer.hashCode(this.rank) + li2.m5063d(li2.m5063d((this.uploadDate.hashCode() + ((this.architecture.hashCode() + li2.m5063d(li2.m5063d((Long.hashCode(this.versionCode) + li2.m5063d(li2.m5063d(li2.m5063d(this.tag.hashCode() * 31, 31, this.name), 31, this.icon), 31, this.version)) * 31, 31, this.packageName), 31, this.signature)) * 31)) * 31, 31, this.shortDetail), 31, this.fullDetail)) * 31, 31, this.publisher)) * 31, 31, this.originalLink)) * 31)) * 31);
    }

    @d02("isFree")
    public final boolean isFree() {
        return this.isFree;
    }

    public final void setArchitecture(List<String> list) {
        list.getClass();
        this.architecture = list;
    }

    public final void setDebugging(boolean z) {
        this.debugging = z;
    }

    @d02("isFree")
    public final void setFree(boolean z) {
        this.isFree = z;
    }

    public final void setFullDetail(String str) {
        str.getClass();
        this.fullDetail = str;
    }

    public final void setIcon(String str) {
        str.getClass();
        this.icon = str;
    }

    public final void setName(String str) {
        str.getClass();
        this.name = str;
    }

    public final void setOriginalLink(String str) {
        str.getClass();
        this.originalLink = str;
    }

    public final void setPackageName(String str) {
        str.getClass();
        this.packageName = str;
    }

    public final void setPublishedByOwner(boolean z) {
        this.publishedByOwner = z;
    }

    public final void setPublisher(String str) {
        str.getClass();
        this.publisher = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setScreenshots(List<String> list) {
        list.getClass();
        this.screenshots = list;
    }

    public final void setShortDetail(String str) {
        str.getClass();
        this.shortDetail = str;
    }

    public final void setSignature(String str) {
        str.getClass();
        this.signature = str;
    }

    public final void setTag(String str) {
        str.getClass();
        this.tag = str;
    }

    public final void setUploadDate(fr2 fr2Var) {
        fr2Var.getClass();
        this.uploadDate = fr2Var;
    }

    public final void setVersion(String str) {
        str.getClass();
        this.version = str;
    }

    public final void setVersionCode(long j) {
        this.versionCode = j;
    }

    public String toString() {
        String str = this.tag;
        String str2 = this.name;
        String str3 = this.icon;
        String str4 = this.version;
        long j = this.versionCode;
        String str5 = this.packageName;
        String str6 = this.signature;
        List<String> list = this.architecture;
        fr2 fr2Var = this.uploadDate;
        String str7 = this.shortDetail;
        String str8 = this.fullDetail;
        int i = this.rank;
        String str9 = this.publisher;
        boolean z = this.publishedByOwner;
        String str10 = this.originalLink;
        boolean z2 = this.isFree;
        List<String> list2 = this.screenshots;
        boolean z3 = this.debugging;
        StringBuilder sbM5074o = li2.m5074o("AppData(tag=", str, ", name=", str2, ", icon=");
        sbM5074o.append(str3);
        sbM5074o.append(", version=");
        sbM5074o.append(str4);
        sbM5074o.append(", versionCode=");
        sbM5074o.append(j);
        sbM5074o.append(", packageName=");
        sbM5074o.append(str5);
        sbM5074o.append(", signature=");
        sbM5074o.append(str6);
        sbM5074o.append(", architecture=");
        sbM5074o.append(list);
        sbM5074o.append(", uploadDate=");
        sbM5074o.append(fr2Var);
        sbM5074o.append(", shortDetail=");
        sbM5074o.append(str7);
        sbM5074o.append(", fullDetail=");
        sbM5074o.append(str8);
        sbM5074o.append(", rank=");
        sbM5074o.append(i);
        sbM5074o.append(", publisher=");
        sbM5074o.append(str9);
        sbM5074o.append(", publishedByOwner=");
        sbM5074o.append(z);
        sbM5074o.append(", originalLink=");
        sbM5074o.append(str10);
        sbM5074o.append(", isFree=");
        sbM5074o.append(z2);
        sbM5074o.append(", screenshots=");
        sbM5074o.append(list2);
        sbM5074o.append(", debugging=");
        sbM5074o.append(z3);
        sbM5074o.append(")");
        return sbM5074o.toString();
    }

    public AppData(String str, String str2, String str3, String str4, long j, String str5, String str6, List<String> list, fr2 fr2Var, String str7, String str8, int i, String str9, boolean z, String str10, boolean z2, List<String> list2, boolean z3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        fr2Var.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        list2.getClass();
        this.tag = str;
        this.name = str2;
        this.icon = str3;
        this.version = str4;
        this.versionCode = j;
        this.packageName = str5;
        this.signature = str6;
        this.architecture = list;
        this.uploadDate = fr2Var;
        this.shortDetail = str7;
        this.fullDetail = str8;
        this.rank = i;
        this.publisher = str9;
        this.publishedByOwner = z;
        this.originalLink = str10;
        this.isFree = z2;
        this.screenshots = list2;
        this.debugging = z3;
    }

    public AppData() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, 0, null, false, null, false, null, false, 262143, null);
    }
}
