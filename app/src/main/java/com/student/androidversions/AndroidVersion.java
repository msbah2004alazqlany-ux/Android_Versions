package com.student.androidversions;

public class AndroidVersion {
    public final int imageResId;
    public final String codeName;
    public final String version;

    public AndroidVersion(int imageResId, String codeName, String version) {
        this.imageResId = imageResId;
        this.codeName = codeName;
        this.version = version;
    }
}
