package com.example.antivirus;
public class NativeScanner {
    static { System.loadLibrary("native_scanner"); }
    public static native String stringFromJNI();
}
