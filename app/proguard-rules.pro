# Shizuku binds LSPrivilegeUserService by component name and talks over the
# generated AIDL stubs; R8 must keep both sides in release builds.
-keep class io.github.guobao2333.minamo.shizuku.LSPrivilegeUserService { *; }
-keep interface io.github.guobao2333.minamo.shizuku.ILSPrivilegeUserService { *; }
-keep interface io.github.guobao2333.minamo.shizuku.ILSPrivilegeCallback { *; }
-keep class io.github.guobao2333.minamo.shizuku.ILSPrivilegeUserService$Stub { *; }
-keep class io.github.guobao2333.minamo.shizuku.ILSPrivilegeCallback$Stub { *; }
