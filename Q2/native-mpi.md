
# Communication Devices and Native MPI


| Device | How it communicates |
| --- | --- |
| `niodev` | Uses Java NIO TCP sockets to exchange messages between ranks. |
| `hybdev` | Runs ranks as threads within each node's JVM. Local traffic uses shared memory, while traffic between nodes uses the network. |
| `native` | Uses a JNI wrapper to pass MPI operations from Java to a native MPI implementation such as MS-MPI. |


## Visual Studio build



1. Install the Visual Studio C++ desktop workload, a JDK, the MS-MPI SDK, and the MS-MPI runtime. Use matching architectures for the DLL, JDK, and MPI libraries.

2. Create an **Empty Project** in Visual Studio. In the project properties, set **Configuration Type** to **Dynamic Library (.dll)** and **Target Name** to `nativempjdev`.
3. Under **C/C++ → General → Additional Include Directories**, add the JDK's `include` and `include\win32` folders and the MS-MPI SDK's `Include` folder. These provide `jni.h`, `jni_md.h`, and `mpi.h`.

4. Under **Linker → General → Additional Library Directories**, add the SDK library directory for your build architecture, such as `Lib\x64`. Under **Linker → Input → Additional Dependencies**, add `msmpi.lib`.

5. Add the JNI C sources and headers from `C:\mpj\src\mpjdev\natmpjdev\lib` to the project. These C sources implement the native methods used by MPJ Express's Java classes.


6. Build the project and copy the resulting `nativempjdev.dll` to `C:\mpj\lib` on each participating Windows host. The native launch script uses `mpiexec` and sets Java's library search path to this folder.

T
he installed Windows guide is at `C:\mpj\doc\windowsguide.pdf`.

